package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.moretab.ui.MoreTabAdjustableThemeTextView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.ha, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabSectionGamePlayBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2186ha implements H5.a {
    public final LinearLayout a;
    public final CardView b;
    public final ConstraintLayout c;
    public final View d;
    public final LinearLayout e;
    public final LinearLayout f;
    public final RecyclerView g;
    public final MoreTabAdjustableThemeTextView h;
    public final MoreTabAdjustableThemeTextView i;
    public final MoreTabAdjustableThemeTextView j;
    public final MoreTabAdjustableThemeTextView k;
    public final MoreTabAdjustableThemeTextView l;
    public final ThemeTextView m;

    public C2186ha(LinearLayout linearLayout, CardView cardView, ConstraintLayout constraintLayout, View view, LinearLayout linearLayout2, LinearLayout linearLayout3, RecyclerView recyclerView, MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextView, MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextView2, MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextView3, MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextView4, MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextView5, ThemeTextView themeTextView) {
        this.a = linearLayout;
        this.b = cardView;
        this.c = constraintLayout;
        this.d = view;
        this.e = linearLayout2;
        this.f = linearLayout3;
        this.g = recyclerView;
        this.h = moreTabAdjustableThemeTextView;
        this.i = moreTabAdjustableThemeTextView2;
        this.j = moreTabAdjustableThemeTextView3;
        this.k = moreTabAdjustableThemeTextView4;
        this.l = moreTabAdjustableThemeTextView5;
        this.m = themeTextView;
    }

    public static C2186ha a(View view) {
        int i = 2131362590;
        CardView cardViewA = H5.b.a(view, 2131362590);
        if (cardViewA != null) {
            i = 2131362947;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362947);
            if (constraintLayoutA != null) {
                i = 2131363264;
                View viewA = H5.b.a(view, 2131363264);
                if (viewA != null) {
                    i = 2131365862;
                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365862);
                    if (linearLayout != null) {
                        i = 2131366115;
                        LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131366115);
                        if (linearLayout2 != null) {
                            i = 2131366152;
                            RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
                            if (recyclerViewA != null) {
                                i = 2131367314;
                                MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextViewA = H5.b.a(view, 2131367314);
                                if (moreTabAdjustableThemeTextViewA != null) {
                                    i = 2131367431;
                                    MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextViewA2 = H5.b.a(view, 2131367431);
                                    if (moreTabAdjustableThemeTextViewA2 != null) {
                                        i = 2131367432;
                                        MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextViewA3 = H5.b.a(view, 2131367432);
                                        if (moreTabAdjustableThemeTextViewA3 != null) {
                                            i = 2131367447;
                                            MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextViewA4 = H5.b.a(view, 2131367447);
                                            if (moreTabAdjustableThemeTextViewA4 != null) {
                                                i = 2131367448;
                                                MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextViewA5 = H5.b.a(view, 2131367448);
                                                if (moreTabAdjustableThemeTextViewA5 != null) {
                                                    i = 2131367462;
                                                    ThemeTextView themeTextViewA = H5.b.a(view, 2131367462);
                                                    if (themeTextViewA != null) {
                                                        return new C2186ha((LinearLayout) view, cardViewA, constraintLayoutA, viewA, linearLayout, linearLayout2, recyclerViewA, moreTabAdjustableThemeTextViewA, moreTabAdjustableThemeTextViewA2, moreTabAdjustableThemeTextViewA3, moreTabAdjustableThemeTextViewA4, moreTabAdjustableThemeTextViewA5, themeTextViewA);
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

    public static C2186ha c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560452, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
