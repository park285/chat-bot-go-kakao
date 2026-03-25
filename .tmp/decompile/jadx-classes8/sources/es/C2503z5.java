package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.friendv2.widget.FriendTabConstraintWrapLinearLayout;
import com.kakao.talk.friendv2.widget.FriendTabFitImageView;
import com.kakao.talk.widget.LinearMultiProfileView;

/* JADX INFO: renamed from: es.z5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendFeedEventBannerSeasonalBasicBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2503z5 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final FrameLayout c;
    public final ImageView d;
    public final FriendTabFitImageView e;
    public final LinearMultiProfileView f;
    public final TextView g;
    public final TextView h;
    public final ImageView i;
    public final FriendTabConstraintWrapLinearLayout j;

    public C2503z5(ConstraintLayout constraintLayout, ImageView imageView, FrameLayout frameLayout, ImageView imageView2, FriendTabFitImageView friendTabFitImageView, LinearMultiProfileView linearMultiProfileView, TextView textView, TextView textView2, ImageView imageView3, FriendTabConstraintWrapLinearLayout friendTabConstraintWrapLinearLayout) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = frameLayout;
        this.d = imageView2;
        this.e = friendTabFitImageView;
        this.f = linearMultiProfileView;
        this.g = textView;
        this.h = textView2;
        this.i = imageView3;
        this.j = friendTabConstraintWrapLinearLayout;
    }

    public static C2503z5 a(View view) {
        int i = 2131362856;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362856);
        if (imageView != null) {
            i = 2131362857;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362857);
            if (frameLayout != null) {
                i = 2131363158;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131363158);
                if (imageView2 != null) {
                    i = 2131363159;
                    FriendTabFitImageView friendTabFitImageViewA = H5.b.a(view, 2131363159);
                    if (friendTabFitImageViewA != null) {
                        i = 2131363979;
                        LinearMultiProfileView linearMultiProfileViewA = H5.b.a(view, 2131363979);
                        if (linearMultiProfileViewA != null) {
                            i = 2131365177;
                            TextView textView = (TextView) H5.b.a(view, 2131365177);
                            if (textView != null) {
                                i = 2131366807;
                                TextView textView2 = (TextView) H5.b.a(view, 2131366807);
                                if (textView2 != null) {
                                    i = 2131366808;
                                    ImageView imageView3 = (ImageView) H5.b.a(view, 2131366808);
                                    if (imageView3 != null) {
                                        i = 2131366809;
                                        FriendTabConstraintWrapLinearLayout friendTabConstraintWrapLinearLayoutA = H5.b.a(view, 2131366809);
                                        if (friendTabConstraintWrapLinearLayoutA != null) {
                                            return new C2503z5((ConstraintLayout) view, imageView, frameLayout, imageView2, friendTabFitImageViewA, linearMultiProfileViewA, textView, textView2, imageView3, friendTabConstraintWrapLinearLayoutA);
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
