package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.kakao.talk.activity.media.gallery.holder.LayoutAndVisibilityChangeObservableLinearLayout;
import com.kakao.talk.activity.media.gallery.holder.TalkPlayerTimeSeekbar;
import com.kakao.talk.media.widget.PlayPauseButton;

/* JADX INFO: compiled from: MediaViewVideoControllerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class R9 implements H5.a {
    public final ConstraintLayout a;
    public final ImageButton b;
    public final FrameLayout c;
    public final Guideline d;
    public final ImageView e;
    public final ImageButton f;
    public final PlayPauseButton g;
    public final View h;
    public final TextView i;
    public final LayoutAndVisibilityChangeObservableLinearLayout j;
    public final FrameLayout k;
    public final Guideline l;
    public final ImageView m;
    public final TalkPlayerTimeSeekbar n;
    public final TextView o;

    public R9(ConstraintLayout constraintLayout, ImageButton imageButton, FrameLayout frameLayout, Guideline guideline, ImageView imageView, ImageButton imageButton2, PlayPauseButton playPauseButton, View view, TextView textView, LayoutAndVisibilityChangeObservableLinearLayout layoutAndVisibilityChangeObservableLinearLayout, FrameLayout frameLayout2, Guideline guideline2, ImageView imageView2, TalkPlayerTimeSeekbar talkPlayerTimeSeekbar, TextView textView2) {
        this.a = constraintLayout;
        this.b = imageButton;
        this.c = frameLayout;
        this.d = guideline;
        this.e = imageView;
        this.f = imageButton2;
        this.g = playPauseButton;
        this.h = view;
        this.i = textView;
        this.j = layoutAndVisibilityChangeObservableLinearLayout;
        this.k = frameLayout2;
        this.l = guideline2;
        this.m = imageView2;
        this.n = talkPlayerTimeSeekbar;
        this.o = textView2;
    }

    public static R9 a(View view) {
        int i = 2131362575;
        ImageButton imageButton = (ImageButton) H5.b.a(view, 2131362575);
        if (imageButton != null) {
            i = 2131364945;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364945);
            if (frameLayout != null) {
                i = 2131364946;
                Guideline guidelineA = H5.b.a(view, 2131364946);
                if (guidelineA != null) {
                    i = 2131364947;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131364947);
                    if (imageView != null) {
                        i = 2131365398;
                        ImageButton imageButton2 = (ImageButton) H5.b.a(view, 2131365398);
                        if (imageButton2 != null) {
                            i = 2131365821;
                            PlayPauseButton playPauseButtonA = H5.b.a(view, 2131365821);
                            if (playPauseButtonA != null) {
                                i = 2131365831;
                                View viewA = H5.b.a(view, 2131365831);
                                if (viewA != null) {
                                    i = 2131365840;
                                    TextView textView = (TextView) H5.b.a(view, 2131365840);
                                    if (textView != null) {
                                        i = 2131366037;
                                        LayoutAndVisibilityChangeObservableLinearLayout layoutAndVisibilityChangeObservableLinearLayoutA = H5.b.a(view, 2131366037);
                                        if (layoutAndVisibilityChangeObservableLinearLayoutA != null) {
                                            i = 2131366236;
                                            FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131366236);
                                            if (frameLayout2 != null) {
                                                i = 2131366237;
                                                Guideline guidelineA2 = H5.b.a(view, 2131366237);
                                                if (guidelineA2 != null) {
                                                    i = 2131366238;
                                                    ImageView imageView2 = (ImageView) H5.b.a(view, 2131366238);
                                                    if (imageView2 != null) {
                                                        i = 2131366936;
                                                        TalkPlayerTimeSeekbar talkPlayerTimeSeekbarA = H5.b.a(view, 2131366936);
                                                        if (talkPlayerTimeSeekbarA != null) {
                                                            i = 2131367688;
                                                            TextView textView2 = (TextView) H5.b.a(view, 2131367688);
                                                            if (textView2 != null) {
                                                                return new R9((ConstraintLayout) view, imageButton, frameLayout, guidelineA, imageView, imageButton2, playPauseButtonA, viewA, textView, layoutAndVisibilityChangeObservableLinearLayoutA, frameLayout2, guidelineA2, imageView2, talkPlayerTimeSeekbarA, textView2);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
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

    public static R9 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560435, viewGroup, false);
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
