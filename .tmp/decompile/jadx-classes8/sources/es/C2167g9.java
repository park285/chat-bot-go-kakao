package es;

import android.view.View;
import androidx.media3.ui.PlayerView;

/* JADX INFO: renamed from: es.g9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutProfileVideoPlayerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2167g9 implements H5.a {
    public final PlayerView a;

    public C2167g9(PlayerView playerView) {
        this.a = playerView;
    }

    public static C2167g9 a(View view) {
        if (view != null) {
            return new C2167g9((PlayerView) view);
        }
        throw new NullPointerException("rootView");
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PlayerView getRoot() {
        return this.a;
    }
}
