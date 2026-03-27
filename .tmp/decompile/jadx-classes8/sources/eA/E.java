package eA;

import kotlin.Metadata;

/* JADX INFO: compiled from: PlusKeyboardStatusEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\u0005R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\t\u001a\u0004\b\f\u0010\n\"\u0004\b\r\u0010\u0005¨\u0006\u000f"}, d2 = {"LeA/E;", "LUp/a;", "", "type", "<init>", "(I)V", "keyboardHeight", "(II)V", "a", "I", "()I", "b", "getKeyboardHeight", "setKeyboardHeight", "c", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class E extends Up.a {
    public static final int d = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int keyboardHeight;

    public E(int i) {
        b(i);
    }

    @Override // Up.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getType() {
        return this.type;
    }

    public void b(int i) {
        this.type = i;
    }

    public E(int i, int i2) {
        b(i);
        this.keyboardHeight = i2;
    }
}
