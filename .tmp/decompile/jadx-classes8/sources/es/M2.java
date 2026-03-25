package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: compiled from: CreateAccountGuideActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class M2 implements H5.a {
    public final ConstraintLayout a;
    public final FragmentContainerView b;

    public M2(ConstraintLayout constraintLayout, FragmentContainerView fragmentContainerView) {
        this.a = constraintLayout;
        this.b = fragmentContainerView;
    }

    public static M2 a(View view) {
        FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131363958);
        if (fragmentContainerViewA != null) {
            return new M2((ConstraintLayout) view, fragmentContainerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131363958)));
    }

    public static M2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static M2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559312, viewGroup, false);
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
