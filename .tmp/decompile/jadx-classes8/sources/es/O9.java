package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MediaTrimViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class O9 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final ImageView c;
    public final View d;
    public final ImageView e;
    public final ImageView f;
    public final View g;
    public final TextView h;
    public final RecyclerView i;

    public O9(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, View view, ImageView imageView2, ImageView imageView3, View view2, TextView textView2, RecyclerView recyclerView) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = imageView;
        this.d = view;
        this.e = imageView2;
        this.f = imageView3;
        this.g = view2;
        this.h = textView2;
        this.i = recyclerView;
    }

    public static O9 a(View view) {
        int i = 2131363482;
        TextView textView = (TextView) H5.b.a(view, 2131363482);
        if (textView != null) {
            i = 2131364942;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364942);
            if (imageView != null) {
                i = 2131364944;
                View viewA = H5.b.a(view, 2131364944);
                if (viewA != null) {
                    i = 2131366035;
                    ImageView imageView2 = (ImageView) H5.b.a(view, 2131366035);
                    if (imageView2 != null) {
                        i = 2131366233;
                        ImageView imageView3 = (ImageView) H5.b.a(view, 2131366233);
                        if (imageView3 != null) {
                            i = 2131366235;
                            View viewA2 = H5.b.a(view, 2131366235);
                            if (viewA2 != null) {
                                i = 2131366708;
                                TextView textView2 = (TextView) H5.b.a(view, 2131366708);
                                if (textView2 != null) {
                                    i = 2131367130;
                                    RecyclerView recyclerViewA = H5.b.a(view, 2131367130);
                                    if (recyclerViewA != null) {
                                        return new O9((ConstraintLayout) view, textView, imageView, viewA, imageView2, imageView3, viewA2, textView2, recyclerViewA);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static O9 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560432, viewGroup, false);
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
