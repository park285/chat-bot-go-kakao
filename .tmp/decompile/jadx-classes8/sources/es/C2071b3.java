package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;

/* JADX INFO: renamed from: es.b3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogQrResultFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2071b3 implements H5.a {
    public final FrameLayout a;
    public final ImageView b;
    public final TextView c;
    public final Guideline d;
    public final Guideline e;
    public final Guideline f;
    public final Guideline g;
    public final ImageView h;
    public final ConstraintLayout i;
    public final TextView j;
    public final TextView k;

    public C2071b3(FrameLayout frameLayout, ImageView imageView, TextView textView, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, ImageView imageView2, ConstraintLayout constraintLayout, TextView textView2, TextView textView3) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = textView;
        this.d = guideline;
        this.e = guideline2;
        this.f = guideline3;
        this.g = guideline4;
        this.h = imageView2;
        this.i = constraintLayout;
        this.j = textView2;
        this.k = textView3;
    }

    public static C2071b3 a(View view) {
        int i = 2131362852;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362852);
        if (imageView != null) {
            i = 2131363190;
            TextView textView = (TextView) H5.b.a(view, 2131363190);
            if (textView != null) {
                i = 2131364091;
                Guideline guidelineA = H5.b.a(view, 2131364091);
                if (guidelineA != null) {
                    i = 2131364092;
                    Guideline guidelineA2 = H5.b.a(view, 2131364092);
                    if (guidelineA2 != null) {
                        i = 2131364099;
                        Guideline guidelineA3 = H5.b.a(view, 2131364099);
                        if (guidelineA3 != null) {
                            i = 2131364100;
                            Guideline guidelineA4 = H5.b.a(view, 2131364100);
                            if (guidelineA4 != null) {
                                i = 2131364182;
                                ImageView imageView2 = (ImageView) H5.b.a(view, 2131364182);
                                if (imageView2 != null) {
                                    i = 2131364197;
                                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364197);
                                    if (constraintLayoutA != null) {
                                        i = 2131365624;
                                        TextView textView2 = (TextView) H5.b.a(view, 2131365624);
                                        if (textView2 != null) {
                                            i = 2131367154;
                                            TextView textView3 = (TextView) H5.b.a(view, 2131367154);
                                            if (textView3 != null) {
                                                return new C2071b3((FrameLayout) view, imageView, textView, guidelineA, guidelineA2, guidelineA3, guidelineA4, imageView2, constraintLayoutA, textView2, textView3);
                                            }
                                        }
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

    public static C2071b3 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2071b3 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559373, viewGroup, false);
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
