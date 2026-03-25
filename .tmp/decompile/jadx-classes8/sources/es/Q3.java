package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;

/* JADX INFO: compiled from: FragmentArsAuthConfirmBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Q3 implements H5.a {
    public final ScrollView a;
    public final TdSquareButton b;
    public final TdTextButton c;
    public final TextView d;
    public final TextView e;
    public final TextView f;

    public Q3(ScrollView scrollView, TdSquareButton tdSquareButton, TdTextButton tdTextButton, TextView textView, TextView textView2, TextView textView3) {
        this.a = scrollView;
        this.b = tdSquareButton;
        this.c = tdTextButton;
        this.d = textView;
        this.e = textView2;
        this.f = textView3;
    }

    public static Q3 a(View view) {
        int i = 2131362394;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362394);
        if (tdSquareButton != null) {
            i = 2131362462;
            TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131362462);
            if (tdTextButton != null) {
                i = 2131367307;
                TextView textView = (TextView) H5.b.a(view, 2131367307);
                if (textView != null) {
                    i = 2131367428;
                    TextView textView2 = (TextView) H5.b.a(view, 2131367428);
                    if (textView2 != null) {
                        i = 2131367504;
                        TextView textView3 = (TextView) H5.b.a(view, 2131367504);
                        if (textView3 != null) {
                            return new Q3((ScrollView) view, tdSquareButton, tdTextButton, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Q3 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Q3 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559452, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.a;
    }
}
