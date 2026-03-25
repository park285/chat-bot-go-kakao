package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: ItemSettingDrawerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class L7 implements H5.a {
    public final FrameLayout a;
    public final ImageView b;
    public final ThemeTextView c;
    public final FrameLayout d;

    public L7(FrameLayout frameLayout, ImageView imageView, ThemeTextView themeTextView, FrameLayout frameLayout2) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = themeTextView;
        this.d = frameLayout2;
    }

    public static L7 a(View view) {
        int i = 2131366158;
        ImageView imageView = (ImageView) H5.b.a(view, 2131366158);
        if (imageView != null) {
            i = 2131367154;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131367154);
            if (themeTextViewA != null) {
                FrameLayout frameLayout = (FrameLayout) view;
                return new L7(frameLayout, imageView, themeTextViewA, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
