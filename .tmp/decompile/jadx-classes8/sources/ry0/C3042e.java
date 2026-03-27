package ry0;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import com.kakao.talk.commerce.base.BaseCommerceWebView;
import com.kakao.talk.widget.CommonWebChromeClient;
import com.kakao.talk.widget.CustomWebView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import ry0.C0622e;

/* JADX INFO: renamed from: pp.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseCommerceWebChromeClient.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B=\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u000fJ3\u0010%\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u00102\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u00182\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\r¢\u0006\u0004\b*\u0010\u000fJ\r\u0010+\u001a\u00020\r¢\u0006\u0004\b+\u0010\u000fJ\u000f\u0010,\u001a\u00020\rH\u0002¢\u0006\u0004\b,\u0010\u000fJ\u000f\u0010-\u001a\u00020\rH\u0002¢\u0006\u0004\b-\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u0010\n\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00103R$\u0010:\u001a\u00020\u00182\u0006\u00105\u001a\u00020\u00188\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\"\u0010E\u001a\u0010\u0012\f\u0012\n B*\u0004\u0018\u00010\u00040\u00040A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00100N8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0016\u0010V\u001a\u0004\u0018\u00010\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010U¨\u0006W"}, d2 = {"Lpp/e;", "Lcom/kakao/talk/widget/CommonWebChromeClient;", "Lpp/c;", "baseCommerceViewModel", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Landroid/widget/ProgressBar;", "progressBar", "Landroid/view/ViewGroup;", "fullScreenView", "parentView", "<init>", "(Lpp/c;Landroidx/appcompat/app/AppCompatActivity;Landroid/widget/ProgressBar;Landroid/view/ViewGroup;Landroid/view/ViewGroup;)V", "", "p", "()V", "Landroid/webkit/WebView;", "webView", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "callback", "Landroid/webkit/WebChromeClient$FileChooserParams;", "params", "", "onShowFileChooser", "(Landroid/webkit/WebView;Landroid/webkit/ValueCallback;Landroid/webkit/WebChromeClient$FileChooserParams;)Z", "Landroid/view/View;", "view", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "onShowCustomView", "(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V", "onHideCustomView", "isDialog", "isUserGesture", "Landroid/os/Message;", "resultMsg", "onCreateWindow", "(Landroid/webkit/WebView;ZZLandroid/os/Message;)Z", "window", "onCloseWindow", "(Landroid/webkit/WebView;)V", "o", "r", "u", "t", "C", "Lpp/c;", "D", "Landroid/widget/ProgressBar;", "E", "Landroid/view/ViewGroup;", "F", "value", "G", "Z", "q", "()Z", "isVideoFullscreen", "H", "Landroid/view/View;", "customView", "I", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "customViewCallback", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "J", "Ljava/lang/ref/WeakReference;", "_activityReference", "LEp/e;", "K", "LEp/e;", "chromeFileChooser", "", "L", "Ljava/lang/Integer;", "savedSystemUiVisibility", "", "M", "Ljava/util/List;", "n", "()Ljava/util/List;", "popupWebViews", "m", "()Landroidx/appcompat/app/AppCompatActivity;", "activityReference", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class C3042e extends CommonWebChromeClient {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final C3040c baseCommerceViewModel;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final ProgressBar progressBar;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final ViewGroup fullScreenView;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final ViewGroup parentView;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public boolean isVideoFullscreen;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public View customView;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public WebChromeClient.CustomViewCallback customViewCallback;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final WeakReference<AppCompatActivity> _activityReference;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public C0622e chromeFileChooser;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public Integer savedSystemUiVisibility;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final List<WebView> popupWebViews;

    public /* synthetic */ C3042e(C3040c c3040c, AppCompatActivity appCompatActivity, ProgressBar progressBar, ViewGroup viewGroup, ViewGroup viewGroup2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3040c, appCompatActivity, (i & 4) != 0 ? null : progressBar, (i & 8) != 0 ? null : viewGroup, (i & 16) != 0 ? null : viewGroup2);
    }

    private final void p() {
        AppCompatActivity appCompatActivityM;
        View currentFocus;
        IBinder windowToken;
        AppCompatActivity appCompatActivityM2 = m();
        Object systemService = appCompatActivityM2 != null ? appCompatActivityM2.getSystemService("input_method") : null;
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager == null || !inputMethodManager.isActive() || (appCompatActivityM = m()) == null || (currentFocus = appCompatActivityM.getCurrentFocus()) == null || (windowToken = currentFocus.getWindowToken()) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
    }

    public static final void s(C3042e c3042e, WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        c3042e.chromeFileChooser.s(webView, valueCallback, fileChooserParams);
    }

    public final AppCompatActivity m() {
        return this._activityReference.get();
    }

    public final List<WebView> n() {
        return this.popupWebViews;
    }

    public final void o() {
        if (this.parentView == null) {
            return;
        }
        WebView webView = (WebView) CollectionsKt.last(this.popupWebViews);
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            this.parentView.removeView(webView);
            this.popupWebViews.remove(webView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCloseWindow(WebView window) {
        super/*android.webkit.WebChromeClient*/.onCloseWindow(window);
        TypeIntrinsics.a(this.popupWebViews).remove(window);
        ViewGroup viewGroup = this.parentView;
        if (viewGroup != null) {
            viewGroup.removeView(window);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
        if (view == null || resultMsg == null || this.parentView == null) {
            return false;
        }
        Context context = view.getContext();
        Intrinsics.i(context, "getContext(...)");
        CustomWebView baseCommerceWebView = new BaseCommerceWebView(context, null, 0, 6, null);
        baseCommerceWebView.setFocusable(true);
        baseCommerceWebView.setFocusableInTouchMode(true);
        AbstractC3052o abstractC3052oM = m();
        AbstractC3052o abstractC3052o = abstractC3052oM instanceof AbstractC3052o ? abstractC3052oM : null;
        if (abstractC3052o != null) {
            abstractC3052o.P5(baseCommerceWebView);
        }
        this.parentView.addView((View) baseCommerceWebView, view.getLayoutParams());
        this.popupWebViews.add((WebView) baseCommerceWebView);
        Object obj = resultMsg.obj;
        WebView.WebViewTransport webViewTransport = obj instanceof WebView.WebViewTransport ? (WebView.WebViewTransport) obj : null;
        if (webViewTransport == null) {
            return false;
        }
        webViewTransport.setWebView(baseCommerceWebView);
        resultMsg.sendToTarget();
        return true;
    }

    public void onHideCustomView() {
        try {
            AppCompatActivity appCompatActivityM = m();
            if (appCompatActivityM != null) {
                appCompatActivityM.setRequestedOrientation(1);
            }
            t();
            if (this.isVideoFullscreen) {
                this.isVideoFullscreen = false;
                View view = this.customView;
                if (view != null) {
                    view.setVisibility(8);
                }
                ViewGroup viewGroup = this.fullScreenView;
                if (viewGroup != null) {
                    viewGroup.removeView(this.customView);
                }
                this.customView = null;
                WebChromeClient.CustomViewCallback customViewCallback = this.customViewCallback;
                if (customViewCallback != null) {
                    customViewCallback.onCustomViewHidden();
                }
                ViewGroup viewGroup2 = this.fullScreenView;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
                this.customViewCallback = null;
                this.baseCommerceViewModel.u2();
            }
        } catch (IllegalStateException | NullPointerException unused) {
        }
    }

    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
        Intrinsics.j(view, "view");
        AppCompatActivity appCompatActivityM = m();
        if (appCompatActivityM != null) {
            appCompatActivityM.setRequestedOrientation(-1);
        }
        u();
        this.isVideoFullscreen = true;
        this.customView = view;
        this.customViewCallback = callback;
        ViewGroup viewGroup = this.fullScreenView;
        if (viewGroup != null) {
            viewGroup.addView(view);
        }
        ViewGroup viewGroup2 = this.fullScreenView;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        ViewGroup viewGroup3 = this.fullScreenView;
        if (viewGroup3 != null) {
            viewGroup3.bringToFront();
        }
    }

    public boolean onShowFileChooser(final WebView webView, final ValueCallback<Uri[]> callback, final WebChromeClient.FileChooserParams params) {
        Intrinsics.j(webView, "webView");
        Intrinsics.j(callback, "callback");
        Intrinsics.j(params, "params");
        p();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: pp.d
            @Override // java.lang.Runnable
            public final void run() {
                C3042e.s(this.C, webView, callback, params);
            }
        }, this.chromeFileChooser.getShowChooserDelay());
        return true;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getIsVideoFullscreen() {
        return this.isVideoFullscreen;
    }

    public final void r() {
        this.chromeFileChooser.r();
        this._activityReference.clear();
    }

    public final void t() {
        Window window;
        View decorView;
        Integer num = this.savedSystemUiVisibility;
        if (num != null) {
            int iIntValue = num.intValue();
            AppCompatActivity appCompatActivityM = m();
            if (appCompatActivityM != null && (window = appCompatActivityM.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                decorView.setSystemUiVisibility(iIntValue);
            }
            this.savedSystemUiVisibility = null;
        }
    }

    public final void u() {
        Window window;
        View decorView;
        Window window2;
        View decorView2;
        AppCompatActivity appCompatActivityM = m();
        this.savedSystemUiVisibility = (appCompatActivityM == null || (window2 = appCompatActivityM.getWindow()) == null || (decorView2 = window2.getDecorView()) == null) ? null : Integer.valueOf(decorView2.getSystemUiVisibility());
        AppCompatActivity appCompatActivityM2 = m();
        if (appCompatActivityM2 == null || (window = appCompatActivityM2.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setSystemUiVisibility(5638);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public C3042e(C3040c c3040c, AppCompatActivity appCompatActivity, ProgressBar progressBar, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(appCompatActivity, progressBar);
        Intrinsics.j(c3040c, "baseCommerceViewModel");
        Intrinsics.j(appCompatActivity, "activity");
        this.baseCommerceViewModel = c3040c;
        this.progressBar = progressBar;
        this.fullScreenView = viewGroup;
        this.parentView = viewGroup2;
        this._activityReference = new WeakReference<>(appCompatActivity);
        this.chromeFileChooser = new C0622e(appCompatActivity);
        this.savedSystemUiVisibility = 0;
        this.popupWebViews = new ArrayList();
    }
}
