package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.InputLineWidget;

/* JADX INFO: renamed from: es.wf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReauthPhoneNumberFormBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2459wf implements H5.a {
    public final ScrollView a;
    public final TextView b;
    public final TdCheckBox c;
    public final LinearLayout d;
    public final TdCheckBox e;
    public final LinearLayout f;
    public final ImageView g;
    public final ThemeTextView h;
    public final ThemeTextView i;
    public final InputLineWidget j;
    public final LinearLayout k;
    public final TdSquareButton l;
    public final ThemeTextView m;

    public C2459wf(ScrollView scrollView, TextView textView, TdCheckBox tdCheckBox, LinearLayout linearLayout, TdCheckBox tdCheckBox2, LinearLayout linearLayout2, ImageView imageView, ThemeTextView themeTextView, ThemeTextView themeTextView2, InputLineWidget inputLineWidget, LinearLayout linearLayout3, TdSquareButton tdSquareButton, ThemeTextView themeTextView3) {
        this.a = scrollView;
        this.b = textView;
        this.c = tdCheckBox;
        this.d = linearLayout;
        this.e = tdCheckBox2;
        this.f = linearLayout2;
        this.g = imageView;
        this.h = themeTextView;
        this.i = themeTextView2;
        this.j = inputLineWidget;
        this.k = linearLayout3;
        this.l = tdSquareButton;
        this.m = themeTextView3;
    }

    public static C2459wf a(View view) {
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
                            i = 2131362097;
                            ImageView imageView = (ImageView) H5.b.a(view, 2131362097);
                            if (imageView != null) {
                                i = 2131363030;
                                ThemeTextView themeTextViewA = H5.b.a(view, 2131363030);
                                if (themeTextViewA != null) {
                                    i = 2131363031;
                                    ThemeTextView themeTextViewA2 = H5.b.a(view, 2131363031);
                                    if (themeTextViewA2 != null) {
                                        i = 2131365763;
                                        InputLineWidget inputLineWidgetA = H5.b.a(view, 2131365763);
                                        if (inputLineWidgetA != null) {
                                            i = 2131366414;
                                            LinearLayout linearLayout3 = (LinearLayout) H5.b.a(view, 2131366414);
                                            if (linearLayout3 != null) {
                                                i = 2131366819;
                                                TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131366819);
                                                if (tdSquareButton != null) {
                                                    i = 2131367592;
                                                    ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367592);
                                                    if (themeTextViewA3 != null) {
                                                        return new C2459wf((ScrollView) view, textView, tdCheckBox, linearLayout, tdCheckBox2, linearLayout2, imageView, themeTextViewA, themeTextViewA2, inputLineWidgetA, linearLayout3, tdSquareButton, themeTextViewA3);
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
