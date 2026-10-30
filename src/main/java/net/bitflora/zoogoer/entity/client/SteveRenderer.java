package net.bitflora.zoogoer.entity.client;


import com.mojang.blaze3d.vertex.PoseStack;
import net.bitflora.zoogoer.entity.custom.SteveEntity;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;

public class SteveRenderer extends HumanoidMobRenderer<SteveEntity, AvatarRenderState, PlayerModel> {

    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath("zoogoer", "textures/entity/steve_entity.png");

    public SteveRenderer(EntityRendererProvider.Context context) {
        super(context, new PlayerModel(context.bakeLayer(ModelLayers.PLAYER), false), 0.5F);
    }

    @Override
    public AvatarRenderState createRenderState() {
        return new AvatarRenderState();
    }

    @Override
    public Identifier getTextureLocation(AvatarRenderState state) {
        return TEXTURE;
    }

    @Override
    public void extractRenderState(SteveEntity entity, AvatarRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        // Show all outer-layer model parts (hat, jacket, sleeves, pants)
        state.showHat = true;
        state.showJacket = true;
        state.showLeftPants = true;
        state.showRightPants = true;
        state.showLeftSleeve = true;
        state.showRightSleeve = true;
    }

    @Override
    protected void scale(AvatarRenderState state, PoseStack poseStack) {
        // Match the vanilla player render scale
        poseStack.scale(0.9375F, 0.9375F, 0.9375F);
    }
}
