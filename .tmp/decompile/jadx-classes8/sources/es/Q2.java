package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.kakao.talk.widget.ProfileView;
import com.kakao.talk.widget.WrapWidthTextView;

/* JADX INFO: compiled from: DialogAddPlusfriendBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Q2 implements H5.a {
    public final CardView a;
    public final C2206ic b;
    public final C2223jc c;
    public final LinearLayout d;
    public final View e;
    public final ProfileView f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final TextView k;
    public final WrapWidthTextView l;

    public Q2(CardView cardView, C2206ic c2206ic, C2223jc c2223jc, LinearLayout linearLayout, View view, ProfileView profileView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, WrapWidthTextView wrapWidthTextView) {
        this.a = cardView;
        this.b = c2206ic;
        this.c = c2223jc;
        this.d = linearLayout;
        this.e = view;
        this.f = profileView;
        this.g = textView;
        this.h = textView2;
        this.i = textView3;
        this.j = textView4;
        this.k = textView5;
        this.l = wrapWidthTextView;
    }

    public static Q2 a(View view) {
        int i = 2131362430;
        View viewA = H5.b.a(view, 2131362430);
        if (viewA != null) {
            C2206ic c2206icA = C2206ic.a(viewA);
            i = 2131363042;
            View viewA2 = H5.b.a(view, 2131363042);
            if (viewA2 != null) {
                C2223jc c2223jcA = C2223jc.a(viewA2);
                i = 2131363112;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363112);
                if (linearLayout != null) {
                    i = 2131363264;
                    View viewA3 = H5.b.a(view, 2131363264);
                    if (viewA3 != null) {
                        i = 2131365925;
                        ProfileView profileViewA = H5.b.a(view, 2131365925);
                        if (profileViewA != null) {
                            i = 2131367341;
                            TextView textView = (TextView) H5.b.a(view, 2131367341);
                            if (textView != null) {
                                i = 2131367342;
                                TextView textView2 = (TextView) H5.b.a(view, 2131367342);
                                if (textView2 != null) {
                                    i = 2131367528;
                                    TextView textView3 = (TextView) H5.b.a(view, 2131367528);
                                    if (textView3 != null) {
                                        i = 2131367555;
                                        TextView textView4 = (TextView) H5.b.a(view, 2131367555);
                                        if (textView4 != null) {
                                            i = 2131367562;
                                            TextView textView5 = (TextView) H5.b.a(view, 2131367562);
                                            if (textView5 != null) {
                                                i = 2131367576;
                                                WrapWidthTextView wrapWidthTextViewA = H5.b.a(view, 2131367576);
                                                if (wrapWidthTextViewA != null) {
                                                    return new Q2((CardView) view, c2206icA, c2223jcA, linearLayout, viewA3, profileViewA, textView, textView2, textView3, textView4, textView5, wrapWidthTextViewA);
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

    public static Q2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559344, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardView getRoot() {
        return this.a;
    }
}
