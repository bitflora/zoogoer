package net.bitflora.zoogoer.entity.client;

import net.bitflora.zoogoer.ZooGoerMod;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

public class HerpZooGoerRenderer extends ZooGoerRenderer {
    public HerpZooGoerRenderer(EntityRendererProvider.Context context) {
        super(context, Identifier.fromNamespaceAndPath(ZooGoerMod.MOD_ID, "textures/entity/herp.png"));
    }
}
