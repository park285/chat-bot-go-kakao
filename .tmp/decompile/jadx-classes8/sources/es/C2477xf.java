package es;

import android.view.View;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.InputLineWidget;

/* JADX INFO: renamed from: es.xf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReauthPhoneNumberPasscodeBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2477xf implements H5.a {
    public final ScrollView a;
    public final InputLineWidget b;
    public final P8 c;
    public final TdTextButton d;
    public final ThemeTextView e;
    public final TdSquareButton f;

    public C2477xf(ScrollView scrollView, InputLineWidget inputLineWidget, P8 p8, TdTextButton tdTextButton, ThemeTextView themeTextView, TdSquareButton tdSquareButton) {
        this.a = scrollView;
        this.b = inputLineWidget;
        this.c = p8;
        this.d = tdTextButton;
        this.e = themeTextView;
        this.f = tdSquareButton;
    }

    public static C2477xf a(View view) {
        int i = 2131362121;
        InputLineWidget inputLineWidgetA = H5.b.a(view, 2131362121);
        if (inputLineWidgetA != null) {
            i = 2131362982;
            View viewA = H5.b.a(view, 2131362982);
            if (viewA != null) {
                P8 p8A = P8.a(viewA);
                i = 2131364040;
                TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131364040);
                if (tdTextButton != null) {
                    i = 2131365763;
                    ThemeTextView themeTextViewA = H5.b.a(view, 2131365763);
                    if (themeTextViewA != null) {
                        i = 2131366819;
                        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131366819);
                        if (tdSquareButton != null) {
                            return new C2477xf((ScrollView) view, inputLineWidgetA, p8A, tdTextButton, themeTextViewA, tdSquareButton);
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
