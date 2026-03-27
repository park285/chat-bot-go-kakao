package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.kakao.talk.gametab.widget.KGHtmlTextView;

/* JADX INFO: compiled from: GamesWebviewNavbarBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class D6 implements H5.a {
    public final LinearLayout a;
    public final FrameLayout b;
    public final FrameLayout c;
    public final ProgressBar d;
    public final KGHtmlTextView e;

    public D6(LinearLayout linearLayout, FrameLayout frameLayout, FrameLayout frameLayout2, ProgressBar progressBar, KGHtmlTextView kGHtmlTextView) {
        this.a = linearLayout;
        this.b = frameLayout;
        this.c = frameLayout2;
        this.d = progressBar;
        this.e = kGHtmlTextView;
    }

    public static D6 a(View view) {
        int i = 2131362389;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362389);
        if (frameLayout != null) {
            i = 2131362458;
            FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131362458);
            if (frameLayout2 != null) {
                i = 2131365423;
                ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131365423);
                if (progressBar != null) {
                    i = 2131367387;
                    KGHtmlTextView kGHtmlTextViewA = H5.b.a(view, 2131367387);
                    if (kGHtmlTextViewA != null) {
                        return new D6((LinearLayout) view, frameLayout, frameLayout2, progressBar, kGHtmlTextViewA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static D6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559620, viewGroup, false);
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
