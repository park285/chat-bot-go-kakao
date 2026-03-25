package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchBadgeModuleView;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;
import com.kakao.talk.plusfriend.view.PlusChipView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.ng, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchCouponCTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2299ng implements H5.a {
    public final ConstraintLayout a;
    public final PlusChipView b;
    public final TchBadgeModuleView c;
    public final ConstraintLayout d;
    public final Guideline e;
    public final View f;
    public final ProfileView g;
    public final TchTextModuleView h;
    public final TchTextModuleView i;
    public final TchTextModuleView j;

    public C2299ng(ConstraintLayout constraintLayout, PlusChipView plusChipView, TchBadgeModuleView tchBadgeModuleView, ConstraintLayout constraintLayout2, Guideline guideline, View view, ProfileView profileView, TchTextModuleView tchTextModuleView, TchTextModuleView tchTextModuleView2, TchTextModuleView tchTextModuleView3) {
        this.a = constraintLayout;
        this.b = plusChipView;
        this.c = tchBadgeModuleView;
        this.d = constraintLayout2;
        this.e = guideline;
        this.f = view;
        this.g = profileView;
        this.h = tchTextModuleView;
        this.i = tchTextModuleView2;
        this.j = tchTextModuleView3;
    }

    public static C2299ng a(View view) {
        int i = 2131361908;
        PlusChipView plusChipViewA = H5.b.a(view, 2131361908);
        if (plusChipViewA != null) {
            i = 2131362164;
            TchBadgeModuleView tchBadgeModuleViewA = H5.b.a(view, 2131362164);
            if (tchBadgeModuleViewA != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = 2131364085;
                Guideline guidelineA = H5.b.a(view, 2131364085);
                if (guidelineA != null) {
                    i = 2131364960;
                    View viewA = H5.b.a(view, 2131364960);
                    if (viewA != null) {
                        i = 2131365996;
                        ProfileView profileViewA = H5.b.a(view, 2131365996);
                        if (profileViewA != null) {
                            i = 2131367489;
                            TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367489);
                            if (tchTextModuleViewA != null) {
                                i = 2131367490;
                                TchTextModuleView tchTextModuleViewA2 = H5.b.a(view, 2131367490);
                                if (tchTextModuleViewA2 != null) {
                                    i = 2131367504;
                                    TchTextModuleView tchTextModuleViewA3 = H5.b.a(view, 2131367504);
                                    if (tchTextModuleViewA3 != null) {
                                        return new C2299ng(constraintLayout, plusChipViewA, tchBadgeModuleViewA, constraintLayout, guidelineA, viewA, profileViewA, tchTextModuleViewA, tchTextModuleViewA2, tchTextModuleViewA3);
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

    public static C2299ng c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561584, viewGroup, false);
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
