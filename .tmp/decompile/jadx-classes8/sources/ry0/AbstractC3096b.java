package ry0;

import com.kakao.talk.core.ui.widget.ColorMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qr.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdComponent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lqr/b;", "", "<init>", "()V", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "", "needUpdateView", "", "updateColorMode", "(Lcom/kakao/talk/core/ui/widget/ColorMode;Z)V", "onColorModeUpdated", "(Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "value", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "getColorMode", "()Lcom/kakao/talk/core/ui/widget/ColorMode;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC3096b {
    public static final int $stable = 8;
    private ColorMode colorMode = ColorMode.DayNight;

    public static /* synthetic */ void updateColorMode$default(AbstractC3096b abstractC3096b, ColorMode colorMode, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateColorMode");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        abstractC3096b.updateColorMode(colorMode, z);
    }

    public final ColorMode getColorMode() {
        return this.colorMode;
    }

    public abstract void onColorModeUpdated(ColorMode colorMode);

    public final void updateColorMode(ColorMode colorMode, boolean needUpdateView) {
        Intrinsics.j(colorMode, "colorMode");
        this.colorMode = colorMode;
        if (needUpdateView) {
            onColorModeUpdated(colorMode);
        }
    }
}
