package ry0;

import El0.f;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.kakao.sdk.auth.model.Prompt;
import com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity;
import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity;
import com.kakaopay.account.sdk.login.data.model.PaySceneType;
import com.kakaopay.account.sdk.login.data.model.PayTokenEntity;
import iq.EnumC2825b;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o90.a;
import p90.m;
import ry0.InterfaceC3343a;

/* JADX INFO: renamed from: n90.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PayOAuthManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Deprecated
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 \u008d\u00012\u00020\u0001:\u0001`B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0082@¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011Jv\u0010\u001c\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0017\u001a\u00020\n2\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00182\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ0\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ0\u0010 \u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b \u0010\u001fJ$\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b\"\u0010#J8\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b%\u0010&J,\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060)2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010(\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b*\u0010+J2\u0010-\u001a\u00020,2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010(\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b-\u0010.J4\u00100\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b0\u0010&J6\u00103\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u00102\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b3\u00104J6\u00106\u001a\b\u0012\u0004\u0012\u00020\u00060\u00182\u0006\u0010!\u001a\u00020\u00062\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b6\u00107J$\u00108\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b8\u0010#J.\u00109\u001a\u00020,2\u0006\u0010\u0012\u001a\u00020\t2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010(\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u000f¢\u0006\u0004\b;\u0010\u0003J\r\u0010<\u001a\u00020\n¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\n¢\u0006\u0004\b>\u0010=J\r\u0010?\u001a\u00020\n¢\u0006\u0004\b?\u0010=J\u000f\u0010@\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\n¢\u0006\u0004\bB\u0010=J$\u0010E\u001a\u00020\u00062\b\b\u0002\u0010C\u001a\u00020\n2\b\b\u0002\u0010D\u001a\u00020\nH\u0086@¢\u0006\u0004\bE\u0010FJ\u0010\u0010G\u001a\u00020\u000fH\u0086@¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\u000f2\b\b\u0002\u0010I\u001a\u00020\n¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\u000f¢\u0006\u0004\bL\u0010\u0003JG\u0010S\u001a\u00020\u000f2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010O\u001a\u0004\u0018\u00010N2\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010N2\b\b\u0002\u0010R\u001a\u00020\n¢\u0006\u0004\bS\u0010TJ4\u0010X\u001a\u00020\u000f2\"\u0010W\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0V\u0012\u0006\u0012\u0004\u0018\u00010\u00010UH\u0086@¢\u0006\u0004\bX\u0010YJ\r\u0010Z\u001a\u00020\u000f¢\u0006\u0004\bZ\u0010\u0003J\r\u0010[\u001a\u00020\u0006¢\u0006\u0004\b[\u0010AJ\r\u0010\\\u001a\u00020\u000f¢\u0006\u0004\b\\\u0010\u0003J\u001a\u0010]\u001a\u00020\u000f2\b\b\u0002\u0010D\u001a\u00020\nH\u0086@¢\u0006\u0004\b]\u0010^R\"\u0010f\u001a\u00020_8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010n\u001a\u00020g8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010v\u001a\u00020o8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u001b\u0010|\u001a\u00020w8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R#\u0010\u0080\u0001\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b}\u0010\\\u001a\u0004\b~\u0010=\"\u0004\b\u007f\u0010KR\u0016\u0010\u0082\u0001\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\\R\u0013\u0010\u0084\u0001\u001a\u00020\u00068F¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010AR\u0013\u0010\u0086\u0001\u001a\u00020\u00068F¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010AR\u0013\u0010\u0088\u0001\u001a\u00020\u00068F¢\u0006\u0007\u001a\u0005\b\u0087\u0001\u0010AR(\u0010\u0014\u001a\u00020\u00062\u0007\u0010\u0089\u0001\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b\u008a\u0001\u0010A\"\u0006\b\u008b\u0001\u0010\u008c\u0001¨\u0006\u008e\u0001"}, d2 = {"Ln90/f;", "", "<init>", "()V", "Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "sceneType", "", "D", "(Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "", "O", "(Landroid/content/Context;)Z", "Lv90/c;", "component", "", "I", "(Lv90/c;)V", "context", "Lp90/m;", "loginType", "xVersion", "authCode", "hasTalk", "", "Lcom/kakao/sdk/auth/model/Prompt;", "prompts", "serviceTerms", "S", "(Landroid/content/Context;Lp90/m;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e0", "(Lp90/m;Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Q", "tokenTransactionId", "B", "(Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transactionId", "p", "(Ljava/lang/String;Lp90/m;Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scope", "prompt", "Lkotlin/Result;", "s", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "X", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "thirdPartyToken", "d0", "xTokenTransactionId", "payAccountId", "A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payLoginType", "a0", "(Ljava/lang/String;Lp90/m;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c0", "M", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j0", "L", "()Z", "K", "G", "v", "()Ljava/lang/String;", "H", "checkAndRefresh", "useKickOut", "x", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enableClientUserIdClear", "k0", "(Z)V", "m", "accessToken", "", "accessTokenTime", "refreshToken", "refreshTokenTime", "remove", "n", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Z)V", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "l", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p0", "u", "Z", "k", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lo90/a;", "a", "Lo90/a;", "w", "()Lo90/a;", "setPayAuthInfo$sdk_release", "(Lo90/a;)V", "payAuthInfo", "Ly90/a;", "b", "Ly90/a;", "y", "()Ly90/a;", "setPayKakaoTokenManager$sdk_release", "(Ly90/a;)V", "payKakaoTokenManager", "Lz90/a;", "c", "Lz90/a;", "z", "()Lz90/a;", "setPayTokenManager$sdk_release", "(Lz90/a;)V", "payTokenManager", "Ln90/h;", "d", "Lkotlin/Lazy;", "C", "()Ln90/h;", "tracker", "e", "r", "m0", "clientUserIdSetChecked", "f", "isBiz", "F", "xAuthorization", "E", "uuid", "q", "clientUserId", "value", "t", "n0", "(Ljava/lang/String;)V", "g", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2995f {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int h = 8;
    public static final Lazy<C2995f> i = LazyKt__LazyJVMKt.b(new Function0() { // from class: n90.d
        public final Object invoke() {
            return C2995f.J();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public a payAuthInfo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public y90.a payKakaoTokenManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public InterfaceC3343a payTokenManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy tracker = LazyKt__LazyJVMKt.b(new Function0() { // from class: n90.e
        public final Object invoke() {
            return C2995f.o0();
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean clientUserIdSetChecked;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean isBiz;

    /* JADX INFO: renamed from: n90.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PayOAuthManager.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ln90/f$a;", "", "<init>", "()V", "Ln90/f;", "instance$delegate", "Lkotlin/Lazy;", "a", "()Ln90/f;", "getInstance$annotations", "instance", "", "SCOPE_PROFILE", "Ljava/lang/String;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C2995f a() {
            return (C2995f) C2995f.i.getValue();
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: n90.f$b */
    /* JADX INFO: compiled from: PayOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.TALK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f.BIZ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
            int[] iArr2 = new int[El0.b.values().length];
            try {
                iArr2[El0.b.Sandbox.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
        }
    }

    /* JADX INFO: renamed from: n90.f$c */
    /* JADX INFO: compiled from: PayOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.PayOAuthManager", f = "PayOAuthManager.kt", l = {856, 862, 866, 873, 877}, m = "checkKakaoLocalToken")
    public static final class c extends ContinuationImpl {
        public boolean C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return C2995f.this.k(false, this);
        }
    }

    /* JADX INFO: renamed from: n90.f$d */
    /* JADX INFO: compiled from: PayOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.PayOAuthManager", f = "PayOAuthManager.kt", l = {776, 777}, m = "checkedUserChange")
    public static final class d extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C2995f.this.l(null, this);
        }
    }

    /* JADX INFO: renamed from: n90.f$e */
    /* JADX INFO: compiled from: PayOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.PayOAuthManager", f = "PayOAuthManager.kt", l = {483, 507, 509, 526, 527, 539, 554, 560, 561}, m = "getAccounts")
    public static final class e extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public Object G;
        public Object H;
        public /* synthetic */ Object I;
        public int K;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.I = obj;
            this.K |= Integer.MIN_VALUE;
            return C2995f.this.p(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: n90.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.PayOAuthManager", f = "PayOAuthManager.kt", l = {577}, m = "getKakaoAuthCode-0E7RQCE")
    public static final class C0444f extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0444f(Continuation<? super C0444f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objS = C2995f.this.s(null, null, this);
            return objS == rx0.a.f() ? objS : Result.a(objS);
        }
    }

    /* JADX INFO: renamed from: n90.f$g */
    /* JADX INFO: compiled from: PayOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.PayOAuthManager", f = "PayOAuthManager.kt", l = {720}, m = "getPayKakaoAccessToken")
    public static final class g extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C2995f.this.x(false, false, this);
        }
    }

    /* JADX INFO: renamed from: n90.f$h */
    /* JADX INFO: compiled from: PayOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.PayOAuthManager", f = "PayOAuthManager.kt", l = {611}, m = "getPolicySignInTransactionId")
    public static final class h extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C2995f.this.A(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: n90.f$i */
    /* JADX INFO: compiled from: PayOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.PayOAuthManager", f = "PayOAuthManager.kt", l = {466}, m = "getPolicySignup")
    public static final class i extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public i(Continuation<? super i> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C2995f.this.B(null, null, this);
        }
    }

    /* JADX INFO: renamed from: n90.f$j */
    /* JADX INFO: compiled from: PayOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.PayOAuthManager", f = "PayOAuthManager.kt", l = {650, 655, 659, 668, 672, 673}, m = "kakaoLogin")
    public static final class j extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public /* synthetic */ Object G;
        public int I;

        public j(Continuation<? super j> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return C2995f.this.M(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: n90.f$k */
    /* JADX INFO: compiled from: PayOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.PayOAuthManager", f = "PayOAuthManager.kt", l = {225}, m = "login")
    public static final class k extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public k(Continuation<? super k> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return C2995f.this.S(null, null, null, null, false, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: n90.f$l, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: PayOAuthManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.PayOAuthManager$login$2$1", f = "PayOAuthManager.kt", l = {1041, 229, 234, 236, 238}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public Object G;
        public Object H;
        public Object I;
        public Object J;
        public Object K;
        public Object L;
        public boolean M;
        public int N;
        public final /* synthetic */ m P;
        public final /* synthetic */ List<Prompt> Q;
        public final /* synthetic */ String R;
        public final /* synthetic */ C2995f S;
        public final /* synthetic */ PaySceneType T;
        public final /* synthetic */ Context U;
        public final /* synthetic */ boolean V;
        public final /* synthetic */ String W;
        public final /* synthetic */ List<String> X;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(m mVar, List<? extends Prompt> list, String str, C2995f c2995f, PaySceneType paySceneType, Context context, boolean z, String str2, List<String> list2, Continuation<? super M> continuation) {
            super(2, continuation);
            this.P = mVar;
            this.Q = list;
            this.R = str;
            this.S = c2995f;
            this.T = paySceneType;
            this.U = context;
            this.V = z;
            this.W = str2;
            this.X = list2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2995f.this.new M(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:54:0x017a, code lost:
        
            if (ry0.C2995f.W(r2, r9, r15, r8, r4, r5, r6, r7, r14, r16) == r10) goto L55;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 393
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2995f.M.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: n90.f$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PayOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.PayOAuthManager", f = "PayOAuthManager.kt", l = {118, 119, 121}, m = "login$authType")
    public static final class C2996m extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public /* synthetic */ Object G;
        public int H;

        public C2996m(Continuation<? super C2996m> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.H |= Integer.MIN_VALUE;
            return C2995f.T(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: n90.f$n */
    /* JADX INFO: compiled from: PayOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.PayOAuthManager", f = "PayOAuthManager.kt", l = {195, 197, 201, 210}, m = "login$backgroundType")
    public static final class n extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public Object G;
        public Object H;
        public /* synthetic */ Object I;
        public int J;

        public n(Continuation<? super n> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.I = obj;
            this.J |= Integer.MIN_VALUE;
            return C2995f.U(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: n90.f$o */
    /* JADX INFO: compiled from: PayOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.PayOAuthManager", f = "PayOAuthManager.kt", l = {137, 142, 152, 155, 165, 176, 186}, m = "login$kakaoType")
    public static final class o extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public Object G;
        public Object H;
        public Object I;
        public Object J;
        public Object K;
        public Object L;
        public boolean M;
        public /* synthetic */ Object N;
        public int O;

        public o(Continuation<? super o> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.N = obj;
            this.O |= Integer.MIN_VALUE;
            return C2995f.W(null, null, null, null, false, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: n90.f$p */
    /* JADX INFO: compiled from: PayOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.PayOAuthManager", f = "PayOAuthManager.kt", l = {338}, m = "refresh")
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
            return C2995f.this.e0(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: n90.f$q, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: PayOAuthManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lry0/M;", "Lkotlin/Result;", "", "<anonymous>", "(Lry0/M;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.PayOAuthManager$refresh$2$1", f = "PayOAuthManager.kt", l = {1041, 350, 352, 366, 373, 390, 391, 400, 405, 411, 416}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C2997q extends SuspendLambda implements Function2<ry0.M, Continuation<? super Result<? extends Unit>>, Object> {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public Object G;
        public Object H;
        public Object I;
        public Object J;
        public Object K;
        public int L;
        public /* synthetic */ Object M;
        public final /* synthetic */ m O;
        public final /* synthetic */ C2995f P;
        public final /* synthetic */ PaySceneType Q;
        public final /* synthetic */ String R;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2997q(m mVar, C2995f c2995f, PaySceneType paySceneType, String str, Continuation<? super C2997q> continuation) {
            super(2, continuation);
            this.O = mVar;
            this.P = c2995f;
            this.Q = paySceneType;
            this.R = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2997q c2997q = C2995f.this.new C2997q(this.O, this.P, this.Q, this.R, continuation);
            c2997q.M = obj;
            return c2997q;
        }

        /* JADX WARN: Not initialized variable reg: 11, insn: 0x0094: MOVE (r1 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:149), block:B:25:0x0093 */
        /* JADX WARN: Not initialized variable reg: 12, insn: 0x00c4: MOVE (r1 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]) (LINE:197), block:B:30:0x00c4 */
        /* JADX WARN: Not initialized variable reg: 12, insn: 0x0304: MOVE (r1 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]) (LINE:773), block:B:109:0x0304 */
        /* JADX WARN: Not initialized variable reg: 6, insn: 0x0049: MOVE (r1 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:74), block:B:16:0x0049 */
        /* JADX WARN: Removed duplicated region for block: B:117:0x0331 A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:37:0x011c, B:115:0x0327, B:117:0x0331, B:120:0x0339, B:122:0x0344, B:123:0x034b), top: B:195:0x011c }] */
        /* JADX WARN: Removed duplicated region for block: B:118:0x0336  */
        /* JADX WARN: Removed duplicated region for block: B:120:0x0339 A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:37:0x011c, B:115:0x0327, B:117:0x0331, B:120:0x0339, B:122:0x0344, B:123:0x034b), top: B:195:0x011c }] */
        /* JADX WARN: Removed duplicated region for block: B:122:0x0344 A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:37:0x011c, B:115:0x0327, B:117:0x0331, B:120:0x0339, B:122:0x0344, B:123:0x034b), top: B:195:0x011c }] */
        /* JADX WARN: Removed duplicated region for block: B:133:0x0376 A[Catch: all -> 0x02ff, TRY_LEAVE, TryCatch #13 {all -> 0x02ff, blocks: (B:174:0x04bf, B:190:0x04d9, B:160:0x0467, B:131:0x036c, B:133:0x0376, B:142:0x039d, B:139:0x0394, B:141:0x039a, B:184:0x04d2, B:138:0x038a, B:103:0x02f2, B:79:0x0263, B:135:0x037a), top: B:210:0x0263, inners: #7 }] */
        /* JADX WARN: Removed duplicated region for block: B:145:0x03c1  */
        /* JADX WARN: Removed duplicated region for block: B:148:0x03ee  */
        /* JADX WARN: Removed duplicated region for block: B:149:0x03f0  */
        /* JADX WARN: Removed duplicated region for block: B:152:0x041c  */
        /* JADX WARN: Removed duplicated region for block: B:155:0x0426 A[Catch: all -> 0x04c8, TRY_LEAVE, TryCatch #5 {all -> 0x04c8, blocks: (B:153:0x041e, B:155:0x0426, B:182:0x04ce, B:183:0x04d1, B:150:0x03f5, B:146:0x03c4), top: B:200:0x03c4 }] */
        /* JADX WARN: Removed duplicated region for block: B:163:0x0488  */
        /* JADX WARN: Removed duplicated region for block: B:181:0x04cc  */
        /* JADX WARN: Removed duplicated region for block: B:189:0x04d8  */
        /* JADX WARN: Removed duplicated region for block: B:201:0x037a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x008d A[PHI: r0 r1 r3 r4 r5 r6 r9 r10 r14
          0x008d: PHI (r0v121 kotlin.jvm.internal.Ref$ObjectRef) = (r0v118 kotlin.jvm.internal.Ref$ObjectRef), (r0v126 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:151:0x041a, B:22:0x0088] A[DONT_GENERATE, DONT_INLINE]
          0x008d: PHI (r1v56 java.lang.Object) = (r1v52 java.lang.Object), (r1v66 java.lang.Object) binds: [B:151:0x041a, B:22:0x0088] A[DONT_GENERATE, DONT_INLINE]
          0x008d: PHI (r3v40 java.lang.String) = (r3v37 java.lang.String), (r3v46 java.lang.String) binds: [B:151:0x041a, B:22:0x0088] A[DONT_GENERATE, DONT_INLINE]
          0x008d: PHI (r4v4 n90.f$q) = (r4v3 n90.f$q), (r4v0 n90.f$q) binds: [B:151:0x041a, B:22:0x0088] A[DONT_GENERATE, DONT_INLINE]
          0x008d: PHI (r5v46 com.kakaopay.account.sdk.login.data.model.PaySceneType) = 
          (r5v42 com.kakaopay.account.sdk.login.data.model.PaySceneType)
          (r5v51 com.kakaopay.account.sdk.login.data.model.PaySceneType)
         binds: [B:151:0x041a, B:22:0x0088] A[DONT_GENERATE, DONT_INLINE]
          0x008d: PHI (r6v42 n90.f) = (r6v38 n90.f), (r6v45 n90.f) binds: [B:151:0x041a, B:22:0x0088] A[DONT_GENERATE, DONT_INLINE]
          0x008d: PHI (r9v11 java.lang.Object) = (r9v9 java.lang.Object), (r9v12 java.lang.Object) binds: [B:151:0x041a, B:22:0x0088] A[DONT_GENERATE, DONT_INLINE]
          0x008d: PHI (r10v13 java.lang.Throwable) = (r10v11 java.lang.Throwable), (r10v14 java.lang.Throwable) binds: [B:151:0x041a, B:22:0x0088] A[DONT_GENERATE, DONT_INLINE]
          0x008d: PHI (r14v9 Cy0.a) = (r14v7 Cy0.a), (r14v10 Cy0.a) binds: [B:151:0x041a, B:22:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x021c A[Catch: all -> 0x020e, TryCatch #9 {all -> 0x020e, blocks: (B:76:0x0257, B:55:0x01fa, B:57:0x0202, B:60:0x020b, B:61:0x020d, B:64:0x0216, B:66:0x021c, B:68:0x0222, B:73:0x023e), top: B:205:0x01fa }] */
        /* JADX WARN: Removed duplicated region for block: B:83:0x027a A[Catch: all -> 0x0303, TRY_LEAVE, TryCatch #1 {all -> 0x0303, blocks: (B:127:0x035e, B:129:0x0364, B:185:0x04d3, B:186:0x04d5, B:126:0x0353, B:81:0x0274, B:83:0x027a, B:93:0x0298, B:95:0x02ac, B:97:0x02b6, B:99:0x02c0, B:188:0x04d7), top: B:196:0x000b }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 1282
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2995f.C2997q.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Result<Unit>> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: n90.f$r */
    /* JADX INFO: compiled from: PayOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.PayOAuthManager", f = "PayOAuthManager.kt", l = {280, 283, 289}, m = "refresh$v1")
    public static final class r extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public Object G;
        public Object H;
        public /* synthetic */ Object I;
        public int J;

        public r(Continuation<? super r> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.I = obj;
            this.J |= Integer.MIN_VALUE;
            return C2995f.g0(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: n90.f$s */
    /* JADX INFO: compiled from: PayOAuthManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.PayOAuthManager", f = "PayOAuthManager.kt", l = {314}, m = "refresh$v2")
    public static final class s extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int E;

        public s(Continuation<? super s> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.E |= Integer.MIN_VALUE;
            return C2995f.h0(null, null, null, this);
        }
    }

    public C2995f() {
        this.isBiz = El0.d.a.f() == f.BIZ;
    }

    public static final C2995f J() {
        return new C2995f();
    }

    public static /* synthetic */ Object N(C2995f c2995f, Context context, String str, String str2, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            str2 = "none";
        }
        return c2995f.M(context, str, str2, continuation);
    }

    public static final String P() {
        return b.b[El0.d.a.c().ordinal()] == 1 ? "com.kakao.talk.sandbox" : "com.kakao.talk";
    }

    public static /* synthetic */ Object R(C2995f c2995f, m mVar, String str, PaySceneType paySceneType, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            paySceneType = PaySceneType.Refresh.D;
        }
        return c2995f.Q(mVar, str, paySceneType, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayException */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object T(ry0.C2995f r7, com.kakaopay.account.sdk.login.data.model.PaySceneType r8, p90.m r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws com.kakaopay.shared.error.exception.PayException {
        /*
            boolean r0 = r10 instanceof ry0.C2995f.C2996m
            if (r0 == 0) goto L14
            r0 = r10
            n90.f$m r0 = (ry0.C2995f.C2996m) r0
            int r1 = r0.H
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.H = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            n90.f$m r0 = new n90.f$m
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.G
            java.lang.Object r0 = rx0.a.f()
            int r1 = r6.H
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L6a
            if (r1 == r4) goto L58
            if (r1 == r3) goto L42
            if (r1 == r2) goto L35
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            java.lang.Object r7 = r6.D
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r6.C
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.b(r10)
            goto Lbc
        L42:
            java.lang.Object r7 = r6.F
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r6.E
            p90.m r8 = (p90.m) r8
            java.lang.Object r9 = r6.D
            com.kakaopay.account.sdk.login.data.model.PaySceneType r9 = (com.kakaopay.account.sdk.login.data.model.PaySceneType) r9
            java.lang.Object r1 = r6.C
            n90.f r1 = (ry0.C2995f) r1
            kotlin.ResultKt.b(r10)
            r3 = r8
            r5 = r9
            goto L99
        L58:
            java.lang.Object r7 = r6.E
            r9 = r7
            p90.m r9 = (p90.m) r9
            java.lang.Object r7 = r6.D
            r8 = r7
            com.kakaopay.account.sdk.login.data.model.PaySceneType r8 = (com.kakaopay.account.sdk.login.data.model.PaySceneType) r8
            java.lang.Object r7 = r6.C
            n90.f r7 = (ry0.C2995f) r7
            kotlin.ResultKt.b(r10)
            goto L7c
        L6a:
            kotlin.ResultKt.b(r10)
            r6.C = r7
            r6.D = r8
            r6.E = r9
            r6.H = r4
            java.lang.Object r10 = r7.D(r8, r6)
            if (r10 != r0) goto L7c
            goto Lb9
        L7c:
            java.lang.String r10 = (java.lang.String) r10
            z90.a r1 = r7.z()
            r6.C = r7
            r6.D = r8
            r6.E = r9
            r6.F = r10
            r6.H = r3
            java.lang.Object r1 = r1.e(r10, r8, r6)
            if (r1 != r0) goto L93
            goto Lb9
        L93:
            r3 = r1
            r1 = r7
            r7 = r10
            r10 = r3
            r5 = r8
            r3 = r9
        L99:
            r4 = r10
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r8 = r3.getName()
            r1.n0(r8)
            z90.a r1 = r1.z()
            r6.C = r7
            r6.D = r4
            r8 = 0
            r6.E = r8
            r6.F = r8
            r6.H = r2
            r2 = r7
            java.lang.Object r7 = r1.g(r2, r3, r4, r5, r6)
            if (r7 != r0) goto Lba
        Lb9:
            return r0
        Lba:
            r8 = r2
            r7 = r4
        Lbc:
            com.kakaopay.account.sdk.login.PayOAuthToAuthPlatformException r9 = new com.kakaopay.account.sdk.login.PayOAuthToAuthPlatformException
            p90.s r10 = p90.s.SIGN_IN
            r9.<init>(r8, r7, r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2995f.T(n90.f, com.kakaopay.account.sdk.login.data.model.PaySceneType, p90.m, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0117, code lost:
    
        if (r3.p(r4, r5, r6, r7, r8) != r2) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057 A[PHI: r0 r1 r3 r7 r8 r15
      0x0057: PHI (r0v5 java.lang.String) = (r0v4 java.lang.String), (r0v12 java.lang.String) binds: [B:31:0x00ff, B:18:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r1v10 java.lang.Object) = (r1v9 java.lang.Object), (r1v1 java.lang.Object) binds: [B:31:0x00ff, B:18:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r3v7 n90.f) = (r3v6 n90.f), (r3v15 n90.f) binds: [B:31:0x00ff, B:18:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r7v3 com.kakaopay.account.sdk.login.data.model.PaySceneType) = 
      (r7v2 com.kakaopay.account.sdk.login.data.model.PaySceneType)
      (r7v7 com.kakaopay.account.sdk.login.data.model.PaySceneType)
     binds: [B:31:0x00ff, B:18:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r8v3 n90.f$n) = (r8v2 n90.f$n), (r8v0 n90.f$n) binds: [B:31:0x00ff, B:18:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r15v6 kotlin.jvm.internal.Ref$ObjectRef) = (r15v5 kotlin.jvm.internal.Ref$ObjectRef), (r15v14 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:31:0x00ff, B:18:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object U(ry0.C2995f r15, com.kakaopay.account.sdk.login.data.model.PaySceneType r16, java.lang.String r17, java.lang.String r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2995f.U(n90.f, com.kakaopay.account.sdk.login.data.model.PaySceneType, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object V(C2995f c2995f, Context context, m mVar, String str, String str2, boolean z, List list, List list2, PaySceneType paySceneType, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            context = null;
        }
        if ((i2 & 4) != 0) {
            str = null;
        }
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        if ((i2 & 16) != 0) {
            z = true;
        }
        if ((i2 & 32) != 0) {
            list = null;
        }
        if ((i2 & 64) != 0) {
            list2 = null;
        }
        if ((i2 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0) {
            paySceneType = null;
        }
        return c2995f.S(context, mVar, str, str2, z, list, list2, paySceneType, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayException */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x013e, code lost:
    
        if (r6 == r1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0142, code lost:
    
        r7 = r15;
        r15 = r6;
        r6 = r7;
        r8 = r13;
        r7 = r14;
        r9 = r2;
        r10 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01b4, code lost:
    
        if (r6 == r1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x024a, code lost:
    
        if (r6.p(r15, r8, r9, r10, r11) != r1) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object W(ry0.C2995f r6, com.kakaopay.account.sdk.login.data.model.PaySceneType r7, p90.m r8, android.content.Context r9, boolean r10, java.lang.String r11, java.lang.String r12, java.util.List<java.lang.String> r13, java.util.List<? extends com.kakao.sdk.auth.model.Prompt> r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) throws com.kakaopay.shared.error.exception.PayException {
        /*
            Method dump skipped, instruction units count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2995f.W(n90.f, com.kakaopay.account.sdk.login.data.model.PaySceneType, p90.m, android.content.Context, boolean, java.lang.String, java.lang.String, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object Y(C2995f c2995f, String str, String str2, String str3, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if ((i2 & 4) != 0) {
            str3 = "none";
        }
        return c2995f.X(str, str2, str3, continuation);
    }

    public static /* synthetic */ Object b0(C2995f c2995f, String str, m mVar, PaySceneType paySceneType, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            mVar = null;
        }
        if ((i2 & 4) != 0) {
            paySceneType = null;
        }
        return c2995f.a0(str, mVar, paySceneType, continuation);
    }

    public static /* synthetic */ Object f0(C2995f c2995f, m mVar, String str, PaySceneType paySceneType, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            paySceneType = PaySceneType.Refresh.D;
        }
        return c2995f.e0(mVar, str, paySceneType, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayKickOutException */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x010c, code lost:
    
        if (r4.p(r5, r6, r7, r8, r9) != r3) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object g0(ry0.C2995f r14, com.kakaopay.account.sdk.login.data.model.PaySceneType r15, p90.m r16, java.lang.String r17, kotlin.coroutines.Continuation<? super kotlin.Unit> r18) throws com.kakaopay.shared.error.exception.PayKickOutException {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2995f.g0(n90.f, com.kakaopay.account.sdk.login.data.model.PaySceneType, p90.m, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayKickOutException */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h0(ry0.C2995f r10, java.lang.String r11, com.kakaopay.account.sdk.login.data.model.PaySceneType r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) throws java.lang.Throwable {
        /*
            boolean r0 = r13 instanceof ry0.C2995f.s
            if (r0 == 0) goto L13
            r0 = r13
            n90.f$s r0 = (ry0.C2995f.s) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            n90.f$s r0 = new n90.f$s
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r10 = r0.C
            r12 = r10
            com.kakaopay.account.sdk.login.data.model.PaySceneType r12 = (com.kakaopay.account.sdk.login.data.model.PaySceneType) r12
            kotlin.ResultKt.b(r13)     // Catch: java.lang.Throwable -> L2e
            goto L4d
        L2e:
            r0 = move-exception
            r10 = r0
            goto L54
        L31:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L39:
            kotlin.ResultKt.b(r13)
            kotlin.Result$Companion r13 = kotlin.Result.D     // Catch: java.lang.Throwable -> L2e
            z90.a r10 = r10.z()     // Catch: java.lang.Throwable -> L2e
            r0.C = r12     // Catch: java.lang.Throwable -> L2e
            r0.E = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r13 = r10.p(r11, r0)     // Catch: java.lang.Throwable -> L2e
            if (r13 != r1) goto L4d
            return r1
        L4d:
            java.util.List r13 = (java.util.List) r13     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r10 = kotlin.Result.b(r13)     // Catch: java.lang.Throwable -> L2e
            goto L5e
        L54:
            kotlin.Result$Companion r11 = kotlin.Result.D
            java.lang.Object r10 = kotlin.ResultKt.a(r10)
            java.lang.Object r10 = kotlin.Result.b(r10)
        L5e:
            java.lang.Throwable r10 = kotlin.Result.e(r10)
            if (r10 == 0) goto L9a
            boolean r11 = r10 instanceof com.kakaopay.shared.error.exception.PayKickOutException
            if (r11 != 0) goto L99
            com.kakaopay.shared.error.exception.PayKickOutException r10 = new com.kakaopay.shared.error.exception.PayKickOutException
            r11 = 0
            r10.<init>(r11, r3, r11)
            if (r12 == 0) goto L74
            java.lang.String r11 = r12.getName()
        L74:
            if (r11 != 0) goto L78
            java.lang.String r11 = ""
        L78:
            r6 = r11
            com.kakaopay.account.sdk.client.a$a r11 = com.kakaopay.account.sdk.client.a.INSTANCE
            com.kakaopay.account.sdk.client.a r11 = r11.a()
            boolean r11 = r11.getForegroundChecked()
            Kl0.a r0 = new Kl0.a
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.a(r11)
            r8 = 4
            r9 = 0
            java.lang.String r1 = "REFRESH_TOKEN_EXPIRED"
            java.lang.String r2 = "로그인 하여 인증 정보를 갱신해주세요."
            r3 = 0
            r4 = 1
            r5 = 1
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.J(r0)
            throw r10
        L99:
            throw r10
        L9a:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2995f.h0(n90.f, java.lang.String, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ void l0(C2995f c2995f, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        c2995f.k0(z);
    }

    public static /* synthetic */ void o(C2995f c2995f, String str, Long l, String str2, Long l2, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            l = null;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            l2 = null;
        }
        if ((i2 & 16) != 0) {
            z = false;
        }
        c2995f.n(str, l, str2, l2, z);
    }

    public static final C2999h o0() {
        return new C2999h();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayException */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object A(java.lang.String r5, java.lang.String r6, java.lang.String r7, com.kakaopay.account.sdk.login.data.model.PaySceneType r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws com.kakaopay.shared.error.exception.PayException {
        /*
            r4 = this;
            boolean r0 = r9 instanceof ry0.C2995f.h
            if (r0 == 0) goto L14
            r0 = r9
            n90.f$h r0 = (ry0.C2995f.h) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.F = r1
        L12:
            r9 = r0
            goto L1a
        L14:
            n90.f$h r0 = new n90.f$h
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r0 = r9.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r9.F
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 == r3) goto L2f
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            java.lang.Object r4 = r9.C
            r5 = r4
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.b(r0)
            goto L4a
        L38:
            kotlin.ResultKt.b(r0)
            z90.a r4 = r4.z()
            r9.C = r5
            r9.F = r3
            java.lang.Object r0 = r4.b(r5, r6, r7, r8, r9)
            if (r0 != r1) goto L4a
            return r1
        L4a:
            java.lang.String r0 = (java.lang.String) r0
            com.kakaopay.account.sdk.login.PayOAuthToPolicyException r4 = new com.kakaopay.account.sdk.login.PayOAuthToPolicyException
            p90.s r6 = p90.s.SIGN_IN
            r4.<init>(r5, r0, r6)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2995f.A(java.lang.String, java.lang.String, java.lang.String, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayException */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(java.lang.String r5, com.kakaopay.account.sdk.login.data.model.PaySceneType r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) throws com.kakaopay.shared.error.exception.PayException {
        /*
            r4 = this;
            boolean r0 = r7 instanceof ry0.C2995f.i
            if (r0 == 0) goto L13
            r0 = r7
            n90.f$i r0 = (ry0.C2995f.i) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            n90.f$i r0 = new n90.f$i
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            java.lang.Object r4 = r0.C
            r5 = r4
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.b(r7)
            goto L48
        L36:
            kotlin.ResultKt.b(r7)
            z90.a r4 = r4.z()
            r0.C = r5
            r0.F = r3
            java.lang.Object r7 = r4.c(r5, r6, r0)
            if (r7 != r1) goto L48
            return r1
        L48:
            java.lang.String r7 = (java.lang.String) r7
            com.kakaopay.account.sdk.login.PayOAuthToPolicyException r4 = new com.kakaopay.account.sdk.login.PayOAuthToPolicyException
            p90.s r6 = p90.s.SIGN_UP
            r4.<init>(r5, r7, r6)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2995f.B(java.lang.String, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final C2999h C() {
        return (C2999h) this.tracker.getValue();
    }

    public final Object D(PaySceneType paySceneType, Continuation<? super String> continuation) {
        return z().d(paySceneType, continuation);
    }

    public final String E() {
        return w().getUuid();
    }

    public final String F() {
        String str;
        PayIndependenceTokenEntity payIndependenceTokenEntityH = z().h();
        if (payIndependenceTokenEntityH != null) {
            str = "PayAuth " + payIndependenceTokenEntityH.getAccessToken().getToken() + "-" + w().getUuid();
        } else {
            str = null;
        }
        return str == null ? "" : str;
    }

    public final boolean G() {
        return z().n();
    }

    public final boolean H() {
        return y().o();
    }

    public final void I(v90.c component) {
        Intrinsics.j(component, "component");
        component.b(this);
    }

    public final boolean K() {
        return z().l();
    }

    public final boolean L() {
        return z().k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0139 A[PHI: r10 r11 r13 r14
      0x0139: PHI (r10v7 ??) = (r10v33 ??), (r10v34 ??) binds: [B:41:0x00cf, B:61:0x012a] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r11v7 ??) = (r11v24 ??), (r11v25 ??) binds: [B:41:0x00cf, B:61:0x012a] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r13v9 ??) = (r13v17 ??), (r13v12 ??) binds: [B:41:0x00cf, B:61:0x012a] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r14v15 java.lang.Object) = (r14v6 java.lang.Object), (r14v17 java.lang.Object) binds: [B:41:0x00cf, B:61:0x012a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0171 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0194 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, n90.f] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v12, types: [y90.a] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v9, types: [n90.f] */
    /* JADX WARN: Type inference failed for: r14v11, types: [com.kakaopay.account.sdk.login.launcher.a] */
    /* JADX WARN: Type inference failed for: r14v9, types: [com.kakaopay.account.sdk.login.launcher.a] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(android.content.Context r11, java.lang.String r12, java.lang.String r13, kotlin.coroutines.Continuation<? super com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity> r14) {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2995f.M(android.content.Context, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean O(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getPackageInfo(P(), EnumC2825b.GCM_TAG_BITS_LENGTH).applicationInfo;
            if (applicationInfo != null) {
                return applicationInfo.enabled;
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public final Object Q(m mVar, String str, PaySceneType paySceneType, Continuation<? super Unit> continuation) throws Throwable {
        Object objE0 = e0(mVar, str, paySceneType, continuation);
        return objE0 == rx0.a.f() ? objE0 : Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayClientException */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object S(android.content.Context r19, p90.m r20, java.lang.String r21, java.lang.String r22, boolean r23, java.util.List<? extends com.kakao.sdk.auth.model.Prompt> r24, java.util.List<java.lang.String> r25, com.kakaopay.account.sdk.login.data.model.PaySceneType r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) throws java.lang.Throwable {
        /*
            r18 = this;
            r1 = r18
            r2 = r20
            r0 = r27
            boolean r3 = r0 instanceof ry0.C2995f.k
            if (r3 == 0) goto L1a
            r3 = r0
            n90.f$k r3 = (ry0.C2995f.k) r3
            int r4 = r3.G
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L1a
            int r4 = r4 - r5
            r3.G = r4
        L18:
            r12 = r3
            goto L20
        L1a:
            n90.f$k r3 = new n90.f$k
            r3.<init>(r0)
            goto L18
        L20:
            java.lang.Object r0 = r12.E
            java.lang.Object r13 = rx0.a.f()
            int r3 = r12.G
            r14 = 1
            if (r3 == 0) goto L4d
            if (r3 != r14) goto L45
            java.lang.Object r1 = r12.D
            p90.m r1 = (p90.m) r1
            java.lang.Object r2 = r12.C
            n90.f r2 = (ry0.C2995f) r2
            kotlin.ResultKt.b(r0)     // Catch: java.lang.Throwable -> L3e
            r17 = r2
            r2 = r1
            r1 = r17
            goto L8f
        L3e:
            r0 = move-exception
            r17 = r2
            r2 = r1
            r1 = r17
            goto L97
        L45:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4d:
            kotlin.ResultKt.b(r0)
            p90.m$f r0 = p90.m.f.b
            boolean r0 = kotlin.jvm.internal.Intrinsics.e(r2, r0)
            if (r0 != 0) goto L65
            p90.m$b r0 = p90.m.b.b
            boolean r0 = kotlin.jvm.internal.Intrinsics.e(r2, r0)
            if (r0 == 0) goto L61
            goto L65
        L61:
            r3 = 600000(0x927c0, double:2.964394E-318)
            goto L68
        L65:
            r3 = 60000(0xea60, double:2.9644E-319)
        L68:
            kotlin.Result$Companion r0 = kotlin.Result.D     // Catch: java.lang.Throwable -> L96
            n90.f$l r0 = new n90.f$l     // Catch: java.lang.Throwable -> L96
            r11 = 0
            r5 = r18
            r7 = r19
            r9 = r22
            r8 = r23
            r10 = r25
            r6 = r26
            r15 = r3
            r4 = r21
            r3 = r24
            r0.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L96
            r12.C = r1     // Catch: java.lang.Throwable -> L96
            r12.D = r2     // Catch: java.lang.Throwable -> L96
            r12.G = r14     // Catch: java.lang.Throwable -> L96
            r3 = r15
            java.lang.Object r0 = ry0.f1.c(r3, r0, r12)     // Catch: java.lang.Throwable -> L96
            if (r0 != r13) goto L8f
            return r13
        L8f:
            kotlin.Unit r0 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L96
            java.lang.Object r0 = kotlin.Result.b(r0)     // Catch: java.lang.Throwable -> L96
            goto La1
        L96:
            r0 = move-exception
        L97:
            kotlin.Result$Companion r3 = kotlin.Result.D
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.b(r0)
        La1:
            java.lang.Throwable r0 = kotlin.Result.e(r0)
            if (r0 == 0) goto Lc2
            boolean r3 = r0 instanceof kotlinx.coroutines.TimeoutCancellationException
            if (r3 == 0) goto Lc1
            n90.h r1 = r1.C()
            java.lang.String r2 = r2.getName()
            r1.b(r2)
            com.kakaopay.shared.error.exception.PayClientException r1 = new com.kakaopay.shared.error.exception.PayClientException
            r1.<init>(r0)
            java.lang.String r0 = "일시적인 오류가 발생 했어요.\n다시 시도 해주세요."
            r1.H(r0)
            throw r1
        Lc1:
            throw r0
        Lc2:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2995f.S(android.content.Context, p90.m, java.lang.String, java.lang.String, boolean, java.util.List, java.util.List, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object X(String str, String str2, String str3, Continuation<? super PayKakaoTokenEntity> continuation) {
        return y().m(str, str2, str3, continuation);
    }

    public final void Z() {
        w().d("");
    }

    public final Object a0(String str, m mVar, PaySceneType paySceneType, Continuation<? super List<String>> continuation) {
        return z().m(str, mVar, paySceneType, continuation);
    }

    public final Object c0(String str, PaySceneType paySceneType, Continuation<? super String> continuation) {
        return z().a(str, paySceneType, continuation);
    }

    public final Object d0(String str, m mVar, String str2, PaySceneType paySceneType, Continuation<? super String> continuation) {
        return z().g(str, mVar, str2, paySceneType, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayClientException */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e0(p90.m r12, java.lang.String r13, com.kakaopay.account.sdk.login.data.model.PaySceneType r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) throws java.lang.Throwable {
        /*
            r11 = this;
            boolean r0 = r15 instanceof ry0.C2995f.p
            if (r0 == 0) goto L13
            r0 = r15
            n90.f$p r0 = (ry0.C2995f.p) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            n90.f$p r0 = new n90.f$p
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r11 = r0.D
            r14 = r11
            com.kakaopay.account.sdk.login.data.model.PaySceneType r14 = (com.kakaopay.account.sdk.login.data.model.PaySceneType) r14
            java.lang.Object r11 = r0.C
            n90.f r11 = (ry0.C2995f) r11
            kotlin.ResultKt.b(r15)     // Catch: java.lang.Throwable -> L32
            goto L5f
        L32:
            r0 = move-exception
        L33:
            r12 = r0
            goto L77
        L35:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3d:
            kotlin.ResultKt.b(r15)
            kotlin.Result$Companion r15 = kotlin.Result.D     // Catch: java.lang.Throwable -> L73
            n90.f$q r4 = new n90.f$q     // Catch: java.lang.Throwable -> L73
            r10 = 0
            r7 = r11
            r5 = r11
            r6 = r12
            r9 = r13
            r8 = r14
            r4.<init>(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L6e
            r0.C = r5     // Catch: java.lang.Throwable -> L6e
            r0.D = r8     // Catch: java.lang.Throwable -> L6e
            r0.G = r3     // Catch: java.lang.Throwable -> L6e
            r11 = 60000(0xea60, double:2.9644E-319)
            java.lang.Object r15 = ry0.f1.c(r11, r4, r0)     // Catch: java.lang.Throwable -> L6e
            if (r15 != r1) goto L5d
            return r1
        L5d:
            r11 = r5
            r14 = r8
        L5f:
            kotlin.Result r15 = (kotlin.Result) r15     // Catch: java.lang.Throwable -> L32
            java.lang.Object r12 = r15.j()     // Catch: java.lang.Throwable -> L32
            kotlin.Result r12 = kotlin.Result.a(r12)     // Catch: java.lang.Throwable -> L32
            java.lang.Object r12 = kotlin.Result.b(r12)     // Catch: java.lang.Throwable -> L32
            goto L81
        L6e:
            r0 = move-exception
            r12 = r0
            r11 = r5
            r14 = r8
            goto L77
        L73:
            r0 = move-exception
            r5 = r11
            r8 = r14
            goto L33
        L77:
            kotlin.Result$Companion r13 = kotlin.Result.D
            java.lang.Object r12 = kotlin.ResultKt.a(r12)
            java.lang.Object r12 = kotlin.Result.b(r12)
        L81:
            java.lang.Throwable r12 = kotlin.Result.e(r12)
            if (r12 == 0) goto Laa
            boolean r13 = r12 instanceof kotlinx.coroutines.TimeoutCancellationException
            if (r13 == 0) goto La9
            n90.h r11 = r11.C()
            if (r14 == 0) goto L96
            java.lang.String r13 = r14.getName()
            goto L97
        L96:
            r13 = 0
        L97:
            if (r13 != 0) goto L9b
            java.lang.String r13 = ""
        L9b:
            r11.e(r13)
            com.kakaopay.shared.error.exception.PayClientException r11 = new com.kakaopay.shared.error.exception.PayClientException
            r11.<init>(r12)
            java.lang.String r12 = "일시적인 오류가 발생 했어요.\n다시 시도 해주세요."
            r11.H(r12)
            throw r11
        La9:
            throw r12
        Laa:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2995f.e0(p90.m, java.lang.String, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object i0(Continuation<? super Unit> continuation) {
        C2990a.a.b();
        Object objO = z().o(continuation);
        return objO == rx0.a.f() ? objO : Unit.a;
    }

    public final void j0() {
        y().j();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayKickOutException */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0188, code lost:
    
        if (y90.a.C0511a.b(r4, null, null, null, r8, 7, null) == r3) goto L110;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0122 A[Catch: all -> 0x013c, TRY_LEAVE, TryCatch #3 {all -> 0x013c, blocks: (B:88:0x0165, B:90:0x0175, B:67:0x0116, B:69:0x0122, B:77:0x013f), top: B:111:0x0116 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013f A[Catch: all -> 0x013c, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x013c, blocks: (B:88:0x0165, B:90:0x0175, B:67:0x0116, B:69:0x0122, B:77:0x013f), top: B:111:0x0116 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0175 A[Catch: all -> 0x013c, TRY_LEAVE, TryCatch #3 {all -> 0x013c, blocks: (B:88:0x0165, B:90:0x0175, B:67:0x0116, B:69:0x0122, B:77:0x013f), top: B:111:0x0116 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(boolean r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2995f.k(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void k0(boolean enableClientUserIdClear) {
        this.clientUserIdSetChecked = false;
        z().j();
        C2990a.a.b();
        if (!enableClientUserIdClear || El0.d.a.f() == f.TALK) {
            return;
        }
        m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
    
        if (r6.invoke(r5, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof ry0.C2995f.d
            if (r0 == 0) goto L13
            r0 = r7
            n90.f$d r0 = (ry0.C2995f.d) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            n90.f$d r0 = new n90.f$d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.b(r7)
            goto L65
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.C
            r6 = r5
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            kotlin.ResultKt.b(r7)
            goto L4f
        L3d:
            kotlin.ResultKt.b(r7)
            o90.a r5 = r5.w()
            r0.C = r6
            r0.F = r4
            java.lang.Object r7 = r5.h(r0)
            if (r7 != r1) goto L4f
            goto L64
        L4f:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r5 = r7.booleanValue()
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
            r7 = 0
            r0.C = r7
            r0.F = r3
            java.lang.Object r5 = r6.invoke(r5, r0)
            if (r5 != r1) goto L65
        L64:
            return r1
        L65:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2995f.l(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void m() {
        w().c();
    }

    public final void m0(boolean z) {
        this.clientUserIdSetChecked = z;
    }

    public final void n(String accessToken, Long accessTokenTime, String refreshToken, Long refreshTokenTime, boolean remove) {
        if (remove) {
            y().k(null);
            return;
        }
        PayKakaoTokenEntity payKakaoTokenEntityC = y().c();
        if (payKakaoTokenEntityC != null) {
            if (accessToken == null) {
                accessToken = payKakaoTokenEntityC.getAccessToken();
            }
            y().k(PayKakaoTokenEntity.c(payKakaoTokenEntityC, null, accessToken, refreshToken == null ? payKakaoTokenEntityC.getRefreshToken() : refreshToken, refreshTokenTime != null ? refreshTokenTime.longValue() : payKakaoTokenEntityC.getRefreshTokenExpiresAt(), accessTokenTime != null ? accessTokenTime.longValue() : payKakaoTokenEntityC.getExpiresAt(), null, null, false, 225, null));
        }
    }

    public final void n0(String str) {
        Intrinsics.j(str, "value");
        w().f(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayKickOutException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x023b, code lost:
    
        if (b0(r1, r2, null, r4, r15, 2, null) == r8) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02cb, code lost:
    
        if (r1.A(r10, r12, r13, r14, r15) == r8) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x014a, code lost:
    
        if (r1.B(r11, r14, r15) == r8) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x017b, code lost:
    
        if (r1.A(r11, r13, r10, r14, r15) == r8) goto L124;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043 A[PHI: r0 r10 r11 r12
      0x0043: PHI (r0v25 java.lang.Object) = (r0v24 java.lang.Object), (r0v3 java.lang.Object) binds: [B:91:0x0210, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x0043: PHI (r10v53 kotlin.jvm.internal.Ref$ObjectRef) = (r10v50 kotlin.jvm.internal.Ref$ObjectRef), (r10v59 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:91:0x0210, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x0043: PHI (r11v46 com.kakaopay.account.sdk.login.data.model.PaySceneType) = 
      (r11v43 com.kakaopay.account.sdk.login.data.model.PaySceneType)
      (r11v50 com.kakaopay.account.sdk.login.data.model.PaySceneType)
     binds: [B:91:0x0210, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x0043: PHI (r12v29 n90.f) = (r12v26 n90.f), (r12v31 n90.f) binds: [B:91:0x0210, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(java.lang.String r11, p90.m r12, java.lang.String r13, com.kakaopay.account.sdk.login.data.model.PaySceneType r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 752
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2995f.p(java.lang.String, p90.m, java.lang.String, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void p0() {
        C2990a.a.c();
        w().g();
    }

    public final String q() {
        return w().a();
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getClientUserIdSetChecked() {
        return this.clientUserIdSetChecked;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(java.lang.String r5, java.lang.String r6, kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.String>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof ry0.C2995f.C0444f
            if (r0 == 0) goto L13
            r0 = r7
            n90.f$f r0 = (ry0.C2995f.C0444f) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            n90.f$f r0 = new n90.f$f
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r4 = r7.j()
            return r4
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r7)
            y90.a r4 = r4.y()
            r0.E = r3
            java.lang.Object r4 = r4.q(r5, r6, r0)
            if (r4 != r1) goto L47
            return r1
        L47:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2995f.s(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String t() {
        return w().e();
    }

    public final String u() {
        return w().b();
    }

    public final String v() {
        PayTokenEntity accessToken;
        PayIndependenceTokenEntity payIndependenceTokenEntityH = z().h();
        if (payIndependenceTokenEntityH == null || (accessToken = payIndependenceTokenEntityH.getAccessToken()) == null) {
            return null;
        }
        return accessToken.getToken();
    }

    public final a w() {
        a aVar = this.payAuthInfo;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.B("payAuthInfo");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(boolean r5, boolean r6, kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof ry0.C2995f.g
            if (r0 == 0) goto L13
            r0 = r7
            n90.f$g r0 = (ry0.C2995f.g) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            n90.f$g r0 = new n90.f$g
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.C
            n90.f r4 = (ry0.C2995f) r4
            kotlin.ResultKt.b(r7)
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.b(r7)
            if (r5 == 0) goto L45
            r0.C = r4
            r0.F = r3
            java.lang.Object r5 = r4.k(r6, r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            y90.a r4 = r4.y()
            com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity r4 = r4.c()
            if (r4 == 0) goto L54
            java.lang.String r4 = r4.getAccessToken()
            goto L55
        L54:
            r4 = 0
        L55:
            if (r4 != 0) goto L59
            java.lang.String r4 = ""
        L59:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2995f.x(boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final y90.a y() {
        y90.a aVar = this.payKakaoTokenManager;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.B("payKakaoTokenManager");
        return null;
    }

    public final InterfaceC3343a z() {
        InterfaceC3343a interfaceC3343a = this.payTokenManager;
        if (interfaceC3343a != null) {
            return interfaceC3343a;
        }
        Intrinsics.B("payTokenManager");
        return null;
    }
}
