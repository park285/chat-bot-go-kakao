package es;

import android.view.View;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AuthExistAccountBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2390t0 implements H5.a {
    public final ScrollView a;
    public final TdSquareButton b;
    public final TdSquareButton c;
    public final ThemeTextView d;
    public final SquircleImageView e;
    public final ThemeTextView f;

    public C2390t0(ScrollView scrollView, TdSquareButton tdSquareButton, TdSquareButton tdSquareButton2, ThemeTextView themeTextView, SquircleImageView squircleImageView, ThemeTextView themeTextView2) {
        this.a = scrollView;
        this.b = tdSquareButton;
        this.c = tdSquareButton2;
        this.d = themeTextView;
        this.e = squircleImageView;
        this.f = themeTextView2;
    }

    public static C2390t0 a(View view) {
        int i = 2131365141;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131365141);
        if (tdSquareButton != null) {
            i = 2131365447;
            TdSquareButton tdSquareButton2 = (TdSquareButton) H5.b.a(view, 2131365447);
            if (tdSquareButton2 != null) {
                i = 2131365561;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131365561);
                if (themeTextViewA != null) {
                    i = 2131365925;
                    SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131365925);
                    if (squircleImageView != null) {
                        i = 2131367154;
                        ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367154);
                        if (themeTextViewA2 != null) {
                            return new C2390t0((ScrollView) view, tdSquareButton, tdSquareButton2, themeTextViewA, squircleImageView, themeTextViewA2);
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
