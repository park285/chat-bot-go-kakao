package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: renamed from: es.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityWearableLocationTermsBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2049a0 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TdCheckBox f;
    public final TextView g;
    public final TdSquareButton h;
    public final ConstraintLayout i;
    public final ConstraintLayout j;
    public final TextView k;
    public final TextView l;

    public C2049a0(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TdCheckBox tdCheckBox, TextView textView5, TdSquareButton tdSquareButton, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView6, TextView textView7) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = textView2;
        this.d = textView3;
        this.e = textView4;
        this.f = tdCheckBox;
        this.g = textView5;
        this.h = tdSquareButton;
        this.i = constraintLayout2;
        this.j = constraintLayout3;
        this.k = textView6;
        this.l = textView7;
    }

    public static C2049a0 a(View view) {
        int i = 2131362596;
        TextView textView = (TextView) H5.b.a(view, 2131362596);
        if (textView != null) {
            i = 2131362597;
            TextView textView2 = (TextView) H5.b.a(view, 2131362597);
            if (textView2 != null) {
                i = 2131362598;
                TextView textView3 = (TextView) H5.b.a(view, 2131362598);
                if (textView3 != null) {
                    i = 2131362599;
                    TextView textView4 = (TextView) H5.b.a(view, 2131362599);
                    if (textView4 != null) {
                        i = 2131362695;
                        TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362695);
                        if (tdCheckBox != null) {
                            i = 2131362697;
                            TextView textView5 = (TextView) H5.b.a(view, 2131362697);
                            if (textView5 != null) {
                                i = 2131365608;
                                TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131365608);
                                if (tdSquareButton != null) {
                                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                    i = 2131366966;
                                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131366966);
                                    if (constraintLayoutA != null) {
                                        i = 2131366970;
                                        TextView textView6 = (TextView) H5.b.a(view, 2131366970);
                                        if (textView6 != null) {
                                            i = 2131367751;
                                            TextView textView7 = (TextView) H5.b.a(view, 2131367751);
                                            if (textView7 != null) {
                                                return new C2049a0(constraintLayout, textView, textView2, textView3, textView4, tdCheckBox, textView5, tdSquareButton, constraintLayout, constraintLayoutA, textView6, textView7);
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

    public static C2049a0 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2049a0 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558508, viewGroup, false);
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
