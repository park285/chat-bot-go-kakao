package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: TdDialogListItemMelonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class w implements H5.a {
    public final ConstraintLayout a;
    public final CheckBox b;
    public final TextView c;

    public w(ConstraintLayout constraintLayout, CheckBox checkBox, TextView textView) {
        this.a = constraintLayout;
        this.b = checkBox;
        this.c = textView;
    }

    public static w a(View view) {
        int i = S2.m.x;
        CheckBox checkBox = (CheckBox) H5.b.a(view, i);
        if (checkBox != null) {
            i = S2.m.Q0;
            TextView textView = (TextView) H5.b.a(view, i);
            if (textView != null) {
                return new w((ConstraintLayout) view, checkBox, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static w c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.y, viewGroup, false);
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
