package es;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: compiled from: ItemSettingCbtImageGuideBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class D7 implements H5.a {
    public final FrameLayout a;
    public final AppCompatImageView b;
    public final FrameLayout c;

    public D7(FrameLayout frameLayout, AppCompatImageView appCompatImageView, FrameLayout frameLayout2) {
        this.a = frameLayout;
        this.b = appCompatImageView;
        this.c = frameLayout2;
    }

    public static D7 a(View view) {
        AppCompatImageView appCompatImageViewA = H5.b.a(view, 2131364313);
        if (appCompatImageViewA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131364313)));
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new D7(frameLayout, appCompatImageViewA, frameLayout);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
