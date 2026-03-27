package com.kakaopay.account.sdk.client;

import Cy0.t;
import Il0.a;
import androidx.lifecycle.H;
import androidx.lifecycle.X;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import com.kakaopay.account.sdk.client.PayOAuthClientActivity;
import com.kakaopay.account.sdk.client.c;
import com.kakaopay.account.sdk.client.kakao.PayKakaoLoginType;
import com.kakaopay.account.sdk.client.pay.PayOAuthLoginType;
import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity;
import com.kakaopay.account.sdk.login.data.model.PaySceneType;
import com.kakaopay.shared.error.exception.PayException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import ry0.A0;
import ry0.InterfaceC2882d;
import ry0.M;
import ry0.O;

/* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\r\u0010 \u001a\u00020\u0016¢\u0006\u0004\b \u0010\u001eJ\u0015\u0010\"\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0019¢\u0006\u0004\b\"\u0010\u001cJ\u0015\u0010$\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0019¢\u0006\u0004\b$\u0010\u001cJM\u0010/\u001a\u00020\u0016*\u00020%2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2'\u0010.\u001a#\b\u0001\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110+\u0012\u0006\u0012\u0004\u0018\u00010,0*¢\u0006\u0002\b-H\u0096\u0001¢\u0006\u0004\b/\u00100JU\u00102\u001a\u00020\u0016*\u00020%2\u0006\u00101\u001a\u00020\u00192\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2'\u0010.\u001a#\b\u0001\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110+\u0012\u0006\u0012\u0004\u0018\u00010,0*¢\u0006\u0002\b-H\u0096\u0001¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b6\u00105J\u0010\u00107\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b7\u00105J\u001c\u00109\u001a\u00020\u00112\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0019H\u0082@¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b;\u00105J \u0010@\u001a\n\u0012\u0004\u0012\u00020?\u0018\u00010>2\u0006\u0010=\u001a\u00020<H\u0082@¢\u0006\u0004\b@\u0010AJ\u0010\u0010B\u001a\u00020\u0011H\u0082@¢\u0006\u0004\bB\u00105J\u0018\u0010D\u001a\u00020\u00112\u0006\u0010C\u001a\u00020\u0019H\u0082@¢\u0006\u0004\bD\u0010:J\u0010\u0010E\u001a\u00020\u0011H\u0082@¢\u0006\u0004\bE\u00105J\u0010\u0010F\u001a\u00020\u0011H\u0082@¢\u0006\u0004\bF\u00105J\u0018\u0010G\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001b\u0010\u0010\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR+\u0010#\u001a\u00020\u00192\u0006\u0010U\u001a\u00020\u00198B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bV\u0010R\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR+\u0010`\u001a\u00020<2\u0006\u0010U\u001a\u00020<8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b[\u0010R\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u001d\u0010e\u001a\u0004\u0018\u00010a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010R\u001a\u0004\bc\u0010dR\u001b\u0010h\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010R\u001a\u0004\bg\u0010XR\u001b\u0010m\u001a\u00020i8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010R\u001a\u0004\bk\u0010lR\u001b\u0010r\u001a\u00020n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010R\u001a\u0004\bp\u0010qR\u001b\u0010u\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010R\u001a\u0004\bt\u0010XR\u001d\u0010x\u001a\u0004\u0018\u00010\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bv\u0010R\u001a\u0004\bw\u0010XR\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020z0y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R!\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020z0~8\u0006¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R&\u0010\u0089\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0086\u00010\u0085\u00010\u0084\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R&\u0010\u008c\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u008a\u00010\u0085\u00010\u0084\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u0088\u0001¨\u0006\u008d\u0001"}, d2 = {"Lcom/kakaopay/account/sdk/client/b;", "Landroidx/lifecycle/i0;", "LIl0/a;", "Landroidx/lifecycle/X;", "savedStateHandle", "Lj90/a;", "repository", "Lw90/b;", "getKakaoAuthCode", "Lw90/f;", "getKakaoToken", "Lk90/d;", "storageV2", "<init>", "(Landroidx/lifecycle/X;Lj90/a;Lw90/b;Lw90/f;Lk90/d;)V", "Lcom/kakaopay/account/sdk/client/PayOAuthClientActivity$b;", "requestType", "", "U2", "(Lcom/kakaopay/account/sdk/client/PayOAuthClientActivity$b;)V", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "kakaoToken", "Lry0/A0;", "I2", "(Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;)Lry0/A0;", "", "authCode", "L2", "(Ljava/lang/String;)Lry0/A0;", "H2", "()Lry0/A0;", "O2", "N2", "sameCiTokenTransactionId", "M2", "tokenTransactionId", "G2", "Lry0/M;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lry0/O;", "start", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "payLaunch", "(Lry0/M;Lkotlin/coroutines/CoroutineContext;Lry0/O;Lkotlin/jvm/functions/Function2;)Lry0/A0;", "jobName", "payLaunchWithJobName", "(Lry0/M;Ljava/lang/String;Lkotlin/coroutines/CoroutineContext;Lry0/O;Lkotlin/jvm/functions/Function2;)Lry0/A0;", "X2", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W2", "V2", "passScopes", "F2", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "s2", "Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType;", "loginType", "", "Lp90/c;", "P2", "(Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T2", "payAccountId", "S2", "Q2", "r2", "K2", "(Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "D", "Lj90/a;", "E", "Lw90/b;", "F", "Lw90/f;", "G", "Lk90/d;", "H", "Lkotlin/properties/ReadWriteProperty;", "w2", "()Lcom/kakaopay/account/sdk/client/PayOAuthClientActivity$b;", "<set-?>", "I", "C2", "()Ljava/lang/String;", "R2", "(Ljava/lang/String;)V", "J", "u2", "()Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType;", "setPayLoginType", "(Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType;)V", "payLoginType", "Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "K", "x2", "()Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "sceneType", "L", "D2", "xVersion", "Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType;", "M", "t2", "()Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType;", "kakaoLoginType", "", "N", "E2", "()Z", "isRequiredTerms", "O", "v2", "prompt", "P", "A2", "scopes", "Lty0/g;", "Lcom/kakaopay/account/sdk/client/c;", "Q", "Lty0/g;", "_event", "Luy0/g;", "R", "Luy0/g;", "b", "()Luy0/g;", "event", "Landroidx/lifecycle/H;", "LHl0/a;", "Lcom/kakaopay/shared/error/exception/PayException;", "getLiveException", "()Landroidx/lifecycle/H;", "liveException", "LIl0/d;", "getLiveCoroutineState", "liveCoroutineState", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b extends i0 implements Il0.a {
    public static final /* synthetic */ KProperty<Object>[] S = {Reflection.l(new PropertyReference1Impl(b.class, "requestType", "getRequestType()Lcom/kakaopay/account/sdk/client/PayOAuthClientActivity$RequestType;", 0)), Reflection.h(new MutablePropertyReference1Impl(b.class, "tokenTransactionId", "getTokenTransactionId()Ljava/lang/String;", 0)), Reflection.h(new MutablePropertyReference1Impl(b.class, "payLoginType", "getPayLoginType()Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType;", 0)), Reflection.l(new PropertyReference1Impl(b.class, "sceneType", "getSceneType()Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", 0)), Reflection.l(new PropertyReference1Impl(b.class, "xVersion", "getXVersion()Ljava/lang/String;", 0)), Reflection.l(new PropertyReference1Impl(b.class, "kakaoLoginType", "getKakaoLoginType()Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType;", 0)), Reflection.l(new PropertyReference1Impl(b.class, "isRequiredTerms", "isRequiredTerms()Z", 0)), Reflection.l(new PropertyReference1Impl(b.class, "prompt", "getPrompt()Ljava/lang/String;", 0)), Reflection.l(new PropertyReference1Impl(b.class, "scopes", "getScopes()Ljava/lang/String;", 0))};
    public static final int T = 8;
    public final /* synthetic */ Il0.c C;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final j90.a repository;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final w90.b getKakaoAuthCode;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final w90.f getKakaoToken;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final InterfaceC2882d storageV2;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final ReadWriteProperty requestType;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final ReadWriteProperty tokenTransactionId;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final ReadWriteProperty payLoginType;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final ReadWriteProperty sceneType;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final ReadWriteProperty xVersion;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final ReadWriteProperty kakaoLoginType;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final ReadWriteProperty isRequiredTerms;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final ReadWriteProperty prompt;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final ReadWriteProperty scopes;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final ty0.g<com.kakaopay.account.sdk.client.c> _event;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final uy0.g<com.kakaopay.account.sdk.client.c> event;

    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PayOAuthClientActivity.b.values().length];
            try {
                iArr[PayOAuthClientActivity.b.KAKAO_LOGIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PayOAuthClientActivity.b.PAY_LOGIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.kakaopay.account.sdk.client.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.PayOAuthClientViewModel", f = "PayOAuthClientViewModel.kt", l = {239, 244, 253}, m = "auth")
    public static final class C0341b extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public C0341b(Continuation<? super C0341b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return b.this.s2(this);
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.PayOAuthClientViewModel$onAccountSwitching$1", f = "PayOAuthClientViewModel.kt", l = {529, 534}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ String E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.E = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new c(this.E, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayOAuthClientException$UnavailableCondition */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
        
            if (r1.S2(r5, r4) == r0) goto L25;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) throws java.lang.Throwable {
            /*
                r4 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r4.C
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.b(r5)
                goto L68
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.b(r5)
                goto L46
            L1e:
                kotlin.ResultKt.b(r5)
                com.kakaopay.account.sdk.client.b r5 = com.kakaopay.account.sdk.client.b.this
                java.lang.String r1 = r4.E
                com.kakaopay.account.sdk.client.b.l2(r5, r1)
                com.kakaopay.account.sdk.client.b r5 = com.kakaopay.account.sdk.client.b.this
                com.kakaopay.account.sdk.client.pay.PayOAuthLoginType r5 = com.kakaopay.account.sdk.client.b.c2(r5)
                boolean r5 = r5 instanceof com.kakaopay.account.sdk.client.pay.PayOAuthLoginType.RestAPI
                if (r5 == 0) goto L35
                com.kakaopay.account.sdk.client.pay.PayOAuthLoginType$KakaoTalk r5 = com.kakaopay.account.sdk.client.pay.PayOAuthLoginType.KakaoTalk.C
                goto L3b
            L35:
                com.kakaopay.account.sdk.client.b r5 = com.kakaopay.account.sdk.client.b.this
                com.kakaopay.account.sdk.client.pay.PayOAuthLoginType r5 = com.kakaopay.account.sdk.client.b.c2(r5)
            L3b:
                com.kakaopay.account.sdk.client.b r1 = com.kakaopay.account.sdk.client.b.this
                r4.C = r3
                java.lang.Object r5 = com.kakaopay.account.sdk.client.b.k2(r1, r5, r4)
                if (r5 != r0) goto L46
                goto L67
            L46:
                java.util.List r5 = (java.util.List) r5
                if (r5 != 0) goto L4d
                kotlin.Unit r4 = kotlin.Unit.a
                return r4
            L4d:
                int r1 = r5.size()
                if (r1 == 0) goto L6b
                com.kakaopay.account.sdk.client.b r1 = com.kakaopay.account.sdk.client.b.this
                java.lang.Object r5 = kotlin.collections.CollectionsKt.first(r5)
                p90.c r5 = (p90.PayAccountEntity) r5
                java.lang.String r5 = r5.getPayAccountId()
                r4.C = r2
                java.lang.Object r4 = com.kakaopay.account.sdk.client.b.m2(r1, r5, r4)
                if (r4 != r0) goto L68
            L67:
                return r0
            L68:
                kotlin.Unit r4 = kotlin.Unit.a
                return r4
            L6b:
                com.kakaopay.shared.error.exception.PayOAuthClientException$UnavailableCondition r4 = new com.kakaopay.shared.error.exception.PayOAuthClientException$UnavailableCondition
                r4.<init>()
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.b.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.PayOAuthClientViewModel$onAuthResult$1", f = "PayOAuthClientViewModel.kt", l = {451, 460, 468, 469}, m = "invokeSuspend")
    public static final class d extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new d(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayOAuthClientException$UnavailableCondition */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
        
            if (r1.S2(r9, r8) == r0) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
        
            if (r1.S2(r9, r8) == r0) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00a1, code lost:
        
            if (r9.T2(r8) == r0) goto L40;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
            /*
                r8 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r8.C
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L26
                if (r1 == r5) goto L22
                if (r1 == r4) goto L1d
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                goto L1d
            L15:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1d:
                kotlin.ResultKt.b(r9)
                goto La4
            L22:
                kotlin.ResultKt.b(r9)
                goto L36
            L26:
                kotlin.ResultKt.b(r9)
                com.kakaopay.account.sdk.client.b r9 = com.kakaopay.account.sdk.client.b.this
                com.kakaopay.account.sdk.client.pay.PayOAuthLoginType$Auth r1 = com.kakaopay.account.sdk.client.pay.PayOAuthLoginType.Auth.C
                r8.C = r5
                java.lang.Object r9 = com.kakaopay.account.sdk.client.b.k2(r9, r1, r8)
                if (r9 != r0) goto L36
                goto La3
            L36:
                java.util.List r9 = (java.util.List) r9
                if (r9 != 0) goto L3d
                kotlin.Unit r8 = kotlin.Unit.a
                return r8
            L3d:
                int r1 = r9.size()
                com.kakaopay.account.sdk.client.b r6 = com.kakaopay.account.sdk.client.b.this
                com.kakaopay.account.sdk.client.pay.PayOAuthLoginType r6 = com.kakaopay.account.sdk.client.b.c2(r6)
                com.kakaopay.account.sdk.client.pay.PayOAuthLoginType$Auth r7 = com.kakaopay.account.sdk.client.pay.PayOAuthLoginType.Auth.C
                boolean r6 = kotlin.jvm.internal.Intrinsics.e(r6, r7)
                if (r6 == 0) goto L7a
                if (r1 == 0) goto L74
                if (r1 != r5) goto L68
                com.kakaopay.account.sdk.client.b r1 = com.kakaopay.account.sdk.client.b.this
                java.lang.Object r9 = kotlin.collections.CollectionsKt.first(r9)
                p90.c r9 = (p90.PayAccountEntity) r9
                java.lang.String r9 = r9.getPayAccountId()
                r8.C = r4
                java.lang.Object r8 = com.kakaopay.account.sdk.client.b.m2(r1, r9, r8)
                if (r8 != r0) goto La4
                goto La3
            L68:
                com.kakaopay.account.sdk.login.PayOAuthAccountMoreException r0 = new com.kakaopay.account.sdk.login.PayOAuthAccountMoreException
                com.kakaopay.account.sdk.client.b r8 = com.kakaopay.account.sdk.client.b.this
                java.lang.String r8 = com.kakaopay.account.sdk.client.b.h2(r8)
                r0.<init>(r8, r9)
                throw r0
            L74:
                com.kakaopay.shared.error.exception.PayOAuthClientException$UnavailableCondition r8 = new com.kakaopay.shared.error.exception.PayOAuthClientException$UnavailableCondition
                r8.<init>()
                throw r8
            L7a:
                if (r1 == 0) goto L99
                if (r1 != r5) goto L93
                com.kakaopay.account.sdk.client.b r1 = com.kakaopay.account.sdk.client.b.this
                java.lang.Object r9 = kotlin.collections.CollectionsKt.first(r9)
                p90.c r9 = (p90.PayAccountEntity) r9
                java.lang.String r9 = r9.getPayAccountId()
                r8.C = r2
                java.lang.Object r8 = com.kakaopay.account.sdk.client.b.m2(r1, r9, r8)
                if (r8 != r0) goto La4
                goto La3
            L93:
                com.kakaopay.shared.error.exception.PayOAuthClientException$UnavailableCondition r8 = new com.kakaopay.shared.error.exception.PayOAuthClientException$UnavailableCondition
                r8.<init>()
                throw r8
            L99:
                com.kakaopay.account.sdk.client.b r9 = com.kakaopay.account.sdk.client.b.this
                r8.C = r3
                java.lang.Object r8 = com.kakaopay.account.sdk.client.b.n2(r9, r8)
                if (r8 != r0) goto La4
            La3:
                return r0
            La4:
                kotlin.Unit r8 = kotlin.Unit.a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.b.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.PayOAuthClientViewModel$onCompletedKakaoSDKLogin$1", f = "PayOAuthClientViewModel.kt", l = {359, 365, 366, 371}, m = "invokeSuspend")
    public static final class e extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ PayKakaoTokenEntity E;

        /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[PayOAuthClientActivity.b.values().length];
                try {
                    iArr[PayOAuthClientActivity.b.PAY_LOGIN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PayOAuthClientActivity.b.KAKAO_LOGIN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PayOAuthClientActivity.b.AUTHORIZE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(PayKakaoTokenEntity payKakaoTokenEntity, Continuation<? super e> continuation) {
            super(2, continuation);
            this.E = payKakaoTokenEntity;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new e(this.E, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
        
            if (r7.w(r1, r6) == r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x007f, code lost:
        
            if (r7.w(r1, r6) != r0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x008c, code lost:
        
            if (r7.K2(r1, r6) == r0) goto L29;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws kotlin.NoWhenBranchMatchedException {
            /*
                r6 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r6.C
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L25
                if (r1 == r5) goto L14
                if (r1 == r4) goto L21
                if (r1 == r3) goto L14
                if (r1 != r2) goto L19
            L14:
                kotlin.ResultKt.b(r7)
                goto L8f
            L19:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L21:
                kotlin.ResultKt.b(r7)
                goto L6c
            L25:
                kotlin.ResultKt.b(r7)
                com.kakaopay.account.sdk.client.b r7 = com.kakaopay.account.sdk.client.b.this
                com.kakaopay.account.sdk.client.PayOAuthClientActivity$b r7 = com.kakaopay.account.sdk.client.b.e2(r7)
                int[] r1 = com.kakaopay.account.sdk.client.b.e.a.a
                int r7 = r7.ordinal()
                r7 = r1[r7]
                if (r7 == r5) goto L82
                if (r7 == r4) goto L5b
                if (r7 != r3) goto L55
                com.kakaopay.account.sdk.client.b r7 = com.kakaopay.account.sdk.client.b.this
                ty0.g r7 = com.kakaopay.account.sdk.client.b.i2(r7)
                com.kakaopay.account.sdk.client.c$d r1 = new com.kakaopay.account.sdk.client.c$d
                com.kakaopay.shared.error.exception.PayOAuthClientException$UnavailableCondition r3 = new com.kakaopay.shared.error.exception.PayOAuthClientException$UnavailableCondition
                r3.<init>()
                r1.<init>(r3)
                r6.C = r2
                java.lang.Object r6 = r7.w(r1, r6)
                if (r6 != r0) goto L8f
                goto L8e
            L55:
                kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
                r6.<init>()
                throw r6
            L5b:
                com.kakaopay.account.sdk.client.b r7 = com.kakaopay.account.sdk.client.b.this
                k90.d r7 = com.kakaopay.account.sdk.client.b.g2(r7)
                com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity r1 = r6.E
                r6.C = r4
                java.lang.Object r7 = r7.n(r1, r6)
                if (r7 != r0) goto L6c
                goto L8e
            L6c:
                com.kakaopay.account.sdk.client.b r7 = com.kakaopay.account.sdk.client.b.this
                ty0.g r7 = com.kakaopay.account.sdk.client.b.i2(r7)
                com.kakaopay.account.sdk.client.c$g r1 = new com.kakaopay.account.sdk.client.c$g
                com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity r2 = r6.E
                r1.<init>(r2)
                r6.C = r3
                java.lang.Object r6 = r7.w(r1, r6)
                if (r6 != r0) goto L8f
                goto L8e
            L82:
                com.kakaopay.account.sdk.client.b r7 = com.kakaopay.account.sdk.client.b.this
                com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity r1 = r6.E
                r6.C = r5
                java.lang.Object r6 = com.kakaopay.account.sdk.client.b.j2(r7, r1, r6)
                if (r6 != r0) goto L8f
            L8e:
                return r0
            L8f:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.b.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.PayOAuthClientViewModel", f = "PayOAuthClientViewModel.kt", l = {382, 392, 401, 404, 406}, m = "onKakaoLoginWhilePayLogin")
    public static final class f extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return b.this.K2(null, this);
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.PayOAuthClientViewModel$onKakaoTerms$1", f = "PayOAuthClientViewModel.kt", l = {422, 426, 430, 434, 435, 439}, m = "invokeSuspend")
    public static final class g extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public Object C;
        public int D;
        public final /* synthetic */ String F;

        /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[PayOAuthClientActivity.b.values().length];
                try {
                    iArr[PayOAuthClientActivity.b.PAY_LOGIN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PayOAuthClientActivity.b.KAKAO_LOGIN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PayOAuthClientActivity.b.AUTHORIZE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, Continuation<? super g> continuation) {
            super(2, continuation);
            this.F = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new g(this.F, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0057, code lost:
        
            if (r6.w(r1, r5) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x009b, code lost:
        
            if (r6.w(r2, r5) != r0) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00b9, code lost:
        
            if (r1.K2((com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity) r6, r5) != r0) goto L35;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0086 A[PHI: r1
          0x0086: PHI (r1v7 com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity) = 
          (r1v6 com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity)
          (r1v11 com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity)
         binds: [B:24:0x0083, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) throws kotlin.NoWhenBranchMatchedException {
            /*
                Method dump skipped, instruction units count: 210
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.b.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.PayOAuthClientViewModel$onSameCi$1", f = "PayOAuthClientViewModel.kt", l = {507, 510}, m = "invokeSuspend")
    public static final class h extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ String E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, Continuation<? super h> continuation) {
            super(2, continuation);
            this.E = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new h(this.E, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
        
            if (r5.w(r1, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
        
            if (r5.T2(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r4.C
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                kotlin.ResultKt.b(r5)
                goto L4d
            L1b:
                kotlin.ResultKt.b(r5)
                com.kakaopay.account.sdk.client.b r5 = com.kakaopay.account.sdk.client.b.this
                java.lang.String r1 = r4.E
                com.kakaopay.account.sdk.client.b.l2(r5, r1)
                com.kakaopay.account.sdk.client.b r5 = com.kakaopay.account.sdk.client.b.this
                java.lang.String r5 = com.kakaopay.account.sdk.client.b.h2(r5)
                boolean r5 = kotlin.text.StringsKt__StringsKt.z0(r5)
                if (r5 == 0) goto L42
                com.kakaopay.account.sdk.client.b r5 = com.kakaopay.account.sdk.client.b.this
                ty0.g r5 = com.kakaopay.account.sdk.client.b.i2(r5)
                com.kakaopay.account.sdk.client.c$e r1 = com.kakaopay.account.sdk.client.c.e.a
                r4.C = r3
                java.lang.Object r4 = r5.w(r1, r4)
                if (r4 != r0) goto L4d
                goto L4c
            L42:
                com.kakaopay.account.sdk.client.b r5 = com.kakaopay.account.sdk.client.b.this
                r4.C = r2
                java.lang.Object r4 = com.kakaopay.account.sdk.client.b.n2(r5, r4)
                if (r4 != r0) goto L4d
            L4c:
                return r0
            L4d:
                kotlin.Unit r4 = kotlin.Unit.a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.b.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.PayOAuthClientViewModel$onSignIn$1", f = "PayOAuthClientViewModel.kt", l = {491, 497}, m = "invokeSuspend")
    public static final class i extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new i(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
        
            if (r1.w(r3, r5) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r5.C
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.b(r6)
                goto L52
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.b(r6)
                goto L3c
            L1e:
                kotlin.ResultKt.b(r6)
                com.kakaopay.account.sdk.client.b r6 = com.kakaopay.account.sdk.client.b.this
                j90.a r6 = com.kakaopay.account.sdk.client.b.d2(r6)
                com.kakaopay.account.sdk.client.b r1 = com.kakaopay.account.sdk.client.b.this
                java.lang.String r1 = com.kakaopay.account.sdk.client.b.h2(r1)
                com.kakaopay.account.sdk.client.b r4 = com.kakaopay.account.sdk.client.b.this
                com.kakaopay.account.sdk.login.data.model.PaySceneType r4 = com.kakaopay.account.sdk.client.b.f2(r4)
                r5.C = r3
                java.lang.Object r6 = r6.f(r1, r4, r5)
                if (r6 != r0) goto L3c
                goto L51
            L3c:
                com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity r6 = (com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity) r6
                com.kakaopay.account.sdk.client.b r1 = com.kakaopay.account.sdk.client.b.this
                ty0.g r1 = com.kakaopay.account.sdk.client.b.i2(r1)
                com.kakaopay.account.sdk.client.c$j r3 = new com.kakaopay.account.sdk.client.c$j
                r3.<init>(r6)
                r5.C = r2
                java.lang.Object r5 = r1.w(r3, r5)
                if (r5 != r0) goto L52
            L51:
                return r0
            L52:
                kotlin.Unit r5 = kotlin.Unit.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.b.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.PayOAuthClientViewModel$onSignUp$1", f = "PayOAuthClientViewModel.kt", l = {480, 484}, m = "invokeSuspend")
    public static final class j extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new j(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
        
            if (r1.S2((java.lang.String) r6, r5) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r5.C
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.b(r6)
                goto L49
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.b(r6)
                goto L3c
            L1e:
                kotlin.ResultKt.b(r6)
                com.kakaopay.account.sdk.client.b r6 = com.kakaopay.account.sdk.client.b.this
                j90.a r6 = com.kakaopay.account.sdk.client.b.d2(r6)
                com.kakaopay.account.sdk.client.b r1 = com.kakaopay.account.sdk.client.b.this
                java.lang.String r1 = com.kakaopay.account.sdk.client.b.h2(r1)
                com.kakaopay.account.sdk.client.b r4 = com.kakaopay.account.sdk.client.b.this
                com.kakaopay.account.sdk.login.data.model.PaySceneType r4 = com.kakaopay.account.sdk.client.b.f2(r4)
                r5.C = r3
                java.lang.Object r6 = r6.a(r1, r4, r5)
                if (r6 != r0) goto L3c
                goto L48
            L3c:
                java.lang.String r6 = (java.lang.String) r6
                com.kakaopay.account.sdk.client.b r1 = com.kakaopay.account.sdk.client.b.this
                r5.C = r2
                java.lang.Object r5 = com.kakaopay.account.sdk.client.b.m2(r1, r6, r5)
                if (r5 != r0) goto L49
            L48:
                return r0
            L49:
                kotlin.Unit r5 = kotlin.Unit.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.b.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.PayOAuthClientViewModel", f = "PayOAuthClientViewModel.kt", l = {270, 279, 284}, m = "payAccounts")
    public static final class k extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public k(Continuation<? super k> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return b.this.P2(null, this);
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.PayOAuthClientViewModel", f = "PayOAuthClientViewModel.kt", l = {315, 321}, m = "signIn")
    public static final class l extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public l(Continuation<? super l> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return b.this.S2(null, this);
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.PayOAuthClientViewModel", f = "PayOAuthClientViewModel.kt", l = {299, 303}, m = "signUp")
    public static final class m extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public m(Continuation<? super m> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return b.this.T2(this);
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.PayOAuthClientViewModel$start$1", f = "PayOAuthClientViewModel.kt", l = {83, 84, 85}, m = "invokeSuspend")
    public static final class n extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ PayOAuthClientActivity.b D;
        public final /* synthetic */ b E;

        /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[PayOAuthClientActivity.b.values().length];
                try {
                    iArr[PayOAuthClientActivity.b.PAY_LOGIN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PayOAuthClientActivity.b.KAKAO_LOGIN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PayOAuthClientActivity.b.AUTHORIZE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(PayOAuthClientActivity.b bVar, b bVar2, Continuation<? super n> continuation) {
            super(2, continuation);
            this.D = bVar;
            this.E = bVar2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.D, this.E, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
        
            if (r6.V2(r5) == r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
        
            if (r6.W2(r5) == r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
        
            if (r6.X2(r5) == r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x006f, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) throws kotlin.NoWhenBranchMatchedException {
            /*
                r5 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r5.C
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1d
                if (r1 == r4) goto L11
                if (r1 == r3) goto L11
                if (r1 != r2) goto L15
            L11:
                kotlin.ResultKt.b(r6)
                goto L70
            L15:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1d:
                kotlin.ResultKt.b(r6)
                com.kakaopay.account.sdk.client.PayOAuthClientActivity$b r6 = r5.D
                com.kakaopay.account.sdk.client.PayOAuthClientActivity$b r1 = com.kakaopay.account.sdk.client.PayOAuthClientActivity.b.PAY_LOGIN
                if (r6 != r1) goto L39
                com.kakaopay.account.sdk.client.b r6 = r5.E
                k90.d r6 = com.kakaopay.account.sdk.client.b.g2(r6)
                com.kakaopay.account.sdk.client.b r1 = r5.E
                com.kakaopay.account.sdk.client.pay.PayOAuthLoginType r1 = com.kakaopay.account.sdk.client.b.c2(r1)
                java.lang.String r1 = r1.getName()
                r6.f(r1)
            L39:
                com.kakaopay.account.sdk.client.PayOAuthClientActivity$b r6 = r5.D
                int[] r1 = com.kakaopay.account.sdk.client.b.n.a.a
                int r6 = r6.ordinal()
                r6 = r1[r6]
                if (r6 == r4) goto L65
                if (r6 == r3) goto L5a
                if (r6 != r2) goto L54
                com.kakaopay.account.sdk.client.b r6 = r5.E
                r5.C = r2
                java.lang.Object r5 = com.kakaopay.account.sdk.client.b.o2(r6, r5)
                if (r5 != r0) goto L70
                goto L6f
            L54:
                kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
                r5.<init>()
                throw r5
            L5a:
                com.kakaopay.account.sdk.client.b r6 = r5.E
                r5.C = r3
                java.lang.Object r5 = com.kakaopay.account.sdk.client.b.p2(r6, r5)
                if (r5 != r0) goto L70
                goto L6f
            L65:
                com.kakaopay.account.sdk.client.b r6 = r5.E
                r5.C = r4
                java.lang.Object r5 = com.kakaopay.account.sdk.client.b.q2(r6, r5)
                if (r5 != r0) goto L70
            L6f:
                return r0
            L70:
                kotlin.Unit r5 = kotlin.Unit.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.b.n.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.PayOAuthClientViewModel", f = "PayOAuthClientViewModel.kt", l = {197, 207, 214, 218}, m = "startAuthorize")
    public static final class o extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public o(Continuation<? super o> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return b.this.V2(this);
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.PayOAuthClientViewModel", f = "PayOAuthClientViewModel.kt", l = {117, 126, 133, 138, 149, 155, 165, 173, 177}, m = "startKakaoLogin")
    public static final class p extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public p(Continuation<? super p> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return b.this.W2(this);
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.PayOAuthClientViewModel", f = "PayOAuthClientViewModel.kt", l = {98, 101, 103}, m = "startPayLogin")
    public static final class q extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public q(Continuation<? super q> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return b.this.X2(this);
        }
    }

    public b(X x, j90.a aVar, w90.b bVar, w90.f fVar, InterfaceC2882d interfaceC2882d) {
        Intrinsics.j(x, "savedStateHandle");
        Intrinsics.j(aVar, "repository");
        Intrinsics.j(bVar, "getKakaoAuthCode");
        Intrinsics.j(fVar, "getKakaoToken");
        Intrinsics.j(interfaceC2882d, "storageV2");
        this.C = new Il0.c();
        this.repository = aVar;
        this.getKakaoAuthCode = bVar;
        this.getKakaoToken = fVar;
        this.storageV2 = interfaceC2882d;
        this.requestType = t.e(x, "REQUEST_TYPE", null, 2, null);
        this.tokenTransactionId = t.e(x, "REQUEST_TRANSACTION_ID", null, 2, null);
        this.payLoginType = t.e(x, "REQUEST_PAY_LOGIN_TYPE", null, 2, null);
        this.sceneType = t.c(x, "REQUEST_SCENE_TYPE", null, 2, null);
        this.xVersion = t.e(x, "REQUEST_TOKEN_API_VERSION", null, 2, null);
        this.kakaoLoginType = t.e(x, "REQUEST_KAKAO_LOGIN_TYPE", null, 2, null);
        this.isRequiredTerms = t.e(x, "REQUEST_AUTHORIZE_IS_REQUIRED_TERMS", null, 2, null);
        this.prompt = t.d(x, "REQUEST_PROMPT", "none");
        this.scopes = t.c(x, "REQUEST_SCOPES", null, 2, null);
        ty0.g<com.kakaopay.account.sdk.client.c> gVarB = ty0.j.b(-2, (ty0.a) null, (Function1) null, 6, (Object) null);
        this._event = gVarB;
        this.event = uy0.i.i0(gVarB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String C2() {
        return (String) this.tokenTransactionId.getValue(this, S[1]);
    }

    public final String A2() {
        return (String) this.scopes.getValue(this, S[8]);
    }

    public final String D2() {
        return (String) this.xVersion.getValue(this, S[4]);
    }

    public final boolean E2() {
        return ((Boolean) this.isRequiredTerms.getValue(this, S[6])).booleanValue();
    }

    public final Object F2(String str, Continuation<? super Unit> continuation) {
        Object objW = this._event.w(new c.KakaoTerms(v2(), str), continuation);
        return objW == rx0.a.f() ? objW : Unit.a;
    }

    public final A0 G2(String tokenTransactionId) {
        Intrinsics.j(tokenTransactionId, "tokenTransactionId");
        return a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new c(tokenTransactionId, null), 3, (Object) null);
    }

    public final A0 H2() {
        return a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new d(null), 3, (Object) null);
    }

    public final A0 I2(PayKakaoTokenEntity kakaoToken) {
        Intrinsics.j(kakaoToken, "kakaoToken");
        return a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new e(kakaoToken, null), 3, (Object) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d7, code lost:
    
        if (r12.s2(r6) == r0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ef, code lost:
    
        if (r12.S2(r13, r6) == r0) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2 A[PHI: r12 r14
      0x00c2: PHI (r12v3 'this' com.kakaopay.account.sdk.client.b) = (r12v2 'this' com.kakaopay.account.sdk.client.b), (r12v16 'this' com.kakaopay.account.sdk.client.b) binds: [B:34:0x00bf, B:20:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x00c2: PHI (r14v11 java.lang.Object) = (r14v10 java.lang.Object), (r14v1 java.lang.Object) binds: [B:34:0x00bf, B:20:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K2(com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.b.K2(com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final A0 L2(String authCode) {
        Intrinsics.j(authCode, "authCode");
        return a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new g(authCode, null), 3, (Object) null);
    }

    public final A0 M2(String sameCiTokenTransactionId) {
        Intrinsics.j(sameCiTokenTransactionId, "sameCiTokenTransactionId");
        return a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new h(sameCiTokenTransactionId, null), 3, (Object) null);
    }

    public final A0 N2() {
        return a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new i(null), 3, (Object) null);
    }

    public final A0 O2() {
        return a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new j(null), 3, (Object) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0089, code lost:
    
        if (r9.Q2(r0) == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0098, code lost:
    
        if (r9.r2(r0) == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object P2(com.kakaopay.account.sdk.client.pay.PayOAuthLoginType r9, kotlin.coroutines.Continuation<? super java.util.List<p90.PayAccountEntity>> r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.kakaopay.account.sdk.client.b.k
            if (r0 == 0) goto L13
            r0 = r10
            com.kakaopay.account.sdk.client.b$k r0 = (com.kakaopay.account.sdk.client.b.k) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            com.kakaopay.account.sdk.client.b$k r0 = new com.kakaopay.account.sdk.client.b$k
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L44
            if (r2 == r5) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            goto L34
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            java.lang.Object r8 = r0.C
            kotlin.ResultKt.b(r10)
            goto L9c
        L3a:
            java.lang.Object r8 = r0.C
            com.kakaopay.account.sdk.client.b r8 = (com.kakaopay.account.sdk.client.b) r8
            kotlin.ResultKt.b(r10)     // Catch: java.lang.Throwable -> L42
            goto L62
        L42:
            r9 = move-exception
            goto L6c
        L44:
            kotlin.ResultKt.b(r10)
            kotlin.Result$Companion r10 = kotlin.Result.D     // Catch: java.lang.Throwable -> L42
            j90.a r10 = r8.repository     // Catch: java.lang.Throwable -> L42
            java.lang.String r2 = r8.C2()     // Catch: java.lang.Throwable -> L42
            java.lang.String r9 = r9.getName()     // Catch: java.lang.Throwable -> L42
            com.kakaopay.account.sdk.login.data.model.PaySceneType r6 = r8.x2()     // Catch: java.lang.Throwable -> L42
            r0.C = r8     // Catch: java.lang.Throwable -> L42
            r0.F = r5     // Catch: java.lang.Throwable -> L42
            java.lang.Object r10 = r10.j(r2, r9, r6, r0)     // Catch: java.lang.Throwable -> L42
            if (r10 != r1) goto L62
            goto L9a
        L62:
            java.util.List r10 = (java.util.List) r10     // Catch: java.lang.Throwable -> L42
            java.lang.Object r9 = kotlin.Result.b(r10)     // Catch: java.lang.Throwable -> L42
        L68:
            r7 = r9
            r9 = r8
            r8 = r7
            goto L77
        L6c:
            kotlin.Result$Companion r10 = kotlin.Result.D
            java.lang.Object r9 = kotlin.ResultKt.a(r9)
            java.lang.Object r9 = kotlin.Result.b(r9)
            goto L68
        L77:
            java.lang.Throwable r10 = kotlin.Result.e(r8)
            if (r10 == 0) goto L9c
            boolean r2 = r10 instanceof com.kakaopay.shared.error.exception.PayDuplicatedAccountException
            if (r2 == 0) goto L8c
            r0.C = r8
            r0.F = r4
            java.lang.Object r9 = r9.Q2(r0)
            if (r9 != r1) goto L9c
            goto L9a
        L8c:
            boolean r2 = r10 instanceof com.kakaopay.shared.error.exception.PaySwitchAccountNeeded
            if (r2 == 0) goto L9b
            r0.C = r8
            r0.F = r3
            java.lang.Object r9 = r9.r2(r0)
            if (r9 != r1) goto L9c
        L9a:
            return r1
        L9b:
            throw r10
        L9c:
            boolean r9 = kotlin.Result.g(r8)
            if (r9 == 0) goto La3
            r8 = 0
        La3:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.b.P2(com.kakaopay.account.sdk.client.pay.PayOAuthLoginType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object Q2(Continuation<? super Unit> continuation) {
        Object objW = this._event.w(new c.SameCi(C2()), continuation);
        return objW == rx0.a.f() ? objW : Unit.a;
    }

    public final void R2(String str) {
        this.tokenTransactionId.setValue(this, S[1], str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0072, code lost:
    
        if (r9.w(r1, r6) == r0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object S2(java.lang.String r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.kakaopay.account.sdk.client.b.l
            if (r0 == 0) goto L14
            r0 = r10
            com.kakaopay.account.sdk.client.b$l r0 = (com.kakaopay.account.sdk.client.b.l) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.F = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.kakaopay.account.sdk.client.b$l r0 = new com.kakaopay.account.sdk.client.b$l
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.D
            java.lang.Object r0 = rx0.a.f()
            int r1 = r6.F
            r7 = 2
            r2 = 1
            if (r1 == 0) goto L3e
            if (r1 == r2) goto L36
            if (r1 != r7) goto L2e
            kotlin.ResultKt.b(r10)
            goto L75
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            java.lang.Object r8 = r6.C
            com.kakaopay.account.sdk.client.b r8 = (com.kakaopay.account.sdk.client.b) r8
            kotlin.ResultKt.b(r10)
            goto L5c
        L3e:
            kotlin.ResultKt.b(r10)
            j90.a r1 = r8.repository
            r10 = r2
            java.lang.String r2 = r8.C2()
            java.lang.String r3 = r8.D2()
            com.kakaopay.account.sdk.login.data.model.PaySceneType r5 = r8.x2()
            r6.C = r8
            r6.F = r10
            r4 = r9
            java.lang.Object r10 = r1.b(r2, r3, r4, r5, r6)
            if (r10 != r0) goto L5c
            goto L74
        L5c:
            java.lang.String r10 = (java.lang.String) r10
            ty0.g<com.kakaopay.account.sdk.client.c> r9 = r8._event
            com.kakaopay.account.sdk.client.c$l r1 = new com.kakaopay.account.sdk.client.c$l
            java.lang.String r8 = r8.C2()
            r1.<init>(r8, r10)
            r8 = 0
            r6.C = r8
            r6.F = r7
            java.lang.Object r8 = r9.w(r1, r6)
            if (r8 != r0) goto L75
        L74:
            return r0
        L75:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.b.S2(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (r2.w(r4, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object T2(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.kakaopay.account.sdk.client.b.m
            if (r0 == 0) goto L13
            r0 = r7
            com.kakaopay.account.sdk.client.b$m r0 = (com.kakaopay.account.sdk.client.b.m) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            com.kakaopay.account.sdk.client.b$m r0 = new com.kakaopay.account.sdk.client.b$m
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.b(r7)
            goto L6d
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.C
            com.kakaopay.account.sdk.client.b r6 = (com.kakaopay.account.sdk.client.b) r6
            kotlin.ResultKt.b(r7)
            goto L54
        L3c:
            kotlin.ResultKt.b(r7)
            j90.a r7 = r6.repository
            java.lang.String r2 = r6.C2()
            com.kakaopay.account.sdk.login.data.model.PaySceneType r5 = r6.x2()
            r0.C = r6
            r0.F = r4
            java.lang.Object r7 = r7.c(r2, r5, r0)
            if (r7 != r1) goto L54
            goto L6c
        L54:
            java.lang.String r7 = (java.lang.String) r7
            ty0.g<com.kakaopay.account.sdk.client.c> r2 = r6._event
            com.kakaopay.account.sdk.client.c$m r4 = new com.kakaopay.account.sdk.client.c$m
            java.lang.String r6 = r6.C2()
            r4.<init>(r6, r7)
            r6 = 0
            r0.C = r6
            r0.F = r3
            java.lang.Object r6 = r2.w(r4, r0)
            if (r6 != r1) goto L6d
        L6c:
            return r1
        L6d:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.b.T2(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void U2(PayOAuthClientActivity.b requestType) {
        Intrinsics.j(requestType, "requestType");
        a.a.a(this, j0.a(this), (CoroutineContext) null, (O) null, new n(requestType, this, null), 3, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00af, code lost:
    
        if (r12.F2(r13, r6) == r9) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c9, code lost:
    
        if (r12.w(r0, r6) == r9) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00db, code lost:
    
        if (F2(r13, r6) == r9) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object V2(kotlin.coroutines.Continuation<? super kotlin.Unit> r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.b.V2(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayOAuthClientException$UnavailableCondition */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a2, code lost:
    
        if (r13.w(r1, r6) == r9) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b7, code lost:
    
        if (r13.w(r14, r6) == r9) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00db, code lost:
    
        if (F2(r14, r6) == r9) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0102, code lost:
    
        if (r14 == r9) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0187, code lost:
    
        if (r13.F2(r14, r6) == r9) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ae, code lost:
    
        if (r13.K2(r14, r6) == r9) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01cd, code lost:
    
        if (r13.w(r0, r6) == r9) goto L96;
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object W2(kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws kotlin.NoWhenBranchMatchedException, com.kakaopay.shared.error.exception.PayOAuthClientException.UnavailableCondition {
        /*
            Method dump skipped, instruction units count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.b.W2(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0076, code lost:
    
        if (r2.s2(r0) == r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0086, code lost:
    
        if (r2.W2(r0) == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object X2(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.kakaopay.account.sdk.client.b.q
            if (r0 == 0) goto L13
            r0 = r7
            com.kakaopay.account.sdk.client.b$q r0 = (com.kakaopay.account.sdk.client.b.q) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            com.kakaopay.account.sdk.client.b$q r0 = new com.kakaopay.account.sdk.client.b$q
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L47
            if (r2 == r5) goto L3b
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r7)
            goto L89
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            kotlin.ResultKt.b(r7)
            goto L79
        L3b:
            java.lang.Object r6 = r0.D
            com.kakaopay.account.sdk.client.b r6 = (com.kakaopay.account.sdk.client.b) r6
            java.lang.Object r2 = r0.C
            com.kakaopay.account.sdk.client.b r2 = (com.kakaopay.account.sdk.client.b) r2
            kotlin.ResultKt.b(r7)
            goto L5e
        L47:
            kotlin.ResultKt.b(r7)
            j90.a r7 = r6.repository
            com.kakaopay.account.sdk.login.data.model.PaySceneType r2 = r6.x2()
            r0.C = r6
            r0.D = r6
            r0.G = r5
            java.lang.Object r7 = r7.d(r2, r0)
            if (r7 != r1) goto L5d
            goto L88
        L5d:
            r2 = r6
        L5e:
            java.lang.String r7 = (java.lang.String) r7
            r6.R2(r7)
            com.kakaopay.account.sdk.client.pay.PayOAuthLoginType r6 = r2.u2()
            boolean r6 = r6 instanceof com.kakaopay.account.sdk.client.pay.PayOAuthLoginType.Auth
            r7 = 0
            if (r6 == 0) goto L7c
            r0.C = r7
            r0.D = r7
            r0.G = r4
            java.lang.Object r6 = r2.s2(r0)
            if (r6 != r1) goto L79
            goto L88
        L79:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L7c:
            r0.C = r7
            r0.D = r7
            r0.G = r3
            java.lang.Object r6 = r2.W2(r0)
            if (r6 != r1) goto L89
        L88:
            return r1
        L89:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.b.X2(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final uy0.g<com.kakaopay.account.sdk.client.c> b() {
        return this.event;
    }

    public H<Hl0.a<Il0.d>> getLiveCoroutineState() {
        return this.C.getLiveCoroutineState();
    }

    public H<Hl0.a<PayException>> getLiveException() {
        return this.C.getLiveException();
    }

    public A0 payLaunch(M m2, CoroutineContext coroutineContext, O o2, Function2<? super M, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Intrinsics.j(m2, "<this>");
        Intrinsics.j(coroutineContext, "context");
        Intrinsics.j(o2, "start");
        Intrinsics.j(function2, "block");
        return this.C.payLaunch(m2, coroutineContext, o2, function2);
    }

    public A0 payLaunchWithJobName(M m2, String str, CoroutineContext coroutineContext, O o2, Function2<? super M, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Intrinsics.j(m2, "<this>");
        Intrinsics.j(str, "jobName");
        Intrinsics.j(coroutineContext, "context");
        Intrinsics.j(o2, "start");
        Intrinsics.j(function2, "block");
        return this.C.payLaunchWithJobName(m2, str, coroutineContext, o2, function2);
    }

    public final Object r2(Continuation<? super Unit> continuation) {
        Object objW = this._event.w(new c.AccountSwitching(C2()), continuation);
        return objW == rx0.a.f() ? objW : Unit.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a0, code lost:
    
        if (r1.w(r2, r6) != r0) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s2(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.kakaopay.account.sdk.client.b.C0341b
            if (r0 == 0) goto L14
            r0 = r9
            com.kakaopay.account.sdk.client.b$b r0 = (com.kakaopay.account.sdk.client.b.C0341b) r0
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
            com.kakaopay.account.sdk.client.b$b r0 = new com.kakaopay.account.sdk.client.b$b
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r9 = r6.E
            java.lang.Object r0 = rx0.a.f()
            int r1 = r6.G
            r7 = 3
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L4e
            if (r1 == r3) goto L46
            if (r1 == r2) goto L3a
            if (r1 != r7) goto L32
            kotlin.ResultKt.b(r9)
            goto La3
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            java.lang.Object r8 = r6.D
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r1 = r6.C
            com.kakaopay.account.sdk.client.b r1 = (com.kakaopay.account.sdk.client.b) r1
            kotlin.ResultKt.b(r9)
            goto L89
        L46:
            java.lang.Object r8 = r6.C
            com.kakaopay.account.sdk.client.b r8 = (com.kakaopay.account.sdk.client.b) r8
            kotlin.ResultKt.b(r9)
            goto L66
        L4e:
            kotlin.ResultKt.b(r9)
            j90.a r9 = r8.repository
            java.lang.String r1 = r8.C2()
            com.kakaopay.account.sdk.login.data.model.PaySceneType r4 = r8.x2()
            r6.C = r8
            r6.G = r3
            java.lang.Object r9 = r9.e(r1, r4, r6)
            if (r9 != r0) goto L66
            goto La2
        L66:
            r4 = r9
            java.lang.String r4 = (java.lang.String) r4
            j90.a r1 = r8.repository
            r9 = r2
            java.lang.String r2 = r8.C2()
            com.kakaopay.account.sdk.client.pay.PayOAuthLoginType$Auth r3 = com.kakaopay.account.sdk.client.pay.PayOAuthLoginType.Auth.C
            java.lang.String r3 = r3.getName()
            com.kakaopay.account.sdk.login.data.model.PaySceneType r5 = r8.x2()
            r6.C = r8
            r6.D = r4
            r6.G = r9
            java.lang.Object r9 = r1.i(r2, r3, r4, r5, r6)
            if (r9 != r0) goto L87
            goto La2
        L87:
            r1 = r8
            r8 = r4
        L89:
            java.lang.String r9 = (java.lang.String) r9
            r1.R2(r9)
            ty0.g<com.kakaopay.account.sdk.client.c> r1 = r1._event
            com.kakaopay.account.sdk.client.c$b r2 = new com.kakaopay.account.sdk.client.c$b
            r2.<init>(r9, r8)
            r8 = 0
            r6.C = r8
            r6.D = r8
            r6.G = r7
            java.lang.Object r8 = r1.w(r2, r6)
            if (r8 != r0) goto La3
        La2:
            return r0
        La3:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.b.s2(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final PayKakaoLoginType t2() {
        return (PayKakaoLoginType) this.kakaoLoginType.getValue(this, S[5]);
    }

    public final PayOAuthLoginType u2() {
        return (PayOAuthLoginType) this.payLoginType.getValue(this, S[2]);
    }

    public final String v2() {
        return (String) this.prompt.getValue(this, S[7]);
    }

    public final PayOAuthClientActivity.b w2() {
        return (PayOAuthClientActivity.b) this.requestType.getValue(this, S[0]);
    }

    public final PaySceneType x2() {
        return (PaySceneType) this.sceneType.getValue(this, S[3]);
    }
}
