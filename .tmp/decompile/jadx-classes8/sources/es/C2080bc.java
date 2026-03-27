package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.bc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendCouponActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2080bc implements H5.a {
    public final ProtectionLayout a;
    public final ImageView b;
    public final ImageView c;
    public final Button d;
    public final ViewPager2 e;
    public final ConstraintLayout f;
    public final ImageView g;
    public final Button h;
    public final ProfileView i;
    public final Button j;
    public final LinearLayout k;
    public final TextView l;
    public final TextView m;

    public C2080bc(ProtectionLayout protectionLayout, ImageView imageView, ImageView imageView2, Button button, ViewPager2 viewPager2, ConstraintLayout constraintLayout, ImageView imageView3, Button button2, ProfileView profileView, Button button3, LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.a = protectionLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = button;
        this.e = viewPager2;
        this.f = constraintLayout;
        this.g = imageView3;
        this.h = button2;
        this.i = profileView;
        this.j = button3;
        this.k = linearLayout;
        this.l = textView;
        this.m = textView2;
    }

    public static C2080bc a(View view) {
        int i = 2131362164;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362164);
        if (imageView != null) {
            i = 2131362372;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131362372);
            if (imageView2 != null) {
                i = 2131362856;
                Button button = (Button) H5.b.a(view, 2131362856);
                if (button != null) {
                    i = 2131363044;
                    ViewPager2 viewPager2A = H5.b.a(view, 2131363044);
                    if (viewPager2A != null) {
                        i = 2131363045;
                        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131363045);
                        if (constraintLayoutA != null) {
                            i = 2131364523;
                            ImageView imageView3 = (ImageView) H5.b.a(view, 2131364523);
                            if (imageView3 != null) {
                                i = 2131365183;
                                Button button2 = (Button) H5.b.a(view, 2131365183);
                                if (button2 != null) {
                                    i = 2131366028;
                                    ProfileView profileViewA = H5.b.a(view, 2131366028);
                                    if (profileViewA != null) {
                                        i = 2131366518;
                                        Button button3 = (Button) H5.b.a(view, 2131366518);
                                        if (button3 != null) {
                                            i = 2131367186;
                                            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131367186);
                                            if (linearLayout != null) {
                                                i = 2131367195;
                                                TextView textView = (TextView) H5.b.a(view, 2131367195);
                                                if (textView != null) {
                                                    i = 2131367333;
                                                    TextView textView2 = (TextView) H5.b.a(view, 2131367333);
                                                    if (textView2 != null) {
                                                        return new C2080bc((ProtectionLayout) view, imageView, imageView2, button, viewPager2A, constraintLayoutA, imageView3, button2, profileViewA, button3, linearLayout, textView, textView2);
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

    public static C2080bc c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2080bc d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560680, viewGroup, false);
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
