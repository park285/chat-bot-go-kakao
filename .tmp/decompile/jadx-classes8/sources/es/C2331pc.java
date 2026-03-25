package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/* JADX INFO: renamed from: es.pc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendFragmentProfileCreateGuideBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2331pc implements H5.a {
    public final LinearLayout a;
    public final ImageView b;
    public final ScrollView c;
    public final TextView d;

    public C2331pc(LinearLayout linearLayout, ImageView imageView, ScrollView scrollView, TextView textView) {
        this.a = linearLayout;
        this.b = imageView;
        this.c = scrollView;
        this.d = textView;
    }

    public static C2331pc a(View view) {
        int i = 2131364512;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364512);
        if (imageView != null) {
            i = 2131366343;
            ScrollView scrollView = (ScrollView) H5.b.a(view, 2131366343);
            if (scrollView != null) {
                i = 2131367337;
                TextView textView = (TextView) H5.b.a(view, 2131367337);
                if (textView != null) {
                    return new C2331pc((LinearLayout) view, imageView, scrollView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2331pc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560700, viewGroup, false);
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
