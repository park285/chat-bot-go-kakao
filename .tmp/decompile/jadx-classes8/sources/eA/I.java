package eA;

import kotlin.Metadata;

/* JADX INFO: compiled from: SettingEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"LeA/I;", "LUp/a;", "", "type", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "a", "I", "()I", "", "b", "()Ljava/lang/Object;", "any", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class I extends Up.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int type;

    public I(int i) {
        this.type = i;
    }

    @Override // Up.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getType() {
        return this.type;
    }

    public Object b() {
        return null;
    }

    public String toString() {
        return I.class.getSimpleName() + "." + getType() + " " + b();
    }
}
