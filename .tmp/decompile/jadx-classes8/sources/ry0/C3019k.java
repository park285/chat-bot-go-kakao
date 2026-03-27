package ry0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import np.b;
import rx0.a;
import ry0.d0;
import ry0.i;

/* JADX INFO: renamed from: op.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UpdateConfigUseCase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086B¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lop/k;", "", "Lnp/b;", "shopperRepository", "<init>", "(Lnp/b;)V", "", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "()Z", "a", "Lnp/b;", "c", "()Lnp/b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3019k {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final b shopperRepository;

    /* JADX INFO: renamed from: op.k$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: UpdateConfigUseCase.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.api.usecase.UpdateConfigUseCase$invoke$2", f = "UpdateConfigUseCase.kt", l = {15, 16}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3019k.this.new M(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
        
            if (r7.n(r3, r6) != r0) goto L18;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r6.C
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.b(r7)
                goto L5e
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.b(r7)
                goto L49
            L1e:
                kotlin.ResultKt.b(r7)
                op.k r7 = ry0.C3019k.this
                boolean r7 = ry0.C3019k.a(r7)
                if (r7 == 0) goto L5e
                op.k r7 = ry0.C3019k.this
                np.b r7 = r7.getShopperRepository()
                long r4 = java.lang.System.currentTimeMillis()
                r7.k(r4)
                op.k r7 = ry0.C3019k.this
                np.b r7 = r7.getShopperRepository()
                uy0.g r7 = r7.e()
                r6.C = r3
                java.lang.Object r7 = uy0.i.G(r7, r6)
                if (r7 != r0) goto L49
                goto L5d
            L49:
                java.lang.Number r7 = (java.lang.Number) r7
                long r3 = r7.longValue()
                op.k r7 = ry0.C3019k.this
                np.b r7 = r7.getShopperRepository()
                r6.C = r2
                java.lang.Object r6 = r7.n(r3, r6)
                if (r6 != r0) goto L5e
            L5d:
                return r0
            L5e:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C3019k.M.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public C3019k(b bVar) {
        Intrinsics.j(bVar, "shopperRepository");
        this.shopperRepository = bVar;
    }

    public final boolean b() {
        return this.shopperRepository.h() > System.currentTimeMillis() || System.currentTimeMillis() > this.shopperRepository.h() + 300000;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final b getShopperRepository() {
        return this.shopperRepository;
    }

    public final Object d(Continuation<? super Unit> continuation) {
        Object objG = i.g(d0.b(), new M(null), continuation);
        return objG == a.f() ? objG : Unit.a;
    }
}
