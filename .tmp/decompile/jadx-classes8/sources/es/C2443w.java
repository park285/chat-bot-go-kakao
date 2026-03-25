package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.DottedParagraphView;

/* JADX INFO: renamed from: es.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityMemorialBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2443w implements H5.a {
    public final ScrollView a;
    public final ConstraintLayout b;
    public final View c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final DottedParagraphView g;
    public final DottedParagraphView h;
    public final DottedParagraphView i;
    public final DottedParagraphView j;

    public C2443w(ScrollView scrollView, ConstraintLayout constraintLayout, View view, ImageView imageView, TextView textView, TextView textView2, DottedParagraphView dottedParagraphView, DottedParagraphView dottedParagraphView2, DottedParagraphView dottedParagraphView3, DottedParagraphView dottedParagraphView4) {
        this.a = scrollView;
        this.b = constraintLayout;
        this.c = view;
        this.d = imageView;
        this.e = textView;
        this.f = textView2;
        this.g = dottedParagraphView;
        this.h = dottedParagraphView2;
        this.i = dottedParagraphView3;
        this.j = dottedParagraphView4;
    }

    public static C2443w a(View view) {
        int i = 2131362986;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362986);
        if (constraintLayoutA != null) {
            i = 2131363264;
            View viewA = H5.b.a(view, 2131363264);
            if (viewA != null) {
                i = 2131364544;
                ImageView imageView = (ImageView) H5.b.a(view, 2131364544);
                if (imageView != null) {
                    i = 2131364564;
                    TextView textView = (TextView) H5.b.a(view, 2131364564);
                    if (textView != null) {
                        i = 2131364572;
                        TextView textView2 = (TextView) H5.b.a(view, 2131364572);
                        if (textView2 != null) {
                            i = 2131367358;
                            DottedParagraphView dottedParagraphViewA = H5.b.a(view, 2131367358);
                            if (dottedParagraphViewA != null) {
                                i = 2131367359;
                                DottedParagraphView dottedParagraphViewA2 = H5.b.a(view, 2131367359);
                                if (dottedParagraphViewA2 != null) {
                                    i = 2131367360;
                                    DottedParagraphView dottedParagraphViewA3 = H5.b.a(view, 2131367360);
                                    if (dottedParagraphViewA3 != null) {
                                        i = 2131367361;
                                        DottedParagraphView dottedParagraphViewA4 = H5.b.a(view, 2131367361);
                                        if (dottedParagraphViewA4 != null) {
                                            return new C2443w((ScrollView) view, constraintLayoutA, viewA, imageView, textView, textView2, dottedParagraphViewA, dottedParagraphViewA2, dottedParagraphViewA3, dottedParagraphViewA4);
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

    public static C2443w c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2443w d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558470, viewGroup, false);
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
