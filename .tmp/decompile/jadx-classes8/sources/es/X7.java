package es;

import android.view.View;
import android.widget.FrameLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: ItemSettingSpannableInfoboxBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class X7 implements H5.a {
    public final FrameLayout a;
    public final FrameLayout b;
    public final ThemeTextView c;

    public X7(FrameLayout frameLayout, FrameLayout frameLayout2, ThemeTextView themeTextView) {
        this.a = frameLayout;
        this.b = frameLayout2;
        this.c = themeTextView;
    }

    public static X7 a(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131367516);
        if (themeTextViewA != null) {
            return new X7(frameLayout, frameLayout, themeTextViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131367516)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
