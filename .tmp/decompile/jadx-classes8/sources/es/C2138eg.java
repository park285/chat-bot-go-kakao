package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.eg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchAdminPostMenuTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2138eg implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final Cb c;
    public final ConstraintLayout d;

    public C2138eg(ConstraintLayout constraintLayout, ImageView imageView, Cb cb, ConstraintLayout constraintLayout2) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = cb;
        this.d = constraintLayout2;
    }

    public static C2138eg a(View view) {
        int i = 2131364545;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364545);
        if (imageView != null) {
            i = 2131364809;
            View viewA = H5.b.a(view, 2131364809);
            if (viewA != null) {
                Cb cbA = Cb.a(viewA);
                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364830);
                if (constraintLayoutA != null) {
                    return new C2138eg((ConstraintLayout) view, imageView, cbA, constraintLayoutA);
                }
                i = 2131364830;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2138eg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561574, viewGroup, false);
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
