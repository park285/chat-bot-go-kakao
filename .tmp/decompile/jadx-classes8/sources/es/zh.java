package es;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: WarehouseSettingGuideButtonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class zh implements H5.a {
    public final ConstraintLayout a;
    public final ThemeTextView b;
    public final ThemeTextView c;

    public zh(ConstraintLayout constraintLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2) {
        this.a = constraintLayout;
        this.b = themeTextView;
        this.c = themeTextView2;
    }

    public static zh a(View view) {
        int i = 2131363190;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131363190);
        if (themeTextViewA != null) {
            i = 2131366569;
            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131366569);
            if (themeTextViewA2 != null) {
                return new zh((ConstraintLayout) view, themeTextViewA, themeTextViewA2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
