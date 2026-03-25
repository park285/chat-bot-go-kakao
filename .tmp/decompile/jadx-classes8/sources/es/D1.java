package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.kakao.talk.widget.CircleProgress;

/* JADX INFO: compiled from: ChatRoomItemElementFileCircleProgressLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class D1 implements H5.a {
    public final View a;
    public final FrameLayout b;
    public final ImageView c;
    public final CircularProgressIndicator d;
    public final CircleProgress e;
    public final FrameLayout f;

    public D1(View view, FrameLayout frameLayout, ImageView imageView, CircularProgressIndicator circularProgressIndicator, CircleProgress circleProgress, FrameLayout frameLayout2) {
        this.a = view;
        this.b = frameLayout;
        this.c = imageView;
        this.d = circularProgressIndicator;
        this.e = circleProgress;
        this.f = frameLayout2;
    }

    public static D1 a(View view) {
        int i = 2131362827;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362827);
        if (frameLayout != null) {
            i = 2131364182;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364182);
            if (imageView != null) {
                i = 2131364422;
                CircularProgressIndicator circularProgressIndicatorA = H5.b.a(view, 2131364422);
                if (circularProgressIndicatorA != null) {
                    i = 2131366033;
                    CircleProgress circleProgressA = H5.b.a(view, 2131366033);
                    if (circleProgressA != null) {
                        i = 2131366269;
                        FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131366269);
                        if (frameLayout2 != null) {
                            return new D1(view, frameLayout, imageView, circularProgressIndicatorA, circleProgressA, frameLayout2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public View getRoot() {
        return this.a;
    }
}
