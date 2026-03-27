package es;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdSwitch;

/* JADX INFO: compiled from: ViewPickerSheetSwitchBannerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class jh implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final TdSwitch c;
    public final TextView d;

    public jh(ConstraintLayout constraintLayout, TextView textView, TdSwitch tdSwitch, TextView textView2) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = tdSwitch;
        this.d = textView2;
    }

    public static jh a(View view) {
        int i = 2131362177;
        TextView textView = (TextView) H5.b.a(view, 2131362177);
        if (textView != null) {
            i = 2131362181;
            TdSwitch tdSwitch = (TdSwitch) H5.b.a(view, 2131362181);
            if (tdSwitch != null) {
                i = 2131362182;
                TextView textView2 = (TextView) H5.b.a(view, 2131362182);
                if (textView2 != null) {
                    return new jh((ConstraintLayout) view, textView, tdSwitch, textView2);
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
