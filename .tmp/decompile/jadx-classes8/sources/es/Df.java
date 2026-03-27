package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: SecretChatRoomEmptyBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Df implements H5.a {
    public final LinearLayout a;
    public final ThemeTextView b;
    public final ImageView c;
    public final ThemeTextView d;

    public Df(LinearLayout linearLayout, ThemeTextView themeTextView, ImageView imageView, ThemeTextView themeTextView2) {
        this.a = linearLayout;
        this.b = themeTextView;
        this.c = imageView;
        this.d = themeTextView2;
    }

    public static Df a(View view) {
        int i = 2131365277;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131365277);
        if (themeTextViewA != null) {
            i = 2131366712;
            ImageView imageView = (ImageView) H5.b.a(view, 2131366712);
            if (imageView != null) {
                i = 2131367154;
                ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367154);
                if (themeTextViewA2 != null) {
                    return new Df((LinearLayout) view, themeTextViewA, imageView, themeTextViewA2);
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
