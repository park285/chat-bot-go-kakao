package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: compiled from: FragmentBottomSheetBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class g implements H5.a {
    public final CoordinatorLayout a;
    public final FragmentContainerView b;
    public final View c;
    public final FrameLayout d;
    public final ProtectionLayout e;

    public g(CoordinatorLayout coordinatorLayout, FragmentContainerView fragmentContainerView, View view, FrameLayout frameLayout, ProtectionLayout protectionLayout) {
        this.a = coordinatorLayout;
        this.b = fragmentContainerView;
        this.c = view;
        this.d = frameLayout;
        this.e = protectionLayout;
    }

    public static g a(View view) {
        View viewA;
        ProtectionLayout protectionLayoutA;
        int i = S2.m.Q;
        FragmentContainerView fragmentContainerViewA = H5.b.a(view, i);
        if (fragmentContainerViewA != null && (viewA = H5.b.a(view, (i = S2.m.R))) != null) {
            i = S2.m.S;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, i);
            if (frameLayout != null && (protectionLayoutA = H5.b.a(view, (i = S2.m.z0))) != null) {
                return new g((CoordinatorLayout) view, fragmentContainerViewA, viewA, frameLayout, protectionLayoutA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static g c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static g d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.i, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.a;
    }
}
