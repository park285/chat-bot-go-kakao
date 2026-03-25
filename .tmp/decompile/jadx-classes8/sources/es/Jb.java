package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;
import com.kakao.talk.plusfriend.view.TchCouponLayout;
import com.kakao.talk.widget.RoundedFrameLayout;

/* JADX INFO: compiled from: PlusCouponTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Jb implements H5.a {
    public final TchCouponLayout a;
    public final RoundedFrameLayout b;
    public final Guideline c;
    public final ImageView d;
    public final ImageView e;
    public final TchCouponLayout f;
    public final ConstraintLayout g;
    public final View h;
    public final TextView i;
    public final TchTextModuleView j;
    public final TextView k;
    public final TchTextModuleView l;

    public Jb(TchCouponLayout tchCouponLayout, RoundedFrameLayout roundedFrameLayout, Guideline guideline, ImageView imageView, ImageView imageView2, TchCouponLayout tchCouponLayout2, ConstraintLayout constraintLayout, View view, TextView textView, TchTextModuleView tchTextModuleView, TextView textView2, TchTextModuleView tchTextModuleView2) {
        this.a = tchCouponLayout;
        this.b = roundedFrameLayout;
        this.c = guideline;
        this.d = imageView;
        this.e = imageView2;
        this.f = tchCouponLayout2;
        this.g = constraintLayout;
        this.h = view;
        this.i = textView;
        this.j = tchTextModuleView;
        this.k = textView2;
        this.l = tchTextModuleView2;
    }

    public static Jb a(View view) {
        int i = 2131363891;
        RoundedFrameLayout roundedFrameLayoutA = H5.b.a(view, 2131363891);
        if (roundedFrameLayoutA != null) {
            i = 2131364085;
            Guideline guidelineA = H5.b.a(view, 2131364085);
            if (guidelineA != null) {
                i = 2131364230;
                ImageView imageView = (ImageView) H5.b.a(view, 2131364230);
                if (imageView != null) {
                    i = 2131364497;
                    ImageView imageView2 = (ImageView) H5.b.a(view, 2131364497);
                    if (imageView2 != null) {
                        TchCouponLayout tchCouponLayout = (TchCouponLayout) view;
                        i = 2131364956;
                        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364956);
                        if (constraintLayoutA != null) {
                            i = 2131366242;
                            View viewA = H5.b.a(view, 2131366242);
                            if (viewA != null) {
                                i = 2131367294;
                                TextView textView = (TextView) H5.b.a(view, 2131367294);
                                if (textView != null) {
                                    i = 2131367324;
                                    TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367324);
                                    if (tchTextModuleViewA != null) {
                                        i = 2131367488;
                                        TextView textView2 = (TextView) H5.b.a(view, 2131367488);
                                        if (textView2 != null) {
                                            i = 2131367504;
                                            TchTextModuleView tchTextModuleViewA2 = H5.b.a(view, 2131367504);
                                            if (tchTextModuleViewA2 != null) {
                                                return new Jb(tchCouponLayout, roundedFrameLayoutA, guidelineA, imageView, imageView2, tchCouponLayout, constraintLayoutA, viewA, textView, tchTextModuleViewA, textView2, tchTextModuleViewA2);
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

    public static Jb c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560651, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TchCouponLayout getRoot() {
        return this.a;
    }
}
