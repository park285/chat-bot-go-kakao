package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.kakao.talk.widget.WrapWidthTextView;

/* JADX INFO: compiled from: DialogAddPlusfriendMiniBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class R2 implements H5.a {
    public final CardView a;
    public final C2206ic b;
    public final C2223jc c;
    public final LinearLayout d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final WrapWidthTextView h;

    public R2(CardView cardView, C2206ic c2206ic, C2223jc c2223jc, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, WrapWidthTextView wrapWidthTextView) {
        this.a = cardView;
        this.b = c2206ic;
        this.c = c2223jc;
        this.d = linearLayout;
        this.e = textView;
        this.f = textView2;
        this.g = textView3;
        this.h = wrapWidthTextView;
    }

    public static R2 a(View view) {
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
                    i = 2131367341;
                    TextView textView = (TextView) H5.b.a(view, 2131367341);
                    if (textView != null) {
                        i = 2131367342;
                        TextView textView2 = (TextView) H5.b.a(view, 2131367342);
                        if (textView2 != null) {
                            i = 2131367528;
                            TextView textView3 = (TextView) H5.b.a(view, 2131367528);
                            if (textView3 != null) {
                                i = 2131367576;
                                WrapWidthTextView wrapWidthTextViewA = H5.b.a(view, 2131367576);
                                if (wrapWidthTextViewA != null) {
                                    return new R2((CardView) view, c2206icA, c2223jcA, linearLayout, textView, textView2, textView3, wrapWidthTextViewA);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static R2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559345, viewGroup, false);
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
