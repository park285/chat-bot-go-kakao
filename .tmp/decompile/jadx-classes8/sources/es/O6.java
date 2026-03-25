package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: InappAddressSuggestVisitedHistoryItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class O6 implements H5.a {
    public final LinearLayout a;
    public final ImageView b;
    public final TextView c;
    public final ImageView d;
    public final ImageButton e;
    public final TextView f;
    public final TextView g;
    public final LinearLayout h;

    public O6(LinearLayout linearLayout, ImageView imageView, TextView textView, ImageView imageView2, ImageButton imageButton, TextView textView2, TextView textView3, LinearLayout linearLayout2) {
        this.a = linearLayout;
        this.b = imageView;
        this.c = textView;
        this.d = imageView2;
        this.e = imageButton;
        this.f = textView2;
        this.g = textView3;
        this.h = linearLayout2;
    }

    public static O6 a(View view) {
        int i = 2131363615;
        ImageView imageView = (ImageView) H5.b.a(view, 2131363615);
        if (imageView != null) {
            i = 2131363616;
            TextView textView = (TextView) H5.b.a(view, 2131363616);
            if (textView != null) {
                i = 2131363617;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131363617);
                if (imageView2 != null) {
                    i = 2131366422;
                    ImageButton imageButton = (ImageButton) H5.b.a(view, 2131366422);
                    if (imageButton != null) {
                        i = 2131367154;
                        TextView textView2 = (TextView) H5.b.a(view, 2131367154);
                        if (textView2 != null) {
                            i = 2131367640;
                            TextView textView3 = (TextView) H5.b.a(view, 2131367640);
                            if (textView3 != null) {
                                i = 2131367642;
                                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131367642);
                                if (linearLayout != null) {
                                    return new O6((LinearLayout) view, imageView, textView, imageView2, imageButton, textView2, textView3, linearLayout);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static O6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559939, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
