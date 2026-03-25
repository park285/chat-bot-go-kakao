package ry0;

import kotlin.Metadata;

/* JADX INFO: renamed from: qr.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdComponent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, d2 = {"Lqr/c;", "", "<init>", "()V", "", "isAllow", "needUpdateView", "", "setCustomThemeAllow", "(ZZ)V", "isAllowed", "onUpdated", "(Z)V", "value", "isCustomThemeAllowed", "Z", "()Z", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC3097c {
    public static final int $stable = 8;
    private boolean isCustomThemeAllowed = true;

    public static /* synthetic */ void setCustomThemeAllow$default(AbstractC3097c abstractC3097c, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCustomThemeAllow");
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        abstractC3097c.setCustomThemeAllow(z, z2);
    }

    /* JADX INFO: renamed from: isCustomThemeAllowed, reason: from getter */
    public final boolean getIsCustomThemeAllowed() {
        return this.isCustomThemeAllowed;
    }

    public abstract void onUpdated(boolean isAllowed);

    public final void setCustomThemeAllow(boolean isAllow, boolean needUpdateView) {
        this.isCustomThemeAllowed = isAllow;
        if (needUpdateView) {
            onUpdated(isAllow);
        }
    }
}
