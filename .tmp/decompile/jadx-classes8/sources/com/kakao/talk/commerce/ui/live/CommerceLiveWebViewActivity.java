package com.kakao.talk.commerce.ui.live;

import L3.a;
import S2.L0;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.core.view.insets.ProtectionLayout;
import androidx.lifecycle.C;
import androidx.lifecycle.U;
import androidx.lifecycle.k0;
import androidx.lifecycle.l0;
import androidx.lifecycle.m0;
import androidx.lifecycle.s;
import com.kakao.talk.commerce.base.BaseCommerceWebView;
import com.kakao.talk.commerce.ui.live.CommerceLiveWebViewActivity;
import com.kakao.talk.util.IntentUtils;
import com.kakao.talk.util.i;
import com.kakao.talk.widget.CustomWebView;
import com.kakao.tv.sis.KakaoTVSis;
import com.kakao.tv.sis.event.FloatingEvent;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import n.H;
import n.r;
import ry0.AbstractC3052o;
import ry0.AbstractC3058u;
import ry0.C0710j;
import ry0.C3040c;
import ry0.C3042e;
import ry0.C3293b;
import ry0.EnumC3292a;
import ry0.M;
import ry0.O;
import ry0.PipInfoData;
import uy0.G;
import uy0.h;

/* JADX INFO: compiled from: CommerceLiveWebViewActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 L2\u00020\u0001:\u0001MB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u001f\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0017\u0010\nJ\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u0019\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001d\u0010\"\u001a\u0004\u0018\u00010\u001d8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010%\u001a\u0004\u0018\u00010\u001d8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010!R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010)R#\u00100\u001a\n ,*\u0004\u0018\u00010+0+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u001f\u001a\u0004\b.\u0010/R#\u00104\u001a\n ,*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u001f\u001a\u0004\b2\u00103R#\u00109\u001a\n ,*\u0004\u0018\u000105058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u001f\u001a\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\u001f\u001a\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020C8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bD\u0010\u001f\u001a\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006N"}, d2 = {"Lcom/kakao/talk/commerce/ui/live/CommerceLiveWebViewActivity;", "Lpp/o;", "<init>", "()V", "", "l6", "k6", "Landroid/content/Intent;", "intent", "t6", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Q4", "Landroid/view/View;", "contentView", "LS2/L0;", "insets", "C4", "(Landroid/view/View;LS2/L0;)LS2/L0;", "onRestart", "onNewIntent", "Z5", "Landroid/webkit/WebView;", "webView", "P5", "(Landroid/webkit/WebView;)V", "Landroid/view/ViewGroup;", "Z", "Lkotlin/Lazy;", "B5", "()Landroid/view/ViewGroup;", "commerceCommonErrorRefreshView", "V0", "C5", "commerceCommonNativeHeaderView", "Lvp/b;", "i1", "p6", "()Lvp/b;", "commerceLiveViewModel", "Landroid/widget/FrameLayout;", "kotlin.jvm.PlatformType", "x1", "q6", "()Landroid/widget/FrameLayout;", "fullScreenView", "y1", "r6", "()Landroid/view/View;", "parentView", "Landroidx/core/view/insets/ProtectionLayout;", "A1", "s6", "()Landroidx/core/view/insets/ProtectionLayout;", "protectionLayout", "", "B1", "Ljava/lang/String;", "billingReferer", "Lpp/e;", "C1", "F5", "()Lpp/e;", "webChromeClient", "Lpp/u;", "Q1", "G5", "()Lpp/u;", "webViewClient", "", "a5", "()I", "layoutRes", "V1", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class CommerceLiveWebViewActivity extends AbstractC3052o {

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int X1 = 8;

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    public String billingReferer;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public final Lazy commerceCommonErrorRefreshView = LazyKt__LazyJVMKt.b(new Function0() { // from class: vp.c
        public final Object invoke() {
            return CommerceLiveWebViewActivity.m6(this.C);
        }
    });

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public final Lazy commerceCommonNativeHeaderView = LazyKt__LazyJVMKt.b(new Function0() { // from class: vp.d
        public final Object invoke() {
            return CommerceLiveWebViewActivity.n6(this.C);
        }
    });

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public final Lazy commerceLiveViewModel = new k0(Reflection.c(C3293b.class), new e(this), new d(this), new f(null, this));

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public final Lazy fullScreenView = LazyKt__LazyJVMKt.b(new Function0() { // from class: vp.e
        public final Object invoke() {
            return CommerceLiveWebViewActivity.o6(this.C);
        }
    });

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public final Lazy parentView = LazyKt__LazyJVMKt.b(new Function0() { // from class: vp.f
        public final Object invoke() {
            return CommerceLiveWebViewActivity.u6(this.C);
        }
    });

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public final Lazy protectionLayout = LazyKt__LazyJVMKt.b(new Function0() { // from class: vp.g
        public final Object invoke() {
            return CommerceLiveWebViewActivity.v6(this.C);
        }
    });

    /* JADX INFO: renamed from: C1, reason: from kotlin metadata */
    public final Lazy webChromeClient = LazyKt__LazyJVMKt.b(new Function0() { // from class: vp.h
        public final Object invoke() {
            return CommerceLiveWebViewActivity.w6(this.C);
        }
    });

    /* JADX INFO: renamed from: Q1, reason: from kotlin metadata */
    public final Lazy webViewClient = LazyKt__LazyJVMKt.b(new Function0() { // from class: vp.i
        public final Object invoke() {
            return CommerceLiveWebViewActivity.x6(this.C);
        }
    });

    /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.live.CommerceLiveWebViewActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CommerceLiveWebViewActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/kakao/talk/commerce/ui/live/CommerceLiveWebViewActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "url", "", "extraInfoMap", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)Landroid/content/Intent;", "URL", "Ljava/lang/String;", "SHOPPING_LIVE_AGENT_STRING", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context, String url, Map<String, String> extraInfoMap) {
            Intrinsics.j(context, "context");
            Intrinsics.j(url, "url");
            Intent intent = new Intent(context, (Class<?>) CommerceLiveWebViewActivity.class);
            if (extraInfoMap != null) {
                IntentUtils.a(intent, extraInfoMap);
            }
            intent.putExtra("URL", url);
            return intent;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: CommerceLiveWebViewActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.live.CommerceLiveWebViewActivity$collectCommerceLiveViewModelEvent$1", f = "CommerceLiveWebViewActivity.kt", l = {164}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: compiled from: CommerceLiveWebViewActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a<T> implements h {
            public final /* synthetic */ CommerceLiveWebViewActivity C;

            /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.live.CommerceLiveWebViewActivity$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CommerceLiveWebViewActivity.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class C0247a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[EnumC3292a.values().length];
                    try {
                        iArr[EnumC3292a.EMIT_PIP_INFO.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    a = iArr;
                }
            }

            public a(CommerceLiveWebViewActivity commerceLiveWebViewActivity) {
                this.C = commerceLiveWebViewActivity;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Pair<? extends EnumC3292a, ? extends Object> pair, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                if (C0247a.a[((EnumC3292a) pair.g()).ordinal()] != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                Object objH = pair.h();
                PipInfoData pipInfoData = objH instanceof PipInfoData ? (PipInfoData) objH : null;
                if (pipInfoData == null) {
                    return Unit.a;
                }
                BaseCommerceWebView baseCommerceWebViewD5 = this.C.D5();
                if (baseCommerceWebViewD5 != null) {
                    String eventName = pipInfoData.getEventName();
                    String string = pipInfoData.getJsonPayload().toString();
                    Intrinsics.i(string, "toString(...)");
                    baseCommerceWebViewD5.d(eventName, string);
                }
                return Unit.a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommerceLiveWebViewActivity.this.new b(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                G<Pair<EnumC3292a, Object>> gE2 = CommerceLiveWebViewActivity.this.p6().e2();
                a aVar = new a(CommerceLiveWebViewActivity.this);
                this.C = 1;
                if (gE2.collect(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: CommerceLiveWebViewActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.live.CommerceLiveWebViewActivity$collectPipEventFlow$1", f = "CommerceLiveWebViewActivity.kt", l = {154}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: compiled from: CommerceLiveWebViewActivity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.commerce.ui.live.CommerceLiveWebViewActivity$collectPipEventFlow$1$1", f = "CommerceLiveWebViewActivity.kt", l = {155}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ CommerceLiveWebViewActivity D;

            /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.live.CommerceLiveWebViewActivity$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CommerceLiveWebViewActivity.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0248a<T> implements h {
                public final /* synthetic */ CommerceLiveWebViewActivity C;

                public C0248a(CommerceLiveWebViewActivity commerceLiveWebViewActivity) {
                    this.C = commerceLiveWebViewActivity;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(FloatingEvent floatingEvent, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                    this.C.p6().f2(floatingEvent);
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CommerceLiveWebViewActivity commerceLiveWebViewActivity, Continuation<? super a> continuation) {
                super(2, continuation);
                this.D = commerceLiveWebViewActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    uy0.g gVarE = KakaoTVSis.a.e();
                    C0248a c0248a = new C0248a(this.D);
                    this.C = 1;
                    if (gVarE.collect(c0248a, this) == objF) {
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

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommerceLiveWebViewActivity.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                CommerceLiveWebViewActivity commerceLiveWebViewActivity = CommerceLiveWebViewActivity.this;
                s.b bVar = s.b.STARTED;
                a aVar = new a(commerceLiveWebViewActivity, null);
                this.C = 1;
                if (U.b(commerceLiveWebViewActivity, bVar, aVar, this) == objF) {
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
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/l0$c;", "invoke", "()Landroidx/lifecycle/l0$c;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class d extends Lambda implements Function0<l0.c> {
        public final /* synthetic */ ComponentActivity C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ComponentActivity componentActivity) {
            super(0);
            this.C = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final l0.c m23invoke() {
            return this.C.getDefaultViewModelProviderFactory();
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
        public final m0 m24invoke() {
            return this.C.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "LL3/a;", "invoke", "()LL3/a;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class f extends Lambda implements Function0<a> {
        public final /* synthetic */ Function0 C;
        public final /* synthetic */ ComponentActivity D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.C = function0;
            this.D = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final a m25invoke() {
            a aVar;
            Function0 function0 = this.C;
            return (function0 == null || (aVar = (a) function0.invoke()) == null) ? this.D.getDefaultViewModelCreationExtras() : aVar;
        }
    }

    /* JADX INFO: compiled from: CommerceLiveWebViewActivity.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"com/kakao/talk/commerce/ui/live/CommerceLiveWebViewActivity$g", "Lpp/u;", "Landroid/webkit/WebView;", "webView", "", "url", "", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "view", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "getBaseUrlHost", "()Ljava/lang/String;", "Landroid/net/Uri;", "uri", "i", "(Landroid/net/Uri;)Z", "shouldLoadNative", "(Ljava/lang/String;)Z", "e", "()Landroid/webkit/WebView;", "activityWebView", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class g extends AbstractC3058u {
        public g(C3040c c3040c, ViewGroup viewGroup, ViewGroup viewGroup2) {
            super(c3040c, viewGroup, viewGroup2, null, 8, null);
        }

        @Override // ry0.AbstractC3058u
        public WebView e() {
            return CommerceLiveWebViewActivity.this.D5();
        }

        public String getBaseUrlHost() {
            return C0710j.e1;
        }

        @Override // ry0.AbstractC3058u
        public boolean i(Uri uri) {
            Intrinsics.j(uri, "uri");
            String host = uri.getHost();
            return (Intrinsics.e(host, C0710j.e1) || Intrinsics.e(host, C0710j.T) || Intrinsics.e(host, C0710j.R)) ? false : true;
        }

        @Override // ry0.AbstractC3058u
        public void onPageFinished(WebView webView, String url) {
            super.onPageFinished(webView, url);
            CommerceLiveWebViewActivity.this.p6().c2(url);
        }

        public boolean shouldLoadNative(String url) {
            return !i.f0.matcher(url).matches();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.kakao.talk.commerce.ui.live.CommerceLiveWebViewActivity] */
        public boolean shouldOverrideUrlLoading(WebView view, String url) throws NoWhenBranchMatchedException {
            if (view == null || url == null) {
                return super.shouldOverrideUrlLoading(view, url);
            }
            Uri uri = Uri.parse(url);
            if (Dr.c.c(uri)) {
                ?? r1 = CommerceLiveWebViewActivity.this;
                Intent intentK = Dr.c.k(uri, r1, r1.billingReferer != null ? wm.a.a.c(CommerceLiveWebViewActivity.this.billingReferer) : null);
                if (intentK != null) {
                    CommerceLiveWebViewActivity.this.startActivity(intentK);
                    return true;
                }
            }
            return super.shouldOverrideUrlLoading(view, url);
        }
    }

    private final void k6() {
        ry0.i.d(C.a(this), (CoroutineContext) null, (O) null, new b(null), 3, (Object) null);
    }

    private final void l6() {
        ry0.i.d(C.a(this), (CoroutineContext) null, (O) null, new c(null), 3, (Object) null);
    }

    public static final ViewGroup m6(CommerceLiveWebViewActivity commerceLiveWebViewActivity) {
        return (ViewGroup) commerceLiveWebViewActivity.findViewById(2131363507);
    }

    public static final ViewGroup n6(CommerceLiveWebViewActivity commerceLiveWebViewActivity) {
        return (ViewGroup) commerceLiveWebViewActivity.findViewById(2131365417);
    }

    public static final FrameLayout o6(CommerceLiveWebViewActivity commerceLiveWebViewActivity) {
        return (FrameLayout) commerceLiveWebViewActivity.findViewById(2131363993);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C3293b p6() {
        return (C3293b) this.commerceLiveViewModel.getValue();
    }

    private final FrameLayout q6() {
        return (FrameLayout) this.fullScreenView.getValue();
    }

    private final View r6() {
        return (View) this.parentView.getValue();
    }

    private final ProtectionLayout s6() {
        return (ProtectionLayout) this.protectionLayout.getValue();
    }

    private final void t6(Intent intent) {
        this.billingReferer = intent.getStringExtra("BillingReferer");
        X5(intent.getStringExtra("URL"));
        if (N20.c.g(getStartUrl(), new String[]{C0710j.e1, C0710j.y1})) {
            S5();
        } else {
            finish();
        }
    }

    public static final View u6(CommerceLiveWebViewActivity commerceLiveWebViewActivity) {
        return commerceLiveWebViewActivity.findViewById(2131366263);
    }

    public static final ProtectionLayout v6(CommerceLiveWebViewActivity commerceLiveWebViewActivity) {
        return commerceLiveWebViewActivity.findViewById(2131366051);
    }

    public static final C3042e w6(CommerceLiveWebViewActivity commerceLiveWebViewActivity) {
        return new C3042e(commerceLiveWebViewActivity.A5(), commerceLiveWebViewActivity, ((com.kakao.talk.activity.g) commerceLiveWebViewActivity).N, commerceLiveWebViewActivity.q6(), null, 16, null);
    }

    public static final g x6(CommerceLiveWebViewActivity commerceLiveWebViewActivity) {
        return commerceLiveWebViewActivity.new g(commerceLiveWebViewActivity.A5(), commerceLiveWebViewActivity.B5(), commerceLiveWebViewActivity.getCommerceCommonNativeHeaderView());
    }

    public static final void y6(CommerceLiveWebViewActivity commerceLiveWebViewActivity, String str) {
        if (iy0.s.J(str, "false", true)) {
            commerceLiveWebViewActivity.finish();
        }
    }

    @Override // ry0.AbstractC3052o
    public ViewGroup B5() {
        return (ViewGroup) this.commerceCommonErrorRefreshView.getValue();
    }

    public L0 C4(View contentView, L0 insets) {
        Intrinsics.j(contentView, "contentView");
        Intrinsics.j(insets, "insets");
        G2.b bVarA = S2.L0.a(insets);
        View viewR6 = r6();
        Intrinsics.i(viewR6, "<get-parentView>(...)");
        viewR6.setPadding(bVarA.a, bVarA.b, bVarA.c, bVarA.d);
        L0 l0 = L0.b;
        Intrinsics.i(l0, "with(...)");
        return l0;
    }

    @Override // ry0.AbstractC3052o
    /* JADX INFO: renamed from: C5 */
    public ViewGroup getCommerceCommonNativeHeaderView() {
        return (ViewGroup) this.commerceCommonNativeHeaderView.getValue();
    }

    @Override // ry0.AbstractC3052o
    public C3042e F5() {
        return (C3042e) this.webChromeClient.getValue();
    }

    @Override // ry0.AbstractC3052o
    public AbstractC3058u G5() {
        return (AbstractC3058u) this.webViewClient.getValue();
    }

    @Override // ry0.AbstractC3052o
    public void P5(WebView webView) {
        WebSettings settings;
        super.P5(webView);
        Y5("SHOPPINGLIVE");
        if (webView == null || (settings = webView.getSettings()) == null) {
            return;
        }
        settings.setMediaPlaybackRequiresUserGesture(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Q4() {
        H.a aVar = H.e;
        r.a(this, aVar.d(0, 0), H.a.b(aVar, 0, 0, (Function1) null, 4, (Object) null));
        getWindow().setNavigationBarContrastEnforced(false);
    }

    @Override // ry0.AbstractC3052o
    public void Z5() {
        CustomWebView customWebViewD5 = D5();
        if (customWebViewD5 == null || !customWebViewD5.canGoBack()) {
            CustomWebView customWebViewD52 = D5();
            if (customWebViewD52 != null) {
                customWebViewD52.evaluateJavascript("javascript:(function() {try { return window.webview.canCloseByBackBtn() } catch(e) { return false; }})()", new ValueCallback() { // from class: vp.j
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        CommerceLiveWebViewActivity.y6(this.a, (String) obj);
                    }
                });
                return;
            }
            return;
        }
        BaseCommerceWebView baseCommerceWebViewD5 = D5();
        if (baseCommerceWebViewD5 != null) {
            baseCommerceWebViewD5.goBack();
        }
    }

    public int a5() {
        return 2131558448;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ry0.AbstractC3052o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        l6();
        k6();
        Intent intent = getIntent();
        Intrinsics.i(intent, "getIntent(...)");
        t6(intent);
        ProtectionLayout protectionLayoutS6 = s6();
        Intrinsics.i(protectionLayoutS6, "<get-protectionLayout>(...)");
        S2.h.b(protectionLayoutS6, getStatusBarColor(), 0, 2, null);
    }

    public void onNewIntent(Intent intent) {
        Intrinsics.j(intent, "intent");
        super/*com.kakao.talk.activity.d*/.onNewIntent(intent);
        t6(intent);
    }

    public void onRestart() {
        super/*com.kakao.talk.activity.d*/.onRestart();
        C3293b c3293bP6 = p6();
        CustomWebView customWebViewD5 = D5();
        c3293bP6.c2(customWebViewD5 != null ? customWebViewD5.getUrl() : null);
    }
}
