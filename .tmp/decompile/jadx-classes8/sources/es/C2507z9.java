package es;

import android.view.View;
import android.widget.FrameLayout;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: renamed from: es.z9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListUiActionbarBottomShadowBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2507z9 implements H5.a {
    public final FrameLayout a;
    public final TopShadow b;
    public final FrameLayout c;

    public C2507z9(FrameLayout frameLayout, TopShadow topShadow, FrameLayout frameLayout2) {
        this.a = frameLayout;
        this.b = topShadow;
        this.c = frameLayout2;
    }

    public static C2507z9 a(View view) {
        TopShadow topShadow = (TopShadow) H5.b.a(view, 2131361946);
        if (topShadow == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131361946)));
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new C2507z9(frameLayout, topShadow, frameLayout);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
