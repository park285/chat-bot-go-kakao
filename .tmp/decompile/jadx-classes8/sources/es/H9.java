package es;

import android.view.View;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: compiled from: MediaEditCommentLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class H9 implements H5.a {
    public final ConstraintLayout a;
    public final TdSquareButton b;
    public final EditText c;

    public H9(ConstraintLayout constraintLayout, TdSquareButton tdSquareButton, EditText editText) {
        this.a = constraintLayout;
        this.b = tdSquareButton;
        this.c = editText;
    }

    public static H9 a(View view) {
        int i = 2131362392;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362392);
        if (tdSquareButton != null) {
            i = 2131362895;
            EditText editText = (EditText) H5.b.a(view, 2131362895);
            if (editText != null) {
                return new H9((ConstraintLayout) view, tdSquareButton, editText);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
