package ry0;

import QA.K;
import Rr.c;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: hp.T0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FindExpertProfileUseCase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0086B¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lhp/T0;", "", "LRr/c;", "userRepositoryV2", "LQA/K;", "userAddModelFromExpertProfileMapper", "<init>", "(LRr/c;LQA/K;)V", "", "expertId", "Lkotlin/Result;", "", "a", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LRr/c;", "b", "LQA/K;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2623T0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final c userRepositoryV2;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final K userAddModelFromExpertProfileMapper;

    /* JADX INFO: renamed from: hp.T0$a */
    /* JADX INFO: compiled from: FindExpertProfileUseCase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatroom.FindExpertProfileUseCase", f = "FindExpertProfileUseCase.kt", l = {LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER, 15, 20}, m = "invoke-gIAlu-s")
    public static final class a extends ContinuationImpl {
        public long C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            Object objA = C2623T0.this.a(0L, this);
            return objA == rx0.a.f() ? objA : Result.a(objA);
        }
    }

    public C2623T0(c cVar, K k) {
        Intrinsics.j(cVar, "userRepositoryV2");
        Intrinsics.j(k, "userAddModelFromExpertProfileMapper");
        this.userRepositoryV2 = cVar;
        this.userAddModelFromExpertProfileMapper = k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0097, code lost:
    
        if (r12.j(r10, r6) == r0) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007f A[Catch: all -> 0x00aa, TryCatch #0 {all -> 0x00aa, blocks: (B:14:0x002d, B:41:0x009a, B:44:0x00a3, B:19:0x0042, B:33:0x007a, B:35:0x007f, B:38:0x0087, B:42:0x009d, B:43:0x00a2, B:22:0x004c, B:28:0x0064, B:30:0x0068, B:25:0x0053), top: B:49:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0087 A[Catch: all -> 0x00aa, TryCatch #0 {all -> 0x00aa, blocks: (B:14:0x002d, B:41:0x009a, B:44:0x00a3, B:19:0x0042, B:33:0x007a, B:35:0x007f, B:38:0x0087, B:42:0x009d, B:43:0x00a2, B:22:0x004c, B:28:0x0064, B:30:0x0068, B:25:0x0053), top: B:49:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009d A[Catch: all -> 0x00aa, TryCatch #0 {all -> 0x00aa, blocks: (B:14:0x002d, B:41:0x009a, B:44:0x00a3, B:19:0x0042, B:33:0x007a, B:35:0x007f, B:38:0x0087, B:42:0x009d, B:43:0x00a2, B:22:0x004c, B:28:0x0064, B:30:0x0068, B:25:0x0053), top: B:49:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r11, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof ry0.C2623T0.a
            if (r0 == 0) goto L14
            r0 = r13
            hp.T0$a r0 = (ry0.C2623T0.a) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.G = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            hp.T0$a r0 = new hp.T0$a
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r6.E
            java.lang.Object r0 = rx0.a.f()
            int r1 = r6.G
            r9 = 3
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L50
            if (r1 == r3) goto L46
            if (r1 == r2) goto L3e
            if (r1 != r9) goto L36
            kotlin.ResultKt.b(r13)     // Catch: java.lang.Throwable -> Laa
            kotlin.Result r13 = (kotlin.Result) r13     // Catch: java.lang.Throwable -> Laa
            r13.j()     // Catch: java.lang.Throwable -> Laa
            goto L9a
        L36:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3e:
            java.lang.Object r10 = r6.D
            hp.T0 r10 = (ry0.C2623T0) r10
            kotlin.ResultKt.b(r13)     // Catch: java.lang.Throwable -> Laa
            goto L7a
        L46:
            long r11 = r6.C
            java.lang.Object r10 = r6.D
            hp.T0 r10 = (ry0.C2623T0) r10
            kotlin.ResultKt.b(r13)     // Catch: java.lang.Throwable -> Laa
            goto L64
        L50:
            kotlin.ResultKt.b(r13)
            kotlin.Result$Companion r13 = kotlin.Result.D     // Catch: java.lang.Throwable -> Laa
            Rr.c r13 = r10.userRepositoryV2     // Catch: java.lang.Throwable -> Laa
            r6.D = r10     // Catch: java.lang.Throwable -> Laa
            r6.C = r11     // Catch: java.lang.Throwable -> Laa
            r6.G = r3     // Catch: java.lang.Throwable -> Laa
            java.lang.Object r13 = r13.z(r11, r6)     // Catch: java.lang.Throwable -> Laa
            if (r13 != r0) goto L64
            goto L99
        L64:
            Qr.m r13 = (Qr.m) r13     // Catch: java.lang.Throwable -> Laa
            if (r13 != 0) goto La3
            NU.b r1 = NU.b.a     // Catch: java.lang.Throwable -> Laa
            r6.D = r10     // Catch: java.lang.Throwable -> Laa
            r6.G = r2     // Catch: java.lang.Throwable -> Laa
            r4 = 0
            r5 = 0
            r7 = 6
            r8 = 0
            r2 = r11
            java.lang.Object r13 = NU.b.f(r1, r2, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> Laa
            if (r13 != r0) goto L7a
            goto L99
        L7a:
            com.kakao.talk.profile.data.model.ProfileResponse$Other r13 = (com.kakao.talk.profile.data.model.ProfileResponse.Other) r13     // Catch: java.lang.Throwable -> Laa
            r11 = 0
            if (r13 == 0) goto L84
            com.kakao.talk.profile.data.model.Expert r12 = r13.k()     // Catch: java.lang.Throwable -> Laa
            goto L85
        L84:
            r12 = r11
        L85:
            if (r12 == 0) goto L9d
            Rr.c r12 = r10.userRepositoryV2     // Catch: java.lang.Throwable -> Laa
            QA.K r10 = r10.userAddModelFromExpertProfileMapper     // Catch: java.lang.Throwable -> Laa
            Qr.n r10 = r10.a(r13)     // Catch: java.lang.Throwable -> Laa
            r6.D = r11     // Catch: java.lang.Throwable -> Laa
            r6.G = r9     // Catch: java.lang.Throwable -> Laa
            java.lang.Object r10 = r12.j(r10, r6)     // Catch: java.lang.Throwable -> Laa
            if (r10 != r0) goto L9a
        L99:
            return r0
        L9a:
            kotlin.Unit r10 = kotlin.Unit.a     // Catch: java.lang.Throwable -> Laa
            goto La3
        L9d:
            com.kakao.talk.chatroom.NoExpertInfoException r10 = new com.kakao.talk.chatroom.NoExpertInfoException     // Catch: java.lang.Throwable -> Laa
            r10.<init>()     // Catch: java.lang.Throwable -> Laa
            throw r10     // Catch: java.lang.Throwable -> Laa
        La3:
            kotlin.Unit r10 = kotlin.Unit.a     // Catch: java.lang.Throwable -> Laa
            java.lang.Object r10 = kotlin.Result.b(r10)     // Catch: java.lang.Throwable -> Laa
            return r10
        Laa:
            r0 = move-exception
            r10 = r0
            kotlin.Result$Companion r11 = kotlin.Result.D
            java.lang.Object r10 = kotlin.ResultKt.a(r10)
            java.lang.Object r10 = kotlin.Result.b(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2623T0.a(long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
