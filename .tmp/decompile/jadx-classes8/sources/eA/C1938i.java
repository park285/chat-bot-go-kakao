package eA;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: eA.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0017\u0018\u0000 \u00112\u00020\u0001:\u0001\u000bB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"LeA/i;", "LUp/a;", "", "type", "", "any", "<init>", "(ILjava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "a", "I", "()I", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "c", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class C1938i extends Up.a {
    public static final int d = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Object any;

    public C1938i(int i, Object obj) {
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

    public String toString() {
        return getClass().getSimpleName() + "." + getType() + " " + getAny();
    }

    public /* synthetic */ C1938i(int i, Object obj, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : obj);
    }
}
