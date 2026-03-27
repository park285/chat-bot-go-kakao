package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.widget.webview.InAppBrowserWebView;

/* JADX INFO: compiled from: BizpluginWebviewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class S0 implements H5.a {
    public final LinearLayout a;
    public final LinearLayout b;
    public final InAppBrowserWebView c;

    public S0(LinearLayout linearLayout, LinearLayout linearLayout2, InAppBrowserWebView inAppBrowserWebView) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = inAppBrowserWebView;
    }

    public static S0 a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        InAppBrowserWebView inAppBrowserWebViewA = H5.b.a(view, 2131367809);
        if (inAppBrowserWebViewA != null) {
            return new S0(linearLayout, linearLayout, inAppBrowserWebViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131367809)));
    }

    public static S0 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558583, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
