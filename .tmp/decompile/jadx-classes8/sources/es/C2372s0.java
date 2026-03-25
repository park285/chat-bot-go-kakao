package es;

import android.view.View;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.InputLineWidget;

/* JADX INFO: renamed from: es.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AuthCreateAccountBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2372s0 implements H5.a {
    public final ScrollView a;
    public final ThemeTextView b;
    public final InputLineWidget c;
    public final InputLineWidget d;
    public final ThemeTextView e;
    public final TdTextButton f;
    public final TdSquareButton g;
    public final TdSquareButton h;
    public final ThemeTextView i;
    public final ThemeTextView j;

    public C2372s0(ScrollView scrollView, ThemeTextView themeTextView, InputLineWidget inputLineWidget, InputLineWidget inputLineWidget2, ThemeTextView themeTextView2, TdTextButton tdTextButton, TdSquareButton tdSquareButton, TdSquareButton tdSquareButton2, ThemeTextView themeTextView3, ThemeTextView themeTextView4) {
        this.a = scrollView;
        this.b = themeTextView;
        this.c = inputLineWidget;
        this.d = inputLineWidget2;
        this.e = themeTextView2;
        this.f = tdTextButton;
        this.g = tdSquareButton;
        this.h = tdSquareButton2;
        this.i = themeTextView3;
        this.j = themeTextView4;
    }

    public static C2372s0 a(View view) {
        int i = 2131365448;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131365448);
        if (themeTextViewA != null) {
            i = 2131365702;
            InputLineWidget inputLineWidgetA = H5.b.a(view, 2131365702);
            if (inputLineWidgetA != null) {
                i = 2131365703;
                InputLineWidget inputLineWidgetA2 = H5.b.a(view, 2131365703);
                if (inputLineWidgetA2 != null) {
                    i = 2131365705;
                    ThemeTextView themeTextViewA2 = H5.b.a(view, 2131365705);
                    if (themeTextViewA2 != null) {
                        i = 2131366303;
                        TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131366303);
                        if (tdTextButton != null) {
                            i = 2131366732;
                            TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131366732);
                            if (tdSquareButton != null) {
                                i = 2131366819;
                                TdSquareButton tdSquareButton2 = (TdSquareButton) H5.b.a(view, 2131366819);
                                if (tdSquareButton2 != null) {
                                    i = 2131367546;
                                    ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367546);
                                    if (themeTextViewA3 != null) {
                                        i = 2131367592;
                                        ThemeTextView themeTextViewA4 = H5.b.a(view, 2131367592);
                                        if (themeTextViewA4 != null) {
                                            return new C2372s0((ScrollView) view, themeTextViewA, inputLineWidgetA, inputLineWidgetA2, themeTextViewA2, tdTextButton, tdSquareButton, tdSquareButton2, themeTextViewA3, themeTextViewA4);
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
