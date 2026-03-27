package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.n3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EditedWebpPreviewLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2286n3 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ImageView c;
    public final ImageView d;

    public C2286n3(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = imageView3;
    }

    public static C2286n3 a(View view) {
        int i = 2131363511;
        ImageView imageView = (ImageView) H5.b.a(view, 2131363511);
        if (imageView != null) {
            i = 2131364578;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131364578);
            if (imageView2 != null) {
                i = 2131365909;
                ImageView imageView3 = (ImageView) H5.b.a(view, 2131365909);
                if (imageView3 != null) {
                    return new C2286n3((ConstraintLayout) view, imageView, imageView2, imageView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2286n3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559394, viewGroup, false);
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
