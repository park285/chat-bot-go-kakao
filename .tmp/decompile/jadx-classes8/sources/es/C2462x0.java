package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.InputLineWidget;

/* JADX INFO: renamed from: es.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AuthPhoneNumberFormBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2462x0 implements H5.a {
    public final ScrollView a;
    public final ImageView b;
    public final ThemeTextView c;
    public final ThemeTextView d;
    public final InputLineWidget e;
    public final LinearLayout f;
    public final TdSquareButton g;
    public final LinearLayout h;
    public final TdTextButton i;
    public final ThemeTextView j;

    public C2462x0(ScrollView scrollView, ImageView imageView, ThemeTextView themeTextView, ThemeTextView themeTextView2, InputLineWidget inputLineWidget, LinearLayout linearLayout, TdSquareButton tdSquareButton, LinearLayout linearLayout2, TdTextButton tdTextButton, ThemeTextView themeTextView3) {
        this.a = scrollView;
        this.b = imageView;
        this.c = themeTextView;
        this.d = themeTextView2;
        this.e = inputLineWidget;
        this.f = linearLayout;
        this.g = tdSquareButton;
        this.h = linearLayout2;
        this.i = tdTextButton;
        this.j = themeTextView3;
    }

    public static C2462x0 a(View view) {
        int i = 2131362097;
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
                        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131366414);
                        if (linearLayout != null) {
                            i = 2131366819;
                            TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131366819);
                            if (tdSquareButton != null) {
                                i = 2131366969;
                                LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131366969);
                                if (linearLayout2 != null) {
                                    i = 2131367386;
                                    TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131367386);
                                    if (tdTextButton != null) {
                                        i = 2131367592;
                                        ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367592);
                                        if (themeTextViewA3 != null) {
                                            return new C2462x0((ScrollView) view, imageView, themeTextViewA, themeTextViewA2, inputLineWidgetA, linearLayout, tdSquareButton, linearLayout2, tdTextButton, themeTextViewA3);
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
