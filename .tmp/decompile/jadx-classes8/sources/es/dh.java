package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.CircleProgress;

/* JADX INFO: compiled from: ViewDataRestoreProgressBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class dh implements H5.a {
    public final ConstraintLayout a;
    public final CircleProgress b;
    public final View c;
    public final TextView d;
    public final ImageView e;

    public dh(ConstraintLayout constraintLayout, CircleProgress circleProgress, View view, TextView textView, ImageView imageView) {
        this.a = constraintLayout;
        this.b = circleProgress;
        this.c = view;
        this.d = textView;
        this.e = imageView;
    }

    public static dh a(View view) {
        int i = 2131362825;
        CircleProgress circleProgressA = H5.b.a(view, 2131362825);
        if (circleProgressA != null) {
            i = 2131362921;
            View viewA = H5.b.a(view, 2131362921);
            if (viewA != null) {
                i = 2131365759;
                TextView textView = (TextView) H5.b.a(view, 2131365759);
                if (textView != null) {
                    i = 2131367807;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131367807);
                    if (imageView != null) {
                        return new dh((ConstraintLayout) view, circleProgressA, viewA, textView, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static dh c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561653, viewGroup, false);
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
