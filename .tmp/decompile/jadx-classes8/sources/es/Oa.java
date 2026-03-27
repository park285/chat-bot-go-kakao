package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: MusicWidgetCompact1Binding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Oa implements H5.a {
    public final LinearLayout a;
    public final ImageButton b;
    public final TextView c;

    public Oa(LinearLayout linearLayout, ImageButton imageButton, TextView textView) {
        this.a = linearLayout;
        this.b = imageButton;
        this.c = textView;
    }

    public static Oa a(View view) {
        int i = 2131365819;
        ImageButton imageButton = (ImageButton) H5.b.a(view, 2131365819);
        if (imageButton != null) {
            i = 2131367154;
            TextView textView = (TextView) H5.b.a(view, 2131367154);
            if (textView != null) {
                return new Oa((LinearLayout) view, imageButton, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Oa c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560524, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
