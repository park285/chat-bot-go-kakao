package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kakao.talk.widget.CircleDownloadView;

/* JADX INFO: compiled from: MediaViewPhotoHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Q9 implements H5.a {
    public final RelativeLayout a;
    public final CircleDownloadView b;
    public final TextView c;
    public final TextView d;
    public final View e;
    public final P9 f;
    public final FrameLayout g;
    public final ProgressBar h;
    public final ImageView i;

    public Q9(RelativeLayout relativeLayout, CircleDownloadView circleDownloadView, TextView textView, TextView textView2, View view, P9 p9, FrameLayout frameLayout, ProgressBar progressBar, ImageView imageView) {
        this.a = relativeLayout;
        this.b = circleDownloadView;
        this.c = textView;
        this.d = textView2;
        this.e = view;
        this.f = p9;
        this.g = frameLayout;
        this.h = progressBar;
        this.i = imageView;
    }

    public static Q9 a(View view) {
        int i = 2131362828;
        CircleDownloadView circleDownloadViewA = H5.b.a(view, 2131362828);
        if (circleDownloadViewA != null) {
            i = 2131362904;
            TextView textView = (TextView) H5.b.a(view, 2131362904);
            if (textView != null) {
                i = 2131363140;
                TextView textView2 = (TextView) H5.b.a(view, 2131363140);
                if (textView2 != null) {
                    i = 2131363240;
                    View viewA = H5.b.a(view, 2131363240);
                    if (viewA != null) {
                        i = 2131365589;
                        View viewA2 = H5.b.a(view, 2131365589);
                        if (viewA2 != null) {
                            P9 p9A = P9.a(viewA2);
                            i = 2131365770;
                            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365770);
                            if (frameLayout != null) {
                                i = 2131366572;
                                ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131366572);
                                if (progressBar != null) {
                                    i = 2131367124;
                                    ImageView imageView = (ImageView) H5.b.a(view, 2131367124);
                                    if (imageView != null) {
                                        return new Q9((RelativeLayout) view, circleDownloadViewA, textView, textView2, viewA, p9A, frameLayout, progressBar, imageView);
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
    public RelativeLayout getRoot() {
        return this.a;
    }
}
