package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.tc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendFullViewContentsViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2402tc implements H5.a {
    public final ConstraintLayout a;
    public final ScrollView b;
    public final ImageView c;
    public final ImageView d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final ProfileView g;
    public final ConstraintLayout h;
    public final TextView i;
    public final TextView j;
    public final TextView k;
    public final TextView l;
    public final TextView m;

    public C2402tc(ConstraintLayout constraintLayout, ScrollView scrollView, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ProfileView profileView, ConstraintLayout constraintLayout4, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.a = constraintLayout;
        this.b = scrollView;
        this.c = imageView;
        this.d = imageView2;
        this.e = constraintLayout2;
        this.f = constraintLayout3;
        this.g = profileView;
        this.h = constraintLayout4;
        this.i = textView;
        this.j = textView2;
        this.k = textView3;
        this.l = textView4;
        this.m = textView5;
    }

    public static C2402tc a(View view) {
        int i = 2131363003;
        ScrollView scrollView = (ScrollView) H5.b.a(view, 2131363003);
        if (scrollView != null) {
            i = 2131364522;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364522);
            if (imageView != null) {
                i = 2131364528;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131364528);
                if (imageView2 != null) {
                    i = 2131364817;
                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364817);
                    if (constraintLayoutA != null) {
                        i = 2131364832;
                        ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131364832);
                        if (constraintLayoutA2 != null) {
                            i = 2131366028;
                            ProfileView profileViewA = H5.b.a(view, 2131366028);
                            if (profileViewA != null) {
                                i = 2131366342;
                                ConstraintLayout constraintLayoutA3 = H5.b.a(view, 2131366342);
                                if (constraintLayoutA3 != null) {
                                    i = 2131367364;
                                    TextView textView = (TextView) H5.b.a(view, 2131367364);
                                    if (textView != null) {
                                        i = 2131367367;
                                        TextView textView2 = (TextView) H5.b.a(view, 2131367367);
                                        if (textView2 != null) {
                                            i = 2131367441;
                                            TextView textView3 = (TextView) H5.b.a(view, 2131367441);
                                            if (textView3 != null) {
                                                i = 2131367450;
                                                TextView textView4 = (TextView) H5.b.a(view, 2131367450);
                                                if (textView4 != null) {
                                                    i = 2131367504;
                                                    TextView textView5 = (TextView) H5.b.a(view, 2131367504);
                                                    if (textView5 != null) {
                                                        return new C2402tc((ConstraintLayout) view, scrollView, imageView, imageView2, constraintLayoutA, constraintLayoutA2, profileViewA, constraintLayoutA3, textView, textView2, textView3, textView4, textView5);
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

    public static C2402tc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560704, viewGroup, false);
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
