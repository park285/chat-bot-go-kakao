package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.kakao.talk.gametab.widget.webview.KGWebView;

/* JADX INFO: compiled from: GamesCommonWebviewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class A6 implements H5.a {
    public final FrameLayout a;
    public final KGWebView b;
    public final ProgressBar c;
    public final FrameLayout d;
    public final FrameLayout e;

    public A6(FrameLayout frameLayout, KGWebView kGWebView, ProgressBar progressBar, FrameLayout frameLayout2, FrameLayout frameLayout3) {
        this.a = frameLayout;
        this.b = kGWebView;
        this.c = progressBar;
        this.d = frameLayout2;
        this.e = frameLayout3;
    }

    public static A6 a(View view) {
        int i = 2131364011;
        KGWebView kGWebViewA = H5.b.a(view, 2131364011);
        if (kGWebViewA != null) {
            i = 2131364014;
            ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131364014);
            if (progressBar != null) {
                i = 2131365878;
                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365878);
                if (frameLayout != null) {
                    i = 2131367844;
                    FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131367844);
                    if (frameLayout2 != null) {
                        return new A6((FrameLayout) view, kGWebViewA, progressBar, frameLayout, frameLayout2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static A6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559617, viewGroup, false);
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
