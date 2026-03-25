package es;

import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.divider.MaterialDivider;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: compiled from: ViewPickerSheetBottomBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class fh implements H5.a {
    public final ConstraintLayout a;
    public final RecyclerView b;
    public final EditText c;
    public final MaterialDivider d;
    public final TdSquareButton e;
    public final LinearLayout f;

    public fh(ConstraintLayout constraintLayout, RecyclerView recyclerView, EditText editText, MaterialDivider materialDivider, TdSquareButton tdSquareButton, LinearLayout linearLayout) {
        this.a = constraintLayout;
        this.b = recyclerView;
        this.c = editText;
        this.d = materialDivider;
        this.e = tdSquareButton;
        this.f = linearLayout;
    }

    public static fh a(View view) {
        int i = 2131362318;
        RecyclerView recyclerViewA = H5.b.a(view, 2131362318);
        if (recyclerViewA != null) {
            i = 2131365277;
            EditText editText = (EditText) H5.b.a(view, 2131365277);
            if (editText != null) {
                i = 2131365280;
                MaterialDivider materialDividerA = H5.b.a(view, 2131365280);
                if (materialDividerA != null) {
                    i = 2131366821;
                    TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131366821);
                    if (tdSquareButton != null) {
                        i = 2131366822;
                        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131366822);
                        if (linearLayout != null) {
                            return new fh((ConstraintLayout) view, recyclerViewA, editText, materialDividerA, tdSquareButton, linearLayout);
                        }
                    }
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
