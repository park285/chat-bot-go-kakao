package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.q9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LinkifyGiftDirectTriggerButtonLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2346q9 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final RelativeLayout c;
    public final ConstraintLayout d;
    public final RelativeLayout e;
    public final TextView f;

    public C2346q9(ConstraintLayout constraintLayout, ImageView imageView, RelativeLayout relativeLayout, ConstraintLayout constraintLayout2, RelativeLayout relativeLayout2, TextView textView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = relativeLayout;
        this.d = constraintLayout2;
        this.e = relativeLayout2;
        this.f = textView;
    }

    public static C2346q9 a(View view) {
        int i = 2131364182;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364182);
        if (imageView != null) {
            i = 2131364197;
            RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131364197);
            if (relativeLayout != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = 2131367016;
                RelativeLayout relativeLayout2 = (RelativeLayout) H5.b.a(view, 2131367016);
                if (relativeLayout2 != null) {
                    i = 2131367270;
                    TextView textView = (TextView) H5.b.a(view, 2131367270);
                    if (textView != null) {
                        return new C2346q9(constraintLayout, imageView, relativeLayout, constraintLayout, relativeLayout2, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2346q9 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2346q9 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560373, viewGroup, false);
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
