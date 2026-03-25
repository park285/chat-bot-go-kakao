package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.insets.ProtectionLayout;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: compiled from: PlusFriendActivityProfileCreateBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Rb implements H5.a {
    public final ProtectionLayout a;
    public final FragmentContainerView b;

    public Rb(ProtectionLayout protectionLayout, FragmentContainerView fragmentContainerView) {
        this.a = protectionLayout;
        this.b = fragmentContainerView;
    }

    public static Rb a(View view) {
        FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131363958);
        if (fragmentContainerViewA != null) {
            return new Rb((ProtectionLayout) view, fragmentContainerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131363958)));
    }

    public static Rb c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Rb d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560660, viewGroup, false);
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
