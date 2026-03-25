package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchBadgeModuleView;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;
import com.kakao.talk.plusfriend.view.TchCouponBLayout;
import com.kakao.talk.widget.RoundedFrameLayout;

/* JADX INFO: renamed from: es.mg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchCouponBTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2281mg implements H5.a {
    public final TchCouponBLayout a;
    public final TchBadgeModuleView b;
    public final ConstraintLayout c;
    public final ConstraintLayout d;
    public final RoundedFrameLayout e;
    public final ImageView f;
    public final ImageView g;
    public final ConstraintLayout h;
    public final TchCouponBLayout i;
    public final TchTextModuleView j;
    public final TextView k;
    public final TchTextModuleView l;
    public final TchTextModuleView m;
    public final TextView n;
    public final TchTextModuleView o;

    public C2281mg(TchCouponBLayout tchCouponBLayout, TchBadgeModuleView tchBadgeModuleView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, RoundedFrameLayout roundedFrameLayout, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout3, TchCouponBLayout tchCouponBLayout2, TchTextModuleView tchTextModuleView, TextView textView, TchTextModuleView tchTextModuleView2, TchTextModuleView tchTextModuleView3, TextView textView2, TchTextModuleView tchTextModuleView4) {
        this.a = tchCouponBLayout;
        this.b = tchBadgeModuleView;
        this.c = constraintLayout;
        this.d = constraintLayout2;
        this.e = roundedFrameLayout;
        this.f = imageView;
        this.g = imageView2;
        this.h = constraintLayout3;
        this.i = tchCouponBLayout2;
        this.j = tchTextModuleView;
        this.k = textView;
        this.l = tchTextModuleView2;
        this.m = tchTextModuleView3;
        this.n = textView2;
        this.o = tchTextModuleView4;
    }

    public static C2281mg a(View view) {
        int i = 2131362164;
        TchBadgeModuleView tchBadgeModuleViewA = H5.b.a(view, 2131362164);
        if (tchBadgeModuleViewA != null) {
            i = 2131362361;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362361);
            if (constraintLayoutA != null) {
                i = 2131363035;
                ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131363035);
                if (constraintLayoutA2 != null) {
                    i = 2131363891;
                    RoundedFrameLayout roundedFrameLayoutA = H5.b.a(view, 2131363891);
                    if (roundedFrameLayoutA != null) {
                        i = 2131364230;
                        ImageView imageView = (ImageView) H5.b.a(view, 2131364230);
                        if (imageView != null) {
                            i = 2131364524;
                            ImageView imageView2 = (ImageView) H5.b.a(view, 2131364524);
                            if (imageView2 != null) {
                                i = 2131364816;
                                ConstraintLayout constraintLayoutA3 = H5.b.a(view, 2131364816);
                                if (constraintLayoutA3 != null) {
                                    TchCouponBLayout tchCouponBLayout = (TchCouponBLayout) view;
                                    i = 2131367324;
                                    TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367324);
                                    if (tchTextModuleViewA != null) {
                                        i = 2131367336;
                                        TextView textView = (TextView) H5.b.a(view, 2131367336);
                                        if (textView != null) {
                                            i = 2131367365;
                                            TchTextModuleView tchTextModuleViewA2 = H5.b.a(view, 2131367365);
                                            if (tchTextModuleViewA2 != null) {
                                                i = 2131367366;
                                                TchTextModuleView tchTextModuleViewA3 = H5.b.a(view, 2131367366);
                                                if (tchTextModuleViewA3 != null) {
                                                    i = 2131367488;
                                                    TextView textView2 = (TextView) H5.b.a(view, 2131367488);
                                                    if (textView2 != null) {
                                                        i = 2131367504;
                                                        TchTextModuleView tchTextModuleViewA4 = H5.b.a(view, 2131367504);
                                                        if (tchTextModuleViewA4 != null) {
                                                            return new C2281mg(tchCouponBLayout, tchBadgeModuleViewA, constraintLayoutA, constraintLayoutA2, roundedFrameLayoutA, imageView, imageView2, constraintLayoutA3, tchCouponBLayout, tchTextModuleViewA, textView, tchTextModuleViewA2, tchTextModuleViewA3, textView2, tchTextModuleViewA4);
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

    public static C2281mg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561583, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TchCouponBLayout getRoot() {
        return this.a;
    }
}
