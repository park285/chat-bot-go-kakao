package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.core.ui.widget.TdRadioButton;

/* JADX INFO: compiled from: TdDialogListItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class v implements H5.a {
    public final ConstraintLayout a;
    public final TdCheckBox b;
    public final TdRadioButton c;
    public final TextView d;

    public v(ConstraintLayout constraintLayout, TdCheckBox tdCheckBox, TdRadioButton tdRadioButton, TextView textView) {
        this.a = constraintLayout;
        this.b = tdCheckBox;
        this.c = tdRadioButton;
        this.d = textView;
    }

    public static v a(View view) {
        int i = S2.m.x;
        TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, i);
        if (tdCheckBox != null) {
            i = S2.m.A0;
            TdRadioButton tdRadioButton = (TdRadioButton) H5.b.a(view, i);
            if (tdRadioButton != null) {
                i = S2.m.Q0;
                TextView textView = (TextView) H5.b.a(view, i);
                if (textView != null) {
                    return new v((ConstraintLayout) view, tdCheckBox, tdRadioButton, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static v c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.x, viewGroup, false);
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
