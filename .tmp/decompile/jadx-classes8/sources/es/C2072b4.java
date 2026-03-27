package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.widget.ProfileView;
import com.kakao.talk.widget.RoundConstraintLayout;

/* JADX INFO: renamed from: es.b4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentChatBotGuideBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2072b4 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final TextView c;
    public final ProfileView d;
    public final ConstraintLayout e;
    public final TdRoundButton f;
    public final TextView g;
    public final TextView h;
    public final TdEmptyView i;
    public final RoundConstraintLayout j;
    public final NestedScrollView k;

    public C2072b4(ConstraintLayout constraintLayout, TextView textView, TextView textView2, ProfileView profileView, ConstraintLayout constraintLayout2, TdRoundButton tdRoundButton, TextView textView3, TextView textView4, TdEmptyView tdEmptyView, RoundConstraintLayout roundConstraintLayout, NestedScrollView nestedScrollView) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = textView2;
        this.d = profileView;
        this.e = constraintLayout2;
        this.f = tdRoundButton;
        this.g = textView3;
        this.h = textView4;
        this.i = tdEmptyView;
        this.j = roundConstraintLayout;
        this.k = nestedScrollView;
    }

    public static C2072b4 a(View view) {
        int i = 2131362283;
        TextView textView = (TextView) H5.b.a(view, 2131362283);
        if (textView != null) {
            i = 2131362285;
            TextView textView2 = (TextView) H5.b.a(view, 2131362285);
            if (textView2 != null) {
                i = 2131362286;
                ProfileView profileViewA = H5.b.a(view, 2131362286);
                if (profileViewA != null) {
                    i = 2131362287;
                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362287);
                    if (constraintLayoutA != null) {
                        i = 2131362288;
                        TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131362288);
                        if (tdRoundButton != null) {
                            i = 2131362629;
                            TextView textView3 = (TextView) H5.b.a(view, 2131362629);
                            if (textView3 != null) {
                                i = 2131363022;
                                TextView textView4 = (TextView) H5.b.a(view, 2131363022);
                                if (textView4 != null) {
                                    i = 2131363446;
                                    TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363446);
                                    if (tdEmptyView != null) {
                                        i = 2131364064;
                                        RoundConstraintLayout roundConstraintLayoutA = H5.b.a(view, 2131364064);
                                        if (roundConstraintLayoutA != null) {
                                            i = 2131364065;
                                            NestedScrollView nestedScrollViewA = H5.b.a(view, 2131364065);
                                            if (nestedScrollViewA != null) {
                                                return new C2072b4((ConstraintLayout) view, textView, textView2, profileViewA, constraintLayoutA, tdRoundButton, textView3, textView4, tdEmptyView, roundConstraintLayoutA, nestedScrollViewA);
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

    public static C2072b4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2072b4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559464, viewGroup, false);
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
