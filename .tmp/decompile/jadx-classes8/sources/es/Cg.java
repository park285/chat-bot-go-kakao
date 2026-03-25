package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdTextField;

/* JADX INFO: compiled from: TchSearchCommerceLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Cg implements H5.a {
    public final ConstraintLayout a;
    public final TdTextField b;

    public Cg(ConstraintLayout constraintLayout, TdTextField tdTextField) {
        this.a = constraintLayout;
        this.b = tdTextField;
    }

    public static Cg a(View view) {
        TdTextField tdTextField = (TdTextField) H5.b.a(view, 2131366361);
        if (tdTextField != null) {
            return new Cg((ConstraintLayout) view, tdTextField);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366361)));
    }

    public static Cg c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Cg d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561602, viewGroup, false);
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
