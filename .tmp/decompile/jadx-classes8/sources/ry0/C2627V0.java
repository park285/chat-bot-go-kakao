package ry0;

import FK.i;
import com.kakao.talk.core.loco.f;
import eq.Response;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C1298d;
import ry0.K;

/* JADX INFO: renamed from: hp.V0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FindPartnerChatUseCase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086B¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\r"}, d2 = {"Lhp/V0;", "", "Lry0/K;", "ioDispatcher", "<init>", "(Lry0/K;)V", "", "expertId", "Lkotlin/Result;", "Lhp/U0;", "a", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lry0/K;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2627V0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final K ioDispatcher;

    /* JADX INFO: renamed from: hp.V0$a */
    /* JADX INFO: compiled from: FindPartnerChatUseCase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatroom.FindPartnerChatUseCase", f = "FindPartnerChatUseCase.kt", l = {21}, m = "invoke-gIAlu-s")
    public static final class a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objA = C2627V0.this.a(0L, this);
            return objA == rx0.a.f() ? objA : Result.a(objA);
        }
    }

    /* JADX INFO: renamed from: hp.V0$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: FindPartnerChatUseCase.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lry0/M;", "Lcom/kakao/talk/core/loco/f;", "Leq/v1;", "<anonymous>", "(Lry0/M;)Lcom/kakao/talk/core/loco/f;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.FindPartnerChatUseCase$invoke$2$1", f = "FindPartnerChatUseCase.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super f<? extends Response>>, Object> {
        public int C;
        public final /* synthetic */ long D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(long j, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            return i.b(C1298d.b).g0(this.D);
        }

        public final Object invoke(ry0.M m, Continuation<? super f<Response>> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public C2627V0(K k) {
        Intrinsics.j(k, "ioDispatcher");
        this.ioDispatcher = k;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r5, kotlin.coroutines.Continuation<? super kotlin.Result<? extends ry0.AbstractC2625U0>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof ry0.C2627V0.a
            if (r0 == 0) goto L13
            r0 = r7
            hp.V0$a r0 = (ry0.C2627V0.a) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            hp.V0$a r0 = new hp.V0$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r7)     // Catch: java.lang.Throwable -> L98
            goto L47
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r7)
            kotlin.Result$Companion r7 = kotlin.Result.D     // Catch: java.lang.Throwable -> L98
            ry0.K r4 = r4.ioDispatcher     // Catch: java.lang.Throwable -> L98
            hp.V0$b r7 = new hp.V0$b     // Catch: java.lang.Throwable -> L98
            r2 = 0
            r7.<init>(r5, r2)     // Catch: java.lang.Throwable -> L98
            r0.E = r3     // Catch: java.lang.Throwable -> L98
            java.lang.Object r7 = ry0.i.g(r4, r7, r0)     // Catch: java.lang.Throwable -> L98
            if (r7 != r1) goto L47
            return r1
        L47:
            com.kakao.talk.core.loco.f r7 = (com.kakao.talk.core.loco.f) r7     // Catch: java.lang.Throwable -> L98
            if (r7 == 0) goto L92
            java.lang.Object r4 = r7.getValue()     // Catch: java.lang.Throwable -> L98
            java.lang.Object r5 = com.kakao.talk.core.loco.f.e(r4)     // Catch: java.lang.Throwable -> L98
            if (r5 == 0) goto L61
            eq.v1 r5 = (eq.Response) r5     // Catch: java.lang.Throwable -> L98
            hp.U0$b r4 = new hp.U0$b     // Catch: java.lang.Throwable -> L98
            long r5 = r5.getChatId()     // Catch: java.lang.Throwable -> L98
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L98
            goto L7b
        L61:
            Xp.t r5 = com.kakao.talk.core.loco.f.d(r4)     // Catch: java.lang.Throwable -> L98
            if (r5 == 0) goto L8f
            boolean r6 = r5 instanceof ry0.LocoArgumentError     // Catch: java.lang.Throwable -> L98
            if (r6 != 0) goto L86
            boolean r6 = r5 instanceof ry0.LocoStatusError     // Catch: java.lang.Throwable -> L98
            if (r6 == 0) goto L80
            Xp.E r5 = (ry0.LocoStatusError) r5     // Catch: java.lang.Throwable -> L98
            jq.m r5 = r5.getStatus()     // Catch: java.lang.Throwable -> L98
            jq.m r6 = jq.m.ChatNotFound     // Catch: java.lang.Throwable -> L98
            if (r5 != r6) goto L8f
            hp.U0$a r4 = ry0.AbstractC2625U0.a.a     // Catch: java.lang.Throwable -> L98
        L7b:
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L98
            return r4
        L80:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> L98
            r4.<init>()     // Catch: java.lang.Throwable -> L98
            throw r4     // Catch: java.lang.Throwable -> L98
        L86:
            com.kakao.talk.loco.exception.LocoArgumentException$a r4 = com.kakao.talk.loco.exception.LocoArgumentException.C     // Catch: java.lang.Throwable -> L98
            Xp.e r5 = (ry0.LocoArgumentError) r5     // Catch: java.lang.Throwable -> L98
            com.kakao.talk.loco.exception.LocoArgumentException r4 = r4.a(r5)     // Catch: java.lang.Throwable -> L98
            throw r4     // Catch: java.lang.Throwable -> L98
        L8f:
            com.kakao.talk.core.loco.f.a(r4)     // Catch: java.lang.Throwable -> L98
        L92:
            com.kakao.talk.loco.net.exception.LocoException r4 = new com.kakao.talk.loco.net.exception.LocoException     // Catch: java.lang.Throwable -> L98
            r4.<init>()     // Catch: java.lang.Throwable -> L98
            throw r4     // Catch: java.lang.Throwable -> L98
        L98:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2627V0.a(long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
