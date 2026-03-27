package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.i3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EasyWebLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2197i3 implements H5.a {
    public final ConstraintLayout a;
    public final ProgressBar b;
    public final FrameLayout c;
    public final WebView d;

    public C2197i3(ConstraintLayout constraintLayout, ProgressBar progressBar, FrameLayout frameLayout, WebView webView) {
        this.a = constraintLayout;
        this.b = progressBar;
        this.c = frameLayout;
        this.d = webView;
    }

    public static C2197i3 a(View view) {
        int i = 2131365109;
        ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131365109);
        if (progressBar != null) {
            i = 2131366792;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131366792);
            if (frameLayout != null) {
                i = 2131367809;
                WebView webView = (WebView) H5.b.a(view, 2131367809);
                if (webView != null) {
                    return new C2197i3((ConstraintLayout) view, progressBar, frameLayout, webView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2197i3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559388, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
