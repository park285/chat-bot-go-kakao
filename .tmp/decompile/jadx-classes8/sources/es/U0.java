package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.kakao.talk.widget.InnerCircleProgress;

/* JADX INFO: compiled from: BubbleCircleProgressLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class U0 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ConstraintLayout c;
    public final CircularProgressIndicator d;
    public final AppCompatTextView e;
    public final InnerCircleProgress f;
    public final AppCompatTextView g;
    public final AppCompatTextView h;
    public final FrameLayout i;

    public U0(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, CircularProgressIndicator circularProgressIndicator, AppCompatTextView appCompatTextView, InnerCircleProgress innerCircleProgress, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, FrameLayout frameLayout) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = constraintLayout2;
        this.d = circularProgressIndicator;
        this.e = appCompatTextView;
        this.f = innerCircleProgress;
        this.g = appCompatTextView2;
        this.h = appCompatTextView3;
        this.i = frameLayout;
    }

    public static U0 a(View view) {
        int i = 2131362361;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362361);
        if (imageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = 2131363477;
            CircularProgressIndicator circularProgressIndicatorA = H5.b.a(view, 2131363477);
            if (circularProgressIndicatorA != null) {
                i = 2131365759;
                AppCompatTextView appCompatTextViewA = H5.b.a(view, 2131365759);
                if (appCompatTextViewA != null) {
                    i = 2131366039;
                    InnerCircleProgress innerCircleProgressA = H5.b.a(view, 2131366039);
                    if (innerCircleProgressA != null) {
                        i = 2131366043;
                        AppCompatTextView appCompatTextViewA2 = H5.b.a(view, 2131366043);
                        if (appCompatTextViewA2 != null) {
                            i = 2131366044;
                            AppCompatTextView appCompatTextViewA3 = H5.b.a(view, 2131366044);
                            if (appCompatTextViewA3 != null) {
                                i = 2131366048;
                                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131366048);
                                if (frameLayout != null) {
                                    return new U0(constraintLayout, imageView, constraintLayout, circularProgressIndicatorA, appCompatTextViewA, innerCircleProgressA, appCompatTextViewA2, appCompatTextViewA3, frameLayout);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static U0 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558791, viewGroup, false);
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
