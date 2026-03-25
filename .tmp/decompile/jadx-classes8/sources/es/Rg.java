package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: ThreadBadgeLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Rg implements H5.a {
    public final ConstraintLayout a;
    public final ThemeTextView b;
    public final ConstraintLayout c;
    public final TextView d;
    public final ConstraintLayout e;

    public Rg(ConstraintLayout constraintLayout, ThemeTextView themeTextView, ConstraintLayout constraintLayout2, TextView textView, ConstraintLayout constraintLayout3) {
        this.a = constraintLayout;
        this.b = themeTextView;
        this.c = constraintLayout2;
        this.d = textView;
        this.e = constraintLayout3;
    }

    public static Rg a(View view) {
        int i = 2131367620;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131367620);
        if (themeTextViewA != null) {
            i = 2131367621;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131367621);
            if (constraintLayoutA != null) {
                i = 2131367622;
                TextView textView = (TextView) H5.b.a(view, 2131367622);
                if (textView != null) {
                    i = 2131367623;
                    ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131367623);
                    if (constraintLayoutA2 != null) {
                        return new Rg((ConstraintLayout) view, themeTextViewA, constraintLayoutA, textView, constraintLayoutA2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Rg c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Rg d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561632, viewGroup, false);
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
