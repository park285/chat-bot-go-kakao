package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.widget.RoundConstraintLayout;

/* JADX INFO: renamed from: es.x8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutCommerceGiftFloatingBannerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2470x8 implements H5.a {
    public final RoundConstraintLayout a;
    public final RoundConstraintLayout b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;

    public C2470x8(RoundConstraintLayout roundConstraintLayout, RoundConstraintLayout roundConstraintLayout2, ImageView imageView, TextView textView, TextView textView2) {
        this.a = roundConstraintLayout;
        this.b = roundConstraintLayout2;
        this.c = imageView;
        this.d = textView;
        this.e = textView2;
    }

    public static C2470x8 a(View view) {
        RoundConstraintLayout roundConstraintLayout = (RoundConstraintLayout) view;
        int i = 2131362528;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362528);
        if (imageView != null) {
            i = 2131362529;
            TextView textView = (TextView) H5.b.a(view, 2131362529);
            if (textView != null) {
                i = 2131362530;
                TextView textView2 = (TextView) H5.b.a(view, 2131362530);
                if (textView2 != null) {
                    return new C2470x8(roundConstraintLayout, roundConstraintLayout, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2470x8 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2470x8 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560236, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RoundConstraintLayout getRoot() {
        return this.a;
    }
}
