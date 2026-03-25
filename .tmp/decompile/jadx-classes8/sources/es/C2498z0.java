package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.InputLineWidget;

/* JADX INFO: renamed from: es.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AuthProfileFormBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2498z0 implements H5.a {
    public final ScrollView a;
    public final ThemeTextView b;
    public final FrameLayout c;
    public final ImageView d;
    public final TdCheckBox e;
    public final LinearLayout f;
    public final FrameLayout g;
    public final FrameLayout h;
    public final ThemeTextView i;
    public final ThemeTextView j;
    public final FrameLayout k;
    public final FrameLayout l;
    public final SquircleImageView m;
    public final ThemeTextView n;
    public final InputLineWidget o;

    public C2498z0(ScrollView scrollView, ThemeTextView themeTextView, FrameLayout frameLayout, ImageView imageView, TdCheckBox tdCheckBox, LinearLayout linearLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, ThemeTextView themeTextView2, ThemeTextView themeTextView3, FrameLayout frameLayout4, FrameLayout frameLayout5, SquircleImageView squircleImageView, ThemeTextView themeTextView4, InputLineWidget inputLineWidget) {
        this.a = scrollView;
        this.b = themeTextView;
        this.c = frameLayout;
        this.d = imageView;
        this.e = tdCheckBox;
        this.f = linearLayout;
        this.g = frameLayout2;
        this.h = frameLayout3;
        this.i = themeTextView2;
        this.j = themeTextView3;
        this.k = frameLayout4;
        this.l = frameLayout5;
        this.m = squircleImageView;
        this.n = themeTextView4;
        this.o = inputLineWidget;
    }

    public static C2498z0 a(View view) {
        int i = 2131362227;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131362227);
        if (themeTextViewA != null) {
            i = 2131362233;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362233);
            if (frameLayout != null) {
                i = 2131362564;
                ImageView imageView = (ImageView) H5.b.a(view, 2131362564);
                if (imageView != null) {
                    i = 2131362698;
                    TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362698);
                    if (tdCheckBox != null) {
                        i = 2131362700;
                        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362700);
                        if (linearLayout != null) {
                            i = 2131362964;
                            FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131362964);
                            if (frameLayout2 != null) {
                                i = 2131362980;
                                FrameLayout frameLayout3 = (FrameLayout) H5.b.a(view, 2131362980);
                                if (frameLayout3 != null) {
                                    i = 2131363188;
                                    ThemeTextView themeTextViewA2 = H5.b.a(view, 2131363188);
                                    if (themeTextViewA2 != null) {
                                        i = 2131364015;
                                        ThemeTextView themeTextViewA3 = H5.b.a(view, 2131364015);
                                        if (themeTextViewA3 != null) {
                                            i = 2131364016;
                                            FrameLayout frameLayout4 = (FrameLayout) H5.b.a(view, 2131364016);
                                            if (frameLayout4 != null) {
                                                i = 2131365409;
                                                FrameLayout frameLayout5 = (FrameLayout) H5.b.a(view, 2131365409);
                                                if (frameLayout5 != null) {
                                                    i = 2131366003;
                                                    SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131366003);
                                                    if (squircleImageView != null) {
                                                        i = 2131367036;
                                                        ThemeTextView themeTextViewA4 = H5.b.a(view, 2131367036);
                                                        if (themeTextViewA4 != null) {
                                                            i = 2131367647;
                                                            InputLineWidget inputLineWidgetA = H5.b.a(view, 2131367647);
                                                            if (inputLineWidgetA != null) {
                                                                return new C2498z0((ScrollView) view, themeTextViewA, frameLayout, imageView, tdCheckBox, linearLayout, frameLayout2, frameLayout3, themeTextViewA2, themeTextViewA3, frameLayout4, frameLayout5, squircleImageView, themeTextViewA4, inputLineWidgetA);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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
