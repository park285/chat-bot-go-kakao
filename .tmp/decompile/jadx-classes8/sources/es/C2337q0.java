package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: renamed from: es.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AuthAccessibilityArsFormBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2337q0 implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final FragmentContainerView c;

    public C2337q0(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FragmentContainerView fragmentContainerView) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = fragmentContainerView;
    }

    public static C2337q0 a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131363958);
        if (fragmentContainerViewA != null) {
            return new C2337q0(constraintLayout, constraintLayout, fragmentContainerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131363958)));
    }

    public static C2337q0 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2337q0 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558540, viewGroup, false);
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
