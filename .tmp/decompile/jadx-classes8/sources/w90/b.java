package w90;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayGetKakaoAuthCodeUseCase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JB\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0086B¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Lw90/b;", "", "Lw90/i;", "payKakaoAuthRepository", "<init>", "(Lw90/i;)V", "", "responseType", "prompt", "state", "scope", "Lkotlin/Result;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lw90/i;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final i payKakaoAuthRepository;

    /* JADX INFO: compiled from: PayGetKakaoAuthCodeUseCase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.domain.PayGetKakaoAuthCodeUseCase", f = "PayGetKakaoAuthCodeUseCase.kt", l = {17}, m = "invoke-yxL6bBk")
    public static final class a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objA = b.this.a(null, null, null, null, this);
            return objA == rx0.a.f() ? objA : Result.a(objA);
        }
    }

    public b(i iVar) {
        Intrinsics.j(iVar, "payKakaoAuthRepository");
        this.payKakaoAuthRepository = iVar;
    }

    public static /* synthetic */ Object b(b bVar, String str, String str2, String str3, String str4, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        return bVar.a(str, str2, str3, str4, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.String>> r13) {
        /*
            r8 = this;
            boolean r0 = r13 instanceof w90.b.a
            if (r0 == 0) goto L14
            r0 = r13
            w90.b$a r0 = (w90.b.a) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r13 = r0
            goto L1a
        L14:
            w90.b$a r0 = new w90.b$a
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r0 = r13.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r13.E
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.b(r0)     // Catch: java.lang.Throwable -> L4a
            goto L43
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.b(r0)
            kotlin.Result$Companion r0 = kotlin.Result.D     // Catch: java.lang.Throwable -> L4a
            w90.i r8 = r8.payKakaoAuthRepository     // Catch: java.lang.Throwable -> L4a
            r13.E = r3     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r0 = r8.a(r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L4a
            if (r0 != r1) goto L43
            return r1
        L43:
            com.kakaopay.account.sdk.login.data.model.PayKakaoTokenAuthEntity r0 = (com.kakaopay.account.sdk.login.data.model.PayKakaoTokenAuthEntity) r0     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r8 = kotlin.Result.b(r0)     // Catch: java.lang.Throwable -> L4a
            goto L56
        L4a:
            r0 = move-exception
            r8 = r0
            kotlin.Result$Companion r9 = kotlin.Result.D
            java.lang.Object r8 = kotlin.ResultKt.a(r8)
            java.lang.Object r8 = kotlin.Result.b(r8)
        L56:
            boolean r9 = kotlin.Result.h(r8)
            if (r9 == 0) goto L8a
            com.kakaopay.account.sdk.login.data.model.PayKakaoTokenAuthEntity r0 = new com.kakaopay.account.sdk.login.data.model.PayKakaoTokenAuthEntity
            r6 = 31
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            boolean r9 = kotlin.Result.g(r8)
            if (r9 == 0) goto L70
            r8 = r0
        L70:
            com.kakaopay.account.sdk.login.data.model.PayKakaoTokenAuthEntity r8 = (com.kakaopay.account.sdk.login.data.model.PayKakaoTokenAuthEntity) r8
            p90.i r9 = p90.j.a(r8)
            if (r9 != 0) goto L81
            java.lang.String r8 = r8.getCode()
            java.lang.Object r8 = kotlin.Result.b(r8)
            return r8
        L81:
            java.lang.Object r8 = kotlin.ResultKt.a(r9)
            java.lang.Object r8 = kotlin.Result.b(r8)
            return r8
        L8a:
            java.lang.Throwable r8 = kotlin.Result.e(r8)
            if (r8 != 0) goto L95
            java.lang.Exception r8 = new java.lang.Exception
            r8.<init>()
        L95:
            java.lang.Object r8 = kotlin.ResultKt.a(r8)
            java.lang.Object r8 = kotlin.Result.b(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: w90.b.a(java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
