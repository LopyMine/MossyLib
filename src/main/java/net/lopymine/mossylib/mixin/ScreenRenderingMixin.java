package net.lopymine.mossylib.mixin;

import net.lopymine.mossylib.yacl.custom.MossyScreenRendering;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public class ScreenRenderingMixin {

	//? if >=26.4 {
	@Inject(at = @At("HEAD"), method = "extractRenderState")
	private void pushRenderingScreen(GuiGraphicsExtractor context, CallbackInfo ci) {
		MossyScreenRendering.push((Screen) (Object) this);
	}

	@Inject(at = @At("RETURN"), method = "extractRenderState")
	private void popRenderingScreen(GuiGraphicsExtractor context, CallbackInfo ci) {
		MossyScreenRendering.pop((Screen) (Object) this);
	}
	//?} elif >=26.1 {
	/*@Inject(at = @At("HEAD"), method = "extractRenderState")
	private void pushRenderingScreen(GuiGraphicsExtractor context, int mouseX, int mouseY, float deltaTicks, CallbackInfo ci) {
		MossyScreenRendering.push((Screen) (Object) this);
	}

	@Inject(at = @At("RETURN"), method = "extractRenderState")
	private void popRenderingScreen(GuiGraphicsExtractor context, int mouseX, int mouseY, float deltaTicks, CallbackInfo ci) {
		MossyScreenRendering.pop((Screen) (Object) this);
	}
	*///?} else {
	/*@Inject(at = @At("HEAD"), method = "render")
	private void pushRenderingScreen(GuiGraphicsExtractor context, int mouseX, int mouseY, float deltaTicks, CallbackInfo ci) {
		MossyScreenRendering.push((Screen) (Object) this);
	}

	@Inject(at = @At("RETURN"), method = "render")
	private void popRenderingScreen(GuiGraphicsExtractor context, int mouseX, int mouseY, float deltaTicks, CallbackInfo ci) {
		MossyScreenRendering.pop((Screen) (Object) this);
	}
	*///?}
}
