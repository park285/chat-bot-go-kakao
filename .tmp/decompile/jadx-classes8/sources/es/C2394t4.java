package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: renamed from: es.t4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentKeyboardToolbarResultBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2394t4 implements H5.a {
    public final ConstraintLayout a;
    public final FragmentContainerView b;

    public C2394t4(ConstraintLayout constraintLayout, FragmentContainerView fragmentContainerView) {
        this.a = constraintLayout;
        this.b = fragmentContainerView;
    }

    public static C2394t4 a(View view) {
        FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131363958);
        if (fragmentContainerViewA != null) {
            return new C2394t4((ConstraintLayout) view, fragmentContainerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131363958)));
    }

    public static C2394t4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2394t4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559484, viewGroup, false);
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
