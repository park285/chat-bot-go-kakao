package h90;

import android.content.Context;
import android.content.Intent;
import com.kakao.sdk.auth.model.OAuthToken;
import com.kakao.sdk.common.model.AuthError;
import com.kakao.sdk.common.model.AuthErrorCause;
import com.kakaopay.account.sdk.client.kakao.PayKakaoLoginType;
import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity;
import com.kakaopay.shared.error.exception.PayOAuthClientException;
import d90.a;
import d90.c;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.InterfaceC2882d;
import ry0.n;

/* JADX INFO: compiled from: PayKakaoOAuthSDKClient.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\u000e\u001a\u00020\r2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\u0013\u001a\u00020\r2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J9\u0010\u0019\u001a\u00020\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ*\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\rH\u0096@¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010$¨\u0006%"}, d2 = {"Lh90/e;", "Lh90/a;", "Lk90/d;", "accountPreferenceStorageV2", "<init>", "(Lk90/d;)V", "Lq/c;", "Ld90/c$b;", "launcher", "Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType;", "type", "", "prompt", "", "c", "(Lq/c;Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Intent;", "Landroid/content/Context;", "context", "f", "(Lq/c;Landroid/content/Context;Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld90/a$b;", "", "requiredTerms", "scopes", "e", "(Lq/c;ZLjava/lang/String;Ljava/lang/String;)V", "Lkotlin/Result;", "b", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refresh", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "a", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lk90/d;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class e implements h90.a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC2882d accountPreferenceStorageV2;

    /* JADX INFO: compiled from: PayKakaoOAuthSDKClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.kakao.PayKakaoOAuthSDKClient", f = "PayKakaoOAuthSDKClient.kt", l = {84, 136, 116}, m = "token")
    public static final class a extends ContinuationImpl {
        public Object C;
        public boolean D;
        public /* synthetic */ Object E;
        public int G;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return e.this.a(false, this);
        }
    }

    /* JADX INFO: compiled from: PayKakaoOAuthSDKClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function2<OAuthToken, Throwable, Unit> {
        public final /* synthetic */ n<PayKakaoTokenEntity> C;

        /* JADX WARN: Multi-variable type inference failed */
        public b(n<? super PayKakaoTokenEntity> nVar) {
            this.C = nVar;
        }

        public final void a(OAuthToken oAuthToken, Throwable th) {
            if (oAuthToken != null) {
                this.C.resumeWith(Result.b(h90.b.a(oAuthToken)));
            } else if (th != null) {
                if ((th instanceof AuthError) && ((AuthError) th).f() == AuthErrorCause.InvalidGrant) {
                    th = new PayOAuthClientException.KakaoRefreshTokenExpired();
                }
                n<PayKakaoTokenEntity> nVar = this.C;
                Result.Companion companion = Result.D;
                nVar.resumeWith(Result.b(ResultKt.a(th)));
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((OAuthToken) obj, (Throwable) obj2);
            return Unit.a;
        }
    }

    public e(InterfaceC2882d interfaceC2882d) {
        Intrinsics.j(interfaceC2882d, "accountPreferenceStorageV2");
        this.accountPreferenceStorageV2 = interfaceC2882d;
    }

    public static final Unit h(Throwable th) {
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayOAuthClientException$KakaoRefreshTokenExpired */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayOAuthClientException$NotFoundKakaoToken */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // h90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(boolean r7, kotlin.coroutines.Continuation<? super com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity> r8) throws com.kakaopay.shared.error.exception.PayOAuthClientException.KakaoRefreshTokenExpired, com.kakaopay.shared.error.exception.PayOAuthClientException.NotFoundKakaoToken {
        /*
            r6 = this;
            boolean r0 = r8 instanceof h90.e.a
            if (r0 == 0) goto L13
            r0 = r8
            h90.e$a r0 = (h90.e.a) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            h90.e$a r0 = new h90.e$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4c
            if (r2 == r5) goto L42
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r8)
            goto Lb1
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            java.lang.Object r6 = r0.C
            h90.e r6 = (h90.e) r6
            kotlin.ResultKt.b(r8)
            goto La0
        L42:
            boolean r7 = r0.D
            java.lang.Object r6 = r0.C
            h90.e r6 = (h90.e) r6
            kotlin.ResultKt.b(r8)
            goto L5e
        L4c:
            kotlin.ResultKt.b(r8)
            k90.d r8 = r6.accountPreferenceStorageV2
            r0.C = r6
            r0.D = r7
            r0.G = r5
            java.lang.Object r8 = r8.k(r0)
            if (r8 != r1) goto L5e
            goto Laf
        L5e:
            com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity r8 = (com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity) r8
            if (r8 == 0) goto Lbb
            if (r7 == 0) goto Lba
            boolean r7 = r8.l()
            if (r7 != 0) goto L6b
            goto Lba
        L6b:
            boolean r7 = r8.m()
            if (r7 != 0) goto Lb4
            r0.C = r6
            r0.G = r4
            ry0.p r7 = new ry0.p
            kotlin.coroutines.Continuation r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.c(r0)
            r7.<init>(r8, r5)
            r7.A()
            com.kakao.sdk.auth.a$b r8 = com.kakao.sdk.auth.a.c
            com.kakao.sdk.auth.a r8 = r8.a()
            h90.e$b r2 = new h90.e$b
            r2.<init>(r7)
            r4 = 0
            com.kakao.sdk.auth.a.e(r8, r4, r2, r5, r4)
            java.lang.Object r8 = r7.t()
            java.lang.Object r7 = rx0.a.f()
            if (r8 != r7) goto L9d
            kotlin.coroutines.jvm.internal.DebugProbesKt.c(r0)
        L9d:
            if (r8 != r1) goto La0
            goto Laf
        La0:
            r7 = r8
            com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity r7 = (com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity) r7
            k90.d r6 = r6.accountPreferenceStorageV2
            r0.C = r8
            r0.G = r3
            java.lang.Object r6 = r6.n(r7, r0)
            if (r6 != r1) goto Lb0
        Laf:
            return r1
        Lb0:
            r6 = r8
        Lb1:
            com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity r6 = (com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity) r6
            return r6
        Lb4:
            com.kakaopay.shared.error.exception.PayOAuthClientException$KakaoRefreshTokenExpired r6 = new com.kakaopay.shared.error.exception.PayOAuthClientException$KakaoRefreshTokenExpired
            r6.<init>()
            throw r6
        Lba:
            return r8
        Lbb:
            com.kakaopay.shared.error.exception.PayOAuthClientException$NotFoundKakaoToken r6 = new com.kakaopay.shared.error.exception.PayOAuthClientException$NotFoundKakaoToken
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: h90.e.a(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // h90.a
    public Object b(String str, String str2, Continuation<? super Result<String>> continuation) {
        throw new IllegalStateException("페이앱에서 authorize()를 지원하지 않습니다.");
    }

    @Override // h90.a
    public Object c(q.c<c.Input> cVar, PayKakaoLoginType payKakaoLoginType, String str, Continuation<? super Unit> continuation) {
        if (payKakaoLoginType instanceof PayKakaoLoginType.RestApi) {
            throw new IllegalStateException("페이앱은 RestAPI 타입을 지원하지 않습니다.");
        }
        if (cVar == null) {
            throw new IllegalStateException("페이앱은 ui 작업을 위해 launcher parameter를 반드시 전달해주세요");
        }
        cVar.b(new c.Input(payKakaoLoginType, null, null));
        return Unit.a;
    }

    @Override // h90.a
    public Object d(Continuation<? super Unit> continuation) {
        com.kakao.sdk.user.a.d.a().j(new Function1() { // from class: h90.d
            public final Object invoke(Object obj) {
                return e.h((Throwable) obj);
            }
        });
        com.kakao.sdk.auth.d.d.a().clear();
        Object objN = this.accountPreferenceStorageV2.n(null, continuation);
        return objN == rx0.a.f() ? objN : Unit.a;
    }

    @Override // h90.a
    public void e(q.c<a.Input> launcher, boolean requiredTerms, String prompt, String scopes) {
        Intrinsics.j(launcher, "launcher");
        throw new IllegalStateException("페이앱에서 authorizeWithTerms()를 지원하지 않습니다.");
    }

    @Override // h90.a
    public Object f(q.c<Intent> cVar, Context context, PayKakaoLoginType payKakaoLoginType, String str, Continuation<? super Unit> continuation) {
        if (payKakaoLoginType instanceof PayKakaoLoginType.RestApi) {
            throw new IllegalStateException("페이앱은 RestAPI 타입을 지원하지 않습니다.");
        }
        if (cVar == null) {
            throw new IllegalStateException("페이앱은 ui 작업을 위해 launcher parameter를 반드시 전달해주세요");
        }
        cVar.b(d90.c.INSTANCE.a(context, new c.Input(payKakaoLoginType, null, null)));
        return Unit.a;
    }
}
