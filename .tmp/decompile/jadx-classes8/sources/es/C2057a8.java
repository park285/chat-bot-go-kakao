package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdRadioButton;

/* JADX INFO: renamed from: es.a8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemTranslateLanguageBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2057a8 implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final TdRadioButton c;
    public final TextView d;

    public C2057a8(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TdRadioButton tdRadioButton, TextView textView) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = tdRadioButton;
        this.d = textView;
    }

    public static C2057a8 a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = 2131366093;
        TdRadioButton tdRadioButton = (TdRadioButton) H5.b.a(view, 2131366093);
        if (tdRadioButton != null) {
            i = 2131367401;
            TextView textView = (TextView) H5.b.a(view, 2131367401);
            if (textView != null) {
                return new C2057a8(constraintLayout, constraintLayout, tdRadioButton, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2057a8 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560079, viewGroup, false);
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
