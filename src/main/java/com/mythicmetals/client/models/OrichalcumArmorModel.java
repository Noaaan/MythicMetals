package com.mythicmetals.client.models;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class OrichalcumArmorModel {

    public static MeshDefinition getModelData() {
        MeshDefinition data = new MeshDefinition();
        var root = data.getRoot();

        root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.ZERO);

        var head = root.addOrReplaceChild("head",
            CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.3F))
                .texOffs(0, 16).mirror().addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.ZERO);

        head.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);
        head.addOrReplaceChild("head_outer",
            CubeListBuilder.create()
                .texOffs(32, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(1.0F)), PartPose.ZERO);

        var left_horn = head.addOrReplaceChild("left_horn", CubeListBuilder.create().texOffs(32, 28).addBox(5.8891F, 0.525F, 2.3926F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.15F)), PartPose.offset(0.0F, -8f, 0.0F));
        left_horn.addOrReplaceChild("left_horn_nub", CubeListBuilder.create().texOffs(32, 17).addBox(-0.6161F, -1.0F, -3.9268F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6517F, 1.025F, 2.6123F, 0.0F, 0.7854F, 0.0F));
        var right_horn = head.addOrReplaceChild("right_horn", CubeListBuilder.create().texOffs(32, 28).mirror().addBox(-6.8891F, 0.525F, 2.3926F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.15F)).mirror(false), PartPose.offset(0.0F, -8f, 0.0F));
        right_horn.addOrReplaceChild("right_horn_nub", CubeListBuilder.create().texOffs(32, 17).mirror().addBox(-1.3839F, -1.0F, -3.9268F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.6517F, 1.025F, 2.6123F, 0.0F, -0.7854F, 0.0F));

        return data;
    }
}
