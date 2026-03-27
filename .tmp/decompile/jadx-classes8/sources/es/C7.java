package es;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: ItemSettingCbtHeaderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C7 implements H5.a {
    public final ConstraintLayout a;
    public final View b;
    public final ThemeTextView c;

    public C7(ConstraintLayout constraintLayout, View view, ThemeTextView themeTextView) {
        this.a = constraintLayout;
        this.b = view;
        this.c = themeTextView;
    }

    public static C7 a(View view) {
        int i = 2131363262;
        View viewA = H5.b.a(view, 2131363262);
        if (viewA != null) {
            i = 2131367154;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131367154);
            if (themeTextViewA != null) {
                return new C7((ConstraintLayout) view, viewA, themeTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
