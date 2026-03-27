package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;
import com.kakao.talk.widget.RoundedImageView;

/* JADX INFO: compiled from: PlusStoreProfileTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Kd implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final RoundedImageView c;
    public final ImageView d;
    public final ConstraintLayout e;
    public final LinearLayout f;
    public final ConstraintLayout g;
    public final TchTextModuleView h;
    public final TchTextModuleView i;

    public Kd(ConstraintLayout constraintLayout, ImageView imageView, RoundedImageView roundedImageView, ImageView imageView2, ConstraintLayout constraintLayout2, LinearLayout linearLayout, ConstraintLayout constraintLayout3, TchTextModuleView tchTextModuleView, TchTextModuleView tchTextModuleView2) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = roundedImageView;
        this.d = imageView2;
        this.e = constraintLayout2;
        this.f = linearLayout;
        this.g = constraintLayout3;
        this.h = tchTextModuleView;
        this.i = tchTextModuleView2;
    }

    public static Kd a(View view) {
        int i = 2131364500;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364500);
        if (imageView != null) {
            i = 2131364535;
            RoundedImageView roundedImageViewA = H5.b.a(view, 2131364535);
            if (roundedImageViewA != null) {
                i = 2131364553;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131364553);
                if (imageView2 != null) {
                    i = 2131364818;
                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364818);
                    if (constraintLayoutA != null) {
                        i = 2131364819;
                        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131364819);
                        if (linearLayout != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                            i = 2131367449;
                            TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367449);
                            if (tchTextModuleViewA != null) {
                                i = 2131367504;
                                TchTextModuleView tchTextModuleViewA2 = H5.b.a(view, 2131367504);
                                if (tchTextModuleViewA2 != null) {
                                    return new Kd(constraintLayout, imageView, roundedImageViewA, imageView2, constraintLayoutA, linearLayout, constraintLayout, tchTextModuleViewA, tchTextModuleViewA2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Kd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560798, viewGroup, false);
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
