package eA;

import kotlin.Metadata;

/* JADX INFO: renamed from: eA.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CalendarEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u000fB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0016\u0010\r¨\u0006\u0018"}, d2 = {"LeA/h;", "LUp/a;", "", "type", "<init>", "(I)V", "", "any", "(ILjava/lang/Object;)V", "", "ref", "(ILjava/lang/Object;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "c", "a", "I", "()I", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "Ljava/lang/String;", "getRef", "d", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1937h extends Up.a {
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Object any;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String ref;

    public C1937h(int i) {
        this.type = i;
        this.any = null;
        this.ref = null;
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
    public final String getRef() {
        return this.ref;
    }

    public String toString() {
        String str;
        if (getAny() != null) {
            str = " " + getAny();
        } else {
            str = "";
        }
        return C1937h.class.getSimpleName() + "." + getType() + str;
    }

    public C1937h(int i, Object obj) {
        this.type = i;
        this.any = obj;
        this.ref = null;
    }

    public C1937h(int i, Object obj, String str) {
        this.type = i;
        this.any = obj;
        this.ref = str;
    }
}
