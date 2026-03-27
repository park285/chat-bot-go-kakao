package w90;

import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayRefreshKakaoTokenUseCase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086B¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lw90/k;", "", "Lw90/i;", "repo", "<init>", "(Lw90/i;)V", "", "refreshToken", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lw90/i;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final i repo;

    /* JADX INFO: compiled from: PayRefreshKakaoTokenUseCase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.domain.PayRefreshKakaoTokenUseCase", f = "PayRefreshKakaoTokenUseCase.kt", l = {LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER}, m = "invoke")
    public static final class a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return k.this.a(null, this);
        }
    }

    public k(i iVar) {
        Intrinsics.j(iVar, "repo");
        this.repo = iVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r5, kotlin.coroutines.Continuation<? super com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof w90.k.a
            if (r0 == 0) goto L13
            r0 = r6
            w90.k$a r0 = (w90.k.a) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            w90.k$a r0 = new w90.k$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            w90.i r4 = r4.repo
            r0.E = r3
            java.lang.Object r6 = r4.c(r5, r0)
            if (r6 != r1) goto L3f
            return r1
        L3f:
            p90.k r6 = (p90.PayKakaoAuthTokenEntity) r6
            com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity r4 = u90.d.a(r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: w90.k.a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
