package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;

/* JADX INFO: compiled from: FragmentArsAuthConfirmDaynightBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class R3 implements H5.a {
    public final ScrollView a;
    public final TdSquareButton b;
    public final TdTextButton c;
    public final ConstraintLayout d;
    public final TextView e;
    public final TextView f;
    public final TextView g;

    public R3(ScrollView scrollView, TdSquareButton tdSquareButton, TdTextButton tdTextButton, ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3) {
        this.a = scrollView;
        this.b = tdSquareButton;
        this.c = tdTextButton;
        this.d = constraintLayout;
        this.e = textView;
        this.f = textView2;
        this.g = textView3;
    }

    public static R3 a(View view) {
        int i = 2131362394;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362394);
        if (tdSquareButton != null) {
            i = 2131362462;
            TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131362462);
            if (tdTextButton != null) {
                i = 2131362986;
                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362986);
                if (constraintLayoutA != null) {
                    i = 2131367307;
                    TextView textView = (TextView) H5.b.a(view, 2131367307);
                    if (textView != null) {
                        i = 2131367428;
                        TextView textView2 = (TextView) H5.b.a(view, 2131367428);
                        if (textView2 != null) {
                            i = 2131367504;
                            TextView textView3 = (TextView) H5.b.a(view, 2131367504);
                            if (textView3 != null) {
                                return new R3((ScrollView) view, tdSquareButton, tdTextButton, constraintLayoutA, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static R3 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static R3 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559453, viewGroup, false);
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
