
package net.bitflora.zoogoer.block;


import javax.annotation.Nonnull;

import net.bitflora.zoogoer.entity.ModEntities;
import net.bitflora.zoogoer.entity.custom.*;
import net.minecraft.server.level.ServerLevel;

public class HerpDonationBarrelBlock extends ZooDonationBarrelBlock {

    public HerpDonationBarrelBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected ZooGoerEntity getEntityType(ServerLevel level) {
        return new HerpZooGoerEntity(ModEntities.HERP_ZOO_GOER.get(), level);
    }
}