package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: compiled from: FragmentTchHomeHostBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class V4 implements H5.a {
    public final ConstraintLayout a;
    public final View b;
    public final FragmentContainerView c;

    public V4(ConstraintLayout constraintLayout, View view, FragmentContainerView fragmentContainerView) {
        this.a = constraintLayout;
        this.b = view;
        this.c = fragmentContainerView;
    }

    public static V4 a(View view) {
        int i = 2131363235;
        View viewA = H5.b.a(view, 2131363235);
        if (viewA != null) {
            i = 2131363959;
            FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131363959);
            if (fragmentContainerViewA != null) {
                return new V4((ConstraintLayout) view, viewA, fragmentContainerViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static V4 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559522, viewGroup, false);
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
