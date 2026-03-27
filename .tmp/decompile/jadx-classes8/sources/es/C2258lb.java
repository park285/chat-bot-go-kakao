package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.lb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PhonenumberMoSendBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2258lb implements H5.a {
    public final ScrollView a;
    public final View b;
    public final ThemeTextView c;
    public final ThemeTextView d;
    public final TdTextButton e;
    public final ImageView f;
    public final ThemeImageView g;
    public final ThemeTextView h;
    public final TdSquareButton i;
    public final ThemeTextView j;

    public C2258lb(ScrollView scrollView, View view, ThemeTextView themeTextView, ThemeTextView themeTextView2, TdTextButton tdTextButton, ImageView imageView, ThemeImageView themeImageView, ThemeTextView themeTextView3, TdSquareButton tdSquareButton, ThemeTextView themeTextView4) {
        this.a = scrollView;
        this.b = view;
        this.c = themeTextView;
        this.d = themeTextView2;
        this.e = tdTextButton;
        this.f = imageView;
        this.g = themeImageView;
        this.h = themeTextView3;
        this.i = tdSquareButton;
        this.j = themeTextView4;
    }

    public static C2258lb a(View view) {
        int i = 2131362986;
        View viewA = H5.b.a(view, 2131362986);
        if (viewA != null) {
            i = 2131363190;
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
                                i = 2131365763;
                                ThemeTextView themeTextViewA3 = H5.b.a(view, 2131365763);
                                if (themeTextViewA3 != null) {
                                    i = 2131366819;
                                    TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131366819);
                                    if (tdSquareButton != null) {
                                        i = 2131367787;
                                        ThemeTextView themeTextViewA4 = H5.b.a(view, 2131367787);
                                        if (themeTextViewA4 != null) {
                                            return new C2258lb((ScrollView) view, viewA, themeTextViewA, themeTextViewA2, tdTextButton, imageView, themeImageViewA, themeTextViewA3, tdSquareButton, themeTextViewA4);
                                        }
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
