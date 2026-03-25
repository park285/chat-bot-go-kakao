package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kakao.talk.floatingmetrics.TouchInterceptionRelativeLayout;

/* JADX INFO: compiled from: InappFloatingButtonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class P6 implements H5.a {
    public final TouchInterceptionRelativeLayout a;
    public final RelativeLayout b;
    public final RelativeLayout c;
    public final ImageView d;
    public final TextView e;

    public P6(TouchInterceptionRelativeLayout touchInterceptionRelativeLayout, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, ImageView imageView, TextView textView) {
        this.a = touchInterceptionRelativeLayout;
        this.b = relativeLayout;
        this.c = relativeLayout2;
        this.d = imageView;
        this.e = textView;
    }

    public static P6 a(View view) {
        int i = 2131364387;
        RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131364387);
        if (relativeLayout != null) {
            i = 2131364388;
            RelativeLayout relativeLayout2 = (RelativeLayout) H5.b.a(view, 2131364388);
            if (relativeLayout2 != null) {
                i = 2131364389;
                ImageView imageView = (ImageView) H5.b.a(view, 2131364389);
                if (imageView != null) {
                    i = 2131364390;
                    TextView textView = (TextView) H5.b.a(view, 2131364390);
                    if (textView != null) {
                        return new P6((TouchInterceptionRelativeLayout) view, relativeLayout, relativeLayout2, imageView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static P6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559941, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TouchInterceptionRelativeLayout getRoot() {
        return this.a;
    }
}
