package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;
import com.kakao.talk.plusfriend.view.StrikeTextView;

/* JADX INFO: renamed from: es.ud, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusLeverageCommerceInReservationCollageItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2421ud implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final Guideline c;
    public final ImageView d;
    public final ConstraintLayout e;
    public final LinearLayout f;
    public final ConstraintLayout g;
    public final TextView h;
    public final TextView i;
    public final StrikeTextView j;
    public final TextView k;
    public final TextView l;
    public final TextView m;
    public final TextView n;
    public final TchTextModuleView o;

    public C2421ud(ConstraintLayout constraintLayout, TextView textView, Guideline guideline, ImageView imageView, ConstraintLayout constraintLayout2, LinearLayout linearLayout, ConstraintLayout constraintLayout3, TextView textView2, TextView textView3, StrikeTextView strikeTextView, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TchTextModuleView tchTextModuleView) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = guideline;
        this.d = imageView;
        this.e = constraintLayout2;
        this.f = linearLayout;
        this.g = constraintLayout3;
        this.h = textView2;
        this.i = textView3;
        this.j = strikeTextView;
        this.k = textView4;
        this.l = textView5;
        this.m = textView6;
        this.n = textView7;
        this.o = tchTextModuleView;
    }

    public static C2421ud a(View view) {
        int i = 2131363252;
        TextView textView = (TextView) H5.b.a(view, 2131363252);
        if (textView != null) {
            i = 2131364093;
            Guideline guidelineA = H5.b.a(view, 2131364093);
            if (guidelineA != null) {
                i = 2131364557;
                ImageView imageView = (ImageView) H5.b.a(view, 2131364557);
                if (imageView != null) {
                    i = 2131364806;
                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364806);
                    if (constraintLayoutA != null) {
                        i = 2131364837;
                        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131364837);
                        if (linearLayout != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                            i = 2131367296;
                            TextView textView2 = (TextView) H5.b.a(view, 2131367296);
                            if (textView2 != null) {
                                i = 2131367297;
                                TextView textView3 = (TextView) H5.b.a(view, 2131367297);
                                if (textView3 != null) {
                                    i = 2131367422;
                                    StrikeTextView strikeTextViewA = H5.b.a(view, 2131367422);
                                    if (strikeTextViewA != null) {
                                        i = 2131367488;
                                        TextView textView4 = (TextView) H5.b.a(view, 2131367488);
                                        if (textView4 != null) {
                                            i = 2131367492;
                                            TextView textView5 = (TextView) H5.b.a(view, 2131367492);
                                            if (textView5 != null) {
                                                i = 2131367493;
                                                TextView textView6 = (TextView) H5.b.a(view, 2131367493);
                                                if (textView6 != null) {
                                                    i = 2131367494;
                                                    TextView textView7 = (TextView) H5.b.a(view, 2131367494);
                                                    if (textView7 != null) {
                                                        i = 2131367504;
                                                        TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367504);
                                                        if (tchTextModuleViewA != null) {
                                                            return new C2421ud(constraintLayout, textView, guidelineA, imageView, constraintLayoutA, linearLayout, constraintLayout, textView2, textView3, strikeTextViewA, textView4, textView5, textView6, textView7, tchTextModuleViewA);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2421ud c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560780, viewGroup, false);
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
