package es;

import android.view.View;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.InputLineWidget;

/* JADX INFO: compiled from: AuthVerifyEmailBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C0 implements H5.a {
    public final ScrollView a;
    public final P8 b;
    public final InputLineWidget c;
    public final TdTextButton d;
    public final TdSquareButton e;
    public final ThemeTextView f;

    public C0(ScrollView scrollView, P8 p8, InputLineWidget inputLineWidget, TdTextButton tdTextButton, TdSquareButton tdSquareButton, ThemeTextView themeTextView) {
        this.a = scrollView;
        this.b = p8;
        this.c = inputLineWidget;
        this.d = tdTextButton;
        this.e = tdSquareButton;
        this.f = themeTextView;
    }

    public static C0 a(View view) {
        int i = 2131362982;
        View viewA = H5.b.a(view, 2131362982);
        if (viewA != null) {
            P8 p8A = P8.a(viewA);
            i = 2131365689;
            InputLineWidget inputLineWidgetA = H5.b.a(view, 2131365689);
            if (inputLineWidgetA != null) {
                i = 2131366169;
                TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131366169);
                if (tdTextButton != null) {
                    i = 2131366819;
                    TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131366819);
                    if (tdSquareButton != null) {
                        i = 2131367154;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131367154);
                        if (themeTextViewA != null) {
                            return new C0((ScrollView) view, p8A, inputLineWidgetA, tdTextButton, tdSquareButton, themeTextViewA);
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
