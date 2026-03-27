package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/* JADX INFO: renamed from: es.qf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: QrWidgetConfigureActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2352qf implements H5.a {
    public final ScrollView a;
    public final LinearLayout b;
    public final C2334pf c;
    public final C2334pf d;
    public final ImageView e;
    public final C2334pf f;
    public final C2334pf g;
    public final TextView h;

    public C2352qf(ScrollView scrollView, LinearLayout linearLayout, C2334pf c2334pf, C2334pf c2334pf2, ImageView imageView, C2334pf c2334pf3, C2334pf c2334pf4, TextView textView) {
        this.a = scrollView;
        this.b = linearLayout;
        this.c = c2334pf;
        this.d = c2334pf2;
        this.e = imageView;
        this.f = c2334pf3;
        this.g = c2334pf4;
        this.h = textView;
    }

    public static C2352qf a(View view) {
        int i = 2131362947;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362947);
        if (linearLayout != null) {
            i = 2131363057;
            View viewA = H5.b.a(view, 2131363057);
            if (viewA != null) {
                C2334pf c2334pfA = C2334pf.a(viewA);
                i = 2131363058;
                View viewA2 = H5.b.a(view, 2131363058);
                if (viewA2 != null) {
                    C2334pf c2334pfA2 = C2334pf.a(viewA2);
                    i = 2131363059;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131363059);
                    if (imageView != null) {
                        i = 2131363060;
                        View viewA3 = H5.b.a(view, 2131363060);
                        if (viewA3 != null) {
                            C2334pf c2334pfA3 = C2334pf.a(viewA3);
                            i = 2131363061;
                            View viewA4 = H5.b.a(view, 2131363061);
                            if (viewA4 != null) {
                                C2334pf c2334pfA4 = C2334pf.a(viewA4);
                                i = 2131366417;
                                TextView textView = (TextView) H5.b.a(view, 2131366417);
                                if (textView != null) {
                                    return new C2352qf((ScrollView) view, linearLayout, c2334pfA, c2334pfA2, imageView, c2334pfA3, c2334pfA4, textView);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2352qf c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2352qf d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560921, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.a;
    }
}
