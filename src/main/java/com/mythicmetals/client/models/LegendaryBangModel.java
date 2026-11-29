package com.mythicmetals.client.models;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class LegendaryBangModel {

    public static MeshDefinition getModelData() {
        MeshDefinition data = new MeshDefinition();
        var root = data.getRoot();

        root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.ZERO);

        var head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 16).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, CubeDeformation.NONE)
                .texOffs(0, 0).mirror().addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.2F)),
            PartPose.offset(0.0F, 16.0F, 0.0F));
        head.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);

        head.addOrReplaceChild("frill_left", CubeListBuilder.create()
                .texOffs(32, 23).addBox(-0.5F, -1.0F -8f, -1.0F, 0.0F, 2.0F, 7.0F, CubeDeformation.NONE)
                .texOffs(35, 23).addBox(-0.5F, 3.225F -8f, -1.0F, 0.0F, 2.0F, 4.0F, CubeDeformation.NONE),
            PartPose.offsetAndRotation(5.0F, 0.775F, -1.9848F, 0.0F, 0.3927F, 0.0F));

        head.addOrReplaceChild("frill_right", CubeListBuilder.create()
                .texOffs(32, 23).mirror().addBox(0.5F, -1.0F -8f, -1.0F, 0.0F, 2.0F, 7.0F, CubeDeformation.NONE)
                .texOffs(35, 23).mirror().addBox(0.5F, 3.225F -8f, -1.0F, 0.0F, 2.0F, 4.0F, CubeDeformation.NONE),
            PartPose.offsetAndRotation(-5.0F, 0.775F, -1.9848F, 0.0F, -0.3927F, 0.0F));

        var badge = head.addOrReplaceChild("badge", CubeListBuilder.create()
                .texOffs(33, 10).addBox(-2.0F, -2.1F, -4.25F, 4.0F, 1.0F, 1.0F, CubeDeformation.NONE)
                .texOffs(33, 8).addBox(-2.0F, 0.9F, -4.25F, 4.0F, 1.0F, 1.0F, CubeDeformation.NONE)
                .texOffs(32, 12).addBox(-3.0F, -1.1F, -4.25F, 6.0F, 2.0F, 1.0F, CubeDeformation.NONE),
            PartPose.offset(0.0F, -8.0F, 0.0F));
        badge.addOrReplaceChild("crystal", CubeListBuilder.create()
                .texOffs(58, 29).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, CubeDeformation.NONE),
            PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.0F, 0.7854F));

        return data;
    }
}
