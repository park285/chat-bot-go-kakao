package es;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: compiled from: ViewPickerSheetButtonBannerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class gh implements H5.a {
    public final ConstraintLayout a;
    public final TdSquareButton b;
    public final TextView c;
    public final TextView d;

    public gh(ConstraintLayout constraintLayout, TdSquareButton tdSquareButton, TextView textView, TextView textView2) {
        this.a = constraintLayout;
        this.b = tdSquareButton;
        this.c = textView;
        this.d = textView2;
    }

    public static gh a(View view) {
        int i = 2131362174;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362174);
        if (tdSquareButton != null) {
            i = 2131362177;
            TextView textView = (TextView) H5.b.a(view, 2131362177);
            if (textView != null) {
                i = 2131362182;
                TextView textView2 = (TextView) H5.b.a(view, 2131362182);
                if (textView2 != null) {
                    return new gh((ConstraintLayout) view, tdSquareButton, textView, textView2);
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
