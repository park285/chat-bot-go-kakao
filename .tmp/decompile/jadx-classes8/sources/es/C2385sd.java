package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.core.ui.widget.RoundedConstraintLayout;
import com.kakao.tv.player.view.KakaoTVPlayerView;

/* JADX INFO: renamed from: es.sd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusKakaoTvTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2385sd implements H5.a {
    public final RoundedConstraintLayout a;
    public final KakaoTVPlayerView b;

    public C2385sd(RoundedConstraintLayout roundedConstraintLayout, KakaoTVPlayerView kakaoTVPlayerView) {
        this.a = roundedConstraintLayout;
        this.b = kakaoTVPlayerView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C2385sd a(View view) {
        KakaoTVPlayerView kakaoTVPlayerViewA = H5.b.a(view, 2131364747);
        if (kakaoTVPlayerViewA != null) {
            return new C2385sd((RoundedConstraintLayout) view, kakaoTVPlayerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131364747)));
    }

    public static C2385sd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560774, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RoundedConstraintLayout getRoot() {
        return this.a;
    }
}
