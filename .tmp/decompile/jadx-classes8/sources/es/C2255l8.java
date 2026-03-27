package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.l8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemViewKeyboardToolbarBannerSlotBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2255l8 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final ImageView c;
    public final TextView d;

    public C2255l8(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, TextView textView2) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = imageView;
        this.d = textView2;
    }

    public static C2255l8 a(View view) {
        int i = 2131362361;
        TextView textView = (TextView) H5.b.a(view, 2131362361);
        if (textView != null) {
            i = 2131364536;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364536);
            if (imageView != null) {
                i = 2131367504;
                TextView textView2 = (TextView) H5.b.a(view, 2131367504);
                if (textView2 != null) {
                    return new C2255l8((ConstraintLayout) view, textView, imageView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2255l8 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560090, viewGroup, false);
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
