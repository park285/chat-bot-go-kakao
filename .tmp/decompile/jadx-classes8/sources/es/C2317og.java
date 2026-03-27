package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchIconModuleView;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;
import com.kakao.talk.plusfriend.view.PlusChipView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.og, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchCouponDTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2317og implements H5.a {
    public final ConstraintLayout a;
    public final PlusChipView b;
    public final Barrier c;
    public final ConstraintLayout d;
    public final FrameLayout e;
    public final Guideline f;
    public final View g;
    public final ProfileView h;
    public final View i;
    public final Guideline j;
    public final TchTextModuleView k;
    public final TchTextModuleView l;
    public final TchTextModuleView m;
    public final TchTextModuleView n;
    public final TchTextModuleView o;
    public final TchTextModuleView p;
    public final TchTextModuleView q;
    public final TchIconModuleView r;

    public C2317og(ConstraintLayout constraintLayout, PlusChipView plusChipView, Barrier barrier, ConstraintLayout constraintLayout2, FrameLayout frameLayout, Guideline guideline, View view, ProfileView profileView, View view2, Guideline guideline2, TchTextModuleView tchTextModuleView, TchTextModuleView tchTextModuleView2, TchTextModuleView tchTextModuleView3, TchTextModuleView tchTextModuleView4, TchTextModuleView tchTextModuleView5, TchTextModuleView tchTextModuleView6, TchTextModuleView tchTextModuleView7, TchIconModuleView tchIconModuleView) {
        this.a = constraintLayout;
        this.b = plusChipView;
        this.c = barrier;
        this.d = constraintLayout2;
        this.e = frameLayout;
        this.f = guideline;
        this.g = view;
        this.h = profileView;
        this.i = view2;
        this.j = guideline2;
        this.k = tchTextModuleView;
        this.l = tchTextModuleView2;
        this.m = tchTextModuleView3;
        this.n = tchTextModuleView4;
        this.o = tchTextModuleView5;
        this.p = tchTextModuleView6;
        this.q = tchTextModuleView7;
        this.r = tchIconModuleView;
    }

    public static C2317og a(View view) {
        int i = 2131361908;
        PlusChipView plusChipViewA = H5.b.a(view, 2131361908);
        if (plusChipViewA != null) {
            i = 2131362189;
            Barrier barrierA = H5.b.a(view, 2131362189);
            if (barrierA != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = 2131363302;
                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131363302);
                if (frameLayout != null) {
                    i = 2131364085;
                    Guideline guidelineA = H5.b.a(view, 2131364085);
                    if (guidelineA != null) {
                        i = 2131364960;
                        View viewA = H5.b.a(view, 2131364960);
                        if (viewA != null) {
                            i = 2131365996;
                            ProfileView profileViewA = H5.b.a(view, 2131365996);
                            if (profileViewA != null) {
                                i = 2131366112;
                                View viewA2 = H5.b.a(view, 2131366112);
                                if (viewA2 != null) {
                                    i = 2131366113;
                                    Guideline guidelineA2 = H5.b.a(view, 2131366113);
                                    if (guidelineA2 != null) {
                                        i = 2131367301;
                                        TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367301);
                                        if (tchTextModuleViewA != null) {
                                            i = 2131367322;
                                            TchTextModuleView tchTextModuleViewA2 = H5.b.a(view, 2131367322);
                                            if (tchTextModuleViewA2 != null) {
                                                i = 2131367442;
                                                TchTextModuleView tchTextModuleViewA3 = H5.b.a(view, 2131367442);
                                                if (tchTextModuleViewA3 != null) {
                                                    i = 2131367445;
                                                    TchTextModuleView tchTextModuleViewA4 = H5.b.a(view, 2131367445);
                                                    if (tchTextModuleViewA4 != null) {
                                                        i = 2131367446;
                                                        TchTextModuleView tchTextModuleViewA5 = H5.b.a(view, 2131367446);
                                                        if (tchTextModuleViewA5 != null) {
                                                            i = 2131367488;
                                                            TchTextModuleView tchTextModuleViewA6 = H5.b.a(view, 2131367488);
                                                            if (tchTextModuleViewA6 != null) {
                                                                i = 2131367504;
                                                                TchTextModuleView tchTextModuleViewA7 = H5.b.a(view, 2131367504);
                                                                if (tchTextModuleViewA7 != null) {
                                                                    i = 2131367672;
                                                                    TchIconModuleView tchIconModuleViewA = H5.b.a(view, 2131367672);
                                                                    if (tchIconModuleViewA != null) {
                                                                        return new C2317og(constraintLayout, plusChipViewA, barrierA, constraintLayout, frameLayout, guidelineA, viewA, profileViewA, viewA2, guidelineA2, tchTextModuleViewA, tchTextModuleViewA2, tchTextModuleViewA3, tchTextModuleViewA4, tchTextModuleViewA5, tchTextModuleViewA6, tchTextModuleViewA7, tchIconModuleViewA);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2317og c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561585, viewGroup, false);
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
