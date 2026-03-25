package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: es.dc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendCouponCommonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2116dc implements H5.a {
    public final LinearLayout a;
    public final C2152fc b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;

    public C2116dc(LinearLayout linearLayout, C2152fc c2152fc, ImageView imageView, TextView textView, TextView textView2) {
        this.a = linearLayout;
        this.b = c2152fc;
        this.c = imageView;
        this.d = textView;
        this.e = textView2;
    }

    public static C2116dc a(View view) {
        int i = 2131363039;
        View viewA = H5.b.a(view, 2131363039);
        if (viewA != null) {
            C2152fc c2152fcA = C2152fc.a(viewA);
            i = 2131364266;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364266);
            if (imageView != null) {
                i = 2131367543;
                TextView textView = (TextView) H5.b.a(view, 2131367543);
                if (textView != null) {
                    i = 2131367561;
                    TextView textView2 = (TextView) H5.b.a(view, 2131367561);
                    if (textView2 != null) {
                        return new C2116dc((LinearLayout) view, c2152fcA, imageView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2116dc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560683, viewGroup, false);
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
