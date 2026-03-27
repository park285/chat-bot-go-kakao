package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.kakao.talk.commerce.base.BaseCommerceWebView;

/* JADX INFO: renamed from: es.i4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentCommerceGiftSubMiniWebviewForBottomSheetBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2198i4 implements H5.a {
    public final FrameLayout a;
    public final B8 b;
    public final ImageView c;
    public final H8 d;
    public final ProgressBar e;
    public final BaseCommerceWebView f;

    public C2198i4(FrameLayout frameLayout, B8 b8, ImageView imageView, H8 h8, ProgressBar progressBar, BaseCommerceWebView baseCommerceWebView) {
        this.a = frameLayout;
        this.b = b8;
        this.c = imageView;
        this.d = h8;
        this.e = progressBar;
        this.f = baseCommerceWebView;
    }

    public static C2198i4 a(View view) {
        int i = 2131363507;
        View viewA = H5.b.a(view, 2131363507);
        if (viewA != null) {
            B8 b8A = B8.a(viewA);
            i = 2131364102;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364102);
            if (imageView != null) {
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
                            return new C2198i4((FrameLayout) view, b8A, imageView, h8A, progressBar, baseCommerceWebView);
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
