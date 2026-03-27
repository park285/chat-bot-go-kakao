package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.insets.ProtectionLayout;

/* JADX INFO: compiled from: PlusFriendActivityMyStoreBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Pb implements H5.a {
    public final ProtectionLayout a;
    public final ProtectionLayout b;

    public Pb(ProtectionLayout protectionLayout, ProtectionLayout protectionLayout2) {
        this.a = protectionLayout;
        this.b = protectionLayout2;
    }

    public static Pb a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ProtectionLayout protectionLayout = (ProtectionLayout) view;
        return new Pb(protectionLayout, protectionLayout);
    }

    public static Pb c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Pb d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560658, viewGroup, false);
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
