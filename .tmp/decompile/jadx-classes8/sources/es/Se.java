package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.profile.ui.home.viewer.view.ProfileAppBarBlurButton;

/* JADX INFO: compiled from: ProfileHomeExpandedAppbarLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Se implements H5.a {
    public final ConstraintLayout a;
    public final ProfileAppBarBlurButton b;
    public final ProfileAppBarBlurButton c;
    public final ImageView d;
    public final ProfileAppBarBlurButton e;
    public final ProfileAppBarBlurButton f;
    public final ProfileAppBarBlurButton g;
    public final TextView h;
    public final LinearLayout i;
    public final ImageView j;
    public final ProfileAppBarBlurButton k;

    public Se(ConstraintLayout constraintLayout, ProfileAppBarBlurButton profileAppBarBlurButton, ProfileAppBarBlurButton profileAppBarBlurButton2, ImageView imageView, ProfileAppBarBlurButton profileAppBarBlurButton3, ProfileAppBarBlurButton profileAppBarBlurButton4, ProfileAppBarBlurButton profileAppBarBlurButton5, TextView textView, LinearLayout linearLayout, ImageView imageView2, ProfileAppBarBlurButton profileAppBarBlurButton6) {
        this.a = constraintLayout;
        this.b = profileAppBarBlurButton;
        this.c = profileAppBarBlurButton2;
        this.d = imageView;
        this.e = profileAppBarBlurButton3;
        this.f = profileAppBarBlurButton4;
        this.g = profileAppBarBlurButton5;
        this.h = textView;
        this.i = linearLayout;
        this.j = imageView2;
        this.k = profileAppBarBlurButton6;
    }

    public static Se a(View view) {
        int i = 2131362856;
        ProfileAppBarBlurButton profileAppBarBlurButtonA = H5.b.a(view, 2131362856);
        if (profileAppBarBlurButtonA != null) {
            i = 2131363365;
            ProfileAppBarBlurButton profileAppBarBlurButtonA2 = H5.b.a(view, 2131363365);
            if (profileAppBarBlurButtonA2 != null) {
                i = 2131363366;
                ImageView imageView = (ImageView) H5.b.a(view, 2131363366);
                if (imageView != null) {
                    i = 2131364032;
                    ProfileAppBarBlurButton profileAppBarBlurButtonA3 = H5.b.a(view, 2131364032);
                    if (profileAppBarBlurButtonA3 != null) {
                        i = 2131365342;
                        ProfileAppBarBlurButton profileAppBarBlurButtonA4 = H5.b.a(view, 2131365342);
                        if (profileAppBarBlurButtonA4 != null) {
                            i = 2131365726;
                            ProfileAppBarBlurButton profileAppBarBlurButtonA5 = H5.b.a(view, 2131365726);
                            if (profileAppBarBlurButtonA5 != null) {
                                i = 2131366972;
                                TextView textView = (TextView) H5.b.a(view, 2131366972);
                                if (textView != null) {
                                    i = 2131367211;
                                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131367211);
                                    if (linearLayout != null) {
                                        i = 2131367212;
                                        ImageView imageView2 = (ImageView) H5.b.a(view, 2131367212);
                                        if (imageView2 != null) {
                                            i = 2131367696;
                                            ProfileAppBarBlurButton profileAppBarBlurButtonA6 = H5.b.a(view, 2131367696);
                                            if (profileAppBarBlurButtonA6 != null) {
                                                return new Se((ConstraintLayout) view, profileAppBarBlurButtonA, profileAppBarBlurButtonA2, imageView, profileAppBarBlurButtonA3, profileAppBarBlurButtonA4, profileAppBarBlurButtonA5, textView, linearLayout, imageView2, profileAppBarBlurButtonA6);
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

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
