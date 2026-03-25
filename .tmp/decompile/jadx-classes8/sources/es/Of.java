package es;

import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.widget.InputLineWidget;

/* JADX INFO: compiled from: SmartSwitchAuthFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Of implements H5.a {
    public final ScrollView a;
    public final TextView b;
    public final TdSquareButton c;
    public final TextView d;
    public final TdTextButton e;
    public final InputLineWidget f;
    public final TextView g;

    public Of(ScrollView scrollView, TextView textView, TdSquareButton tdSquareButton, TextView textView2, TdTextButton tdTextButton, InputLineWidget inputLineWidget, TextView textView3) {
        this.a = scrollView;
        this.b = textView;
        this.c = tdSquareButton;
        this.d = textView2;
        this.e = tdTextButton;
        this.f = inputLineWidget;
        this.g = textView3;
    }

    public static Of a(View view) {
        int i = 2131361876;
        TextView textView = (TextView) H5.b.a(view, 2131361876);
        if (textView != null) {
            i = 2131362119;
            TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362119);
            if (tdSquareButton != null) {
                i = 2131363190;
                TextView textView2 = (TextView) H5.b.a(view, 2131363190);
                if (textView2 != null) {
                    i = 2131363657;
                    TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131363657);
                    if (tdTextButton != null) {
                        i = 2131365702;
                        InputLineWidget inputLineWidgetA = H5.b.a(view, 2131365702);
                        if (inputLineWidgetA != null) {
                            i = 2131367154;
                            TextView textView3 = (TextView) H5.b.a(view, 2131367154);
                            if (textView3 != null) {
                                return new Of((ScrollView) view, textView, tdSquareButton, textView2, tdTextButton, inputLineWidgetA, textView3);
                            }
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
