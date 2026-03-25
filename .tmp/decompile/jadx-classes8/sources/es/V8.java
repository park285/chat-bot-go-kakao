package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdSwitch;

/* JADX INFO: compiled from: LayoutPlusPostWriteSettingsSwitchBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class V8 implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final ConstraintLayout c;
    public final TextView d;
    public final TdSwitch e;
    public final TextView f;

    public V8(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView, TdSwitch tdSwitch, TextView textView2) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = constraintLayout3;
        this.d = textView;
        this.e = tdSwitch;
        this.f = textView2;
    }

    public static V8 a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = 2131364928;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364928);
        if (constraintLayoutA != null) {
            i = 2131366810;
            TextView textView = (TextView) H5.b.a(view, 2131366810);
            if (textView != null) {
                i = 2131366857;
                TdSwitch tdSwitch = (TdSwitch) H5.b.a(view, 2131366857);
                if (tdSwitch != null) {
                    i = 2131367154;
                    TextView textView2 = (TextView) H5.b.a(view, 2131367154);
                    if (textView2 != null) {
                        return new V8(constraintLayout, constraintLayout, constraintLayoutA, textView, tdSwitch, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static V8 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560300, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
