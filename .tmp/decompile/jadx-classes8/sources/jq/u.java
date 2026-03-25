package jq;

import jq.t;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProtocolResult.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a6\u0010\u0004\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001\u0082\u0002\u0016\n\u0014\b\u0000\u0012\u0002\u0018\u0000\u001a\f\u0010\u0000\"\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a6\u0010\u0007\u001a\u00020\u0002\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00010\u0001\u0082\u0002\u0016\n\u0014\b\u0000\u0012\u0002\u0018\u0000\u001a\f\u0010\u0000\"\b\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"T", "Ljq/t;", "", "Ljq/t$b;", "b", "(Ljq/t;)Z", "Ljq/t$a;", "a", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class u {
    public static final <T> boolean a(t<T> tVar) {
        Intrinsics.j(tVar, "<this>");
        return tVar instanceof t.Failure;
    }

    public static final <T> boolean b(t<T> tVar) {
        Intrinsics.j(tVar, "<this>");
        return tVar instanceof t.Success;
    }
}
