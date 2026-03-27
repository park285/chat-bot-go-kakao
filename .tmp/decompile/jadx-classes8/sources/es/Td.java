package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kakao.talk.widget.RoundedFrameLayout;

/* JADX INFO: compiled from: PopupProfileEditBannerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Td implements H5.a {
    public final RoundedFrameLayout a;
    public final RelativeLayout b;
    public final ImageView c;
    public final ImageView d;
    public final LinearLayout e;
    public final TextView f;

    public Td(RoundedFrameLayout roundedFrameLayout, RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, TextView textView) {
        this.a = roundedFrameLayout;
        this.b = relativeLayout;
        this.c = imageView;
        this.d = imageView2;
        this.e = linearLayout;
        this.f = textView;
    }

    public static Td a(View view) {
        int i = 2131362995;
        RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131362995);
        if (relativeLayout != null) {
            i = 2131364313;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364313);
            if (imageView != null) {
                i = 2131364344;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131364344);
                if (imageView2 != null) {
                    i = 2131365094;
                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365094);
                    if (linearLayout != null) {
                        i = 2131367592;
                        TextView textView = (TextView) H5.b.a(view, 2131367592);
                        if (textView != null) {
                            return new Td((RoundedFrameLayout) view, relativeLayout, imageView, imageView2, linearLayout, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Td c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Td d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560810, viewGroup, false);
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
