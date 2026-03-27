package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.profile.ui.view.BlurView;

/* JADX INFO: compiled from: ProfileHomeFeedBaseItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Te implements H5.a {
    public final ConstraintLayout a;
    public final FrameLayout b;
    public final ImageView c;
    public final ImageView d;
    public final FrameLayout e;
    public final BlurView f;
    public final ImageView g;
    public final ConstraintLayout h;
    public final TextView i;

    public Te(ConstraintLayout constraintLayout, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, FrameLayout frameLayout2, BlurView blurView, ImageView imageView3, ConstraintLayout constraintLayout2, TextView textView) {
        this.a = constraintLayout;
        this.b = frameLayout;
        this.c = imageView;
        this.d = imageView2;
        this.e = frameLayout2;
        this.f = blurView;
        this.g = imageView3;
        this.h = constraintLayout2;
        this.i = textView;
    }

    public static Te a(View view) {
        int i = 2131362986;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362986);
        if (frameLayout != null) {
            i = 2131364208;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364208);
            if (imageView != null) {
                i = 2131364220;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131364220);
                if (imageView2 != null) {
                    i = 2131364802;
                    FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131364802);
                    if (frameLayout2 != null) {
                        i = 2131365306;
                        BlurView blurViewA = H5.b.a(view, 2131365306);
                        if (blurViewA != null) {
                            i = 2131365449;
                            ImageView imageView3 = (ImageView) H5.b.a(view, 2131365449);
                            if (imageView3 != null) {
                                i = 2131365581;
                                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131365581);
                                if (constraintLayoutA != null) {
                                    i = 2131367766;
                                    TextView textView = (TextView) H5.b.a(view, 2131367766);
                                    if (textView != null) {
                                        return new Te((ConstraintLayout) view, frameLayout, imageView, imageView2, frameLayout2, blurViewA, imageView3, constraintLayoutA, textView);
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

    public static Te c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560886, viewGroup, false);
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
