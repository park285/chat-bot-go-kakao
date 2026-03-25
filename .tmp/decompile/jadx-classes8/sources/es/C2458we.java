package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.we, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileEditorEditTabBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2458we implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final View c;
    public final View d;

    public C2458we(ConstraintLayout constraintLayout, ImageView imageView, View view, View view2) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = view;
        this.d = view2;
    }

    public static C2458we a(View view) {
        int i = 2131363395;
        ImageView imageView = (ImageView) H5.b.a(view, 2131363395);
        if (imageView != null) {
            i = 2131363396;
            View viewA = H5.b.a(view, 2131363396);
            if (viewA != null) {
                i = 2131363397;
                View viewA2 = H5.b.a(view, 2131363397);
                if (viewA2 != null) {
                    return new C2458we((ConstraintLayout) view, imageView, viewA, viewA2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2458we c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2458we d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560860, viewGroup, false);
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
