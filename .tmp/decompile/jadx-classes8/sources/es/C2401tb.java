package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.tb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PickerSheetSearchResultUserItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2401tb implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final ImageView c;
    public final TextView d;
    public final We e;

    public C2401tb(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView, We we) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = imageView;
        this.d = textView;
        this.e = we;
    }

    public static C2401tb a(View view) {
        int i = 2131363139;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131363139);
        if (constraintLayoutA != null) {
            i = 2131364480;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364480);
            if (imageView != null) {
                i = 2131365411;
                TextView textView = (TextView) H5.b.a(view, 2131365411);
                if (textView != null) {
                    i = 2131366028;
                    View viewA = H5.b.a(view, 2131366028);
                    if (viewA != null) {
                        return new C2401tb((ConstraintLayout) view, constraintLayoutA, imageView, textView, We.a(viewA));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2401tb c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560623, viewGroup, false);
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
