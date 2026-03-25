package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.kakao.talk.widget.webview.InAppBrowserWebView;

/* JADX INFO: compiled from: FragmentAdviewForBottomSheetBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class P3 implements H5.a {
    public final FrameLayout a;
    public final ProgressBar b;
    public final InAppBrowserWebView c;

    public P3(FrameLayout frameLayout, ProgressBar progressBar, InAppBrowserWebView inAppBrowserWebView) {
        this.a = frameLayout;
        this.b = progressBar;
        this.c = inAppBrowserWebView;
    }

    public static P3 a(View view) {
        int i = 2131366038;
        ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131366038);
        if (progressBar != null) {
            i = 2131367809;
            InAppBrowserWebView inAppBrowserWebViewA = H5.b.a(view, 2131367809);
            if (inAppBrowserWebViewA != null) {
                return new P3((FrameLayout) view, progressBar, inAppBrowserWebViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static P3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559450, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
