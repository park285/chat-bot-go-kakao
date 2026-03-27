package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;

/* JADX INFO: compiled from: MusicWidgetCompact4Binding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ra implements H5.a {
    public final CardView a;
    public final ImageView b;
    public final TextView c;
    public final ImageButton d;
    public final TextView e;

    public Ra(CardView cardView, ImageView imageView, TextView textView, ImageButton imageButton, TextView textView2) {
        this.a = cardView;
        this.b = imageView;
        this.c = textView;
        this.d = imageButton;
        this.e = textView2;
    }

    public static Ra a(View view) {
        int i = 2131362031;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362031);
        if (imageView != null) {
            i = 2131362101;
            TextView textView = (TextView) H5.b.a(view, 2131362101);
            if (textView != null) {
                i = 2131365819;
                ImageButton imageButton = (ImageButton) H5.b.a(view, 2131365819);
                if (imageButton != null) {
                    i = 2131367154;
                    TextView textView2 = (TextView) H5.b.a(view, 2131367154);
                    if (textView2 != null) {
                        return new Ra((CardView) view, imageView, textView, imageButton, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Ra c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560527, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardView getRoot() {
        return this.a;
    }
}
