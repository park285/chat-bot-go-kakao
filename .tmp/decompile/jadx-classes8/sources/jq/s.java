package jq;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: Protocol.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final /* synthetic */ class s extends FunctionReferenceImpl implements Function2<l, Continuation<? super Unit>, Object>, SuspendFunction {
    public s(Object obj) {
        super(2, obj, q.class, "push", "push(Lcom/kakao/talk/core/loco/protocol/LocoRes;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(l lVar, Continuation<? super Unit> continuation) {
        return ((q) ((CallableReference) this).receiver).q0(lVar, continuation);
    }
}
