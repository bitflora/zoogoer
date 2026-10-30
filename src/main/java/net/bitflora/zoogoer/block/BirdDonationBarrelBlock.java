
package net.bitflora.zoogoer.block;


import javax.annotation.Nonnull;

import net.bitflora.zoogoer.entity.ModEntities;
import net.bitflora.zoogoer.entity.custom.*;
import net.minecraft.server.level.ServerLevel;

public class BirdDonationBarrelBlock extends ZooDonationBarrelBlock {

    public BirdDonationBarrelBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected ZooGoerEntity getEntityType(ServerLevel level) {
        return new BirdZooGoerEntity(ModEntities.BIRD_ZOO_GOER.get(), level);
    }
}