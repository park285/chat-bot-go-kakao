package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.friendv2.widget.FriendTabConstraintWrapLinearLayout;

/* JADX INFO: compiled from: FriendFeedLayoutItemHeaderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class D5 implements H5.a {
    public final RelativeLayout a;
    public final TdRoundButton b;
    public final LinearLayout c;
    public final LinearLayout d;
    public final LinearLayout e;
    public final View f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final FriendTabConstraintWrapLinearLayout j;
    public final LinearLayout k;
    public final ImageView l;
    public final ImageView m;
    public final LinearLayout n;
    public final SquircleImageView o;
    public final RelativeLayout p;
    public final View q;
    public final View r;

    public D5(RelativeLayout relativeLayout, TdRoundButton tdRoundButton, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, View view, TextView textView, TextView textView2, TextView textView3, FriendTabConstraintWrapLinearLayout friendTabConstraintWrapLinearLayout, LinearLayout linearLayout4, ImageView imageView, ImageView imageView2, LinearLayout linearLayout5, SquircleImageView squircleImageView, RelativeLayout relativeLayout2, View view2, View view3) {
        this.a = relativeLayout;
        this.b = tdRoundButton;
        this.c = linearLayout;
        this.d = linearLayout2;
        this.e = linearLayout3;
        this.f = view;
        this.g = textView;
        this.h = textView2;
        this.i = textView3;
        this.j = friendTabConstraintWrapLinearLayout;
        this.k = linearLayout4;
        this.l = imageView;
        this.m = imageView2;
        this.n = linearLayout5;
        this.o = squircleImageView;
        this.p = relativeLayout2;
        this.q = view2;
        this.r = view3;
    }

    public static D5 a(View view) {
        int i = 2131361984;
        TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131361984);
        if (tdRoundButton != null) {
            i = 2131362165;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362165);
            if (linearLayout != null) {
                i = 2131362524;
                LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131362524);
                if (linearLayout2 != null) {
                    i = 2131363196;
                    LinearLayout linearLayout3 = (LinearLayout) H5.b.a(view, 2131363196);
                    if (linearLayout3 != null) {
                        i = 2131363199;
                        View viewA = H5.b.a(view, 2131363199);
                        if (viewA != null) {
                            i = 2131363202;
                            TextView textView = (TextView) H5.b.a(view, 2131363202);
                            if (textView != null) {
                                i = 2131363204;
                                TextView textView2 = (TextView) H5.b.a(view, 2131363204);
                                if (textView2 != null) {
                                    i = 2131364125;
                                    TextView textView3 = (TextView) H5.b.a(view, 2131364125);
                                    if (textView3 != null) {
                                        i = 2131364414;
                                        FriendTabConstraintWrapLinearLayout friendTabConstraintWrapLinearLayoutA = H5.b.a(view, 2131364414);
                                        if (friendTabConstraintWrapLinearLayoutA != null) {
                                            i = 2131364415;
                                            LinearLayout linearLayout4 = (LinearLayout) H5.b.a(view, 2131364415);
                                            if (linearLayout4 != null) {
                                                i = 2131365251;
                                                ImageView imageView = (ImageView) H5.b.a(view, 2131365251);
                                                if (imageView != null) {
                                                    i = 2131365662;
                                                    ImageView imageView2 = (ImageView) H5.b.a(view, 2131365662);
                                                    if (imageView2 != null) {
                                                        i = 2131365663;
                                                        LinearLayout linearLayout5 = (LinearLayout) H5.b.a(view, 2131365663);
                                                        if (linearLayout5 != null) {
                                                            i = 2131365925;
                                                            SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131365925);
                                                            if (squircleImageView != null) {
                                                                i = 2131365943;
                                                                RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131365943);
                                                                if (relativeLayout != null) {
                                                                    i = 2131366058;
                                                                    View viewA2 = H5.b.a(view, 2131366058);
                                                                    if (viewA2 != null) {
                                                                        i = 2131367672;
                                                                        View viewA3 = H5.b.a(view, 2131367672);
                                                                        if (viewA3 != null) {
                                                                            return new D5((RelativeLayout) view, tdRoundButton, linearLayout, linearLayout2, linearLayout3, viewA, textView, textView2, textView3, friendTabConstraintWrapLinearLayoutA, linearLayout4, imageView, imageView2, linearLayout5, squircleImageView, relativeLayout, viewA2, viewA3);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
