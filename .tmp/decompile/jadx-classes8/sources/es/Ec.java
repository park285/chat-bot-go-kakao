package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.insets.ProtectionLayout;
import com.kakao.talk.plusfriend.view.PlusEllipsizeTextView;
import com.kakao.talk.plusfriend.view.SocialStatusView;
import com.kakao.talk.widget.ImageGalleryViewPager;

/* JADX INFO: compiled from: PlusFriendImageViewActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ec implements H5.a {
    public final ProtectionLayout a;
    public final ConstraintLayout b;
    public final PlusEllipsizeTextView c;
    public final FrameLayout d;
    public final LinearLayout e;
    public final View f;
    public final ImageView g;
    public final FrameLayout h;
    public final ImageView i;
    public final TextView j;
    public final ImageGalleryViewPager k;
    public final RelativeLayout l;
    public final FrameLayout m;
    public final SocialStatusView n;
    public final Toolbar o;

    public Ec(ProtectionLayout protectionLayout, ConstraintLayout constraintLayout, PlusEllipsizeTextView plusEllipsizeTextView, FrameLayout frameLayout, LinearLayout linearLayout, View view, ImageView imageView, FrameLayout frameLayout2, ImageView imageView2, TextView textView, ImageGalleryViewPager imageGalleryViewPager, RelativeLayout relativeLayout, FrameLayout frameLayout3, SocialStatusView socialStatusView, Toolbar toolbar) {
        this.a = protectionLayout;
        this.b = constraintLayout;
        this.c = plusEllipsizeTextView;
        this.d = frameLayout;
        this.e = linearLayout;
        this.f = view;
        this.g = imageView;
        this.h = frameLayout2;
        this.i = imageView2;
        this.j = textView;
        this.k = imageGalleryViewPager;
        this.l = relativeLayout;
        this.m = frameLayout3;
        this.n = socialStatusView;
        this.o = toolbar;
    }

    public static Ec a(View view) {
        int i = 2131362312;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362312);
        if (constraintLayoutA != null) {
            i = 2131362572;
            PlusEllipsizeTextView plusEllipsizeTextViewA = H5.b.a(view, 2131362572);
            if (plusEllipsizeTextViewA != null) {
                i = 2131362897;
                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362897);
                if (frameLayout != null) {
                    i = 2131363200;
                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363200);
                    if (linearLayout != null) {
                        i = 2131363264;
                        View viewA = H5.b.a(view, 2131363264);
                        if (viewA != null) {
                            i = 2131364561;
                            ImageView imageView = (ImageView) H5.b.a(view, 2131364561);
                            if (imageView != null) {
                                i = 2131365014;
                                FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131365014);
                                if (frameLayout2 != null) {
                                    i = 2131365019;
                                    ImageView imageView2 = (ImageView) H5.b.a(view, 2131365019);
                                    if (imageView2 != null) {
                                        i = 2131365669;
                                        TextView textView = (TextView) H5.b.a(view, 2131365669);
                                        if (textView != null) {
                                            i = 2131365670;
                                            ImageGalleryViewPager imageGalleryViewPagerA = H5.b.a(view, 2131365670);
                                            if (imageGalleryViewPagerA != null) {
                                                i = 2131366131;
                                                RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131366131);
                                                if (relativeLayout != null) {
                                                    i = 2131366518;
                                                    FrameLayout frameLayout3 = (FrameLayout) H5.b.a(view, 2131366518);
                                                    if (frameLayout3 != null) {
                                                        i = 2131366632;
                                                        SocialStatusView socialStatusViewA = H5.b.a(view, 2131366632);
                                                        if (socialStatusViewA != null) {
                                                            i = 2131367184;
                                                            Toolbar toolbarA = H5.b.a(view, 2131367184);
                                                            if (toolbarA != null) {
                                                                return new Ec((ProtectionLayout) view, constraintLayoutA, plusEllipsizeTextViewA, frameLayout, linearLayout, viewA, imageView, frameLayout2, imageView2, textView, imageGalleryViewPagerA, relativeLayout, frameLayout3, socialStatusViewA, toolbarA);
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

    public static Ec c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Ec d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560716, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
