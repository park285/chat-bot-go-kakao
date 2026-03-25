package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.vc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendFullViewToolbarBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2438vc implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;
    public final ConstraintLayout f;

    public C2438vc(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ConstraintLayout constraintLayout2) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = imageView3;
        this.e = imageView4;
        this.f = constraintLayout2;
    }

    public static C2438vc a(View view) {
        int i = 2131362372;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362372);
        if (imageView != null) {
            i = 2131362446;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131362446);
            if (imageView2 != null) {
                i = 2131362477;
                ImageView imageView3 = (ImageView) H5.b.a(view, 2131362477);
                if (imageView3 != null) {
                    i = 2131364541;
                    ImageView imageView4 = (ImageView) H5.b.a(view, 2131364541);
                    if (imageView4 != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        return new C2438vc(constraintLayout, imageView, imageView2, imageView3, imageView4, constraintLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2438vc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560706, viewGroup, false);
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
