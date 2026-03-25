package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.kakao.talk.commerce.base.BaseCommerceWebView;

/* JADX INFO: renamed from: es.h4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentCommerceGiftMiniWebviewForBottomSheetBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2180h4 implements H5.a {
    public final FrameLayout a;
    public final B8 b;
    public final FrameLayout c;
    public final RelativeLayout d;
    public final H8 e;
    public final ProgressBar f;
    public final BaseCommerceWebView g;

    public C2180h4(FrameLayout frameLayout, B8 b8, FrameLayout frameLayout2, RelativeLayout relativeLayout, H8 h8, ProgressBar progressBar, BaseCommerceWebView baseCommerceWebView) {
        this.a = frameLayout;
        this.b = b8;
        this.c = frameLayout2;
        this.d = relativeLayout;
        this.e = h8;
        this.f = progressBar;
        this.g = baseCommerceWebView;
    }

    public static C2180h4 a(View view) {
        int i = 2131363507;
        View viewA = H5.b.a(view, 2131363507);
        if (viewA != null) {
            B8 b8A = B8.a(viewA);
            i = 2131364102;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364102);
            if (frameLayout != null) {
                i = 2131365075;
                RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131365075);
                if (relativeLayout != null) {
                    i = 2131365417;
                    View viewA2 = H5.b.a(view, 2131365417);
                    if (viewA2 != null) {
                        H8 h8A = H8.a(viewA2);
                        i = 2131366038;
                        ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131366038);
                        if (progressBar != null) {
                            i = 2131367809;
                            BaseCommerceWebView baseCommerceWebView = (BaseCommerceWebView) H5.b.a(view, 2131367809);
                            if (baseCommerceWebView != null) {
                                return new C2180h4((FrameLayout) view, b8A, frameLayout, relativeLayout, h8A, progressBar, baseCommerceWebView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
