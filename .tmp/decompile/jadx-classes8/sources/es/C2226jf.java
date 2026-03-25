package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;

/* JADX INFO: renamed from: es.jf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProifleMeBadgeInfoDialogBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2226jf implements H5.a {
    public final FrameLayout a;
    public final View b;
    public final ImageButton c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final TextView i;

    public C2226jf(FrameLayout frameLayout, View view, ImageButton imageButton, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.a = frameLayout;
        this.b = view;
        this.c = imageButton;
        this.d = textView;
        this.e = textView2;
        this.f = textView3;
        this.g = textView4;
        this.h = textView5;
        this.i = textView6;
    }

    public static C2226jf a(View view) {
        int i = 2131363264;
        View viewA = H5.b.a(view, 2131363264);
        if (viewA != null) {
            i = 2131364519;
            ImageButton imageButton = (ImageButton) H5.b.a(view, 2131364519);
            if (imageButton != null) {
                i = 2131367364;
                TextView textView = (TextView) H5.b.a(view, 2131367364);
                if (textView != null) {
                    i = 2131367479;
                    TextView textView2 = (TextView) H5.b.a(view, 2131367479);
                    if (textView2 != null) {
                        i = 2131367480;
                        TextView textView3 = (TextView) H5.b.a(view, 2131367480);
                        if (textView3 != null) {
                            i = 2131367484;
                            TextView textView4 = (TextView) H5.b.a(view, 2131367484);
                            if (textView4 != null) {
                                i = 2131367485;
                                TextView textView5 = (TextView) H5.b.a(view, 2131367485);
                                if (textView5 != null) {
                                    i = 2131367504;
                                    TextView textView6 = (TextView) H5.b.a(view, 2131367504);
                                    if (textView6 != null) {
                                        return new C2226jf((FrameLayout) view, viewA, imageButton, textView, textView2, textView3, textView4, textView5, textView6);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2226jf c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2226jf d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560906, viewGroup, false);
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
