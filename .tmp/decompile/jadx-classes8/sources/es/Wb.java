package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.insets.ProtectionLayout;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: compiled from: PlusFriendCardVisualizationActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Wb implements H5.a {
    public final ProtectionLayout a;
    public final FragmentContainerView b;

    public Wb(ProtectionLayout protectionLayout, FragmentContainerView fragmentContainerView) {
        this.a = protectionLayout;
        this.b = fragmentContainerView;
    }

    public static Wb a(View view) {
        FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131365420);
        if (fragmentContainerViewA != null) {
            return new Wb((ProtectionLayout) view, fragmentContainerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131365420)));
    }

    public static Wb c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Wb d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560670, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
