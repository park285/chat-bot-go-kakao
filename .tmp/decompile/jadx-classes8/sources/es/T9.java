package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.DottedParagraphView;

/* JADX INFO: compiled from: MemorialBottomSheetBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class T9 implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final View c;
    public final ImageView d;
    public final ScrollView e;
    public final DottedParagraphView f;
    public final DottedParagraphView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;

    public T9(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, View view, ImageView imageView, ScrollView scrollView, DottedParagraphView dottedParagraphView, DottedParagraphView dottedParagraphView2, TextView textView, TextView textView2, TextView textView3) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = view;
        this.d = imageView;
        this.e = scrollView;
        this.f = dottedParagraphView;
        this.g = dottedParagraphView2;
        this.h = textView;
        this.i = textView2;
        this.j = textView3;
    }

    public static T9 a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = 2131363264;
        View viewA = H5.b.a(view, 2131363264);
        if (viewA != null) {
            i = 2131364544;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364544);
            if (imageView != null) {
                i = 2131364911;
                ScrollView scrollView = (ScrollView) H5.b.a(view, 2131364911);
                if (scrollView != null) {
                    i = 2131365253;
                    DottedParagraphView dottedParagraphViewA = H5.b.a(view, 2131365253);
                    if (dottedParagraphViewA != null) {
                        i = 2131365254;
                        DottedParagraphView dottedParagraphViewA2 = H5.b.a(view, 2131365254);
                        if (dottedParagraphViewA2 != null) {
                            i = 2131367418;
                            TextView textView = (TextView) H5.b.a(view, 2131367418);
                            if (textView != null) {
                                i = 2131367426;
                                TextView textView2 = (TextView) H5.b.a(view, 2131367426);
                                if (textView2 != null) {
                                    i = 2131367427;
                                    TextView textView3 = (TextView) H5.b.a(view, 2131367427);
                                    if (textView3 != null) {
                                        return new T9(constraintLayout, constraintLayout, viewA, imageView, scrollView, dottedParagraphViewA, dottedParagraphViewA2, textView, textView2, textView3);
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

    public static T9 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static T9 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560438, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
