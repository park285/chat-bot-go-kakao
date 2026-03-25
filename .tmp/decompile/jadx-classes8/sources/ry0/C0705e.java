package ry0;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import ry0.InterfaceC0704d;

/* JADX INFO: renamed from: Gq.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"T", "LGq/d;", "a", "(LGq/d;)Ljava/lang/Object;", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C0705e {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final <T> T a(InterfaceC0704d<? extends T> interfaceC0704d) throws Throwable {
        Intrinsics.j(interfaceC0704d, "<this>");
        if (interfaceC0704d instanceof InterfaceC0704d.b) {
            return (T) ((InterfaceC0704d.b) interfaceC0704d).getValue();
        }
        if (interfaceC0704d instanceof InterfaceC0704d.Failure) {
            throw ((InterfaceC0704d.Failure) interfaceC0704d).getThrowable();
        }
        throw new NoWhenBranchMatchedException();
    }
}
