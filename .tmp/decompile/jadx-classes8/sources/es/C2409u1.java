package es;

import android.view.View;
import android.widget.FrameLayout;
import com.kakao.adfit.ads.bizboard.BizBoardAdView;

/* JADX INFO: renamed from: es.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomAdLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2409u1 implements H5.a {
    public final FrameLayout a;
    public final BizBoardAdView b;

    public C2409u1(FrameLayout frameLayout, BizBoardAdView bizBoardAdView) {
        this.a = frameLayout;
        this.b = bizBoardAdView;
    }

    public static C2409u1 a(View view) {
        BizBoardAdView bizBoardAdViewA = H5.b.a(view, 2131362236);
        if (bizBoardAdViewA != null) {
            return new C2409u1((FrameLayout) view, bizBoardAdViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131362236)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
