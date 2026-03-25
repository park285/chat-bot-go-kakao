package es;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdRadioButton;

/* JADX INFO: compiled from: LayoutPlusPostWriteSettingsRadioButtonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class U8 implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final TdRadioButton c;
    public final TextView d;
    public final TextView e;

    public U8(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TdRadioButton tdRadioButton, TextView textView, TextView textView2) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = tdRadioButton;
        this.d = textView;
        this.e = textView2;
    }

    public static U8 a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = 2131366118;
        TdRadioButton tdRadioButton = (TdRadioButton) H5.b.a(view, 2131366118);
        if (tdRadioButton != null) {
            i = 2131367483;
            TextView textView = (TextView) H5.b.a(view, 2131367483);
            if (textView != null) {
                i = 2131367504;
                TextView textView2 = (TextView) H5.b.a(view, 2131367504);
                if (textView2 != null) {
                    return new U8(constraintLayout, constraintLayout, tdRadioButton, textView, textView2);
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
