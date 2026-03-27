package com.kakaopay.account.sdk.login.launcher;

import Y90.e;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.C;
import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenAuthEntity;
import com.kakaopay.account.sdk.login.launcher.PayAccountBridgeActivity;
import com.kakaopay.account.sdk.login.launcher.PayAccountBridgeRequest;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r.k;
import ry0.M;
import ry0.O;
import ry0.i;

/* JADX INFO: compiled from: PayAccountBridgeActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u0010\u0010\f\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\tR\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/kakaopay/account/sdk/login/launcher/PayAccountBridgeActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "", "l4", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStop", "onDestroy", "o4", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k4", "Lq/c;", "Landroid/content/Intent;", "C", "Lq/c;", "kakaoTermsWebViewLauncher", "", "D", "Z", "isResultHandledOrComing", "E", "a", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class PayAccountBridgeActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int F = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public q.c<Intent> kakaoTermsWebViewLauncher;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public boolean isResultHandledOrComing;

    /* JADX INFO: renamed from: com.kakaopay.account.sdk.login.launcher.PayAccountBridgeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PayAccountBridgeActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/kakaopay/account/sdk/login/launcher/PayAccountBridgeActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "scopes", "", "a", "(Landroid/content/Context;Ljava/lang/String;)V", "REQUEST_EXTRA_LAUNCH_TYPE", "Ljava/lang/String;", "REQUEST_EXTRA_KAKAO_AUTH_SCOPES", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Context context, String scopes) {
            Intrinsics.j(context, "context");
            Intent intent = new Intent(context, (Class<?>) PayAccountBridgeActivity.class);
            intent.putExtra("REQUEST_CODE", PayAccountBridgeRequest.KakaoTerms.C);
            intent.putExtra("REQUEST_EXTRA_KAKAO_AUTH_SCOPES", scopes);
            if (context instanceof Application) {
                intent.setFlags(Op.c.SECRET_CHAT_TYPE);
            }
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: PayAccountBridgeActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.launcher.PayAccountBridgeActivity$initLauncher$1$1", f = "PayAccountBridgeActivity.kt", l = {66, 72, 78, 81}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ ActivityResult D;
        public final /* synthetic */ PayAccountBridgeActivity E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ActivityResult activityResult, PayAccountBridgeActivity payAccountBridgeActivity, Continuation<? super b> continuation) {
            super(2, continuation);
            this.D = activityResult;
            this.E = payAccountBridgeActivity;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.D, this.E, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0081, code lost:
        
            if (r1.b(r8, r7) == r0) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x009d, code lost:
        
            if (r2.b(r8, r7) == r0) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
        
            if (r8.o4(r7) == r0) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00b3, code lost:
        
            if (r8.o4(r7) == r0) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00b5, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r7.C
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L22
                if (r1 == r5) goto L1d
                if (r1 == r4) goto L1d
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                goto L1d
            L15:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1d:
                kotlin.ResultKt.b(r8)
                goto Lb6
            L22:
                kotlin.ResultKt.b(r8)
                androidx.activity.result.ActivityResult r8 = r7.D
                int r8 = r8.b()
                r1 = -1
                if (r8 != r1) goto Lab
                androidx.activity.result.ActivityResult r8 = r7.D
                android.content.Intent r8 = r8.a()
                r1 = 0
                if (r8 == 0) goto L48
                com.kakaopay.account.sdk.login.launcher.PayAccountBridgeActivity r2 = r7.E
                Y90.c r2 = Y90.e.a(r2)
                com.kakaopay.account.sdk.login.launcher.PayAccountBridgeActivity r6 = r7.E
                java.lang.String r2 = r2.a(r6)
                java.lang.String r8 = r8.getStringExtra(r2)
                goto L49
            L48:
                r8 = r1
            L49:
                if (r8 == 0) goto La0
                int r2 = r8.length()
                if (r2 != 0) goto L52
                goto La0
            L52:
                android.net.Uri r8 = android.net.Uri.parse(r8)
                kotlin.jvm.internal.Intrinsics.g(r8)
                com.kakaopay.account.sdk.login.data.net.response.PayKakaoAuthResponse r8 = r90.a.a(r8)
                com.kakaopay.account.sdk.login.data.model.PayKakaoTokenAuthEntity r8 = u90.c.a(r8, r1)
                p90.i r1 = p90.j.a(r8)
                java.lang.String r2 = r8.getCode()
                int r2 = r2.length()
                if (r2 <= 0) goto L84
                com.kakaopay.account.sdk.login.launcher.a r1 = com.kakaopay.account.sdk.login.launcher.a.a
                kotlin.Result$Companion r2 = kotlin.Result.D
                java.lang.String r8 = r8.getCode()
                java.lang.Object r8 = kotlin.Result.b(r8)
                r7.C = r5
                java.lang.Object r7 = r1.b(r8, r7)
                if (r7 != r0) goto Lb6
                goto Lb5
            L84:
                com.kakaopay.account.sdk.login.launcher.a r2 = com.kakaopay.account.sdk.login.launcher.a.a
                kotlin.Result$Companion r3 = kotlin.Result.D
                if (r1 != 0) goto L8f
                p90.b r1 = new p90.b
                r1.<init>(r8)
            L8f:
                java.lang.Object r8 = kotlin.ResultKt.a(r1)
                java.lang.Object r8 = kotlin.Result.b(r8)
                r7.C = r4
                java.lang.Object r7 = r2.b(r8, r7)
                if (r7 != r0) goto Lb6
                goto Lb5
            La0:
                com.kakaopay.account.sdk.login.launcher.PayAccountBridgeActivity r8 = r7.E
                r7.C = r3
                java.lang.Object r7 = com.kakaopay.account.sdk.login.launcher.PayAccountBridgeActivity.i4(r8, r7)
                if (r7 != r0) goto Lb6
                goto Lb5
            Lab:
                com.kakaopay.account.sdk.login.launcher.PayAccountBridgeActivity r8 = r7.E
                r7.C = r2
                java.lang.Object r7 = com.kakaopay.account.sdk.login.launcher.PayAccountBridgeActivity.i4(r8, r7)
                if (r7 != r0) goto Lb6
            Lb5:
                return r0
            Lb6:
                kotlin.Unit r7 = kotlin.Unit.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.login.launcher.PayAccountBridgeActivity.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PayAccountBridgeActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.launcher.PayAccountBridgeActivity$onStop$1", f = "PayAccountBridgeActivity.kt", l = {43}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PayAccountBridgeActivity.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                PayAccountBridgeActivity payAccountBridgeActivity = PayAccountBridgeActivity.this;
                this.C = 1;
                if (payAccountBridgeActivity.o4(this) == objF) {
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

    private final void l4() {
        this.kakaoTermsWebViewLauncher = registerForActivityResult(new k(), new q.a() { // from class: x90.a
            public final void a(Object obj) {
                PayAccountBridgeActivity.m4(this.C, (ActivityResult) obj);
            }
        });
    }

    public static final void m4(final PayAccountBridgeActivity payAccountBridgeActivity, ActivityResult activityResult) {
        Intrinsics.j(activityResult, "it");
        payAccountBridgeActivity.isResultHandledOrComing = true;
        i.d(C.a(payAccountBridgeActivity), (CoroutineContext) null, (O) null, new b(activityResult, payAccountBridgeActivity, null), 3, (Object) null).p(new Function1() { // from class: x90.b
            public final Object invoke(Object obj) {
                return PayAccountBridgeActivity.n4(this.C, (Throwable) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit n4(PayAccountBridgeActivity payAccountBridgeActivity, Throwable th) {
        payAccountBridgeActivity.finish();
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void k4(Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        if (savedInstanceState == null) {
            PayAccountBridgeRequest payAccountBridgeRequest = (PayAccountBridgeRequest) D2.c.c(getIntent(), "REQUEST_CODE", PayAccountBridgeRequest.class);
            if (!Intrinsics.e(payAccountBridgeRequest, PayAccountBridgeRequest.KakaoTerms.C)) {
                if (payAccountBridgeRequest != null) {
                    throw new NoWhenBranchMatchedException();
                }
                finish();
            } else {
                Intent intentC = e.a(this).c(this, getIntent().getStringExtra("REQUEST_EXTRA_KAKAO_AUTH_SCOPES"));
                q.c<Intent> cVar = this.kakaoTermsWebViewLauncher;
                if (cVar == null) {
                    Intrinsics.B("kakaoTermsWebViewLauncher");
                    cVar = null;
                }
                cVar.b(intentC);
            }
        }
    }

    public final Object o4(Continuation<? super Unit> continuation) {
        a aVar = a.a;
        Result.Companion companion = Result.D;
        Object objB = aVar.b(Result.b(ResultKt.a(new p90.b(new PayKakaoTokenAuthEntity(null, null, null, null, null, 31, null)))), continuation);
        return objB == rx0.a.f() ? objB : Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onCreate(Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        a.a.c();
        l4();
        k4(savedInstanceState);
    }

    public void onDestroy() {
        super.onDestroy();
        a.a.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onStop() {
        super.onStop();
        if (!isFinishing() || this.isResultHandledOrComing) {
            return;
        }
        this.isResultHandledOrComing = true;
        i.d(C.a(this), (CoroutineContext) null, (O) null, new c(null), 3, (Object) null);
    }
}
