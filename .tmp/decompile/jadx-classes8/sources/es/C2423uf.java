package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.uf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReauthIntroBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2423uf implements H5.a {
    public final View a;
    public final TdSquareButton b;
    public final TdSquareButton c;
    public final ConstraintLayout d;
    public final ThemeTextView e;
    public final TextView f;
    public final ThemeTextView g;

    public C2423uf(View view, TdSquareButton tdSquareButton, TdSquareButton tdSquareButton2, ConstraintLayout constraintLayout, ThemeTextView themeTextView, TextView textView, ThemeTextView themeTextView2) {
        this.a = view;
        this.b = tdSquareButton;
        this.c = tdSquareButton2;
        this.d = constraintLayout;
        this.e = themeTextView;
        this.f = textView;
        this.g = themeTextView2;
    }

    public static C2423uf a(View view) {
        int i = 2131362424;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362424);
        if (tdSquareButton != null) {
            i = 2131362484;
            TdSquareButton tdSquareButton2 = (TdSquareButton) H5.b.a(view, 2131362484);
            if (tdSquareButton2 != null) {
                i = 2131364903;
                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364903);
                if (constraintLayoutA != null) {
                    i = 2131367364;
                    ThemeTextView themeTextViewA = H5.b.a(view, 2131367364);
                    if (themeTextViewA != null) {
                        i = 2131367429;
                        TextView textView = (TextView) H5.b.a(view, 2131367429);
                        if (textView != null) {
                            i = 2131367592;
                            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367592);
                            if (themeTextViewA2 != null) {
                                return new C2423uf(view, tdSquareButton, tdSquareButton2, constraintLayoutA, themeTextViewA, textView, themeTextViewA2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2423uf b(LayoutInflater layoutInflater) {
        return c(layoutInflater, null, false);
    }

    public static C2423uf c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561013, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public View getRoot() {
        return this.a;
    }
}
