package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.adfit.ads.media.MediaAdView;
import com.kakao.talk.widget.ad.BizBoardFrameLayout;

/* JADX INFO: renamed from: es.ga, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabSectionAdLocalBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2168ga implements H5.a {
    public final FrameLayout a;
    public final BizBoardFrameLayout b;
    public final MediaAdView c;

    public C2168ga(FrameLayout frameLayout, BizBoardFrameLayout bizBoardFrameLayout, MediaAdView mediaAdView) {
        this.a = frameLayout;
        this.b = bizBoardFrameLayout;
        this.c = mediaAdView;
    }

    public static C2168ga a(View view) {
        int i = 2131362947;
        BizBoardFrameLayout bizBoardFrameLayoutA = H5.b.a(view, 2131362947);
        if (bizBoardFrameLayoutA != null) {
            i = 2131365228;
            MediaAdView mediaAdViewA = H5.b.a(view, 2131365228);
            if (mediaAdViewA != null) {
                return new C2168ga((FrameLayout) view, bizBoardFrameLayoutA, mediaAdViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2168ga c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560451, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
