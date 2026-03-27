package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.h8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemViewChatToolMediaShowAllBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2184h8 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ImageView c;
    public final TextView d;

    public C2184h8(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = textView;
    }

    public static C2184h8 a(View view) {
        int i = 2131364506;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364506);
        if (imageView != null) {
            i = 2131364536;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131364536);
            if (imageView2 != null) {
                i = 2131367413;
                TextView textView = (TextView) H5.b.a(view, 2131367413);
                if (textView != null) {
                    return new C2184h8((ConstraintLayout) view, imageView, imageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2184h8 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560086, viewGroup, false);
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
