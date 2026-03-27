package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.flexbox.FlexboxLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchImageModuleView;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;
import com.kakao.talk.plusfriend.view.RoundedCornerLayout;
import com.kakao.talk.plusfriend.view.StrikeTextView;

/* JADX INFO: compiled from: PlusCommerceATemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Gb implements H5.a {
    public final ConstraintLayout a;
    public final FlexboxLayout b;
    public final TchImageModuleView c;
    public final RoundedCornerLayout d;
    public final LinearLayout e;
    public final LinearLayout f;
    public final FlexboxLayout g;
    public final TextView h;
    public final TextView i;
    public final StrikeTextView j;
    public final StrikeTextView k;
    public final TextView l;
    public final TextView m;
    public final TextView n;
    public final TchTextModuleView o;

    public Gb(ConstraintLayout constraintLayout, FlexboxLayout flexboxLayout, TchImageModuleView tchImageModuleView, RoundedCornerLayout roundedCornerLayout, LinearLayout linearLayout, LinearLayout linearLayout2, FlexboxLayout flexboxLayout2, TextView textView, TextView textView2, StrikeTextView strikeTextView, StrikeTextView strikeTextView2, TextView textView3, TextView textView4, TextView textView5, TchTextModuleView tchTextModuleView) {
        this.a = constraintLayout;
        this.b = flexboxLayout;
        this.c = tchImageModuleView;
        this.d = roundedCornerLayout;
        this.e = linearLayout;
        this.f = linearLayout2;
        this.g = flexboxLayout2;
        this.h = textView;
        this.i = textView2;
        this.j = strikeTextView;
        this.k = strikeTextView2;
        this.l = textView3;
        this.m = textView4;
        this.n = textView5;
        this.o = tchTextModuleView;
    }

    public static Gb a(View view) {
        int i = 2131363896;
        FlexboxLayout flexboxLayoutA = H5.b.a(view, 2131363896);
        if (flexboxLayoutA != null) {
            i = 2131364230;
            TchImageModuleView tchImageModuleViewA = H5.b.a(view, 2131364230);
            if (tchImageModuleViewA != null) {
                i = 2131364278;
                RoundedCornerLayout roundedCornerLayoutA = H5.b.a(view, 2131364278);
                if (roundedCornerLayoutA != null) {
                    i = 2131365103;
                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365103);
                    if (linearLayout != null) {
                        i = 2131365104;
                        LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131365104);
                        if (linearLayout2 != null) {
                            i = 2131365923;
                            FlexboxLayout flexboxLayoutA2 = H5.b.a(view, 2131365923);
                            if (flexboxLayoutA2 != null) {
                                i = 2131367296;
                                TextView textView = (TextView) H5.b.a(view, 2131367296);
                                if (textView != null) {
                                    i = 2131367370;
                                    TextView textView2 = (TextView) H5.b.a(view, 2131367370);
                                    if (textView2 != null) {
                                        i = 2131367417;
                                        StrikeTextView strikeTextViewA = H5.b.a(view, 2131367417);
                                        if (strikeTextViewA != null) {
                                            i = 2131367423;
                                            StrikeTextView strikeTextViewA2 = H5.b.a(view, 2131367423);
                                            if (strikeTextViewA2 != null) {
                                                i = 2131367438;
                                                TextView textView3 = (TextView) H5.b.a(view, 2131367438);
                                                if (textView3 != null) {
                                                    i = 2131367445;
                                                    TextView textView4 = (TextView) H5.b.a(view, 2131367445);
                                                    if (textView4 != null) {
                                                        i = 2131367469;
                                                        TextView textView5 = (TextView) H5.b.a(view, 2131367469);
                                                        if (textView5 != null) {
                                                            i = 2131367504;
                                                            TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367504);
                                                            if (tchTextModuleViewA != null) {
                                                                return new Gb((ConstraintLayout) view, flexboxLayoutA, tchImageModuleViewA, roundedCornerLayoutA, linearLayout, linearLayout2, flexboxLayoutA2, textView, textView2, strikeTextViewA, strikeTextViewA2, textView3, textView4, textView5, tchTextModuleViewA);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Gb c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560648, viewGroup, false);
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
