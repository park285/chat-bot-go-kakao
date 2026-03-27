package com.kakao.talk.commerce.ui.gift;

import IZ.B1;
import IZ.e1;
import IZ.n1;
import N20.d;
import Sz0.t;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.activity.result.ActivityResult;
import androidx.lifecycle.C;
import com.kakao.talk.activity.chatroom.linkify.data.ExperimentView;
import com.kakao.talk.commerce.base.BaseCommerceWebView;
import com.kakao.talk.commerce.ui.gift.BaseCommerceGiftActivity;
import com.kakao.talk.log.noncrash.LinkifyNonCrashException;
import com.kakao.talk.myprofile.data.a;
import com.kakao.talk.util.IntentUtils;
import com.kakao.talk.widget.CustomWebView;
import com.kakao.talk.widget.dialog.ErrorAlertDialogHelper;
import com.kakao.talk.widget.webview.WebViewHelper;
import i50.b;
import iy0.s;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import jm.e;
import jp.C2844b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import mf.O3;
import org.json.JSONException;
import org.json.JSONObject;
import q.c;
import r.k;
import ry0.AbstractC3052o;
import ry0.AdvertisingId;
import ry0.C0625h;
import ry0.C0710j;
import ry0.C0814d;
import ry0.C1560c;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.C3042e;
import ry0.C3230H;
import ry0.InterfaceC1569i;
import ry0.M;
import ry0.O;
import ry0.i;
import sP.v;

/* JADX INFO: compiled from: BaseCommerceGiftActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u001a\b'\u0018\u0000 e2\u00020\u0001:\u0002fgB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ%\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0004H\u0004¢\u0006\u0004\b)\u0010\u0003J\u0015\u0010*\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b*\u0010$J)\u0010.\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010,\u001a\u00020+2\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0004¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0004¢\u0006\u0004\b0\u0010$J)\u00103\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u00182\u0006\u00102\u001a\u00020\u00182\b\u0010,\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0004H\u0014¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020\u0004H\u0004¢\u0006\u0004\b6\u0010\u0003J)\u0010;\u001a\u00020\b2\u0006\u00108\u001a\u0002072\u0006\u0010\u001c\u001a\u00020\u00062\n\b\u0002\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\b;\u0010<R\"\u0010C\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010I\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010=\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010M\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010=\u001a\u0004\bK\u0010F\"\u0004\bL\u0010HR*\u0010U\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR*\u0010Y\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010P\u001a\u0004\bW\u0010R\"\u0004\bX\u0010TR*\u0010]\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010P\u001a\u0004\b[\u0010R\"\u0004\b\\\u0010TR\u001a\u0010`\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b^\u0010>\u001a\u0004\b_\u0010@R\u0014\u0010b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\ba\u0010FR\u0014\u0010d\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bc\u0010F¨\u0006h"}, d2 = {"Lcom/kakao/talk/commerce/ui/gift/BaseCommerceGiftActivity;", "Lpp/o;", "<init>", "()V", "", "u6", "", "sourceUrl", "", "k6", "(Ljava/lang/String;)Z", "m6", "r6", "Landroid/content/Intent;", "intent", "", "q6", "(Landroid/content/Intent;)Ljava/util/Map;", "g6", "(Landroid/content/Intent;)Ljava/lang/String;", "Lhp/t;", "chatRoom", "h6", "(Landroid/content/Intent;Lhp/t;)Ljava/lang/String;", "", "channelId", "n6", "(I)Z", "url", "y6", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onNewIntent", "(Landroid/content/Intent;)V", "Landroid/webkit/WebView;", "webView", "P5", "(Landroid/webkit/WebView;)V", "z6", "o6", "", "data", "fromMoreTab", "s6", "(Ljava/lang/String;[BLjava/lang/String;)V", "p6", "requestCode", "resultCode", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "j6", "Landroid/content/Context;", "context", "Lcom/kakao/talk/widget/webview/WebViewHelper$UrlProcessResultListener;", "resultListener", "t6", "(Landroid/content/Context;Ljava/lang/String;Lcom/kakao/talk/widget/webview/WebViewHelper$UrlProcessResultListener;)Z", "Z", "Ljava/lang/String;", "getReloadKakaopayPaymentMethodArgument", "()Ljava/lang/String;", "C6", "(Ljava/lang/String;)V", "reloadKakaopayPaymentMethodArgument", "V0", "e6", "()Z", "B6", "(Z)V", "needToClearWebviewHistory", "i1", "getNeedSubWebClosedCall", "A6", "needSubWebClosedCall", "Lq/c;", "x1", "Lq/c;", "f6", "()Lq/c;", "setOpenSubWebViewResultLauncher", "(Lq/c;)V", "openSubWebViewResultLauncher", "y1", "i6", "setUpdateKakaoPayInfoResultLauncher", "updateKakaoPayInfoResultLauncher", "A1", "d6", "setEditProfileResultLauncher", "editProfileResultLauncher", "B1", "getOPEN_WEBVIEW_SCHEME", "OPEN_WEBVIEW_SCHEME", "l6", "isGiftMini", "d5", "isUseBaseLayout", "C1", "ShopScriptInterface", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class BaseCommerceGiftActivity extends AbstractC3052o {
    public static final int Q1 = 8;

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public c<Intent> editProfileResultLauncher;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public boolean needToClearWebviewHistory;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public boolean needSubWebClosedCall;

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public c<Intent> openSubWebViewResultLauncher;

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public c<Intent> updateKakaoPayInfoResultLauncher;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public String reloadKakaopayPaymentMethodArgument = "";

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    public final String OPEN_WEBVIEW_SCHEME = "kakaotalk://web/open";

    /* JADX INFO: compiled from: BaseCommerceGiftActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/kakao/talk/commerce/ui/gift/BaseCommerceGiftActivity$ShopScriptInterface;", "", "Lry0/M;", "lifecycleScope", "<init>", "(Lcom/kakao/talk/commerce/ui/gift/BaseCommerceGiftActivity;Lry0/M;)V", "", "openShopShortcut", "()V", "openShopHomeShortcut", "a", "Lry0/M;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class ShopScriptInterface {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final M lifecycleScope;
        public final /* synthetic */ BaseCommerceGiftActivity b;

        /* JADX INFO: compiled from: BaseCommerceGiftActivity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.BaseCommerceGiftActivity$ShopScriptInterface$openShopHomeShortcut$1", f = "BaseCommerceGiftActivity.kt", l = {}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ BaseCommerceGiftActivity D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseCommerceGiftActivity baseCommerceGiftActivity, Continuation<? super a> continuation) {
                super(2, continuation);
                this.D = baseCommerceGiftActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                Context applicationContext = this.D.getApplicationContext();
                Intrinsics.i(applicationContext, "getApplicationContext(...)");
                e.h(applicationContext, new Intent("android.intent.action.VIEW", Uri.parse("kakaotalk://gift/home?input_channel_id=8356")), "gift_home", "카카오톡 선물하기", new jm.c(2131232935));
                return Unit.a;
            }

            public final Object invoke(M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: compiled from: BaseCommerceGiftActivity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.commerce.ui.gift.BaseCommerceGiftActivity$ShopScriptInterface$openShopShortcut$1", f = "BaseCommerceGiftActivity.kt", l = {}, m = "invokeSuspend")
        public static final class b extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ BaseCommerceGiftActivity D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(BaseCommerceGiftActivity baseCommerceGiftActivity, Continuation<? super b> continuation) {
                super(2, continuation);
                this.D = baseCommerceGiftActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                Context applicationContext = this.D.getApplicationContext();
                Intrinsics.i(applicationContext, "getApplicationContext(...)");
                e.h(applicationContext, new Intent("android.intent.action.VIEW", Uri.parse("kakaotalk://gift/home?url=shortcut&input_channel_id=1017")), "gift_box", "선물함", new jm.c(2131232935));
                return Unit.a;
            }

            public final Object invoke(M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public ShopScriptInterface(BaseCommerceGiftActivity baseCommerceGiftActivity, M m) {
            Intrinsics.j(m, "lifecycleScope");
            this.b = baseCommerceGiftActivity;
            this.lifecycleScope = m;
        }

        @JavascriptInterface
        public final void openShopHomeShortcut() {
            i.d(this.lifecycleScope, (CoroutineContext) null, (O) null, new a(this.b, null), 3, (Object) null);
        }

        @JavascriptInterface
        public final void openShopShortcut() {
            i.d(this.lifecycleScope, (CoroutineContext) null, (O) null, new b(this.b, null), 3, (Object) null);
        }
    }

    public static final void v6(BaseCommerceGiftActivity baseCommerceGiftActivity, ActivityResult activityResult) {
        BaseCommerceWebView baseCommerceWebViewD5;
        Intrinsics.j(activityResult, "it");
        if (baseCommerceGiftActivity.needSubWebClosedCall && (baseCommerceWebViewD5 = baseCommerceGiftActivity.D5()) != null) {
            baseCommerceWebViewD5.loadUrl("javascript:closeSubWebview()");
        }
        int iB = activityResult.b();
        if (iB == 700) {
            baseCommerceGiftActivity.z6();
            return;
        }
        if (iB == 701) {
            CustomWebView customWebViewD5 = baseCommerceGiftActivity.D5();
            if (customWebViewD5 != null) {
                customWebViewD5.reload();
                return;
            }
            return;
        }
        Intent intentA = activityResult.a();
        String stringExtra = intentA != null ? intentA.getStringExtra("EXTRA_RESULT") : null;
        if (stringExtra == null || stringExtra.length() == 0) {
            BaseCommerceWebView baseCommerceWebViewD52 = baseCommerceGiftActivity.D5();
            if (baseCommerceWebViewD52 != null) {
                baseCommerceWebViewD52.c("closeSubWebView");
                return;
            }
            return;
        }
        BaseCommerceWebView baseCommerceWebViewD53 = baseCommerceGiftActivity.D5();
        if (baseCommerceWebViewD53 != null) {
            baseCommerceWebViewD53.d("closeSubWebView", stringExtra);
        }
    }

    public static final void w6(BaseCommerceGiftActivity baseCommerceGiftActivity, ActivityResult activityResult) {
        String str;
        Intrinsics.j(activityResult, "it");
        if (t.r(baseCommerceGiftActivity.reloadKakaopayPaymentMethodArgument)) {
            str = "javascript:reloadKakaopayPaymentMethod()";
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            str = String.format(Locale.US, "javascript:reloadKakaopayPaymentMethod('%s')", Arrays.copyOf(new Object[]{baseCommerceGiftActivity.reloadKakaopayPaymentMethodArgument}, 1));
            Intrinsics.i(str, "format(...)");
        }
        BaseCommerceWebView baseCommerceWebViewD5 = baseCommerceGiftActivity.D5();
        if (baseCommerceWebViewD5 != null) {
            baseCommerceWebViewD5.loadUrl(str);
        }
    }

    public static final void x6(BaseCommerceGiftActivity baseCommerceGiftActivity, ActivityResult activityResult) {
        Intrinsics.j(activityResult, "it");
        BaseCommerceWebView baseCommerceWebViewD5 = baseCommerceGiftActivity.D5();
        if (baseCommerceWebViewD5 != null) {
            baseCommerceWebViewD5.c("closeProfile");
        }
    }

    public final void A6(boolean z) {
        this.needSubWebClosedCall = z;
    }

    public final void B6(boolean z) {
        this.needToClearWebviewHistory = z;
    }

    public final void C6(String str) {
        Intrinsics.j(str, "<set-?>");
        this.reloadKakaopayPaymentMethodArgument = str;
    }

    @Override // ry0.AbstractC3052o
    public void P5(WebView webView) {
        WebSettings settings;
        WebSettings settings2;
        WebSettings settings3;
        WebSettings settings4;
        WebSettings settings5;
        WebSettings settings6;
        WebSettings settings7;
        WebSettings settings8;
        super.P5(webView);
        if (webView != null) {
            webView.setScrollBarStyle(33554432);
        }
        if (webView != null && (settings8 = webView.getSettings()) != null) {
            settings8.setSupportZoom(true);
        }
        if (webView != null && (settings7 = webView.getSettings()) != null) {
            settings7.setJavaScriptEnabled(true);
        }
        if (webView != null && (settings6 = webView.getSettings()) != null) {
            settings6.setBuiltInZoomControls(true);
        }
        if (webView != null && (settings5 = webView.getSettings()) != null) {
            settings5.setJavaScriptCanOpenWindowsAutomatically(true);
        }
        if (webView != null && (settings4 = webView.getSettings()) != null) {
            settings4.setSupportMultipleWindows(true);
        }
        if (webView != null && (settings3 = webView.getSettings()) != null) {
            settings3.setTextZoom(100);
        }
        if (webView != null && (settings2 = webView.getSettings()) != null) {
            settings2.setCacheMode(2);
        }
        if (webView != null && (settings = webView.getSettings()) != null) {
            settings.setDomStorageEnabled(true);
        }
        if (webView != null) {
            webView.addJavascriptInterface(new ShopScriptInterface(this, C.a(this)), "kakaoTalk");
        }
    }

    @Override // ry0.AbstractC3052o
    public boolean d5() {
        return false;
    }

    public final c<Intent> d6() {
        return this.editProfileResultLauncher;
    }

    /* JADX INFO: renamed from: e6, reason: from getter */
    public final boolean getNeedToClearWebviewHistory() {
        return this.needToClearWebviewHistory;
    }

    public final c<Intent> f6() {
        return this.openSubWebViewResultLauncher;
    }

    public final String g6(Intent intent) {
        Serializable serializableA;
        if (b.a.d()) {
            serializableA = ac.b.a(intent, "receivers_info", Object.class);
        } else {
            Serializable serializableExtra = intent.getSerializableExtra("receivers_info");
            if (!(serializableExtra instanceof Object)) {
                serializableExtra = null;
            }
            serializableA = serializableExtra;
        }
        List list = serializableA instanceof List ? (List) serializableA : null;
        if (list == null) {
            return null;
        }
        return C0625h.i(e1.a.e(list)).toString();
    }

    public final String h6(Intent intent, C2730t chatRoom) {
        if (O3.q(chatRoom)) {
            if (!intent.hasExtra("friendId")) {
                return "";
            }
            String string = C0625h.i(kotlin.collections.i.listOf(B1.a.o(intent.getLongExtra("friendId", 0L), chatRoom.getLinkId()))).toString();
            Intrinsics.i(string, "toString(...)");
            return string;
        }
        if (C2844b.l(chatRoom.y1())) {
            if (!intent.hasExtra("friendId")) {
                return "";
            }
            String string2 = C0625h.i(e1.a.e(kotlin.collections.i.listOf(Long.valueOf(intent.getLongExtra("friendId", 0L))))).toString();
            Intrinsics.i(string2, "toString(...)");
            return string2;
        }
        if (C2844b.e(chatRoom.y1())) {
            String string3 = C0625h.i(IZ.C.a.q(chatRoom.U0().h())).toString();
            Intrinsics.i(string3, "toString(...)");
            return string3;
        }
        if (!C2844b.k(chatRoom.y1())) {
            return "";
        }
        String string4 = C0625h.i(kotlin.collections.i.listOf(a.a.g())).toString();
        Intrinsics.i(string4, "toString(...)");
        return string4;
    }

    public final c<Intent> i6() {
        return this.updateKakaoPayInfoResultLauncher;
    }

    public final void j6() {
        onBackPressed();
    }

    public final boolean k6(String sourceUrl) {
        Uri uri;
        if (sourceUrl != null && (uri = Uri.parse(sourceUrl)) != null) {
            uri.getQueryParameter("linkify_id");
        }
        return (sourceUrl == null || !m6(sourceUrl) || Uri.parse(sourceUrl).getQueryParameter("linkify_id") == null) ? false : true;
    }

    public abstract boolean l6();

    public final boolean m6(String sourceUrl) {
        if (sourceUrl != null) {
            return s.Y(sourceUrl, "kakaotalk://", false, 2, (Object) null) || s.Y(sourceUrl, "app://", false, 2, (Object) null);
        }
        return false;
    }

    public final boolean n6(int channelId) {
        return channelId == 2166 || channelId == 2168;
    }

    public final void o6(Intent intent) {
        String strI;
        Intrinsics.j(intent, "intent");
        String strV = IntentUtils.v(intent);
        String str = "";
        if (!Intrinsics.e("talk_more_services", strV) && !Intrinsics.e("talk_more_services_all", strV) && !Intrinsics.e("talk_global_search", strV) && !Intrinsics.e("talk_shopping_tab", strV)) {
            strV = "";
        }
        if (t.r(strV)) {
            strV = intent.getStringExtra("t_ch");
        }
        if (l6()) {
            strI = v.a.i() + "/mini";
        } else {
            strI = v.a.i();
        }
        try {
            String stringExtra = intent.getStringExtra("url");
            if (stringExtra != null) {
                str = stringExtra;
            }
            if (!N20.c.g(str, new String[]{C0710j.y1}) && !N20.c.g(str, new String[]{C0710j.a0})) {
                s6(strI, C0625h.a.g(q6(intent)), strV);
                return;
            }
            BaseCommerceWebView baseCommerceWebViewD5 = D5();
            if (baseCommerceWebViewD5 != null) {
                baseCommerceWebViewD5.loadUrl(str);
            }
        } catch (Exception e) {
            C3230H.k();
            ErrorAlertDialogHelper.showUnknownError(true, e);
        }
    }

    @Override // ry0.AbstractC3052o
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        C3042e c3042eF5;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 1) {
            if (requestCode == 1001 && (c3042eF5 = F5()) != null) {
                c3042eF5.requestGPSFromLocationSettingResult();
                return;
            }
            return;
        }
        CustomWebView customWebViewD5 = D5();
        if (customWebViewD5 != null) {
            customWebViewD5.reload();
        }
    }

    @Override // ry0.AbstractC3052o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        u6();
        WebViewHelper.Companion.getInstance().updateCookies();
    }

    @Override // ry0.AbstractC3052o
    public void onDestroy() {
        try {
            CustomWebView customWebViewD5 = D5();
            if (customWebViewD5 != null) {
                customWebViewD5.stopLoading();
            }
            CustomWebView customWebViewD52 = D5();
            if (customWebViewD52 != null) {
                customWebViewD52.clearCache(true);
            }
            CustomWebView customWebViewD53 = D5();
            if (customWebViewD53 != null) {
                customWebViewD53.destroyDrawingCache();
            }
            BaseCommerceWebView baseCommerceWebViewD5 = D5();
            if (baseCommerceWebViewD5 != null) {
                baseCommerceWebViewD5.destroy();
            }
        } catch (Exception unused) {
        }
        super.onDestroy();
    }

    public void onNewIntent(Intent intent) {
        Intrinsics.j(intent, "intent");
        super/*com.kakao.talk.activity.d*/.onNewIntent(intent);
        this.needToClearWebviewHistory = true;
        o6(intent);
    }

    public final void p6(Intent intent) {
        Intrinsics.j(intent, "intent");
        String strI = v.a.i();
        try {
            s6(strI, C0625h.a.g(q6(intent)), "");
        } catch (Exception e) {
            C3230H.k();
            ErrorAlertDialogHelper.showUnknownError(true, e);
        }
    }

    public final Map<String, String> q6(Intent intent) throws JSONException {
        int i;
        String strG6;
        Set<String> setKeySet;
        HashMap map = new HashMap();
        String stringExtra = intent.getStringExtra("url");
        if (t.v(stringExtra)) {
            map.put("referer", stringExtra);
        }
        String strV = IntentUtils.v(intent);
        int intExtra = intent.getIntExtra("channel_id", 201);
        String stringExtra2 = intent.getStringExtra("inticker_id");
        if (intent.hasExtra("linkify_id")) {
            String stringExtra3 = intent.getStringExtra("linkify_id");
            i = intExtra;
            String stringExtra4 = intent.getStringExtra("linkify_chat_id");
            if ((stringExtra4 != null || intent.hasExtra("chat_id")) && r6(stringExtra)) {
                map.put("linkify_id", stringExtra3);
            }
            map.put("chat_id", stringExtra4);
            try {
                String stringExtra5 = intent.getStringExtra("logging_info");
                ExperimentView experimentViewO = n1.a.o();
                if (stringExtra5 != null || experimentViewO != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("appName", "kakao_talk");
                    jSONObject.put("infoType", "linkify");
                    if (stringExtra5 != null) {
                        JSONObject jSONObject2 = new JSONObject(stringExtra5);
                        Iterator<String> itKeys = jSONObject2.keys();
                        while (itKeys.hasNext()) {
                            Iterator<String> it = itKeys;
                            String next = itKeys.next();
                            jSONObject.put(next, jSONObject2.get(next));
                            experimentViewO = experimentViewO;
                            itKeys = it;
                        }
                    }
                    ExperimentView experimentView = experimentViewO;
                    if (experimentView != null) {
                        jSONObject.put("abExperimentKey", experimentView.a());
                        jSONObject.put("abVariationKey", experimentView.b());
                    }
                    map.put("fromExternal", jSONObject.toString());
                }
            } catch (Exception e) {
                InterfaceC1569i.a.a(C1560c.a.j(), new LinkifyNonCrashException("Error linkify experiment info", e), null, 2, null);
            }
            Bundle bundleExtra = intent.getBundleExtra("extra_bundle");
            if (bundleExtra != null && (setKeySet = bundleExtra.keySet()) != null) {
                for (String str : setKeySet) {
                    String string = bundleExtra.getString(str);
                    if (string != null) {
                        map.put(str, string);
                    }
                }
            }
        } else {
            i = intExtra;
        }
        map.put("billingReferer", strV);
        map.put("input_channel_id", String.valueOf(i));
        map.put("inticker_id", stringExtra2);
        if (n6(i)) {
            map.put("order_type", "random");
        }
        C0625h c0625h = C0625h.a;
        map.put("session_info", c0625h.c());
        map.put("agent", c0625h.b());
        AdvertisingId advertisingIdA = C0814d.a(Kp.b.a);
        map.put("x-kc-adid", advertisingIdA.getId());
        map.put("x-kc-adid-enabled", String.valueOf(advertisingIdA.d()));
        Uri data = intent.getData();
        if (data != null && Intrinsics.e("gift", data.getHost()) && t.v(data.getQuery())) {
            Set<String> queryParameterNames = data.getQueryParameterNames();
            Intrinsics.i(queryParameterNames, "getQueryParameterNames(...)");
            for (String str2 : queryParameterNames) {
                String queryParameter = data.getQueryParameter(str2);
                if (queryParameter != null) {
                    map.put(str2, queryParameter);
                }
            }
        }
        if (intent.hasExtra("nickname")) {
            map.put("nickname", intent.getStringExtra("nickname"));
        }
        if (intent.hasExtra("chat_id")) {
            String stringExtra6 = intent.getStringExtra("chat_id");
            long j = stringExtra6 != null ? Long.parseLong(stringExtra6) : 0L;
            if (j > 0) {
                map.put("chat_id", String.valueOf(j));
            }
            C2730t c2730tL0 = C2603J0.INSTANCE.j().l0(j);
            if (c2730tL0 != null) {
                String strH6 = h6(intent, c2730tL0);
                if (t.v(strH6)) {
                    map.put("receivers_info", strH6);
                }
            }
        }
        if (intent.hasExtra("BbadgeChatId") || intent.hasExtra("profile_friend_type")) {
            long longExtra = intent.getLongExtra("BbadgeChatId", 0L);
            C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(longExtra);
            boolean booleanExtra = intent.getBooleanExtra("Bbadge", false);
            String stringExtra7 = intent.getStringExtra("profile_friend_type");
            String stringExtra8 = intent.getStringExtra("profile_ab_test_group_key");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("appName", "kakao_talk");
            if (longExtra != 0) {
                jSONObject3.put("infoType", C2844b.e(c2730tD0 != null ? c2730tD0.y1() : null) ? "1:1_chat_room" : "group_chat_room");
                jSONObject3.put("chatID", longExtra);
                jSONObject3.put("Bbadge", booleanExtra ? "Y" : "N");
            }
            if (stringExtra7 != null && stringExtra7.length() != 0) {
                jSONObject3.put("areaInfo", "talk_bday_profile");
                jSONObject3.put("friendType", stringExtra7);
                jSONObject3.put("abExperimentKey", stringExtra8);
            }
            map.put("fromExternal", jSONObject3.toString());
        }
        if (l6()) {
            map.put("scheme", "mini");
        }
        CharSequence charSequence = (CharSequence) map.get("receivers_info");
        if ((charSequence == null || charSequence.length() == 0) && (strG6 = g6(intent)) != null) {
            map.put("receivers_info", strG6);
        }
        return map;
    }

    public final boolean r6(String sourceUrl) {
        Uri uri;
        if (sourceUrl != null && (uri = Uri.parse(sourceUrl)) != null) {
            uri.getQueryParameter("linkify_id");
        }
        if (sourceUrl != null) {
            if (m6(sourceUrl) ? k6(sourceUrl) : true) {
                return true;
            }
        }
        return false;
    }

    public final void s6(String url, byte[] data, String fromMoreTab) {
        Intrinsics.j(url, "url");
        Intrinsics.j(data, "data");
        String strY6 = y6(url);
        if (!t.r(fromMoreTab)) {
            strY6 = d.a.a(strY6, kotlin.collections.i.listOf(new R2.e("t_ch", fromMoreTab)));
        }
        BaseCommerceWebView baseCommerceWebViewD5 = D5();
        if (baseCommerceWebViewD5 != null) {
            baseCommerceWebViewD5.postUrl(strY6, data);
        }
    }

    public final boolean t6(Context context, String url, WebViewHelper.UrlProcessResultListener resultListener) {
        String queryParameter;
        String strDecode;
        Intrinsics.j(context, "context");
        Intrinsics.j(url, "url");
        if (s.Y(url, this.OPEN_WEBVIEW_SCHEME, false, 2, (Object) null) && (queryParameter = Uri.parse(url).getQueryParameter("url")) != null && (strDecode = Uri.decode(queryParameter)) != null) {
            boolean booleanQueryParameter = Uri.parse(url).getBooleanQueryParameter("close", false);
            if (com.kakao.talk.util.i.s.matcher(strDecode).matches()) {
                context.startActivity(IntentUtils.G(context, strDecode, false, (String) null, 12, (Object) null));
                if (!booleanQueryParameter || resultListener == null) {
                    return true;
                }
                resultListener.onWebviewFinish();
                return true;
            }
        }
        return false;
    }

    public final void u6() {
        this.openSubWebViewResultLauncher = registerForActivityResult(new k(), new q.a() { // from class: rp.a
            public final void a(Object obj) {
                BaseCommerceGiftActivity.v6(this.C, (ActivityResult) obj);
            }
        });
        this.updateKakaoPayInfoResultLauncher = registerForActivityResult(new k(), new q.a() { // from class: rp.b
            public final void a(Object obj) {
                BaseCommerceGiftActivity.w6(this.C, (ActivityResult) obj);
            }
        });
        this.editProfileResultLauncher = registerForActivityResult(new k(), new q.a() { // from class: rp.c
            public final void a(Object obj) {
                BaseCommerceGiftActivity.x6(this.C, (ActivityResult) obj);
            }
        });
    }

    public final String y6(String url) {
        return s.Y(url, "http://", false, 2, (Object) null) ? s.S(url, "http://", "https://", false, 4, (Object) null) : url;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z6() {
        Intent intent = getIntent();
        Intrinsics.i(intent, "getIntent(...)");
        o6(intent);
    }
}
