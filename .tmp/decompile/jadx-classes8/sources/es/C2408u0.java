package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.InputLineWidget;

/* JADX INFO: renamed from: es.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AuthLoginAccountBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2408u0 implements H5.a {
    public final ScrollView a;
    public final InputLineWidget b;
    public final LinearLayout c;
    public final TdCheckBox d;
    public final LinearLayout e;
    public final TdTextButton f;
    public final TdSquareButton g;
    public final InputLineWidget h;
    public final TdSquareButton i;
    public final TdSquareButton j;
    public final ConstraintLayout k;
    public final ThemeTextView l;
    public final ThemeTextView m;

    public C2408u0(ScrollView scrollView, InputLineWidget inputLineWidget, LinearLayout linearLayout, TdCheckBox tdCheckBox, LinearLayout linearLayout2, TdTextButton tdTextButton, TdSquareButton tdSquareButton, InputLineWidget inputLineWidget2, TdSquareButton tdSquareButton2, TdSquareButton tdSquareButton3, ConstraintLayout constraintLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2) {
        this.a = scrollView;
        this.b = inputLineWidget;
        this.c = linearLayout;
        this.d = tdCheckBox;
        this.e = linearLayout2;
        this.f = tdTextButton;
        this.g = tdSquareButton;
        this.h = inputLineWidget2;
        this.i = tdSquareButton2;
        this.j = tdSquareButton3;
        this.k = constraintLayout;
        this.l = themeTextView;
        this.m = themeTextView2;
    }

    public static C2408u0 a(View view) {
        int i = 2131361878;
        InputLineWidget inputLineWidgetA = H5.b.a(view, 2131361878);
        if (inputLineWidgetA != null) {
            i = 2131362700;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362700);
            if (linearLayout != null) {
                i = 2131362815;
                TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362815);
                if (tdCheckBox != null) {
                    i = 2131363264;
                    LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131363264);
                    if (linearLayout2 != null) {
                        i = 2131363658;
                        TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131363658);
                        if (tdTextButton != null) {
                            i = 2131365139;
                            TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131365139);
                            if (tdSquareButton != null) {
                                i = 2131365702;
                                InputLineWidget inputLineWidgetA2 = H5.b.a(view, 2131365702);
                                if (inputLineWidgetA2 != null) {
                                    i = 2131366577;
                                    TdSquareButton tdSquareButton2 = (TdSquareButton) H5.b.a(view, 2131366577);
                                    if (tdSquareButton2 != null) {
                                        i = 2131366578;
                                        TdSquareButton tdSquareButton3 = (TdSquareButton) H5.b.a(view, 2131366578);
                                        if (tdSquareButton3 != null) {
                                            i = 2131366815;
                                            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131366815);
                                            if (constraintLayoutA != null) {
                                                i = 2131367575;
                                                ThemeTextView themeTextViewA = H5.b.a(view, 2131367575);
                                                if (themeTextViewA != null) {
                                                    i = 2131367592;
                                                    ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367592);
                                                    if (themeTextViewA2 != null) {
                                                        return new C2408u0((ScrollView) view, inputLineWidgetA, linearLayout, tdCheckBox, linearLayout2, tdTextButton, tdSquareButton, inputLineWidgetA2, tdSquareButton2, tdSquareButton3, constraintLayoutA, themeTextViewA, themeTextViewA2);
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

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.a;
    }
}
