package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.kakao.talk.profile.ui.home.viewer.view.ProfileAppBarBlurButton;
import eightbitlab.com.blurview.BlurTarget;

/* JADX INFO: compiled from: ActivityProfileMediaViewerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class L implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final ProfileAppBarBlurButton c;
    public final BlurTarget d;
    public final ProfileAppBarBlurButton e;
    public final SubsamplingScaleImageView f;
    public final ProfileAppBarBlurButton g;
    public final ProfileAppBarBlurButton h;
    public final PlayerView i;
    public final ImageView j;

    public L(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ProfileAppBarBlurButton profileAppBarBlurButton, BlurTarget blurTarget, ProfileAppBarBlurButton profileAppBarBlurButton2, SubsamplingScaleImageView subsamplingScaleImageView, ProfileAppBarBlurButton profileAppBarBlurButton3, ProfileAppBarBlurButton profileAppBarBlurButton4, PlayerView playerView, ImageView imageView) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = profileAppBarBlurButton;
        this.d = blurTarget;
        this.e = profileAppBarBlurButton2;
        this.f = subsamplingScaleImageView;
        this.g = profileAppBarBlurButton3;
        this.h = profileAppBarBlurButton4;
        this.i = playerView;
        this.j = imageView;
    }

    public static L a(View view) {
        int i = 2131362079;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362079);
        if (constraintLayoutA != null) {
            i = 2131362142;
            ProfileAppBarBlurButton profileAppBarBlurButtonA = H5.b.a(view, 2131362142);
            if (profileAppBarBlurButtonA != null) {
                i = 2131362258;
                BlurTarget blurTargetA = H5.b.a(view, 2131362258);
                if (blurTargetA != null) {
                    i = 2131363365;
                    ProfileAppBarBlurButton profileAppBarBlurButtonA2 = H5.b.a(view, 2131363365);
                    if (profileAppBarBlurButtonA2 != null) {
                        i = 2131364297;
                        SubsamplingScaleImageView subsamplingScaleImageViewA = H5.b.a(view, 2131364297);
                        if (subsamplingScaleImageViewA != null) {
                            i = 2131365342;
                            ProfileAppBarBlurButton profileAppBarBlurButtonA3 = H5.b.a(view, 2131365342);
                            if (profileAppBarBlurButtonA3 != null) {
                                i = 2131365399;
                                ProfileAppBarBlurButton profileAppBarBlurButtonA4 = H5.b.a(view, 2131365399);
                                if (profileAppBarBlurButtonA4 != null) {
                                    i = 2131365837;
                                    PlayerView playerViewA = H5.b.a(view, 2131365837);
                                    if (playerViewA != null) {
                                        i = 2131367706;
                                        ImageView imageView = (ImageView) H5.b.a(view, 2131367706);
                                        if (imageView != null) {
                                            return new L((ConstraintLayout) view, constraintLayoutA, profileAppBarBlurButtonA, blurTargetA, profileAppBarBlurButtonA2, subsamplingScaleImageViewA, profileAppBarBlurButtonA3, profileAppBarBlurButtonA4, playerViewA, imageView);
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

    public static L c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static L d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558489, viewGroup, false);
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
