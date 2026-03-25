package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.kakao.talk.music.widget.PickButton;

/* JADX INFO: compiled from: MusicWidget1Binding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ka implements H5.a {
    public final ConstraintLayout a;
    public final ShapeableImageView b;
    public final TextView c;
    public final PickButton d;
    public final ImageButton e;
    public final TextView f;

    public Ka(ConstraintLayout constraintLayout, ShapeableImageView shapeableImageView, TextView textView, PickButton pickButton, ImageButton imageButton, TextView textView2) {
        this.a = constraintLayout;
        this.b = shapeableImageView;
        this.c = textView;
        this.d = pickButton;
        this.e = imageButton;
        this.f = textView2;
    }

    public static Ka a(View view) {
        int i = 2131362031;
        ShapeableImageView shapeableImageViewA = H5.b.a(view, 2131362031);
        if (shapeableImageViewA != null) {
            i = 2131362101;
            TextView textView = (TextView) H5.b.a(view, 2131362101);
            if (textView != null) {
                i = 2131365771;
                PickButton pickButtonA = H5.b.a(view, 2131365771);
                if (pickButtonA != null) {
                    i = 2131365819;
                    ImageButton imageButton = (ImageButton) H5.b.a(view, 2131365819);
                    if (imageButton != null) {
                        i = 2131367154;
                        TextView textView2 = (TextView) H5.b.a(view, 2131367154);
                        if (textView2 != null) {
                            return new Ka((ConstraintLayout) view, shapeableImageViewA, textView, pickButtonA, imageButton, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Ka c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560520, viewGroup, false);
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
