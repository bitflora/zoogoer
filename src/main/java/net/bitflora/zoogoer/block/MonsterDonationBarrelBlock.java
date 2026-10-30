
package net.bitflora.zoogoer.block;


import javax.annotation.Nonnull;

import net.bitflora.zoogoer.entity.ModEntities;
import net.bitflora.zoogoer.entity.custom.*;
import net.minecraft.server.level.ServerLevel;

public class MonsterDonationBarrelBlock extends ZooDonationBarrelBlock {

    public MonsterDonationBarrelBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected ZooGoerEntity getEntityType(ServerLevel level) {
        return new MonsterZooGoerEntity(ModEntities.MONSTER_ZOO_GOER.get(), level);
    }
}