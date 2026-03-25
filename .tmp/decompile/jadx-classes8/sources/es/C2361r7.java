package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: renamed from: es.r7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemProfileStickerLinkBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2361r7 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final ProgressBar c;
    public final ProgressBar d;
    public final MaterialCardView e;
    public final ConstraintLayout f;
    public final AppCompatImageView g;
    public final FrameLayout h;
    public final FrameLayout i;
    public final AppCompatImageView j;
    public final TextView k;
    public final ImageView l;

    public C2361r7(ConstraintLayout constraintLayout, TextView textView, ProgressBar progressBar, ProgressBar progressBar2, MaterialCardView materialCardView, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, FrameLayout frameLayout, FrameLayout frameLayout2, AppCompatImageView appCompatImageView2, TextView textView2, ImageView imageView) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = progressBar;
        this.d = progressBar2;
        this.e = materialCardView;
        this.f = constraintLayout2;
        this.g = appCompatImageView;
        this.h = frameLayout;
        this.i = frameLayout2;
        this.j = appCompatImageView2;
        this.k = textView2;
        this.l = imageView;
    }

    public static C2361r7 a(View view) {
        int i = 2131365038;
        TextView textView = (TextView) H5.b.a(view, 2131365038);
        if (textView != null) {
            i = 2131365043;
            ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131365043);
            if (progressBar != null) {
                i = 2131365044;
                ProgressBar progressBar2 = (ProgressBar) H5.b.a(view, 2131365044);
                if (progressBar2 != null) {
                    i = 2131365049;
                    MaterialCardView materialCardViewA = H5.b.a(view, 2131365049);
                    if (materialCardViewA != null) {
                        i = 2131365051;
                        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131365051);
                        if (constraintLayoutA != null) {
                            i = 2131365052;
                            AppCompatImageView appCompatImageViewA = H5.b.a(view, 2131365052);
                            if (appCompatImageViewA != null) {
                                i = 2131365053;
                                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365053);
                                if (frameLayout != null) {
                                    i = 2131365054;
                                    FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131365054);
                                    if (frameLayout2 != null) {
                                        i = 2131365055;
                                        AppCompatImageView appCompatImageViewA2 = H5.b.a(view, 2131365055);
                                        if (appCompatImageViewA2 != null) {
                                            i = 2131365064;
                                            TextView textView2 = (TextView) H5.b.a(view, 2131365064);
                                            if (textView2 != null) {
                                                i = 2131366507;
                                                ImageView imageView = (ImageView) H5.b.a(view, 2131366507);
                                                if (imageView != null) {
                                                    return new C2361r7((ConstraintLayout) view, textView, progressBar, progressBar2, materialCardViewA, constraintLayoutA, appCompatImageViewA, frameLayout, frameLayout2, appCompatImageViewA2, textView2, imageView);
                                                }
                                            }
                                        }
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

    public static C2361r7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560015, viewGroup, false);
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
