package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: FriendListChipSortHeaderViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class R5 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final LinearLayout c;
    public final TextView d;
    public final View e;
    public final TextView f;
    public final TextView g;
    public final LinearLayout h;

    public R5(ConstraintLayout constraintLayout, TextView textView, LinearLayout linearLayout, TextView textView2, View view, TextView textView3, TextView textView4, LinearLayout linearLayout2) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = linearLayout;
        this.d = textView2;
        this.e = view;
        this.f = textView3;
        this.g = textView4;
        this.h = linearLayout2;
    }

    public static R5 a(View view) {
        int i = 2131363024;
        TextView textView = (TextView) H5.b.a(view, 2131363024);
        if (textView != null) {
            i = 2131366635;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131366635);
            if (linearLayout != null) {
                i = 2131366636;
                TextView textView2 = (TextView) H5.b.a(view, 2131366636);
                if (textView2 != null) {
                    i = 2131366637;
                    View viewA = H5.b.a(view, 2131366637);
                    if (viewA != null) {
                        i = 2131366638;
                        TextView textView3 = (TextView) H5.b.a(view, 2131366638);
                        if (textView3 != null) {
                            i = 2131367154;
                            TextView textView4 = (TextView) H5.b.a(view, 2131367154);
                            if (textView4 != null) {
                                i = 2131367162;
                                LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131367162);
                                if (linearLayout2 != null) {
                                    return new R5((ConstraintLayout) view, textView, linearLayout, textView2, viewA, textView3, textView4, linearLayout2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static R5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559576, viewGroup, false);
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
