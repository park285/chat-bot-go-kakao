package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: MusicWidget2Binding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class La implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final ImageButton c;
    public final TextView d;

    public La(ConstraintLayout constraintLayout, TextView textView, ImageButton imageButton, TextView textView2) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = imageButton;
        this.d = textView2;
    }

    public static La a(View view) {
        int i = 2131362101;
        TextView textView = (TextView) H5.b.a(view, 2131362101);
        if (textView != null) {
            i = 2131365819;
            ImageButton imageButton = (ImageButton) H5.b.a(view, 2131365819);
            if (imageButton != null) {
                i = 2131367154;
                TextView textView2 = (TextView) H5.b.a(view, 2131367154);
                if (textView2 != null) {
                    return new La((ConstraintLayout) view, textView, imageButton, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static La c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560521, viewGroup, false);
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
