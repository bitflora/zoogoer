package net.bitflora.zoogoer.entity.ai;

import net.bitflora.zoogoer.ZooGoerMod;
import net.bitflora.zoogoer.entity.custom.ZooGoerEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.ResourceHandlerUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;

import java.util.EnumSet;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ReturnAndDepositGoal extends Goal {
    private static final Logger LOGGER = LoggerFactory.getLogger(ReturnAndDepositGoal.class);

    private final ZooGoerEntity mob;
    private final BlockPos targetBlock;
    private final double speedModifier;

    public ReturnAndDepositGoal(ZooGoerEntity mob, BlockPos targetBlock, double speedModifier) {
        this.mob = mob;
        this.targetBlock = targetBlock;
        this.speedModifier = speedModifier;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        Level level = this.mob.level();

        // Check if it's nighttime (time between 13000 and 23000)
        long dayTime = level.getOverworldClockTime() % 24000;
        boolean isNight = dayTime >= 13000 && dayTime <= 23000;

        // Only activate during night and if we haven't deposited yet today
        if (!isNight) {
            return false;
        }
        LOGGER.info("Hark! It is night!");

        // Check if target block still exists
        // boolean targetExists = level.getBlockState(targetBlock).getBlock() != net.minecraft.world.level.block.Blocks.AIR;
        return true;
    }

    @Override
    public boolean canContinueToUse() {
        Level level = this.mob.level();
        long dayTime = level.getOverworldClockTime() % 24000;
        boolean isNight = dayTime >= 13000 && dayTime <= 23000;

        return isNight;
    }

    @Override
    public void start() {
    }

    @Override
    public void tick() {

        double distanceToTarget = this.mob.distanceToSqr(
            targetBlock.getX() + 0.5,
            targetBlock.getY(),
            targetBlock.getZ() + 0.5
        );

        // If we're close enough to the target block, try to deposit
        if (distanceToTarget <= 4.0) { // Within 2 block radius
            this.tryDeposit();

            // Despawn the mob, even if there is no longer somewhere to deposit
            this.mob.discard();
        } else {
            // Move towards the target block
            PathNavigation navigation = this.mob.getNavigation();
            if (navigation.isDone()) {
                navigation.moveTo(
                    targetBlock.getX() + 0.5,
                    targetBlock.getY(),
                    targetBlock.getZ() + 0.5,
                    this.speedModifier
                );
            }
        }
    }

    private void tryDeposit() {
        Level level = this.mob.level();

        ResourceHandler<ItemResource> itemHandler = level.getCapability(Capabilities.Item.BLOCK, targetBlock, null);
        if (itemHandler != null) {
            final int donation = this.mob.calculatePrimaryDonation();
            ItemStack emeralds = new ItemStack(Items.EMERALD, donation);

            // Try to insert the emeralds
            if (emeralds.getCount() > 0) {
                int inserted = insertItems(itemHandler, emeralds);

                if (inserted < emeralds.getCount()) {
                    level.playSound(null, targetBlock,
                        net.minecraft.sounds.SoundEvents.VILLAGER_NO,
                        net.minecraft.sounds.SoundSource.BLOCKS,
                        0.5F, 1.0F);
                } else {
                    level.playSound(null, targetBlock,
                        net.minecraft.sounds.SoundEvents.VILLAGER_TRADE,
                        net.minecraft.sounds.SoundSource.BLOCKS,
                        0.5F, 1.0F);
                }

                // Deposit loot table items
                var lootTable = mob.getTipLootTable();
                if (lootTable.isPresent()) {
                    LOGGER.info("Tip table found: {}", lootTable.get());
                    boolean tipGiven = false;
                    for (int i = 0; i < donation % 10; ++i) {
                        List<ItemStack> lootItems = generateLootTableItems(lootTable.get());
                        LOGGER.info("Loot generated: {} stacks", lootItems.size());
                        for (ItemStack lootItem : lootItems) {
                            tipGiven = true;
                            insertItems(itemHandler, lootItem);
                        }
                    }
                    if (tipGiven) {
                        level.playSound(null, targetBlock,
                            net.minecraft.sounds.SoundEvents.VILLAGER_YES,
                            net.minecraft.sounds.SoundSource.BLOCKS,
                            0.5F, 1.0F);
                    }
                }
            }
        }
    }

    /**
     * Inserts as much of the stack as possible, returning the amount actually inserted.
     */
    private int insertItems(ResourceHandler<ItemResource> itemHandler, ItemStack stack) {
        if (stack.isEmpty()) {
            return 0;
        }
        return ResourceHandlerUtil.insertStacking(itemHandler, ItemResource.of(stack), stack.getCount(), null);
    }


    protected List<ItemStack> generateLootTableItems(String tablePath) {
        Level level = this.mob.level();

        // Replace with your custom loot table resource location
        Identifier lootTableLocation = Identifier.fromNamespaceAndPath(ZooGoerMod.MOD_ID, tablePath);
        LOGGER.info("loot table for {}: {}", this.mob, tablePath);

        // Get the loot table from the server's reloadable registries (1.21+ API)
        ResourceKey<LootTable> lootTableKey = ResourceKey.create(Registries.LOOT_TABLE, lootTableLocation);
        LootTable lootTable = level.getServer().reloadableRegistries().getLootTable(lootTableKey);

        // Create loot context
        LootParams.Builder lootParamsBuilder = new LootParams.Builder((ServerLevel) level)
            .withParameter(LootContextParams.THIS_ENTITY, this.mob)
            .withParameter(LootContextParams.ORIGIN, this.mob.position())
            .withOptionalParameter(LootContextParams.BLOCK_ENTITY, level.getBlockEntity(targetBlock));

        LootParams lootParams = lootParamsBuilder.create(LootContextParamSets.CHEST);

        // Generate the loot
        return lootTable.getRandomItems(lootParams);
    }

    @Override
    public void stop() {
        this.mob.getNavigation().stop();
    }

    public BlockPos getTargetBlock() {
        return this.targetBlock;
    }
}
