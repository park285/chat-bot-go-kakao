package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: FontSizeControllerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class N3 implements H5.a {
    public final FrameLayout a;
    public final ImageButton b;
    public final ImageButton c;
    public final LinearLayoutCompat d;
    public final ConstraintLayout e;
    public final TextView f;

    public N3(FrameLayout frameLayout, ImageButton imageButton, ImageButton imageButton2, LinearLayoutCompat linearLayoutCompat, ConstraintLayout constraintLayout, TextView textView) {
        this.a = frameLayout;
        this.b = imageButton;
        this.c = imageButton2;
        this.d = linearLayoutCompat;
        this.e = constraintLayout;
        this.f = textView;
    }

    public static N3 a(View view) {
        int i = 2131362377;
        ImageButton imageButton = (ImageButton) H5.b.a(view, 2131362377);
        if (imageButton != null) {
            i = 2131362481;
            ImageButton imageButton2 = (ImageButton) H5.b.a(view, 2131362481);
            if (imageButton2 != null) {
                i = 2131362486;
                LinearLayoutCompat linearLayoutCompatA = H5.b.a(view, 2131362486);
                if (linearLayoutCompatA != null) {
                    i = 2131364866;
                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364866);
                    if (constraintLayoutA != null) {
                        i = 2131367331;
                        TextView textView = (TextView) H5.b.a(view, 2131367331);
                        if (textView != null) {
                            return new N3((FrameLayout) view, imageButton, imageButton2, linearLayoutCompatA, constraintLayoutA, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static N3 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static N3 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559445, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
