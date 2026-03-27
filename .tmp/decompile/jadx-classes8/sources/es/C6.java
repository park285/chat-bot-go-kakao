package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.insets.ProtectionLayout;

/* JADX INFO: compiled from: GamesPopupLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C6 implements H5.a {
    public final ProtectionLayout a;
    public final FrameLayout b;
    public final FrameLayout c;
    public final ProtectionLayout d;

    public C6(ProtectionLayout protectionLayout, FrameLayout frameLayout, FrameLayout frameLayout2, ProtectionLayout protectionLayout2) {
        this.a = protectionLayout;
        this.b = frameLayout;
        this.c = frameLayout2;
        this.d = protectionLayout2;
    }

    public static C6 a(View view) {
        int i = 2131362995;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362995);
        if (frameLayout != null) {
            i = 2131363626;
            FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131363626);
            if (frameLayout2 != null) {
                ProtectionLayout protectionLayout = (ProtectionLayout) view;
                return new C6(protectionLayout, frameLayout, frameLayout2, protectionLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C6 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C6 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559619, viewGroup, false);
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
