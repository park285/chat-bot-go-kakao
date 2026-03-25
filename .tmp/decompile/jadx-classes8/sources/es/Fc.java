package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.kakao.talk.widget.CheckableLinearLayout;

/* JADX INFO: compiled from: PlusFriendLeverageTabFooterBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Fc implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final CheckableLinearLayout c;
    public final TextView d;
    public final Group e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final TextView k;
    public final TextView l;
    public final TextView m;
    public final View n;

    public Fc(ConstraintLayout constraintLayout, TextView textView, CheckableLinearLayout checkableLinearLayout, TextView textView2, Group group, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, View view) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = checkableLinearLayout;
        this.d = textView2;
        this.e = group;
        this.f = textView3;
        this.g = textView4;
        this.h = textView5;
        this.i = textView6;
        this.j = textView7;
        this.k = textView8;
        this.l = textView9;
        this.m = textView10;
        this.n = view;
    }

    public static Fc a(View view) {
        int i = 2131361991;
        TextView textView = (TextView) H5.b.a(view, 2131361991);
        if (textView != null) {
            i = 2131362510;
            CheckableLinearLayout checkableLinearLayoutA = H5.b.a(view, 2131362510);
            if (checkableLinearLayoutA != null) {
                i = 2131362511;
                TextView textView2 = (TextView) H5.b.a(view, 2131362511);
                if (textView2 != null) {
                    i = 2131362512;
                    Group groupA = H5.b.a(view, 2131362512);
                    if (groupA != null) {
                        i = 2131362513;
                        TextView textView3 = (TextView) H5.b.a(view, 2131362513);
                        if (textView3 != null) {
                            i = 2131363115;
                            TextView textView4 = (TextView) H5.b.a(view, 2131363115);
                            if (textView4 != null) {
                                i = 2131363413;
                                TextView textView5 = (TextView) H5.b.a(view, 2131363413);
                                if (textView5 != null) {
                                    i = 2131363943;
                                    TextView textView6 = (TextView) H5.b.a(view, 2131363943);
                                    if (textView6 != null) {
                                        i = 2131364167;
                                        TextView textView7 = (TextView) H5.b.a(view, 2131364167);
                                        if (textView7 != null) {
                                            i = 2131364226;
                                            TextView textView8 = (TextView) H5.b.a(view, 2131364226);
                                            if (textView8 != null) {
                                                i = 2131365160;
                                                TextView textView9 = (TextView) H5.b.a(view, 2131365160);
                                                if (textView9 != null) {
                                                    i = 2131366208;
                                                    TextView textView10 = (TextView) H5.b.a(view, 2131366208);
                                                    if (textView10 != null) {
                                                        i = 2131367639;
                                                        View viewA = H5.b.a(view, 2131367639);
                                                        if (viewA != null) {
                                                            return new Fc((ConstraintLayout) view, textView, checkableLinearLayoutA, textView2, groupA, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, viewA);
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

    public static Fc c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Fc d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560718, viewGroup, false);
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
