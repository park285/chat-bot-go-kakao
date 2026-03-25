package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: renamed from: es.p4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentHellopassInquiryBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2323p4 implements H5.a {
    public final ScrollView a;
    public final TdCheckBox b;
    public final ConstraintLayout c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final ImageButton g;
    public final View h;
    public final TdSquareButton i;
    public final TextView j;
    public final TextView k;
    public final ConstraintLayout l;
    public final TextView m;
    public final TextView n;

    public C2323p4(ScrollView scrollView, TdCheckBox tdCheckBox, ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, ImageButton imageButton, View view, TdSquareButton tdSquareButton, TextView textView4, TextView textView5, ConstraintLayout constraintLayout2, TextView textView6, TextView textView7) {
        this.a = scrollView;
        this.b = tdCheckBox;
        this.c = constraintLayout;
        this.d = textView;
        this.e = textView2;
        this.f = textView3;
        this.g = imageButton;
        this.h = view;
        this.i = tdSquareButton;
        this.j = textView4;
        this.k = textView5;
        this.l = constraintLayout2;
        this.m = textView6;
        this.n = textView7;
    }

    public static C2323p4 a(View view) {
        int i = 2131362698;
        TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362698);
        if (tdCheckBox != null) {
            i = 2131362700;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362700);
            if (constraintLayoutA != null) {
                i = 2131363191;
                TextView textView = (TextView) H5.b.a(view, 2131363191);
                if (textView != null) {
                    i = 2131363192;
                    TextView textView2 = (TextView) H5.b.a(view, 2131363192);
                    if (textView2 != null) {
                        i = 2131363193;
                        TextView textView3 = (TextView) H5.b.a(view, 2131363193);
                        if (textView3 != null) {
                            i = 2131363219;
                            ImageButton imageButton = (ImageButton) H5.b.a(view, 2131363219);
                            if (imageButton != null) {
                                i = 2131363264;
                                View viewA = H5.b.a(view, 2131363264);
                                if (viewA != null) {
                                    i = 2131365454;
                                    TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131365454);
                                    if (tdSquareButton != null) {
                                        i = 2131366583;
                                        TextView textView4 = (TextView) H5.b.a(view, 2131366583);
                                        if (textView4 != null) {
                                            i = 2131366826;
                                            TextView textView5 = (TextView) H5.b.a(view, 2131366826);
                                            if (textView5 != null) {
                                                i = 2131366964;
                                                ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131366964);
                                                if (constraintLayoutA2 != null) {
                                                    i = 2131367154;
                                                    TextView textView6 = (TextView) H5.b.a(view, 2131367154);
                                                    if (textView6 != null) {
                                                        i = 2131367516;
                                                        TextView textView7 = (TextView) H5.b.a(view, 2131367516);
                                                        if (textView7 != null) {
                                                            return new C2323p4((ScrollView) view, tdCheckBox, constraintLayoutA, textView, textView2, textView3, imageButton, viewA, tdSquareButton, textView4, textView5, constraintLayoutA2, textView6, textView7);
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

    public static C2323p4 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559480, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.a;
    }
}
