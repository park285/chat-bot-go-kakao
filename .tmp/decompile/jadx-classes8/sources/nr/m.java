package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: ItemTdPopupWindowBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class m implements H5.a {
    public final ConstraintLayout a;
    public final AppCompatTextView b;
    public final ThemeTextView c;

    public m(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, ThemeTextView themeTextView) {
        this.a = constraintLayout;
        this.b = appCompatTextView;
        this.c = themeTextView;
    }

    public static m a(View view) {
        ThemeTextView themeTextViewA;
        int i = S2.m.v1;
        AppCompatTextView appCompatTextViewA = H5.b.a(view, i);
        if (appCompatTextViewA == null || (themeTextViewA = H5.b.a(view, (i = S2.m.B1))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new m((ConstraintLayout) view, appCompatTextViewA, themeTextViewA);
    }

    public static m c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.o, viewGroup, false);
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
