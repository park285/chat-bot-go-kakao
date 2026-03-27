package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.insets.ProtectionLayout;
import com.kakao.talk.plusfriend.home.leverage.view.PlusEmbeddedPostView;

/* JADX INFO: compiled from: PlusFriendHomeBottomSlideNewsMoreBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ac implements H5.a {
    public final ProtectionLayout a;
    public final LinearLayout b;
    public final LinearLayout c;
    public final View d;
    public final AppCompatImageView e;
    public final View f;
    public final ImageView g;
    public final ImageView h;
    public final ImageView i;
    public final PlusEmbeddedPostView j;
    public final TextView k;
    public final TextView l;
    public final LinearLayout m;
    public final LinearLayout n;
    public final TextView o;
    public final TextView p;
    public final TextView q;
    public final TextView r;
    public final LinearLayout s;

    public Ac(ProtectionLayout protectionLayout, LinearLayout linearLayout, LinearLayout linearLayout2, View view, AppCompatImageView appCompatImageView, View view2, ImageView imageView, ImageView imageView2, ImageView imageView3, PlusEmbeddedPostView plusEmbeddedPostView, TextView textView, TextView textView2, LinearLayout linearLayout3, LinearLayout linearLayout4, TextView textView3, TextView textView4, TextView textView5, TextView textView6, LinearLayout linearLayout5) {
        this.a = protectionLayout;
        this.b = linearLayout;
        this.c = linearLayout2;
        this.d = view;
        this.e = appCompatImageView;
        this.f = view2;
        this.g = imageView;
        this.h = imageView2;
        this.i = imageView3;
        this.j = plusEmbeddedPostView;
        this.k = textView;
        this.l = textView2;
        this.m = linearLayout3;
        this.n = linearLayout4;
        this.o = textView3;
        this.p = textView4;
        this.q = textView5;
        this.r = textView6;
        this.s = linearLayout5;
    }

    public static Ac a(View view) {
        int i = 2131362638;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362638);
        if (linearLayout != null) {
            i = 2131363008;
            LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131363008);
            if (linearLayout2 != null) {
                i = 2131363264;
                View viewA = H5.b.a(view, 2131363264);
                if (viewA != null) {
                    i = 2131363618;
                    AppCompatImageView appCompatImageViewA = H5.b.a(view, 2131363618);
                    if (appCompatImageViewA != null) {
                        i = 2131364102;
                        View viewA2 = H5.b.a(view, 2131364102);
                        if (viewA2 != null) {
                            i = 2131364514;
                            ImageView imageView = (ImageView) H5.b.a(view, 2131364514);
                            if (imageView != null) {
                                i = 2131364555;
                                ImageView imageView2 = (ImageView) H5.b.a(view, 2131364555);
                                if (imageView2 != null) {
                                    i = 2131364560;
                                    ImageView imageView3 = (ImageView) H5.b.a(view, 2131364560);
                                    if (imageView3 != null) {
                                        i = 2131365894;
                                        PlusEmbeddedPostView plusEmbeddedPostViewA = H5.b.a(view, 2131365894);
                                        if (plusEmbeddedPostViewA != null) {
                                            i = 2131365895;
                                            TextView textView = (TextView) H5.b.a(view, 2131365895);
                                            if (textView != null) {
                                                i = 2131366013;
                                                TextView textView2 = (TextView) H5.b.a(view, 2131366013);
                                                if (textView2 != null) {
                                                    i = 2131366206;
                                                    LinearLayout linearLayout3 = (LinearLayout) H5.b.a(view, 2131366206);
                                                    if (linearLayout3 != null) {
                                                        i = 2131366518;
                                                        LinearLayout linearLayout4 = (LinearLayout) H5.b.a(view, 2131366518);
                                                        if (linearLayout4 != null) {
                                                            i = 2131367326;
                                                            TextView textView3 = (TextView) H5.b.a(view, 2131367326);
                                                            if (textView3 != null) {
                                                                i = 2131367454;
                                                                TextView textView4 = (TextView) H5.b.a(view, 2131367454);
                                                                if (textView4 != null) {
                                                                    i = 2131367467;
                                                                    TextView textView5 = (TextView) H5.b.a(view, 2131367467);
                                                                    if (textView5 != null) {
                                                                        i = 2131367514;
                                                                        TextView textView6 = (TextView) H5.b.a(view, 2131367514);
                                                                        if (textView6 != null) {
                                                                            i = 2131367785;
                                                                            LinearLayout linearLayout5 = (LinearLayout) H5.b.a(view, 2131367785);
                                                                            if (linearLayout5 != null) {
                                                                                return new Ac((ProtectionLayout) view, linearLayout, linearLayout2, viewA, appCompatImageViewA, viewA2, imageView, imageView2, imageView3, plusEmbeddedPostViewA, textView, textView2, linearLayout3, linearLayout4, textView3, textView4, textView5, textView6, linearLayout5);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Ac c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Ac d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560711, viewGroup, false);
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
