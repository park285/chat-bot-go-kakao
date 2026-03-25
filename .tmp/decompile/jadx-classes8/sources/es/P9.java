package es;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: MediaViewExpiredCommonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class P9 implements H5.a {
    public final ConstraintLayout a;
    public final TdRoundButton b;
    public final ConstraintLayout c;
    public final ImageView d;
    public final ThemeTextView e;

    public P9(ConstraintLayout constraintLayout, TdRoundButton tdRoundButton, ConstraintLayout constraintLayout2, ImageView imageView, ThemeTextView themeTextView) {
        this.a = constraintLayout;
        this.b = tdRoundButton;
        this.c = constraintLayout2;
        this.d = imageView;
        this.e = themeTextView;
    }

    public static P9 a(View view) {
        int i = 2131362356;
        TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131362356);
        if (tdRoundButton != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = 2131363594;
            ImageView imageView = (ImageView) H5.b.a(view, 2131363594);
            if (imageView != null) {
                i = 2131363595;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131363595);
                if (themeTextViewA != null) {
                    return new P9(constraintLayout, tdRoundButton, constraintLayout, imageView, themeTextViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
