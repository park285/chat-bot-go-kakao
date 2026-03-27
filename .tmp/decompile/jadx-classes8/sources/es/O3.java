package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.kakao.talk.widget.RoundedFrameLayout;
import com.kakao.talk.widget.webview.InAppBrowserWebView;

/* JADX INFO: compiled from: FragmentAdviewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class O3 implements H5.a {
    public final RoundedFrameLayout a;
    public final ProgressBar b;
    public final InAppBrowserWebView c;

    public O3(RoundedFrameLayout roundedFrameLayout, ProgressBar progressBar, InAppBrowserWebView inAppBrowserWebView) {
        this.a = roundedFrameLayout;
        this.b = progressBar;
        this.c = inAppBrowserWebView;
    }

    public static O3 a(View view) {
        int i = 2131366038;
        ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131366038);
        if (progressBar != null) {
            i = 2131367809;
            InAppBrowserWebView inAppBrowserWebViewA = H5.b.a(view, 2131367809);
            if (inAppBrowserWebViewA != null) {
                return new O3((RoundedFrameLayout) view, progressBar, inAppBrowserWebViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static O3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559449, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RoundedFrameLayout getRoot() {
        return this.a;
    }
}
