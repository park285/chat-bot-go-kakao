package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: compiled from: VoxPreviewFragmentBottomBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class sh implements H5.a {
    public final ConstraintLayout a;
    public final TdSquareButton b;

    public sh(ConstraintLayout constraintLayout, TdSquareButton tdSquareButton) {
        this.a = constraintLayout;
        this.b = tdSquareButton;
    }

    public static sh a(View view) {
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131364581);
        if (tdSquareButton != null) {
            return new sh((ConstraintLayout) view, tdSquareButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131364581)));
    }

    public static sh c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static sh d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561681, viewGroup, false);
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
