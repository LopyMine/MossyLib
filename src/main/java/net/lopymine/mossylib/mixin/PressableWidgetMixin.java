package net.lopymine.mossylib.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.*;
import java.util.function.Function;
import net.lopymine.mossylib.gui.*;
import net.lopymine.mossylib.client.MossyLibClient;
import net.lopymine.mossylib.yacl.custom.MossyScreen;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractButton.class)
public abstract class PressableWidgetMixin extends AbstractWidget implements Renderable {

	@Unique
	private static final String RENDER_METHOD = "renderWidget";

	public PressableWidgetMixin(int x, int y, int width, int height, Component message) {
		super(x, y, width, height, message);
	}

	//? if >=26.4 {
	@WrapOperation(method = "extractDefaultSprite", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIIII)V"))
	private void renderTransparencyWidget(GuiGraphicsExtractor instance, GuiPipeline pipeline, Identifier identifier, int x, int y, int w, int h, int c, Operation<Void> original) {
		if (!MossyScreen.isMossyScreen()) {
			original.call(instance, pipeline, identifier, x, y, w, h, c);
			return;
		}
		BackgroundRenderer.drawWidgetBackground(instance, x, y, w, h, this.active, this.isHovered() || this.isFocused());
	}
	//?} elif >=26.3 {
	/*@WrapOperation(method = "extractDefaultSprite", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIIII)V"))
	private void renderTransparencyWidget(GuiGraphicsExtractor instance, com.mojang.renderpearl.api.pipeline.RenderPipeline renderPipeline, Identifier identifier, int x, int y, int w, int h, int c, Operation<Void> original) {
		if (!MossyScreen.isMossyScreen()) {
			original.call(instance, renderPipeline, identifier, x, y, w, h, c);
			return;
		}
		BackgroundRenderer.drawWidgetBackground(instance, x, y, w, h, this.active, this.isHoveredOrFocused());
	}
	*///?} elif >=26.1 {
	/*@WrapOperation(method = "extractDefaultSprite", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIIII)V"))
	private void renderTransparencyWidget(GuiGraphicsExtractor instance, com.mojang.blaze3d.pipeline.RenderPipeline renderPipeline, Identifier identifier, int x, int y, int w, int h, int c, Operation<Void> original) {
		if (!MossyScreen.isMossyScreen()) {
			original.call(instance, renderPipeline, identifier, x, y, w, h, c);
			return;
		}
		BackgroundRenderer.drawWidgetBackground(instance, x, y, w, h, this.active, this.isHoveredOrFocused());
	}
	*///?} elif >=1.21.11 {
	/*@WrapOperation(method = "renderDefaultSprite", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIIII)V"))
	private void renderTransparencyWidget(GuiGraphicsExtractor instance, com.mojang.blaze3d.pipeline.RenderPipeline renderPipeline, Identifier identifier, int x, int y, int w, int h, int c, Operation<Void> original) {
		if (!MossyScreen.isMossyScreen()) {
			original.call(instance, renderPipeline, identifier, x, y, w, h, c);
			return;
		}
		BackgroundRenderer.drawWidgetBackground(instance, x, y, w, h, this.active, this.isHoveredOrFocused());
	}
	*///?} elif >=1.21.6 {

	/*@WrapOperation(method = RENDER_METHOD, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIIII)V"))
	private void renderTransparencyWidget(GuiGraphicsExtractor instance, com.mojang.blaze3d.pipeline.RenderPipeline renderPipeline, Identifier identifier, int x, int y, int width, int height, int color, Operation<Void> original) {
		if (!MossyScreen.isMossyScreen()) {
			original.call(instance, renderPipeline, identifier, x, y, width, height, color);
			return;
		}
		BackgroundRenderer.drawWidgetBackground(instance, x, y, width, height, this.active, this.isHoveredOrFocused());
	}

	*///?} elif >=1.21.2 {
	/*@WrapOperation(method = RENDER_METHOD, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Ljava/util/function/Function;Lnet/minecraft/resources/Identifier;IIIII)V"))
	private void renderTransparencyWidget(GuiGraphicsExtractor instance, Function<?, ?> function, Identifier identifier, int x, int y, int width, int height, int color, Operation<Void> original) {
		if (!MossyScreen.isMossyScreen()) {
			original.call(instance, function, identifier, x, y, width, height, color);
			return;
		}
		BackgroundRenderer.drawWidgetBackground(instance, x, y, width, height, this.active, this.isHoveredOrFocused());
	}
	*///?} elif >=1.20.2 {

	/*@WrapOperation(method = RENDER_METHOD, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/resources/Identifier;IIII)V"))
	private void renderTransparencyWidget(GuiGraphicsExtractor instance, Identifier identifier, int x, int y, int width, int height, Operation<Void> original) {
		if (!MossyScreen.isMossyScreen()) {
			original.call(instance, identifier, x, y, width, height);
			return;
		}
		BackgroundRenderer.drawWidgetBackground(instance, x, y, width, height, this.active, this.isHoveredOrFocused());
	}

	*///?} else {
	/*@WrapOperation(method = RENDER_METHOD, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitNineSliced(Lnet/minecraft/resources/Identifier;IIIIIIIIII)V"))
	private void renderTransparencyWidget1(GuiGraphicsExtractor context, Identifier identifier, int x, int y, int w, int h, int a, int b, int c, int d, int e, int i, Operation<Void> original) {
		if (!MossyScreen.isMossyScreen()) {
			original.call(context, identifier, x, y, w, h, a, b, c, d, e, i);
			return;
		}
		BackgroundRenderer.drawWidgetBackground(context, x, y, w, h, this.active, this.isHoveredOrFocused());
	}
	*///?}
}