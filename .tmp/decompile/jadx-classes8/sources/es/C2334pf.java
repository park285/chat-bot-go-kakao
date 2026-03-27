package es;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdRadioButton;

/* JADX INFO: renamed from: es.pf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: QrSettingRadioItemLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2334pf implements H5.a {
    public final ConstraintLayout a;
    public final TdRadioButton b;
    public final ConstraintLayout c;
    public final View d;
    public final TextView e;

    public C2334pf(ConstraintLayout constraintLayout, TdRadioButton tdRadioButton, ConstraintLayout constraintLayout2, View view, TextView textView) {
        this.a = constraintLayout;
        this.b = tdRadioButton;
        this.c = constraintLayout2;
        this.d = view;
        this.e = textView;
    }

    public static C2334pf a(View view) {
        int i = 2131362461;
        TdRadioButton tdRadioButton = (TdRadioButton) H5.b.a(view, 2131362461);
        if (tdRadioButton != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = 2131363264;
            View viewA = H5.b.a(view, 2131363264);
            if (viewA != null) {
                i = 2131367516;
                TextView textView = (TextView) H5.b.a(view, 2131367516);
                if (textView != null) {
                    return new C2334pf(constraintLayout, tdRadioButton, constraintLayout, viewA, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
