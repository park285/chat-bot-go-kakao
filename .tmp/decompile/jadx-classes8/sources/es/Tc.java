package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.widget.ActionDoneEditText;

/* JADX INFO: compiled from: PlusFriendSubInfoInputLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Tc implements H5.a {
    public final LinearLayout a;
    public final TextView b;
    public final ActionDoneEditText c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final View i;

    public Tc(LinearLayout linearLayout, TextView textView, ActionDoneEditText actionDoneEditText, ImageView imageView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view) {
        this.a = linearLayout;
        this.b = textView;
        this.c = actionDoneEditText;
        this.d = imageView;
        this.e = textView2;
        this.f = textView3;
        this.g = textView4;
        this.h = textView5;
        this.i = view;
    }

    public static Tc a(View view) {
        int i = 2131363293;
        TextView textView = (TextView) H5.b.a(view, 2131363293);
        if (textView != null) {
            i = 2131363512;
            ActionDoneEditText actionDoneEditTextA = H5.b.a(view, 2131363512);
            if (actionDoneEditTextA != null) {
                i = 2131364538;
                ImageView imageView = (ImageView) H5.b.a(view, 2131364538);
                if (imageView != null) {
                    i = 2131367334;
                    TextView textView2 = (TextView) H5.b.a(view, 2131367334);
                    if (textView2 != null) {
                        i = 2131367377;
                        TextView textView3 = (TextView) H5.b.a(view, 2131367377);
                        if (textView3 != null) {
                            i = 2131367481;
                            TextView textView4 = (TextView) H5.b.a(view, 2131367481);
                            if (textView4 != null) {
                                i = 2131367504;
                                TextView textView5 = (TextView) H5.b.a(view, 2131367504);
                                if (textView5 != null) {
                                    i = 2131367658;
                                    View viewA = H5.b.a(view, 2131367658);
                                    if (viewA != null) {
                                        return new Tc((LinearLayout) view, textView, actionDoneEditTextA, imageView, textView2, textView3, textView4, textView5, viewA);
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
    public LinearLayout getRoot() {
        return this.a;
    }
}
