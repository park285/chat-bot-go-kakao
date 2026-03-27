package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: PlusReactionTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Fd implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ConstraintLayout c;
    public final ConstraintLayout d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;

    public Fd(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = constraintLayout2;
        this.d = constraintLayout3;
        this.e = textView;
        this.f = textView2;
        this.g = textView3;
        this.h = textView4;
    }

    public static Fd a(View view) {
        int i = 2131364548;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364548);
        if (imageView != null) {
            i = 2131364950;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364950);
            if (constraintLayoutA != null) {
                i = 2131366241;
                ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131366241);
                if (constraintLayoutA2 != null) {
                    i = 2131367330;
                    TextView textView = (TextView) H5.b.a(view, 2131367330);
                    if (textView != null) {
                        i = 2131367344;
                        TextView textView2 = (TextView) H5.b.a(view, 2131367344);
                        if (textView2 != null) {
                            i = 2131367404;
                            TextView textView3 = (TextView) H5.b.a(view, 2131367404);
                            if (textView3 != null) {
                                i = 2131367467;
                                TextView textView4 = (TextView) H5.b.a(view, 2131367467);
                                if (textView4 != null) {
                                    return new Fd((ConstraintLayout) view, imageView, constraintLayoutA, constraintLayoutA2, textView, textView2, textView3, textView4);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Fd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560793, viewGroup, false);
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
