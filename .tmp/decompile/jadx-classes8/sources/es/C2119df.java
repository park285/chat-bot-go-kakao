package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.core.ui.widget.TdTextField;

/* JADX INFO: renamed from: es.df, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileSearchSettingsTextfieldItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2119df implements H5.a {
    public final ConstraintLayout a;
    public final TdRoundButton b;
    public final TdTextField c;

    public C2119df(ConstraintLayout constraintLayout, TdRoundButton tdRoundButton, TdTextField tdTextField) {
        this.a = constraintLayout;
        this.b = tdRoundButton;
        this.c = tdTextField;
    }

    public static C2119df a(View view) {
        int i = 2131364664;
        TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131364664);
        if (tdRoundButton != null) {
            i = 2131364672;
            TdTextField tdTextField = (TdTextField) H5.b.a(view, 2131364672);
            if (tdTextField != null) {
                return new C2119df((ConstraintLayout) view, tdRoundButton, tdTextField);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2119df c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560897, viewGroup, false);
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
