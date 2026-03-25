package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.q7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemProfileStickerLevelUpBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2344q7 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;
    public final ConstraintLayout f;
    public final ProgressBar g;
    public final TextView h;
    public final TextView i;

    public C2344q7(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ConstraintLayout constraintLayout2, ProgressBar progressBar, TextView textView, TextView textView2) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = imageView3;
        this.e = imageView4;
        this.f = constraintLayout2;
        this.g = progressBar;
        this.h = textView;
        this.i = textView2;
    }

    public static C2344q7 a(View view) {
        int i = 2131364341;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364341);
        if (imageView != null) {
            i = 2131364345;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131364345);
            if (imageView2 != null) {
                i = 2131364359;
                ImageView imageView3 = (ImageView) H5.b.a(view, 2131364359);
                if (imageView3 != null) {
                    i = 2131364379;
                    ImageView imageView4 = (ImageView) H5.b.a(view, 2131364379);
                    if (imageView4 != null) {
                        i = 2131364860;
                        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364860);
                        if (constraintLayoutA != null) {
                            i = 2131366038;
                            ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131366038);
                            if (progressBar != null) {
                                i = 2131367543;
                                TextView textView = (TextView) H5.b.a(view, 2131367543);
                                if (textView != null) {
                                    i = 2131367568;
                                    TextView textView2 = (TextView) H5.b.a(view, 2131367568);
                                    if (textView2 != null) {
                                        return new C2344q7((ConstraintLayout) view, imageView, imageView2, imageView3, imageView4, constraintLayoutA, progressBar, textView, textView2);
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

    public static C2344q7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560014, viewGroup, false);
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
