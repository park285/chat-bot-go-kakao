package eA;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenLinkEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u000eB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0016"}, d2 = {"LeA/A;", "LUp/a;", "", "type", "<init>", "(I)V", "", "any", "(ILjava/lang/Object;)V", "category", "(ILjava/lang/Object;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "a", "I", "()I", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "c", "d", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class A extends Up.a {
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Object any;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Object category;

    public A(int i) {
        this.type = i;
        this.any = null;
        this.category = null;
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
    public final Object getCategory() {
        return this.category;
    }

    public String toString() {
        return A.class.getSimpleName() + "." + getType() + " " + getAny();
    }

    public A(int i, Object obj) {
        this.type = i;
        this.any = obj;
        this.category = null;
    }

    public A(int i, Object obj, Object obj2) {
        Intrinsics.j(obj2, "category");
        this.type = i;
        this.any = obj;
        this.category = obj2;
    }
}
