package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: compiled from: ItemSettingPhoneNumberNoticeBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class S7 implements H5.a {
    public final LinearLayout a;
    public final TdSquareButton b;
    public final TdSquareButton c;
    public final TextView d;
    public final Guideline e;
    public final TextView f;

    public S7(LinearLayout linearLayout, TdSquareButton tdSquareButton, TdSquareButton tdSquareButton2, TextView textView, Guideline guideline, TextView textView2) {
        this.a = linearLayout;
        this.b = tdSquareButton;
        this.c = tdSquareButton2;
        this.d = textView;
        this.e = guideline;
        this.f = textView2;
    }

    public static S7 a(View view) {
        int i = 2131362624;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362624);
        if (tdSquareButton != null) {
            i = 2131362930;
            TdSquareButton tdSquareButton2 = (TdSquareButton) H5.b.a(view, 2131362930);
            if (tdSquareButton2 != null) {
                i = 2131363178;
                TextView textView = (TextView) H5.b.a(view, 2131363178);
                if (textView != null) {
                    i = 2131364085;
                    Guideline guidelineA = H5.b.a(view, 2131364085);
                    if (guidelineA != null) {
                        i = 2131365763;
                        TextView textView2 = (TextView) H5.b.a(view, 2131365763);
                        if (textView2 != null) {
                            return new S7((LinearLayout) view, tdSquareButton, tdSquareButton2, textView, guidelineA, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
