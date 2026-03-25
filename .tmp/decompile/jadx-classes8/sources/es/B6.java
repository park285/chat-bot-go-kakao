package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.kakao.talk.gametab.widget.webview.KGWebViewLayout;
import com.kakao.talk.gametab.widget.webview.KGWebViewNavbar;

/* JADX INFO: compiled from: GamesGameWebviewFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class B6 implements H5.a {
    public final FrameLayout a;
    public final ImageView b;
    public final LinearLayout c;
    public final KGWebViewLayout d;
    public final FrameLayout e;
    public final KGWebViewNavbar f;

    public B6(FrameLayout frameLayout, ImageView imageView, LinearLayout linearLayout, KGWebViewLayout kGWebViewLayout, FrameLayout frameLayout2, KGWebViewNavbar kGWebViewNavbar) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = linearLayout;
        this.d = kGWebViewLayout;
        this.e = frameLayout2;
        this.f = kGWebViewNavbar;
    }

    public static B6 a(View view) {
        int i = 2131362390;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362390);
        if (imageView != null) {
            i = 2131363007;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363007);
            if (linearLayout != null) {
                i = 2131364013;
                KGWebViewLayout kGWebViewLayoutA = H5.b.a(view, 2131364013);
                if (kGWebViewLayoutA != null) {
                    i = 2131367679;
                    FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131367679);
                    if (frameLayout != null) {
                        i = 2131367820;
                        KGWebViewNavbar kGWebViewNavbarA = H5.b.a(view, 2131367820);
                        if (kGWebViewNavbarA != null) {
                            return new B6((FrameLayout) view, imageView, linearLayout, kGWebViewLayoutA, frameLayout, kGWebViewNavbarA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static B6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559618, viewGroup, false);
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
