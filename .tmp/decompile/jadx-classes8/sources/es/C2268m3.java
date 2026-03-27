package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.imagekiller.RecyclingImageView;
import com.kakao.talk.media.widget.MediaTrimView;
import com.kakao.talk.media.widget.PlayPauseButton;

/* JADX INFO: renamed from: es.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EditedVideoPreviewLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2268m3 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final ConstraintLayout c;
    public final FrameLayout d;
    public final TextView e;
    public final ImageView f;
    public final TextView g;
    public final FrameLayout h;
    public final TextView i;
    public final PlayPauseButton j;
    public final FrameLayout k;
    public final RecyclingImageView l;
    public final MediaTrimView m;
    public final LinearLayout n;

    public C2268m3(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, FrameLayout frameLayout, TextView textView2, ImageView imageView, TextView textView3, FrameLayout frameLayout2, TextView textView4, PlayPauseButton playPauseButton, FrameLayout frameLayout3, RecyclingImageView recyclingImageView, MediaTrimView mediaTrimView, LinearLayout linearLayout) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = constraintLayout2;
        this.d = frameLayout;
        this.e = textView2;
        this.f = imageView;
        this.g = textView3;
        this.h = frameLayout2;
        this.i = textView4;
        this.j = playPauseButton;
        this.k = frameLayout3;
        this.l = recyclingImageView;
        this.m = mediaTrimView;
        this.n = linearLayout;
    }

    public static C2268m3 a(View view) {
        int i = 2131362606;
        TextView textView = (TextView) H5.b.a(view, 2131362606);
        if (textView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = 2131363014;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131363014);
            if (frameLayout != null) {
                i = 2131363405;
                TextView textView2 = (TextView) H5.b.a(view, 2131363405);
                if (textView2 != null) {
                    i = 2131363496;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131363496);
                    if (imageView != null) {
                        i = 2131363628;
                        TextView textView3 = (TextView) H5.b.a(view, 2131363628);
                        if (textView3 != null) {
                            i = 2131365218;
                            FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131365218);
                            if (frameLayout2 != null) {
                                i = 2131365219;
                                TextView textView4 = (TextView) H5.b.a(view, 2131365219);
                                if (textView4 != null) {
                                    i = 2131365821;
                                    PlayPauseButton playPauseButtonA = H5.b.a(view, 2131365821);
                                    if (playPauseButtonA != null) {
                                        i = 2131365830;
                                        FrameLayout frameLayout3 = (FrameLayout) H5.b.a(view, 2131365830);
                                        if (frameLayout3 != null) {
                                            i = 2131365909;
                                            RecyclingImageView recyclingImageViewA = H5.b.a(view, 2131365909);
                                            if (recyclingImageViewA != null) {
                                                i = 2131367274;
                                                MediaTrimView mediaTrimViewA = H5.b.a(view, 2131367274);
                                                if (mediaTrimViewA != null) {
                                                    i = 2131367695;
                                                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131367695);
                                                    if (linearLayout != null) {
                                                        return new C2268m3(constraintLayout, textView, constraintLayout, frameLayout, textView2, imageView, textView3, frameLayout2, textView4, playPauseButtonA, frameLayout3, recyclingImageViewA, mediaTrimViewA, linearLayout);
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

    public static C2268m3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559393, viewGroup, false);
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
