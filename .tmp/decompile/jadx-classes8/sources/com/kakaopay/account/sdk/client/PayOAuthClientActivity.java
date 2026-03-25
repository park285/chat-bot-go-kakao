package com.kakaopay.account.sdk.client;

import Cy0.x;
import Ll0.c;
import S2.w0;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.q;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.C;
import androidx.lifecycle.U;
import androidx.lifecycle.k0;
import androidx.lifecycle.l0;
import androidx.lifecycle.m0;
import androidx.lifecycle.s;
import com.kakao.sdk.auth.model.OAuthToken;
import com.kakao.sdk.auth.model.Prompt;
import com.kakao.sdk.common.model.AuthError;
import com.kakao.sdk.common.model.AuthErrorCause;
import com.kakaopay.account.policy.presentation.PayPolicyActivityV2;
import com.kakaopay.account.sameci.PaySameCiActivity;
import com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingActivity;
import com.kakaopay.account.sdk.client.PayOAuthClientActivity;
import com.kakaopay.account.sdk.client.c;
import com.kakaopay.account.sdk.client.kakao.PayKakaoAuthorizeType;
import com.kakaopay.account.sdk.client.kakao.PayKakaoLoginType;
import com.kakaopay.account.sdk.client.pay.PayOAuthLoginType;
import com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity;
import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenAuthEntity;
import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity;
import com.kakaopay.account.sdk.login.data.model.PaySceneType;
import com.kakaopay.auth.PayAuthActivity;
import com.kakaopay.shared.error.exception.PayException;
import com.kakaopay.shared.error.exception.PayOAuthClientException;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import p90.j;
import r.k;
import ry0.M;
import ry0.O;
import ry0.i;
import uy0.g;
import uy0.h;

/* JADX INFO: compiled from: PayOAuthClientActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 [2\u00020\u00012\u00020\u0002:\u0002\\]B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J!\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00052\u0006\u0010$\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u000fH\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00052\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020\u00052\b\u00102\u001a\u0004\u0018\u000101H\u0014¢\u0006\u0004\b3\u00104JF\u0010=\u001a\u00020\u0005*\u00020\u00012\u0012\u00107\u001a\n\u0012\u0006\b\u0001\u0012\u00020605\"\u0002062\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u0005082\b\u0010<\u001a\u0004\u0018\u00010;H\u0096\u0001¢\u0006\u0004\b=\u0010>JF\u0010=\u001a\u00020\u0005*\u00020?2\u0012\u00107\u001a\n\u0012\u0006\b\u0001\u0012\u00020605\"\u0002062\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u0005082\b\u0010<\u001a\u0004\u0018\u00010;H\u0096\u0001¢\u0006\u0004\b=\u0010@R\u001b\u0010F\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010C\u001a\u0004\bI\u0010JR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020M0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020M0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010OR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020M0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010OR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020M0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010OR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020M0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010OR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020M0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010O¨\u0006^"}, d2 = {"Lcom/kakaopay/account/sdk/client/PayOAuthClientActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "LLl0/c;", "<init>", "()V", "", "J4", "R4", "Lcom/kakaopay/account/sdk/client/c$b;", "auth", "g5", "(Lcom/kakaopay/account/sdk/client/c$b;)V", "W4", "", "requiredNewLogin", "", "scopes", "T4", "(ZLjava/lang/String;)V", "Lcom/kakaopay/account/sdk/client/c$i;", "event", "Y4", "(Lcom/kakaopay/account/sdk/client/c$i;)V", "Lcom/kakaopay/account/sdk/client/c$k;", "a5", "(Lcom/kakaopay/account/sdk/client/c$k;)V", "Lcom/kakaopay/account/sdk/client/c$a;", "G4", "(Lcom/kakaopay/account/sdk/client/c$a;)V", "Lcom/kakaopay/account/sdk/client/c$m;", "e5", "(Lcom/kakaopay/account/sdk/client/c$m;)V", "Lcom/kakaopay/account/sdk/client/c$l;", "c5", "(Lcom/kakaopay/account/sdk/client/c$l;)V", "Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "token", "O4", "(Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;)V", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "N4", "(Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;)V", "code", "L4", "(Ljava/lang/String;)V", "", "throwable", "M4", "(Ljava/lang/Throwable;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "LIl0/a;", "payCoroutines", "Lkotlin/Function1;", "Lcom/kakaopay/shared/error/exception/PayException;", "onDialogDismissAction", "LLl0/f;", "exceptionViewData", "observePayCoroutinesException", "(Landroidx/appcompat/app/AppCompatActivity;[LIl0/a;Lkotlin/jvm/functions/Function1;LLl0/f;)V", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;[LIl0/a;Lkotlin/jvm/functions/Function1;LLl0/f;)V", "Lv90/c;", "D", "Lkotlin/Lazy;", "P4", "()Lv90/c;", "component", "Lcom/kakaopay/account/sdk/client/b;", "E", "Q4", "()Lcom/kakaopay/account/sdk/client/b;", "viewModel", "Lq/c;", "Landroid/content/Intent;", "F", "Lq/c;", "kakaoTermsLauncher", "G", "authLauncher", "H", "signUpLauncher", "I", "signInLauncher", "J", "sameCiLauncher", "K", "accountSwitchingCiLauncher", "L", "a", "b", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class PayOAuthClientActivity extends AppCompatActivity implements Ll0.c {

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int M = 8;
    public final /* synthetic */ Ll0.c C = Ll0.e.a.a();

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Lazy component = LazyKt__LazyJVMKt.b(new Function0() { // from class: c90.l
        public final Object invoke() {
            return PayOAuthClientActivity.K4();
        }
    });

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final Lazy viewModel = new k0(Reflection.c(com.kakaopay.account.sdk.client.b.class), new e(this), new Function0() { // from class: c90.m
        public final Object invoke() {
            return PayOAuthClientActivity.h5(this.C);
        }
    }, new f(null, this));

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final q.c<Intent> kakaoTermsLauncher = registerForActivityResult(new k(), new q.a() { // from class: c90.n
        public final void a(Object obj) {
            PayOAuthClientActivity.Z4(this.C, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final q.c<Intent> authLauncher = registerForActivityResult(new k(), new q.a() { // from class: c90.o
        public final void a(Object obj) {
            PayOAuthClientActivity.I4(this.C, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final q.c<Intent> signUpLauncher = registerForActivityResult(new k(), new q.a() { // from class: c90.p
        public final void a(Object obj) {
            PayOAuthClientActivity.f5(this.C, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final q.c<Intent> signInLauncher = registerForActivityResult(new k(), new q.a() { // from class: c90.q
        public final void a(Object obj) {
            PayOAuthClientActivity.d5(this.C, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final q.c<Intent> sameCiLauncher = registerForActivityResult(new k(), new q.a() { // from class: c90.r
        public final void a(Object obj) {
            PayOAuthClientActivity.b5(this.C, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final q.c<Intent> accountSwitchingCiLauncher = registerForActivityResult(new k(), new q.a() { // from class: c90.s
        public final void a(Object obj) {
            PayOAuthClientActivity.H4(this.C, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: com.kakaopay.account.sdk.client.PayOAuthClientActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PayOAuthClientActivity.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001aR\u0014\u0010 \u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b \u0010\u001aR\u0014\u0010!\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u0014\u0010\"\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\"\u0010\u001aR\u0014\u0010#\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b#\u0010\u001aR\u0014\u0010$\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b$\u0010\u001aR\u0014\u0010%\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b%\u0010\u001aR\u0014\u0010&\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b&\u0010\u001a¨\u0006'"}, d2 = {"Lcom/kakaopay/account/sdk/client/PayOAuthClientActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType;", "payLoginType", "Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "sceneType", "", "xVersion", "Landroid/content/Intent;", "c", "(Landroid/content/Context;Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Ljava/lang/String;)Landroid/content/Intent;", "Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType;", "kakaoLoginType", "scopes", "prompt", "b", "(Landroid/content/Context;Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "", "requiredTerms", "a", "(Landroid/content/Context;ZLjava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "REQUEST_TYPE", "Ljava/lang/String;", "REQUEST_TRANSACTION_ID", "REQUEST_PAY_LOGIN_TYPE", "REQUEST_SCENE_TYPE", "REQUEST_TOKEN_API_VERSION", "REQUEST_KAKAO_LOGIN_TYPE", "REQUEST_AUTHORIZE_IS_REQUIRED_TERMS", "REQUEST_PROMPT", "REQUEST_SCOPES", "RESPONSE_AUTHORIZE_CODE", "RESPONSE_PAY_TOKEN", "RESPONSE_KAKAO_TOKEN", "RESPONSE_ERROR", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context, boolean requiredTerms, String prompt, String scopes) {
            Intrinsics.j(context, "context");
            Intent intent = new Intent(context, (Class<?>) PayOAuthClientActivity.class);
            intent.putExtra("REQUEST_TYPE", b.AUTHORIZE);
            intent.putExtra("REQUEST_AUTHORIZE_IS_REQUIRED_TERMS", requiredTerms);
            intent.putExtra("REQUEST_PROMPT", prompt);
            intent.putExtra("REQUEST_SCOPES", scopes);
            return intent;
        }

        public final Intent b(Context context, PayKakaoLoginType kakaoLoginType, String scopes, String prompt) {
            Intrinsics.j(context, "context");
            Intrinsics.j(kakaoLoginType, "kakaoLoginType");
            Intent intent = new Intent(context, (Class<?>) PayOAuthClientActivity.class);
            intent.putExtra("REQUEST_TYPE", b.KAKAO_LOGIN);
            intent.putExtra("REQUEST_KAKAO_LOGIN_TYPE", kakaoLoginType);
            intent.putExtra("REQUEST_PROMPT", prompt);
            intent.putExtra("REQUEST_SCOPES", scopes);
            return intent;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Intent c(Context context, PayOAuthLoginType payLoginType, PaySceneType sceneType, String xVersion) throws NoWhenBranchMatchedException {
            Parcelable restApi;
            Intrinsics.j(context, "context");
            Intrinsics.j(payLoginType, "payLoginType");
            Intrinsics.j(xVersion, "xVersion");
            Parcelable parcelable = null;
            if (!Intrinsics.e(payLoginType, PayOAuthLoginType.Auth.C)) {
                if (payLoginType instanceof PayOAuthLoginType.KakaoAccount) {
                    restApi = new PayKakaoLoginType.KakaoAccount(((PayOAuthLoginType.KakaoAccount) payLoginType).getRequireNewLogin(), null, 2, null);
                } else if (payLoginType instanceof PayOAuthLoginType.KakaoTalk) {
                    parcelable = PayKakaoLoginType.KakaoTalk.C;
                } else {
                    if (!(payLoginType instanceof PayOAuthLoginType.RestAPI)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    restApi = new PayKakaoLoginType.RestApi(PayKakaoAuthorizeType.Default.C, null);
                }
                parcelable = restApi;
            }
            Intent intent = new Intent(context, (Class<?>) PayOAuthClientActivity.class);
            intent.putExtra("REQUEST_TYPE", b.PAY_LOGIN);
            intent.putExtra("REQUEST_PAY_LOGIN_TYPE", payLoginType);
            intent.putExtra("REQUEST_KAKAO_LOGIN_TYPE", parcelable);
            intent.putExtra("REQUEST_SCENE_TYPE", sceneType);
            intent.putExtra("REQUEST_TOKEN_API_VERSION", xVersion);
            return intent;
        }

        public Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: PayOAuthClientActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakaopay/account/sdk/client/PayOAuthClientActivity$b;", "", "<init>", "(Ljava/lang/String;I)V", "PAY_LOGIN", "KAKAO_LOGIN", "AUTHORIZE", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b PAY_LOGIN = new b("PAY_LOGIN", 0);
        public static final b KAKAO_LOGIN = new b("KAKAO_LOGIN", 1);
        public static final b AUTHORIZE = new b("AUTHORIZE", 2);

        private static final /* synthetic */ b[] $values() {
            return new b[]{PAY_LOGIN, KAKAO_LOGIN, AUTHORIZE};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a = new int[b.values().length];
    }

    /* JADX INFO: compiled from: PayOAuthClientActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.PayOAuthClientActivity$collectEvent$1", f = "PayOAuthClientActivity.kt", l = {220}, m = "invokeSuspend")
    public static final class d extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: compiled from: PayOAuthClientActivity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sdk.client.PayOAuthClientActivity$collectEvent$1$1", f = "PayOAuthClientActivity.kt", l = {221}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ PayOAuthClientActivity D;

            /* JADX INFO: renamed from: com.kakaopay.account.sdk.client.PayOAuthClientActivity$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PayOAuthClientActivity.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0339a<T> implements h {
                public final /* synthetic */ PayOAuthClientActivity C;

                public C0339a(PayOAuthClientActivity payOAuthClientActivity) {
                    this.C = payOAuthClientActivity;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(com.kakaopay.account.sdk.client.c cVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                    if (cVar instanceof c.h) {
                        this.C.W4();
                    } else if (cVar instanceof c.KakaoAccountLogin) {
                        c.KakaoAccountLogin kakaoAccountLogin = (c.KakaoAccountLogin) cVar;
                        this.C.T4(kakaoAccountLogin.getRequireNewLogin(), kakaoAccountLogin.getScopes());
                    } else if (cVar instanceof c.Auth) {
                        this.C.g5((c.Auth) cVar);
                    } else if (cVar instanceof c.KakaoTerms) {
                        this.C.Y4((c.KakaoTerms) cVar);
                    } else if (cVar instanceof c.SameCi) {
                        this.C.a5((c.SameCi) cVar);
                    } else if (cVar instanceof c.AccountSwitching) {
                        this.C.G4((c.AccountSwitching) cVar);
                    } else if (cVar instanceof c.SignUp) {
                        this.C.e5((c.SignUp) cVar);
                    } else if (cVar instanceof c.SignIn) {
                        this.C.c5((c.SignIn) cVar);
                    } else if (cVar instanceof c.Cancel) {
                        this.C.M4(((c.Cancel) cVar).getThrowable());
                    } else if (Intrinsics.e(cVar, c.e.a)) {
                        this.C.M4(new PayOAuthClientException.NeedToLoginPrompt());
                    } else if (cVar instanceof c.PayLoginCompleted) {
                        this.C.O4(((c.PayLoginCompleted) cVar).getToken());
                    } else if (cVar instanceof c.KakaoLoginCompleted) {
                        this.C.N4(((c.KakaoLoginCompleted) cVar).getToken());
                    } else {
                        if (!(cVar instanceof c.AuthorizeCodeCompleted)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.C.L4(((c.AuthorizeCodeCompleted) cVar).getCode());
                    }
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PayOAuthClientActivity payOAuthClientActivity, Continuation<? super a> continuation) {
                super(2, continuation);
                this.D = payOAuthClientActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    g<com.kakaopay.account.sdk.client.c> gVarB = this.D.Q4().b();
                    C0339a c0339a = new C0339a(this.D);
                    this.C = 1;
                    if (gVarB.collect(c0339a, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.a;
            }

            public final Object invoke(M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PayOAuthClientActivity.this.new d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                PayOAuthClientActivity payOAuthClientActivity = PayOAuthClientActivity.this;
                s.b bVar = s.b.STARTED;
                a aVar = new a(payOAuthClientActivity, null);
                this.C = 1;
                if (U.b(payOAuthClientActivity, bVar, aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/m0;", "invoke", "()Landroidx/lifecycle/m0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class e extends Lambda implements Function0<m0> {
        public final /* synthetic */ ComponentActivity C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ComponentActivity componentActivity) {
            super(0);
            this.C = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final m0 m57invoke() {
            return this.C.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "LL3/a;", "invoke", "()LL3/a;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class f extends Lambda implements Function0<L3.a> {
        public final /* synthetic */ Function0 C;
        public final /* synthetic */ ComponentActivity D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.C = function0;
            this.D = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final L3.a m58invoke() {
            L3.a aVar;
            Function0 function0 = this.C;
            return (function0 == null || (aVar = (L3.a) function0.invoke()) == null) ? this.D.getDefaultViewModelCreationExtras() : aVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void H4(PayOAuthClientActivity payOAuthClientActivity, ActivityResult activityResult) {
        String stringExtra;
        String str;
        Intrinsics.j(activityResult, "it");
        Intent intentA = activityResult.a();
        if (activityResult.b() != -1) {
            payOAuthClientActivity.setResult(0);
            payOAuthClientActivity.finish();
            return;
        }
        String stringExtra2 = intentA != null ? intentA.getStringExtra("ACCOUNT_SWITCHING_RESPONSE_COMPLETE_TYPE") : null;
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        int iHashCode = stringExtra2.hashCode();
        if (iHashCode != -1153875454) {
            if (iHashCode != -1078684860) {
                if (iHashCode == 828094109 && stringExtra2.equals("ACCOUNT_SWITCHING_DEACTIVATE_EXIST_ACCOUNT")) {
                    stringExtra = intentA != null ? intentA.getStringExtra("ACCOUNT_SWITCHING_RESPONSE_TOKEN_TRANSACTION_ID") : null;
                    str = stringExtra != null ? stringExtra : "";
                    if (StringsKt__StringsKt.z0(str)) {
                        payOAuthClientActivity.M4(new PayOAuthClientException.UnavailableCondition());
                        return;
                    } else {
                        payOAuthClientActivity.Q4().M2(str);
                        return;
                    }
                }
            } else if (stringExtra2.equals("ACCOUNT_SWITCHING_CURRENT_ACCOUNT")) {
                stringExtra = intentA != null ? intentA.getStringExtra("ACCOUNT_SWITCHING_RESPONSE_TOKEN_TRANSACTION_ID") : null;
                str = stringExtra != null ? stringExtra : "";
                if (StringsKt__StringsKt.z0(str)) {
                    payOAuthClientActivity.M4(new PayOAuthClientException.UnavailableCondition());
                    return;
                } else {
                    payOAuthClientActivity.Q4().G2(str);
                    return;
                }
            }
        } else if (stringExtra2.equals("ACCOUNT_SWITCHING_EXIST_ACCOUNT")) {
            payOAuthClientActivity.M4(new PayOAuthClientException.NeedToLoginPrompt());
            return;
        }
        payOAuthClientActivity.setResult(0);
        payOAuthClientActivity.finish();
    }

    public static final void I4(PayOAuthClientActivity payOAuthClientActivity, ActivityResult activityResult) {
        Intrinsics.j(activityResult, "it");
        if (activityResult.b() == -1) {
            payOAuthClientActivity.Q4().H2();
        } else {
            payOAuthClientActivity.M4(new PayOAuthClientException.AuthPlatformUnCompleted());
        }
    }

    public static final v90.c K4() {
        return a.INSTANCE.a().k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit S4(PayOAuthClientActivity payOAuthClientActivity, PayException payException) {
        Intrinsics.j(payException, "it");
        payOAuthClientActivity.finish();
        return Unit.a;
    }

    public static final Unit U4(PayOAuthClientActivity payOAuthClientActivity, OAuthToken oAuthToken, Throwable th) {
        if (oAuthToken != null) {
            payOAuthClientActivity.N4(h90.b.a(oAuthToken));
        } else if (th != null) {
            payOAuthClientActivity.M4(th);
        }
        return Unit.a;
    }

    public static final Unit V4(PayOAuthClientActivity payOAuthClientActivity, OAuthToken oAuthToken, Throwable th) {
        if (oAuthToken != null) {
            payOAuthClientActivity.Q4().I2(h90.b.a(oAuthToken));
        } else if (th != null) {
            payOAuthClientActivity.M4(th);
        }
        return Unit.a;
    }

    public static final Unit X4(PayOAuthClientActivity payOAuthClientActivity, OAuthToken oAuthToken, Throwable th) {
        if (oAuthToken != null) {
            payOAuthClientActivity.Q4().I2(h90.b.a(oAuthToken));
        } else if (th != null) {
            if ((th instanceof AuthError) && ((AuthError) th).f() == AuthErrorCause.Unknown) {
                payOAuthClientActivity.T4(false, null);
            } else {
                payOAuthClientActivity.M4(th);
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void Z4(PayOAuthClientActivity payOAuthClientActivity, ActivityResult activityResult) {
        Intrinsics.j(activityResult, "it");
        if (activityResult.b() != -1) {
            payOAuthClientActivity.M4(new p90.b(new PayKakaoTokenAuthEntity(null, null, null, null, null, 31, null)));
            return;
        }
        Intent intentA = activityResult.a();
        String stringExtra = intentA != null ? intentA.getStringExtra(Y90.e.a(payOAuthClientActivity).a(payOAuthClientActivity)) : null;
        if (stringExtra == null || stringExtra.length() == 0) {
            return;
        }
        PayKakaoTokenAuthEntity payKakaoTokenAuthEntityA = u90.c.a(r90.a.a(Uri.parse(stringExtra)), null);
        Throwable thA = j.a(payKakaoTokenAuthEntityA);
        if (thA == null && payKakaoTokenAuthEntityA.getCode().length() > 0) {
            payOAuthClientActivity.Q4().L2(payKakaoTokenAuthEntityA.getCode());
            return;
        }
        if (thA == null) {
            thA = new p90.b(payKakaoTokenAuthEntityA);
        }
        payOAuthClientActivity.M4(thA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b5(PayOAuthClientActivity payOAuthClientActivity, ActivityResult activityResult) {
        Intrinsics.j(activityResult, "it");
        if (activityResult.b() != -1) {
            payOAuthClientActivity.finish();
            return;
        }
        Intent intentA = activityResult.a();
        String stringExtra = intentA != null ? intentA.getStringExtra("token_transaction_id") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        payOAuthClientActivity.Q4().M2(stringExtra);
    }

    public static final void d5(PayOAuthClientActivity payOAuthClientActivity, ActivityResult activityResult) {
        Intrinsics.j(activityResult, "it");
        if (activityResult.b() == -1) {
            payOAuthClientActivity.Q4().N2();
        } else {
            payOAuthClientActivity.M4(new PayOAuthClientException.PolicyUnCompleted());
        }
    }

    public static final void f5(PayOAuthClientActivity payOAuthClientActivity, ActivityResult activityResult) {
        Intrinsics.j(activityResult, "it");
        if (activityResult.b() == -1) {
            payOAuthClientActivity.Q4().O2();
        } else {
            payOAuthClientActivity.M4(new PayOAuthClientException.PolicyUnCompleted());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final l0.c h5(PayOAuthClientActivity payOAuthClientActivity) {
        return new x(payOAuthClientActivity.P4().g(), payOAuthClientActivity.P4().c(), payOAuthClientActivity.P4().j(), payOAuthClientActivity.P4().h(), payOAuthClientActivity, payOAuthClientActivity.getIntent().getExtras());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G4(c.AccountSwitching event) {
        this.accountSwitchingCiLauncher.b(PayAccountSwitchingActivity.INSTANCE.a(this, event.getTokenTransactionId()));
    }

    public final void J4() {
        i.d(C.a(this), (CoroutineContext) null, (O) null, new d(null), 3, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L4(String code) {
        Intent intent = new Intent();
        intent.putExtra("RESPONSE_AUTHORIZE_CODE", code);
        Unit unit = Unit.a;
        setResult(-1, intent);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M4(Throwable throwable) {
        Intent intent = new Intent();
        intent.putExtra("RESPONSE_ERROR", throwable);
        Unit unit = Unit.a;
        setResult(0, intent);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N4(PayKakaoTokenEntity token) {
        Intent intent = new Intent();
        intent.putExtra("RESPONSE_KAKAO_TOKEN", token);
        Unit unit = Unit.a;
        setResult(-1, intent);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O4(PayIndependenceTokenEntity token) {
        Intent intent = new Intent();
        intent.putExtra("RESPONSE_PAY_TOKEN", token);
        Unit unit = Unit.a;
        setResult(-1, intent);
        finish();
    }

    public final v90.c P4() {
        return (v90.c) this.component.getValue();
    }

    public final com.kakaopay.account.sdk.client.b Q4() {
        return (com.kakaopay.account.sdk.client.b) this.viewModel.getValue();
    }

    public final void R4() {
        c.a.c(this, this, new Il0.a[]{Q4()}, new Function1() { // from class: c90.h
            public final Object invoke(Object obj) {
                return PayOAuthClientActivity.S4(this.C, (PayException) obj);
            }
        }, (Ll0.f) null, 4, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T4(boolean requiredNewLogin, String scopes) {
        if (scopes != null) {
            com.kakao.sdk.user.a.i(com.kakao.sdk.user.a.d.a(), this, StringsKt__StringsKt.h1(scopes, new String[]{","}, false, 0, 6, (Object) null), (String) null, new Function2() { // from class: c90.i
                public final Object invoke(Object obj, Object obj2) {
                    return PayOAuthClientActivity.U4(this.C, (OAuthToken) obj, (Throwable) obj2);
                }
            }, 4, (Object) null);
        } else {
            com.kakao.sdk.user.a.e(com.kakao.sdk.user.a.d.a(), this, requiredNewLogin ? kotlin.collections.i.listOf(Prompt.LOGIN) : null, (String) null, (String) null, (List) null, (List) null, new Function2() { // from class: c90.j
                public final Object invoke(Object obj, Object obj2) {
                    return PayOAuthClientActivity.V4(this.C, (OAuthToken) obj, (Throwable) obj2);
                }
            }, 60, (Object) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W4() {
        com.kakao.sdk.user.a.g(com.kakao.sdk.user.a.d.a(), this, 0, (String) null, (List) null, (List) null, new Function2() { // from class: c90.k
            public final Object invoke(Object obj, Object obj2) {
                return PayOAuthClientActivity.X4(this.C, (OAuthToken) obj, (Throwable) obj2);
            }
        }, 30, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y4(c.KakaoTerms event) {
        this.kakaoTermsLauncher.b(Y90.e.a(this).c(this, event.getScopes()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a5(c.SameCi event) {
        this.sameCiLauncher.b(PaySameCiActivity.Companion.b(PaySameCiActivity.INSTANCE, this, event.getTokenTransactionId(), PayAuthActivity.a.f(PayAuthActivity.X, this, "", (String) null, (String) null, (String) null, false, 0L, false, false, false, 1020, (Object) null), false, 8, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c5(c.SignIn event) {
        this.signInLauncher.b(PayPolicyActivityV2.M.d(this, event.getPolicyTransactionId(), event.getTokenTransactionId(), false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e5(c.SignUp event) {
        this.signUpLauncher.b(PayPolicyActivityV2.M.d(this, event.getPolicyTransactionId(), event.getTokenTransactionId(), false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g5(c.Auth auth) {
        this.authLauncher.b(PayAuthActivity.a.f(PayAuthActivity.X, this, auth.getAuthTransactionId(), (String) null, (String) null, auth.getTokenTransactionId(), false, 0L, false, false, false, 748, (Object) null));
    }

    public void observePayCoroutinesException(AppCompatActivity appCompatActivity, Il0.a[] aVarArr, Function1<? super PayException, Unit> function1, Ll0.f fVar) {
        Intrinsics.j(appCompatActivity, "<this>");
        Intrinsics.j(aVarArr, "payCoroutines");
        Intrinsics.j(function1, "onDialogDismissAction");
        this.C.observePayCoroutinesException(appCompatActivity, aVarArr, function1, fVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        w0.b(getWindow(), false);
        o.e.b(this, (q) null, Cy0.a.a.c(), 1, (Object) null);
        if (savedInstanceState == null) {
            b bVar = (b) D2.c.d(getIntent(), "REQUEST_TYPE", b.class);
            if ((bVar == null ? -1 : c.a[bVar.ordinal()]) == -1) {
                M4(new PayOAuthClientException.UnavailableCondition());
            } else {
                Q4().U2(bVar);
            }
        }
        J4();
        R4();
    }

    public void observePayCoroutinesException(Fragment fragment, Il0.a[] aVarArr, Function1<? super PayException, Unit> function1, Ll0.f fVar) {
        Intrinsics.j(fragment, "<this>");
        Intrinsics.j(aVarArr, "payCoroutines");
        Intrinsics.j(function1, "onDialogDismissAction");
        this.C.observePayCoroutinesException(fragment, aVarArr, function1, fVar);
    }
}
