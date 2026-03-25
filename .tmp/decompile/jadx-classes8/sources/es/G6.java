package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: HideChatroomAdDialogLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class G6 implements H5.a {
    public final LinearLayout a;
    public final ImageButton b;
    public final Button c;
    public final TextView d;

    public G6(LinearLayout linearLayout, ImageButton imageButton, Button button, TextView textView) {
        this.a = linearLayout;
        this.b = imageButton;
        this.c = button;
        this.d = textView;
    }

    public static G6 a(View view) {
        int i = 2131362389;
        ImageButton imageButton = (ImageButton) H5.b.a(view, 2131362389);
        if (imageButton != null) {
            i = 2131364132;
            Button button = (Button) H5.b.a(view, 2131364132);
            if (button != null) {
                i = 2131367170;
                TextView textView = (TextView) H5.b.a(view, 2131367170);
                if (textView != null) {
                    return new G6((LinearLayout) view, imageButton, button, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static G6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559926, viewGroup, false);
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
