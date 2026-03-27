package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: BizpluginConfirmBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class I0 implements H5.a {
    public final LinearLayout a;
    public final TextView b;
    public final ImageView c;
    public final LinearLayout d;
    public final TextView e;
    public final TextView f;

    public I0(LinearLayout linearLayout, TextView textView, ImageView imageView, LinearLayout linearLayout2, TextView textView2, TextView textView3) {
        this.a = linearLayout;
        this.b = textView;
        this.c = imageView;
        this.d = linearLayout2;
        this.e = textView2;
        this.f = textView3;
    }

    public static I0 a(View view) {
        int i = 2131362394;
        TextView textView = (TextView) H5.b.a(view, 2131362394);
        if (textView != null) {
            i = 2131362932;
            ImageView imageView = (ImageView) H5.b.a(view, 2131362932);
            if (imageView != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i = 2131367549;
                TextView textView2 = (TextView) H5.b.a(view, 2131367549);
                if (textView2 != null) {
                    i = 2131367592;
                    TextView textView3 = (TextView) H5.b.a(view, 2131367592);
                    if (textView3 != null) {
                        return new I0(linearLayout, textView, imageView, linearLayout, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static I0 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558570, viewGroup, false);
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
