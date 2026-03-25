package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.FontSizeSeekBar;

/* JADX INFO: compiled from: ItemSettingMediaSeekbarBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class O7 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final LinearLayout c;
    public final FontSizeSeekBar d;
    public final LinearLayout e;

    public O7(ConstraintLayout constraintLayout, TextView textView, LinearLayout linearLayout, FontSizeSeekBar fontSizeSeekBar, LinearLayout linearLayout2) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = linearLayout;
        this.d = fontSizeSeekBar;
        this.e = linearLayout2;
    }

    public static O7 a(View view) {
        int i = 2131363178;
        TextView textView = (TextView) H5.b.a(view, 2131363178);
        if (textView != null) {
            i = 2131365680;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365680);
            if (linearLayout != null) {
                i = 2131366404;
                FontSizeSeekBar fontSizeSeekBarA = H5.b.a(view, 2131366404);
                if (fontSizeSeekBarA != null) {
                    i = 2131367667;
                    LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131367667);
                    if (linearLayout2 != null) {
                        return new O7((ConstraintLayout) view, textView, linearLayout, fontSizeSeekBarA, linearLayout2);
                    }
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
