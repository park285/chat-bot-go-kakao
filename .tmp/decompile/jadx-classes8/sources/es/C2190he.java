package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.he, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileEditCategoryItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2190he implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final View c;
    public final View d;
    public final View e;
    public final TextView f;

    public C2190he(ConstraintLayout constraintLayout, ImageView imageView, View view, View view2, View view3, TextView textView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = view;
        this.d = view2;
        this.e = view3;
        this.f = textView;
    }

    public static C2190he a(View view) {
        int i = 2131365450;
        ImageView imageView = (ImageView) H5.b.a(view, 2131365450);
        if (imageView != null) {
            i = 2131366438;
            View viewA = H5.b.a(view, 2131366438);
            if (viewA != null) {
                i = 2131366439;
                View viewA2 = H5.b.a(view, 2131366439);
                if (viewA2 != null) {
                    i = 2131366440;
                    View viewA3 = H5.b.a(view, 2131366440);
                    if (viewA3 != null) {
                        i = 2131367154;
                        TextView textView = (TextView) H5.b.a(view, 2131367154);
                        if (textView != null) {
                            return new C2190he((ConstraintLayout) view, imageView, viewA, viewA2, viewA3, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2190he c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560843, viewGroup, false);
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
