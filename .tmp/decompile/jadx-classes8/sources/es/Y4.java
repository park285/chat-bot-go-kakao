package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: FragmentWebContainerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Y4 implements H5.a {
    public final ConstraintLayout a;

    public Y4(ConstraintLayout constraintLayout) {
        this.a = constraintLayout;
    }

    public static Y4 a(View view) {
        if (view != null) {
            return new Y4((ConstraintLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static Y4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Y4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559526, viewGroup, false);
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
