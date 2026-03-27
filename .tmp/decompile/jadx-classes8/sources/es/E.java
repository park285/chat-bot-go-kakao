package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.video.view.PlusFriendFullViewContentsView;
import com.kakao.talk.plusfriend.video.view.PlusFriendFullViewPlayerSettingsView;
import com.kakao.talk.plusfriend.video.view.PlusFriendFullViewToolbar;
import com.kakao.tv.player.view.KakaoTVPlayerView;
import com.kakao.tv.player.widget.KakaoTVProgressBar;

/* JADX INFO: compiled from: ActivityPlusFriendVideoFullViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class E implements H5.a {
    public final ConstraintLayout a;
    public final PlusFriendFullViewContentsView b;
    public final ImageView c;
    public final ConstraintLayout d;
    public final KakaoTVPlayerView e;
    public final KakaoTVProgressBar f;
    public final PlusFriendFullViewPlayerSettingsView g;
    public final PlusFriendFullViewToolbar h;

    public E(ConstraintLayout constraintLayout, PlusFriendFullViewContentsView plusFriendFullViewContentsView, ImageView imageView, ConstraintLayout constraintLayout2, KakaoTVPlayerView kakaoTVPlayerView, KakaoTVProgressBar kakaoTVProgressBar, PlusFriendFullViewPlayerSettingsView plusFriendFullViewPlayerSettingsView, PlusFriendFullViewToolbar plusFriendFullViewToolbar) {
        this.a = constraintLayout;
        this.b = plusFriendFullViewContentsView;
        this.c = imageView;
        this.d = constraintLayout2;
        this.e = kakaoTVPlayerView;
        this.f = kakaoTVProgressBar;
        this.g = plusFriendFullViewPlayerSettingsView;
        this.h = plusFriendFullViewToolbar;
    }

    public static E a(View view) {
        int i = 2131363009;
        PlusFriendFullViewContentsView plusFriendFullViewContentsViewA = H5.b.a(view, 2131363009);
        if (plusFriendFullViewContentsViewA != null) {
            i = 2131364502;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364502);
            if (imageView != null) {
                i = 2131364503;
                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364503);
                if (constraintLayoutA != null) {
                    i = 2131364603;
                    KakaoTVPlayerView kakaoTVPlayerViewA = H5.b.a(view, 2131364603);
                    if (kakaoTVPlayerViewA != null) {
                        i = 2131364752;
                        KakaoTVProgressBar kakaoTVProgressBarA = H5.b.a(view, 2131364752);
                        if (kakaoTVProgressBarA != null) {
                            i = 2131365836;
                            PlusFriendFullViewPlayerSettingsView plusFriendFullViewPlayerSettingsViewA = H5.b.a(view, 2131365836);
                            if (plusFriendFullViewPlayerSettingsViewA != null) {
                                i = 2131367184;
                                PlusFriendFullViewToolbar plusFriendFullViewToolbarA = H5.b.a(view, 2131367184);
                                if (plusFriendFullViewToolbarA != null) {
                                    return new E((ConstraintLayout) view, plusFriendFullViewContentsViewA, imageView, constraintLayoutA, kakaoTVPlayerViewA, kakaoTVProgressBarA, plusFriendFullViewPlayerSettingsViewA, plusFriendFullViewToolbarA);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static E c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static E d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558481, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
