package io.github.logogaming.brine.client.render.entity.poop;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.logogaming.brine.Brine;
import io.github.logogaming.brine.client.render.entity.ModEntityModelLayers;
import io.github.logogaming.brine.entity.custom.PoopEntity;
import io.github.logogaming.brine.logging.BrineLogger;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Vector3f;

@Environment(EnvType.CLIENT)
public class PoopRenderer extends EntityRenderer<PoopEntity> {
    private static final ResourceLocation TEXTURE = Brine.id("textures/entity/poop.png");
//    private final PoopModel model;
    private final ModelPart modelPart;

    public PoopRenderer(EntityRendererProvider.Context context) {
        super(context);
//        this.model = new PoopModel(context.bakeLayer(ModEntityModelLayers.POOP));
        this.modelPart = context.bakeLayer(ModEntityModelLayers.POOP);
    }

    @Override
    public void render(PoopEntity entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        float height = entity.getEyeHeight();
        float c = height / 2;
        this.modelPart.offsetScale(new Vector3f(c, c, c));  // wanted poop size to depend on the mob's size :(

        PoopModel model = new PoopModel(modelPart);
        VertexConsumer vertexConsumer = ItemRenderer.getFoilBufferDirect(bufferSource, model.renderType(this.getTextureLocation(entity)), false, false);

        model.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY);


        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }

    /**
     * Returns the location of an entity's texture.
     *
     * @param entity
     */
    @Override
    public ResourceLocation getTextureLocation(PoopEntity entity) {
        return TEXTURE;
    }
}
