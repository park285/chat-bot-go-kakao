package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: DialogChatReactionAddMenuBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class W2 implements H5.a {
    public final ConstraintLayout a;
    public final FrameLayout b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final FrameLayout f;
    public final FrameLayout g;
    public final FrameLayout h;
    public final FrameLayout i;
    public final FrameLayout j;
    public final FrameLayout k;
    public final FrameLayout l;
    public final FrameLayout m;
    public final ConstraintLayout n;

    public W2(ConstraintLayout constraintLayout, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, FrameLayout frameLayout4, FrameLayout frameLayout5, FrameLayout frameLayout6, FrameLayout frameLayout7, FrameLayout frameLayout8, FrameLayout frameLayout9, FrameLayout frameLayout10, FrameLayout frameLayout11, FrameLayout frameLayout12, ConstraintLayout constraintLayout2) {
        this.a = constraintLayout;
        this.b = frameLayout;
        this.c = frameLayout2;
        this.d = frameLayout3;
        this.e = frameLayout4;
        this.f = frameLayout5;
        this.g = frameLayout6;
        this.h = frameLayout7;
        this.i = frameLayout8;
        this.j = frameLayout9;
        this.k = frameLayout10;
        this.l = frameLayout11;
        this.m = frameLayout12;
        this.n = constraintLayout2;
    }

    public static W2 a(View view) {
        int i = 2131361882;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131361882);
        if (frameLayout != null) {
            i = 2131361883;
            FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131361883);
            if (frameLayout2 != null) {
                i = 2131361884;
                FrameLayout frameLayout3 = (FrameLayout) H5.b.a(view, 2131361884);
                if (frameLayout3 != null) {
                    i = 2131361885;
                    FrameLayout frameLayout4 = (FrameLayout) H5.b.a(view, 2131361885);
                    if (frameLayout4 != null) {
                        i = 2131361886;
                        FrameLayout frameLayout5 = (FrameLayout) H5.b.a(view, 2131361886);
                        if (frameLayout5 != null) {
                            i = 2131361887;
                            FrameLayout frameLayout6 = (FrameLayout) H5.b.a(view, 2131361887);
                            if (frameLayout6 != null) {
                                i = 2131362201;
                                FrameLayout frameLayout7 = (FrameLayout) H5.b.a(view, 2131362201);
                                if (frameLayout7 != null) {
                                    i = 2131362202;
                                    FrameLayout frameLayout8 = (FrameLayout) H5.b.a(view, 2131362202);
                                    if (frameLayout8 != null) {
                                        i = 2131362203;
                                        FrameLayout frameLayout9 = (FrameLayout) H5.b.a(view, 2131362203);
                                        if (frameLayout9 != null) {
                                            i = 2131362204;
                                            FrameLayout frameLayout10 = (FrameLayout) H5.b.a(view, 2131362204);
                                            if (frameLayout10 != null) {
                                                i = 2131362205;
                                                FrameLayout frameLayout11 = (FrameLayout) H5.b.a(view, 2131362205);
                                                if (frameLayout11 != null) {
                                                    i = 2131362206;
                                                    FrameLayout frameLayout12 = (FrameLayout) H5.b.a(view, 2131362206);
                                                    if (frameLayout12 != null) {
                                                        i = 2131362947;
                                                        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362947);
                                                        if (constraintLayoutA != null) {
                                                            return new W2((ConstraintLayout) view, frameLayout, frameLayout2, frameLayout3, frameLayout4, frameLayout5, frameLayout6, frameLayout7, frameLayout8, frameLayout9, frameLayout10, frameLayout11, frameLayout12, constraintLayoutA);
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

    public static W2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static W2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559354, viewGroup, false);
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
