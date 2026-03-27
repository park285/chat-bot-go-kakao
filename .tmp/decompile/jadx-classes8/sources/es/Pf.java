package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: compiled from: SmartSwitchErrorFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Pf implements H5.a {
    public final ScrollView a;
    public final TdSquareButton b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;
    public final TextView f;

    public Pf(ScrollView scrollView, TdSquareButton tdSquareButton, TextView textView, TextView textView2, ImageView imageView, TextView textView3) {
        this.a = scrollView;
        this.b = tdSquareButton;
        this.c = textView;
        this.d = textView2;
        this.e = imageView;
        this.f = textView3;
    }

    public static Pf a(View view) {
        int i = 2131362928;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362928);
        if (tdSquareButton != null) {
            i = 2131363190;
            TextView textView = (TextView) H5.b.a(view, 2131363190);
            if (textView != null) {
                i = 2131363192;
                TextView textView2 = (TextView) H5.b.a(view, 2131363192);
                if (textView2 != null) {
                    i = 2131363497;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131363497);
                    if (imageView != null) {
                        i = 2131367154;
                        TextView textView3 = (TextView) H5.b.a(view, 2131367154);
                        if (textView3 != null) {
                            return new Pf((ScrollView) view, tdSquareButton, textView, textView2, imageView, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.a;
    }
}
