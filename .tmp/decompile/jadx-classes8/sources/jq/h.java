package jq;

import eq.A1;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocoPush.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0014"}, d2 = {"Ljq/h;", "", "Leq/A1;", "data", "b", "(Leq/A1;)Leq/A1;", "", "e", "(Leq/A1;)Ljava/lang/String;", "", "d", "(Leq/A1;)I", "other", "", "c", "(Leq/A1;Ljava/lang/Object;)Z", "a", "Leq/A1;", "getData", "()Leq/A1;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final A1 data;

    public /* synthetic */ h(A1 a1) {
        this.data = a1;
    }

    public static final /* synthetic */ h a(A1 a1) {
        return new h(a1);
    }

    public static A1 b(A1 a1) {
        Intrinsics.j(a1, "data");
        return a1;
    }

    public static boolean c(A1 a1, Object obj) {
        return (obj instanceof h) && Intrinsics.e(a1, ((h) obj).getData());
    }

    public static int d(A1 a1) {
        return a1.hashCode();
    }

    public static String e(A1 a1) {
        return "LocoPush(data=" + a1 + ")";
    }

    public boolean equals(Object obj) {
        return c(this.data, obj);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final /* synthetic */ A1 getData() {
        return this.data;
    }

    public int hashCode() {
        return d(this.data);
    }

    public String toString() {
        return e(this.data);
    }
}
