package es;

import android.view.View;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AuthChangedPhoneNumberBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2354r0 implements H5.a {
    public final ScrollView a;
    public final TdSquareButton b;
    public final ThemeTextView c;
    public final ThemeTextView d;

    public C2354r0(ScrollView scrollView, TdSquareButton tdSquareButton, ThemeTextView themeTextView, ThemeTextView themeTextView2) {
        this.a = scrollView;
        this.b = tdSquareButton;
        this.c = themeTextView;
        this.d = themeTextView2;
    }

    public static C2354r0 a(View view) {
        int i = 2131365453;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131365453);
        if (tdSquareButton != null) {
            i = 2131365763;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131365763);
            if (themeTextViewA != null) {
                i = 2131367546;
                ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367546);
                if (themeTextViewA2 != null) {
                    return new C2354r0((ScrollView) view, tdSquareButton, themeTextViewA, themeTextViewA2);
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
