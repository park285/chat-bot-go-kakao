package com.kakao.talk.commerce.ui.shopper;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;
import com.kakao.talk.widget.webview.NestedScrollCustomWebView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m00.j;

/* JADX INFO: compiled from: CommerceShopperWebView.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001cB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/kakao/talk/commerce/ui/shopper/CommerceShopperWebView;", "Lcom/kakao/talk/widget/webview/NestedScrollCustomWebView;", "Lm00/j;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/kakao/talk/commerce/ui/shopper/CommerceShopperWebView$a;", "webViewScrollChangeListener", "", "setWebViewScrollChangeListener", "(Lcom/kakao/talk/commerce/ui/shopper/CommerceShopperWebView$a;)V", "l", "t", "oldl", "oldt", "onScrollChanged", "(IIII)V", "C", "Lcom/kakao/talk/commerce/ui/shopper/CommerceShopperWebView$a;", "Landroid/webkit/WebView;", "getWebView", "()Landroid/webkit/WebView;", "webView", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommerceShopperWebView extends NestedScrollCustomWebView implements j {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public a webViewScrollChangeListener;

    /* JADX INFO: compiled from: CommerceShopperWebView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/commerce/ui/shopper/CommerceShopperWebView$a;", "", "Landroid/webkit/WebView;", "webView", "", "a", "(Landroid/webkit/WebView;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        void a(WebView webView);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommerceShopperWebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.j(context, "context");
    }

    public void d() {
        j.a.a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onScrollChanged(int l, int t, int oldl, int oldt) {
        super/*android.view.View*/.onScrollChanged(l, t, oldl, oldt);
        a aVar = this.webViewScrollChangeListener;
        if (aVar != null) {
            aVar.a(this);
        }
    }

    public final void setWebViewScrollChangeListener(a webViewScrollChangeListener) {
        Intrinsics.j(webViewScrollChangeListener, "webViewScrollChangeListener");
        this.webViewScrollChangeListener = webViewScrollChangeListener;
    }

    public /* synthetic */ CommerceShopperWebView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommerceShopperWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        d();
        setNestedScrollingEnabled(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WebView getWebView() {
        return this;
    }
}
