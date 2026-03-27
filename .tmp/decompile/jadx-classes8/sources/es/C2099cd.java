package es;

import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.tv.player.widget.KTVSeekBar;
import com.kakao.tv.player.widget.PlayPauseView;

/* JADX INFO: renamed from: es.cd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFullViewKtvPlayerLiveControllerLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2099cd implements H5.a {
    public final FrameLayout a;
    public final FrameLayout b;
    public final PlayPauseView c;
    public final FrameLayout d;
    public final ConstraintLayout e;
    public final KTVSeekBar f;

    public C2099cd(FrameLayout frameLayout, FrameLayout frameLayout2, PlayPauseView playPauseView, FrameLayout frameLayout3, ConstraintLayout constraintLayout, KTVSeekBar kTVSeekBar) {
        this.a = frameLayout;
        this.b = frameLayout2;
        this.c = playPauseView;
        this.d = frameLayout3;
        this.e = constraintLayout;
        this.f = kTVSeekBar;
    }

    public static C2099cd a(View view) {
        int i = 2131362221;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362221);
        if (frameLayout != null) {
            i = 2131362456;
            PlayPauseView playPauseViewA = H5.b.a(view, 2131362456);
            if (playPauseViewA != null) {
                FrameLayout frameLayout2 = (FrameLayout) view;
                i = 2131364727;
                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364727);
                if (constraintLayoutA != null) {
                    i = 2131366404;
                    KTVSeekBar kTVSeekBarA = H5.b.a(view, 2131366404);
                    if (kTVSeekBarA != null) {
                        return new C2099cd(frameLayout2, frameLayout, playPauseViewA, frameLayout2, constraintLayoutA, kTVSeekBarA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
