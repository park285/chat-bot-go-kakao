package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.activity.media.gallery.holder.TalkPlayerView;
import com.kakao.talk.widget.CircleDownloadView;

/* JADX INFO: compiled from: MediaViewVideoHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class S9 implements H5.a {
    public final ConstraintLayout a;
    public final View b;
    public final CircleDownloadView c;
    public final TextView d;
    public final View e;
    public final P9 f;
    public final TalkPlayerView g;
    public final ImageView h;

    public S9(ConstraintLayout constraintLayout, View view, CircleDownloadView circleDownloadView, TextView textView, View view2, P9 p9, TalkPlayerView talkPlayerView, ImageView imageView) {
        this.a = constraintLayout;
        this.b = view;
        this.c = circleDownloadView;
        this.d = textView;
        this.e = view2;
        this.f = p9;
        this.g = talkPlayerView;
        this.h = imageView;
    }

    public static S9 a(View view) {
        int i = 2131362821;
        View viewA = H5.b.a(view, 2131362821);
        if (viewA != null) {
            i = 2131362822;
            CircleDownloadView circleDownloadViewA = H5.b.a(view, 2131362822);
            if (circleDownloadViewA != null) {
                i = 2131362895;
                TextView textView = (TextView) H5.b.a(view, 2131362895);
                if (textView != null) {
                    i = 2131363240;
                    View viewA2 = H5.b.a(view, 2131363240);
                    if (viewA2 != null) {
                        i = 2131365588;
                        View viewA3 = H5.b.a(view, 2131365588);
                        if (viewA3 != null) {
                            P9 p9A = P9.a(viewA3);
                            i = 2131365832;
                            TalkPlayerView talkPlayerViewA = H5.b.a(view, 2131365832);
                            if (talkPlayerViewA != null) {
                                i = 2131365909;
                                ImageView imageView = (ImageView) H5.b.a(view, 2131365909);
                                if (imageView != null) {
                                    return new S9((ConstraintLayout) view, viewA, circleDownloadViewA, textView, viewA2, p9A, talkPlayerViewA, imageView);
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
