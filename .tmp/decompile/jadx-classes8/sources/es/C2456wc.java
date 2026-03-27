package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.insets.ProtectionLayout;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: renamed from: es.wc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendHomeActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2456wc implements H5.a {
    public final ProtectionLayout a;
    public final FragmentContainerView b;
    public final ProtectionLayout c;

    public C2456wc(ProtectionLayout protectionLayout, FragmentContainerView fragmentContainerView, ProtectionLayout protectionLayout2) {
        this.a = protectionLayout;
        this.b = fragmentContainerView;
        this.c = protectionLayout2;
    }

    public static C2456wc a(View view) {
        FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131364162);
        if (fragmentContainerViewA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131364162)));
        }
        ProtectionLayout protectionLayout = (ProtectionLayout) view;
        return new C2456wc(protectionLayout, fragmentContainerViewA, protectionLayout);
    }

    public static C2456wc c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2456wc d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560707, viewGroup, false);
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
