package Qr;

import Qr.f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OptionalProperty.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a%\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a/\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T", "LQr/f;", "default", "b", "(LQr/f;Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlin/Function0;", "", "updateCondition", "updateValue", "a", "(Lkotlin/jvm/functions/Function0;Ljava/lang/Object;)LQr/f;", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class g {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final <T> f<T> a(Function0<Boolean> function0, T t) throws NoWhenBranchMatchedException {
        Intrinsics.j(function0, "updateCondition");
        boolean zBooleanValue = ((Boolean) function0.invoke()).booleanValue();
        if (zBooleanValue) {
            return new f.Update(t);
        }
        if (zBooleanValue) {
            throw new NoWhenBranchMatchedException();
        }
        return f.a.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final <T> T b(f<? extends T> fVar, T t) throws NoWhenBranchMatchedException {
        Intrinsics.j(fVar, "<this>");
        if (fVar instanceof f.Update) {
            return (T) ((f.Update) fVar).a();
        }
        if (fVar instanceof f.a) {
            return t;
        }
        throw new NoWhenBranchMatchedException();
    }
}
