package es;

import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: es.n9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutYoutubePlayerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2292n9 implements H5.a {
    public final RelativeLayout a;

    public C2292n9(RelativeLayout relativeLayout) {
        this.a = relativeLayout;
    }

    public static C2292n9 a(View view) {
        if (view != null) {
            return new C2292n9((RelativeLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
