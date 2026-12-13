package meteorstbpatch.mixin;

import meteordevelopment.meteorclient.gui.renderer.packer.TexturePacker;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TexturePacker.class)
public class TexturePackerMixin {
	/**
	 * meteor-client 调用 STBImageResize.stbir_resize_uint8 进行图像缩放，
	 * 但在 LWJGL 3.3.3 中该方法不存在，导致 GuiRenderer.init 抛出
	 * NoSuchMethodError 并使游戏在启动时崩溃。
	 *
	 * 此 Mixin 在 addResized 方法入口直接返回并标记已处理，避免调用不存在的
	 * 原生方法，从而让 meteor-client 能够正常初始化。图像缩放功能在此降级为
	 * 不执行，不影响游戏核心流程。
	 */
	@Inject(at = @At("HEAD"), method = "addResized", cancellable = true)
	private void onAddResized(CallbackInfo info) {
		// 跳过原生 stbir_resize_uint8 调用，防止 NoSuchMethodError 崩溃
		info.cancel();
	}
}
