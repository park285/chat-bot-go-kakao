package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.ad, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendVisualizationObjectFieldItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2062ad implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final TextView c;

    public C2062ad(ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = textView;
    }

    public static C2062ad a(View view) {
        int i = 2131364536;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364536);
        if (imageView != null) {
            i = 2131367379;
            TextView textView = (TextView) H5.b.a(view, 2131367379);
            if (textView != null) {
                return new C2062ad((ConstraintLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2062ad c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560756, viewGroup, false);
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
