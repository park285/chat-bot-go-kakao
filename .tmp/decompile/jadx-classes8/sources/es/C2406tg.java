package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.fragment.app.FragmentContainerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.plusfriend.view.TchCardSystemToolbar;
import com.kakao.talk.widget.PlusSwipeRefreshLayout;
import com.kakao.talk.widget.RoundedFrameLayout;
import com.kakao.tv.player.view.KakaoTVPlayerView;

/* JADX INFO: renamed from: es.tg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchPostDetailActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2406tg implements H5.a {
    public final ProtectionLayout a;
    public final TdEmptyView b;
    public final FragmentContainerView c;
    public final KakaoTVPlayerView d;
    public final ConstraintLayout e;
    public final PlusSwipeRefreshLayout f;
    public final TchCardSystemToolbar g;
    public final RoundedFrameLayout h;

    public C2406tg(ProtectionLayout protectionLayout, TdEmptyView tdEmptyView, FragmentContainerView fragmentContainerView, KakaoTVPlayerView kakaoTVPlayerView, ConstraintLayout constraintLayout, PlusSwipeRefreshLayout plusSwipeRefreshLayout, TchCardSystemToolbar tchCardSystemToolbar, RoundedFrameLayout roundedFrameLayout) {
        this.a = protectionLayout;
        this.b = tdEmptyView;
        this.c = fragmentContainerView;
        this.d = kakaoTVPlayerView;
        this.e = constraintLayout;
        this.f = plusSwipeRefreshLayout;
        this.g = tchCardSystemToolbar;
        this.h = roundedFrameLayout;
    }

    public static C2406tg a(View view) {
        int i = 2131363469;
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363469);
        if (tdEmptyView != null) {
            i = 2131363959;
            FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131363959);
            if (fragmentContainerViewA != null) {
                i = 2131364597;
                KakaoTVPlayerView kakaoTVPlayerViewA = H5.b.a(view, 2131364597);
                if (kakaoTVPlayerViewA != null) {
                    i = 2131366270;
                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131366270);
                    if (constraintLayoutA != null) {
                        i = 2131366859;
                        PlusSwipeRefreshLayout plusSwipeRefreshLayoutA = H5.b.a(view, 2131366859);
                        if (plusSwipeRefreshLayoutA != null) {
                            i = 2131367184;
                            TchCardSystemToolbar tchCardSystemToolbarA = H5.b.a(view, 2131367184);
                            if (tchCardSystemToolbarA != null) {
                                i = 2131367711;
                                RoundedFrameLayout roundedFrameLayoutA = H5.b.a(view, 2131367711);
                                if (roundedFrameLayoutA != null) {
                                    return new C2406tg((ProtectionLayout) view, tdEmptyView, fragmentContainerViewA, kakaoTVPlayerViewA, constraintLayoutA, plusSwipeRefreshLayoutA, tchCardSystemToolbarA, roundedFrameLayoutA);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2406tg c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2406tg d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561593, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
