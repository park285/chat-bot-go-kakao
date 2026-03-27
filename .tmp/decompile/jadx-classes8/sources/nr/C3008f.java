package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdRadioButton;

/* JADX INFO: renamed from: nr.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DrawerContactAccountListItemCheckedBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C3008f implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final LinearLayout c;
    public final TextView d;
    public final TdRadioButton e;
    public final TextView f;

    public C3008f(ConstraintLayout constraintLayout, TextView textView, LinearLayout linearLayout, TextView textView2, TdRadioButton tdRadioButton, TextView textView3) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = linearLayout;
        this.d = textView2;
        this.e = tdRadioButton;
        this.f = textView3;
    }

    public static C3008f a(View view) {
        int i = S2.m.a;
        TextView textView = (TextView) H5.b.a(view, i);
        if (textView != null) {
            i = S2.m.C;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, i);
            if (linearLayout != null) {
                i = S2.m.D;
                TextView textView2 = (TextView) H5.b.a(view, i);
                if (textView2 != null) {
                    i = S2.m.A0;
                    TdRadioButton tdRadioButton = (TdRadioButton) H5.b.a(view, i);
                    if (tdRadioButton != null) {
                        i = S2.m.Q0;
                        TextView textView3 = (TextView) H5.b.a(view, i);
                        if (textView3 != null) {
                            return new C3008f((ConstraintLayout) view, textView, linearLayout, textView2, tdRadioButton, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C3008f c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.h, viewGroup, false);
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
