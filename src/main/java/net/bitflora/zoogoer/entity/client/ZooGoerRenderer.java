package net.bitflora.zoogoer.entity.client;

import net.bitflora.zoogoer.ZooGoerMod;
import net.bitflora.zoogoer.entity.custom.ZooGoerEntity;
import net.minecraft.client.model.npc.VillagerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.VillagerRenderState;
import net.minecraft.resources.Identifier;

public class ZooGoerRenderer extends MobRenderer<ZooGoerEntity, VillagerRenderState, VillagerModel> {
    private final Identifier texture;

    public ZooGoerRenderer(EntityRendererProvider.Context context) {
        this(context, Identifier.fromNamespaceAndPath(ZooGoerMod.MOD_ID, "textures/entity/base.png"));
    }

    protected ZooGoerRenderer(EntityRendererProvider.Context context, Identifier texture) {
        super(context, new VillagerModel(context.bakeLayer(ModelLayers.VILLAGER)), 0.5F);
        this.texture = texture;
    }

    @Override
    public VillagerRenderState createRenderState() {
        return new VillagerRenderState();
    }

    @Override
    public Identifier getTextureLocation(VillagerRenderState state) {
        return this.texture;
    }
}
