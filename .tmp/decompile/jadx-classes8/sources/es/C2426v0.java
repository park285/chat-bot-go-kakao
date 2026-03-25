package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AuthMoConfirmBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2426v0 implements H5.a {
    public final ScrollView a;
    public final ThemeTextView b;
    public final ThemeTextView c;
    public final TdTextButton d;
    public final ImageView e;
    public final ThemeImageView f;
    public final TdSquareButton g;
    public final ThemeTextView h;
    public final ThemeTextView i;

    public C2426v0(ScrollView scrollView, ThemeTextView themeTextView, ThemeTextView themeTextView2, TdTextButton tdTextButton, ImageView imageView, ThemeImageView themeImageView, TdSquareButton tdSquareButton, ThemeTextView themeTextView3, ThemeTextView themeTextView4) {
        this.a = scrollView;
        this.b = themeTextView;
        this.c = themeTextView2;
        this.d = tdTextButton;
        this.e = imageView;
        this.f = themeImageView;
        this.g = tdSquareButton;
        this.h = themeTextView3;
        this.i = themeTextView4;
    }

    public static C2426v0 a(View view) {
        int i = 2131363190;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131363190);
        if (themeTextViewA != null) {
            i = 2131363324;
            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131363324);
            if (themeTextViewA2 != null) {
                i = 2131364040;
                TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131364040);
                if (tdTextButton != null) {
                    i = 2131364182;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131364182);
                    if (imageView != null) {
                        i = 2131364230;
                        ThemeImageView themeImageViewA = H5.b.a(view, 2131364230);
                        if (themeImageViewA != null) {
                            i = 2131366819;
                            TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131366819);
                            if (tdSquareButton != null) {
                                i = 2131367154;
                                ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367154);
                                if (themeTextViewA3 != null) {
                                    i = 2131367787;
                                    ThemeTextView themeTextViewA4 = H5.b.a(view, 2131367787);
                                    if (themeTextViewA4 != null) {
                                        return new C2426v0((ScrollView) view, themeTextViewA, themeTextViewA2, tdTextButton, imageView, themeImageViewA, tdSquareButton, themeTextViewA3, themeTextViewA4);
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
    public ScrollView getRoot() {
        return this.a;
    }
}
