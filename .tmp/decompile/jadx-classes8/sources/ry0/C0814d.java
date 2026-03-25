package ry0;

import Kp.b;
import Kp.c;
import android.content.Context;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import rx0.a;
import uy0.g;
import uy0.i;

/* JADX INFO: renamed from: Np.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TalkAdvertising.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LKp/b;", "LNp/a;", "a", "(LKp/b;)LNp/a;", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C0814d {

    /* JADX INFO: renamed from: Np.d$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: TalkAdvertising.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ads.TalkAdvertisingKt$googleAdId$availability$1", f = "TalkAdvertising.kt", l = {30}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
        public int C;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            g<Boolean> gVarH = C0812c.a.h();
            this.C = 1;
            Object objG = i.G(gVarH, this);
            return objG == objF ? objF : objG;
        }

        public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public static final AdvertisingId a(b bVar) {
        Intrinsics.j(bVar, "<this>");
        if (!((Boolean) i.f((CoroutineContext) null, new M(null), 1, (Object) null)).booleanValue()) {
            return new AdvertisingId(null, false, 3, null);
        }
        C0812c c0812c = C0812c.a;
        Context contextB = c.b(bVar);
        Duration.Companion companion = Duration.D;
        return c0812c.f(contextB, DurationKt.t(System.currentTimeMillis(), DurationUnit.MILLISECONDS));
    }
}
