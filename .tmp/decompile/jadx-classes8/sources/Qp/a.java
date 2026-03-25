package Qp;

import Kp.j;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: BaseToolbarBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class a implements H5.a {
    public final View a;
    public final ThemeLinearLayout b;
    public final ThemeTextView c;
    public final ThemeTextView d;
    public final ConstraintLayout e;
    public final ThemeTextView f;

    public a(View view, ThemeLinearLayout themeLinearLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2, ConstraintLayout constraintLayout, ThemeTextView themeTextView3) {
        this.a = view;
        this.b = themeLinearLayout;
        this.c = themeTextView;
        this.d = themeTextView2;
        this.e = constraintLayout;
        this.f = themeTextView3;
    }

    public static a a(View view) {
        ThemeTextView themeTextViewA;
        ThemeTextView themeTextViewA2;
        ConstraintLayout constraintLayoutA;
        ThemeTextView themeTextViewA3;
        int i = Kp.h.y;
        ThemeLinearLayout themeLinearLayoutA = H5.b.a(view, i);
        if (themeLinearLayoutA == null || (themeTextViewA = H5.b.a(view, (i = Kp.h.z))) == null || (themeTextViewA2 = H5.b.a(view, (i = Kp.h.A))) == null || (constraintLayoutA = H5.b.a(view, (i = Kp.h.B))) == null || (themeTextViewA3 = H5.b.a(view, (i = Kp.h.C))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new a(view, themeLinearLayoutA, themeTextViewA, themeTextViewA2, constraintLayoutA, themeTextViewA3);
    }

    public static a b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(j.a, viewGroup);
        return a(viewGroup);
    }

    public View getRoot() {
        return this.a;
    }
}
