package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: nr.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogPickerHeaderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C3006d implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ConstraintLayout c;
    public final TextView d;
    public final ImageButton e;
    public final ImageButton f;

    public C3006d(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, TextView textView, ImageButton imageButton, ImageButton imageButton2) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = constraintLayout2;
        this.d = textView;
        this.e = imageButton;
        this.f = imageButton2;
    }

    public static C3006d a(View view) {
        int i = S2.m.d;
        ImageView imageView = (ImageView) H5.b.a(view, i);
        if (imageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = S2.m.n0;
            TextView textView = (TextView) H5.b.a(view, i);
            if (textView != null) {
                i = S2.m.o0;
                ImageButton imageButton = (ImageButton) H5.b.a(view, i);
                if (imageButton != null) {
                    i = S2.m.u0;
                    ImageButton imageButton2 = (ImageButton) H5.b.a(view, i);
                    if (imageButton2 != null) {
                        return new C3006d(constraintLayout, imageView, constraintLayout, textView, imageButton, imageButton2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C3006d c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.f, viewGroup, false);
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
