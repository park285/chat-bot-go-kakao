package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;

/* JADX INFO: compiled from: MusicWidgetCompact3Binding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Qa implements H5.a {
    public final ConstraintLayout a;
    public final ShapeableImageView b;
    public final TextView c;
    public final ImageButton d;
    public final TextView e;

    public Qa(ConstraintLayout constraintLayout, ShapeableImageView shapeableImageView, TextView textView, ImageButton imageButton, TextView textView2) {
        this.a = constraintLayout;
        this.b = shapeableImageView;
        this.c = textView;
        this.d = imageButton;
        this.e = textView2;
    }

    public static Qa a(View view) {
        int i = 2131362031;
        ShapeableImageView shapeableImageViewA = H5.b.a(view, 2131362031);
        if (shapeableImageViewA != null) {
            i = 2131362101;
            TextView textView = (TextView) H5.b.a(view, 2131362101);
            if (textView != null) {
                i = 2131365819;
                ImageButton imageButton = (ImageButton) H5.b.a(view, 2131365819);
                if (imageButton != null) {
                    i = 2131367154;
                    TextView textView2 = (TextView) H5.b.a(view, 2131367154);
                    if (textView2 != null) {
                        return new Qa((ConstraintLayout) view, shapeableImageViewA, textView, imageButton, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Qa c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560526, viewGroup, false);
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
