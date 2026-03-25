package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.kakao.adfit.ads.media.MediaAdView;
import com.kakao.talk.widget.ad.BizBoardFrameLayout;

/* JADX INFO: compiled from: BirthdayFriendAdItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class G0 implements H5.a {
    public final LinearLayout a;
    public final ImageView b;
    public final BizBoardFrameLayout c;
    public final MediaAdView d;

    public G0(LinearLayout linearLayout, ImageView imageView, BizBoardFrameLayout bizBoardFrameLayout, MediaAdView mediaAdView) {
        this.a = linearLayout;
        this.b = imageView;
        this.c = bizBoardFrameLayout;
        this.d = mediaAdView;
    }

    public static G0 a(View view) {
        int i = 2131361954;
        ImageView imageView = (ImageView) H5.b.a(view, 2131361954);
        if (imageView != null) {
            i = 2131362947;
            BizBoardFrameLayout bizBoardFrameLayoutA = H5.b.a(view, 2131362947);
            if (bizBoardFrameLayoutA != null) {
                i = 2131365228;
                MediaAdView mediaAdViewA = H5.b.a(view, 2131365228);
                if (mediaAdViewA != null) {
                    return new G0((LinearLayout) view, imageView, bizBoardFrameLayoutA, mediaAdViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static G0 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558566, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
