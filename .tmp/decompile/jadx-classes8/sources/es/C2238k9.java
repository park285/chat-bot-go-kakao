package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.tv.player.view.KakaoTVPlayerView;
import com.kakao.tv.player.widget.PlayPauseView;

/* JADX INFO: renamed from: es.k9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutTchMediaVideoBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2238k9 implements H5.a {
    public final ConstraintLayout a;
    public final View b;
    public final PlayPauseView c;
    public final ImageView d;
    public final KakaoTVPlayerView e;
    public final ConstraintLayout f;
    public final View g;
    public final TextView h;
    public final TextView i;

    public C2238k9(ConstraintLayout constraintLayout, View view, PlayPauseView playPauseView, ImageView imageView, KakaoTVPlayerView kakaoTVPlayerView, ConstraintLayout constraintLayout2, View view2, TextView textView, TextView textView2) {
        this.a = constraintLayout;
        this.b = view;
        this.c = playPauseView;
        this.d = imageView;
        this.e = kakaoTVPlayerView;
        this.f = constraintLayout2;
        this.g = view2;
        this.h = textView;
        this.i = textView2;
    }

    public static C2238k9 a(View view) {
        int i = 2131362308;
        View viewA = H5.b.a(view, 2131362308);
        if (viewA != null) {
            i = 2131362456;
            PlayPauseView playPauseViewA = H5.b.a(view, 2131362456);
            if (playPauseViewA != null) {
                i = 2131364571;
                ImageView imageView = (ImageView) H5.b.a(view, 2131364571);
                if (imageView != null) {
                    i = 2131364747;
                    KakaoTVPlayerView kakaoTVPlayerViewA = H5.b.a(view, 2131364747);
                    if (kakaoTVPlayerViewA != null) {
                        i = 2131364838;
                        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364838);
                        if (constraintLayoutA != null) {
                            i = 2131367230;
                            View viewA2 = H5.b.a(view, 2131367230);
                            if (viewA2 != null) {
                                i = 2131367405;
                                TextView textView = (TextView) H5.b.a(view, 2131367405);
                                if (textView != null) {
                                    i = 2131367441;
                                    TextView textView2 = (TextView) H5.b.a(view, 2131367441);
                                    if (textView2 != null) {
                                        return new C2238k9((ConstraintLayout) view, viewA, playPauseViewA, imageView, kakaoTVPlayerViewA, constraintLayoutA, viewA2, textView, textView2);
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

    public static C2238k9 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560329, viewGroup, false);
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
