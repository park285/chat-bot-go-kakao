package eA;

import kotlin.Metadata;

/* JADX INFO: renamed from: eA.f, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: BizSecureImagePluginEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u000fB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018\"\u0004\b\u001b\u0010\u001a¨\u0006\u001d"}, d2 = {"LeA/f;", "LUp/a;", "", "type", "", "any", "<init>", "(ILjava/lang/Object;)V", "", "showCancelToast", "clickCancelBtn", "(IZZ)V", "", "toString", "()Ljava/lang/String;", "a", "I", "()I", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "c", "Z", "d", "()Z", "setShowCancelToast", "(Z)V", "setClickCancelBtn", "e", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BizSecureImagePluginEvent extends Up.a {
    public static final int f = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Object any;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean showCancelToast;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean clickCancelBtn;

    public BizSecureImagePluginEvent(int i, Object obj) {
        this.type = i;
        this.any = obj;
    }

    @Override // Up.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public Object getAny() {
        return this.any;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getClickCancelBtn() {
        return this.clickCancelBtn;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getShowCancelToast() {
        return this.showCancelToast;
    }

    public String toString() {
        return "BizSecureImagePluginEvent(eventType=" + getType() + ", any=" + getAny() + ")";
    }

    public BizSecureImagePluginEvent(int i, boolean z, boolean z2) {
        this.type = i;
        this.any = null;
        this.showCancelToast = z;
        this.clickCancelBtn = z2;
    }
}
