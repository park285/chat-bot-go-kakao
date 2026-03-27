package Qp;

import Kp.j;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: ItemMediaSelectedPreviewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class e implements H5.a {
    public final ConstraintLayout a;
    public final View b;
    public final ImageView c;
    public final MaterialCardView d;

    public e(ConstraintLayout constraintLayout, View view, ImageView imageView, MaterialCardView materialCardView) {
        this.a = constraintLayout;
        this.b = view;
        this.c = imageView;
        this.d = materialCardView;
    }

    public static e a(View view) {
        MaterialCardView materialCardViewA;
        int i = Kp.h.r;
        View viewA = H5.b.a(view, i);
        if (viewA != null) {
            i = Kp.h.w;
            ImageView imageView = (ImageView) H5.b.a(view, i);
            if (imageView != null && (materialCardViewA = H5.b.a(view, (i = Kp.h.x))) != null) {
                return new e((ConstraintLayout) view, viewA, imageView, materialCardViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static e c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(j.h, viewGroup, false);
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
