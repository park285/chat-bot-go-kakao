package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.SettingInputWidget;

/* JADX INFO: compiled from: ChangePhonenumberNewPhonenumberFormLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Y0 implements H5.a {
    public final ScrollView a;
    public final TextView b;
    public final TdCheckBox c;
    public final LinearLayout d;
    public final TdCheckBox e;
    public final LinearLayout f;
    public final TextView g;
    public final LinearLayout h;
    public final LinearLayout i;
    public final RelativeLayout j;
    public final View k;
    public final LinearLayout l;
    public final ThemeTextView m;
    public final TextView n;
    public final SettingInputWidget o;
    public final TdSquareButton p;

    public Y0(ScrollView scrollView, TextView textView, TdCheckBox tdCheckBox, LinearLayout linearLayout, TdCheckBox tdCheckBox2, LinearLayout linearLayout2, TextView textView2, LinearLayout linearLayout3, LinearLayout linearLayout4, RelativeLayout relativeLayout, View view, LinearLayout linearLayout5, ThemeTextView themeTextView, TextView textView3, SettingInputWidget settingInputWidget, TdSquareButton tdSquareButton) {
        this.a = scrollView;
        this.b = textView;
        this.c = tdCheckBox;
        this.d = linearLayout;
        this.e = tdCheckBox2;
        this.f = linearLayout2;
        this.g = textView2;
        this.h = linearLayout3;
        this.i = linearLayout4;
        this.j = relativeLayout;
        this.k = view;
        this.l = linearLayout5;
        this.m = themeTextView;
        this.n = textView3;
        this.o = settingInputWidget;
        this.p = tdSquareButton;
    }

    public static Y0 a(View view) {
        int i = 2131361960;
        TextView textView = (TextView) H5.b.a(view, 2131361960);
        if (textView != null) {
            i = 2131361967;
            TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131361967);
            if (tdCheckBox != null) {
                i = 2131361968;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131361968);
                if (linearLayout != null) {
                    i = 2131362018;
                    TdCheckBox tdCheckBox2 = (TdCheckBox) H5.b.a(view, 2131362018);
                    if (tdCheckBox2 != null) {
                        i = 2131362019;
                        LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131362019);
                        if (linearLayout2 != null) {
                            i = 2131362863;
                            TextView textView2 = (TextView) H5.b.a(view, 2131362863);
                            if (textView2 != null) {
                                i = 2131362917;
                                LinearLayout linearLayout3 = (LinearLayout) H5.b.a(view, 2131362917);
                                if (linearLayout3 != null) {
                                    i = 2131362986;
                                    LinearLayout linearLayout4 = (LinearLayout) H5.b.a(view, 2131362986);
                                    if (linearLayout4 != null) {
                                        i = 2131363032;
                                        RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131363032);
                                        if (relativeLayout != null) {
                                            i = 2131363264;
                                            View viewA = H5.b.a(view, 2131363264);
                                            if (viewA != null) {
                                                i = 2131363517;
                                                LinearLayout linearLayout5 = (LinearLayout) H5.b.a(view, 2131363517);
                                                if (linearLayout5 != null) {
                                                    i = 2131365277;
                                                    ThemeTextView themeTextViewA = H5.b.a(view, 2131365277);
                                                    if (themeTextViewA != null) {
                                                        i = 2131365411;
                                                        TextView textView3 = (TextView) H5.b.a(view, 2131365411);
                                                        if (textView3 != null) {
                                                            i = 2131365769;
                                                            SettingInputWidget settingInputWidgetA = H5.b.a(view, 2131365769);
                                                            if (settingInputWidgetA != null) {
                                                                i = 2131366819;
                                                                TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131366819);
                                                                if (tdSquareButton != null) {
                                                                    return new Y0((ScrollView) view, textView, tdCheckBox, linearLayout, tdCheckBox2, linearLayout2, textView2, linearLayout3, linearLayout4, relativeLayout, viewA, linearLayout5, themeTextViewA, textView3, settingInputWidgetA, tdSquareButton);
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

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.a;
    }
}
