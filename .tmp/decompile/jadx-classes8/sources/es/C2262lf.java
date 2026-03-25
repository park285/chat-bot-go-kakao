package es;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.lf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PungPrivacyHeaderItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2262lf implements H5.a {
    public final ConstraintLayout a;
    public final TdRoundButton b;
    public final ThemeTextView c;

    public C2262lf(ConstraintLayout constraintLayout, TdRoundButton tdRoundButton, ThemeTextView themeTextView) {
        this.a = constraintLayout;
        this.b = tdRoundButton;
        this.c = themeTextView;
    }

    public static C2262lf a(View view) {
        int i = 2131362514;
        TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131362514);
        if (tdRoundButton != null) {
            i = 2131367154;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131367154);
            if (themeTextViewA != null) {
                return new C2262lf((ConstraintLayout) view, tdRoundButton, themeTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
