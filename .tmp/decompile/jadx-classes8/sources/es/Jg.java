package es;

import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.tv.player.widget.PlayPauseView;

/* JADX INFO: compiled from: TchStoreVideoKtvPlayerVodControllerNormalLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Jg implements H5.a {
    public final FrameLayout a;
    public final PlayPauseView b;
    public final FrameLayout c;
    public final ConstraintLayout d;

    public Jg(FrameLayout frameLayout, PlayPauseView playPauseView, FrameLayout frameLayout2, ConstraintLayout constraintLayout) {
        this.a = frameLayout;
        this.b = playPauseView;
        this.c = frameLayout2;
        this.d = constraintLayout;
    }

    public static Jg a(View view) {
        int i = 2131362456;
        PlayPauseView playPauseViewA = H5.b.a(view, 2131362456);
        if (playPauseViewA != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364727);
            if (constraintLayoutA != null) {
                return new Jg(frameLayout, playPauseViewA, frameLayout, constraintLayoutA);
            }
            i = 2131364727;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
