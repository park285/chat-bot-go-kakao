package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.kakao.talk.util.view.FontSizeAdjustableThemeTextView;
import com.kakao.talk.widget.InputBoxWidget;

/* JADX INFO: compiled from: SearchLayoutHeaderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Bf implements H5.a {
    public final LinearLayout a;
    public final InputBoxWidget b;
    public final LinearLayout c;
    public final ImageView d;
    public final FontSizeAdjustableThemeTextView e;

    public Bf(LinearLayout linearLayout, InputBoxWidget inputBoxWidget, LinearLayout linearLayout2, ImageView imageView, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView) {
        this.a = linearLayout;
        this.b = inputBoxWidget;
        this.c = linearLayout2;
        this.d = imageView;
        this.e = fontSizeAdjustableThemeTextView;
    }

    public static Bf a(View view) {
        int i = 2131363403;
        InputBoxWidget inputBoxWidgetA = H5.b.a(view, 2131363403);
        if (inputBoxWidgetA != null) {
            i = 2131364924;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131364924);
            if (linearLayout != null) {
                i = 2131366941;
                ImageView imageView = (ImageView) H5.b.a(view, 2131366941);
                if (imageView != null) {
                    i = 2131366942;
                    FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA = H5.b.a(view, 2131366942);
                    if (fontSizeAdjustableThemeTextViewA != null) {
                        return new Bf((LinearLayout) view, inputBoxWidgetA, linearLayout, imageView, fontSizeAdjustableThemeTextViewA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Bf c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561507, viewGroup, false);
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
