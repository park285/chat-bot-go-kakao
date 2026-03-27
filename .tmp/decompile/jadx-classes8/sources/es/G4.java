package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.ContentLoadingProgressBar;
import com.kakao.tv.player.view.KakaoTVPlayerView;

/* JADX INFO: compiled from: FragmentPlusBrandVideoBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class G4 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ImageView c;
    public final View d;
    public final ImageView e;
    public final KakaoTVPlayerView f;
    public final View g;
    public final FrameLayout h;
    public final ContentLoadingProgressBar i;
    public final View j;

    public G4(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, View view, ImageView imageView3, KakaoTVPlayerView kakaoTVPlayerView, View view2, FrameLayout frameLayout, ContentLoadingProgressBar contentLoadingProgressBar, View view3) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = view;
        this.e = imageView3;
        this.f = kakaoTVPlayerView;
        this.g = view2;
        this.h = frameLayout;
        this.i = contentLoadingProgressBar;
        this.j = view3;
    }

    public static G4 a(View view) {
        int i = 2131362446;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362446);
        if (imageView != null) {
            i = 2131362455;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131362455);
            if (imageView2 != null) {
                i = 2131363240;
                View viewA = H5.b.a(view, 2131363240);
                if (viewA != null) {
                    i = 2131364571;
                    ImageView imageView3 = (ImageView) H5.b.a(view, 2131364571);
                    if (imageView3 != null) {
                        i = 2131364747;
                        KakaoTVPlayerView kakaoTVPlayerViewA = H5.b.a(view, 2131364747);
                        if (kakaoTVPlayerViewA != null) {
                            i = 2131364950;
                            View viewA2 = H5.b.a(view, 2131364950);
                            if (viewA2 != null) {
                                i = 2131365858;
                                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365858);
                                if (frameLayout != null) {
                                    i = 2131366038;
                                    ContentLoadingProgressBar contentLoadingProgressBarA = H5.b.a(view, 2131366038);
                                    if (contentLoadingProgressBarA != null) {
                                        i = 2131366241;
                                        View viewA3 = H5.b.a(view, 2131366241);
                                        if (viewA3 != null) {
                                            return new G4((ConstraintLayout) view, imageView, imageView2, viewA, imageView3, kakaoTVPlayerViewA, viewA2, frameLayout, contentLoadingProgressBarA, viewA3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
