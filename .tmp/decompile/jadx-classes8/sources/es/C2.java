package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.InnerCircleProgress;
import com.kakao.talk.widget.SingleLineFileNameView;

/* JADX INFO: compiled from: CircleProgressLargeLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2 implements H5.a {
    public final RelativeLayout a;
    public final ImageView b;
    public final ProgressBar c;
    public final SingleLineFileNameView d;
    public final InnerCircleProgress e;
    public final ThemeTextView f;
    public final ThemeTextView g;
    public final FrameLayout h;

    public C2(RelativeLayout relativeLayout, ImageView imageView, ProgressBar progressBar, SingleLineFileNameView singleLineFileNameView, InnerCircleProgress innerCircleProgress, ThemeTextView themeTextView, ThemeTextView themeTextView2, FrameLayout frameLayout) {
        this.a = relativeLayout;
        this.b = imageView;
        this.c = progressBar;
        this.d = singleLineFileNameView;
        this.e = innerCircleProgress;
        this.f = themeTextView;
        this.g = themeTextView2;
        this.h = frameLayout;
    }

    public static C2 a(View view) {
        int i = 2131362361;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362361);
        if (imageView != null) {
            i = 2131363477;
            ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131363477);
            if (progressBar != null) {
                i = 2131363627;
                SingleLineFileNameView singleLineFileNameViewA = H5.b.a(view, 2131363627);
                if (singleLineFileNameViewA != null) {
                    i = 2131366039;
                    InnerCircleProgress innerCircleProgressA = H5.b.a(view, 2131366039);
                    if (innerCircleProgressA != null) {
                        i = 2131366042;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131366042);
                        if (themeTextViewA != null) {
                            i = 2131366043;
                            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131366043);
                            if (themeTextViewA2 != null) {
                                i = 2131366048;
                                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131366048);
                                if (frameLayout != null) {
                                    return new C2((RelativeLayout) view, imageView, progressBar, singleLineFileNameViewA, innerCircleProgressA, themeTextViewA, themeTextViewA2, frameLayout);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559205, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
