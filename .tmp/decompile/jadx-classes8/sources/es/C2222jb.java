package es;

import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.jb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PcsettingViewVerificationNumberBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2222jb implements H5.a {
    public final FrameLayout a;
    public final ThemeTextView b;
    public final ThemeTextView c;
    public final ThemeTextView d;
    public final ThemeTextView e;
    public final LinearLayout f;
    public final ViewStub g;
    public final TextView h;
    public final FrameLayout i;
    public final FrameLayout j;
    public final ImageView k;
    public final ThemeTextView l;
    public final ThemeTextView m;

    public C2222jb(FrameLayout frameLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2, ThemeTextView themeTextView3, ThemeTextView themeTextView4, LinearLayout linearLayout, ViewStub viewStub, TextView textView, FrameLayout frameLayout2, FrameLayout frameLayout3, ImageView imageView, ThemeTextView themeTextView5, ThemeTextView themeTextView6) {
        this.a = frameLayout;
        this.b = themeTextView;
        this.c = themeTextView2;
        this.d = themeTextView3;
        this.e = themeTextView4;
        this.f = linearLayout;
        this.g = viewStub;
        this.h = textView;
        this.i = frameLayout2;
        this.j = frameLayout3;
        this.k = imageView;
        this.l = themeTextView5;
        this.m = themeTextView6;
    }

    public static C2222jb a(View view) {
        int i = 2131362124;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131362124);
        if (themeTextViewA != null) {
            i = 2131362125;
            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131362125);
            if (themeTextViewA2 != null) {
                i = 2131362126;
                ThemeTextView themeTextViewA3 = H5.b.a(view, 2131362126);
                if (themeTextViewA3 != null) {
                    i = 2131362127;
                    ThemeTextView themeTextViewA4 = H5.b.a(view, 2131362127);
                    if (themeTextViewA4 != null) {
                        i = 2131362128;
                        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362128);
                        if (linearLayout != null) {
                            i = 2131363588;
                            ViewStub viewStub = (ViewStub) H5.b.a(view, 2131363588);
                            if (viewStub != null) {
                                i = 2131364063;
                                TextView textView = (TextView) H5.b.a(view, 2131364063);
                                if (textView != null) {
                                    i = 2131364066;
                                    FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364066);
                                    if (frameLayout != null) {
                                        FrameLayout frameLayout2 = (FrameLayout) view;
                                        i = 2131367784;
                                        ImageView imageView = (ImageView) H5.b.a(view, 2131367784);
                                        if (imageView != null) {
                                            i = 2131367786;
                                            ThemeTextView themeTextViewA5 = H5.b.a(view, 2131367786);
                                            if (themeTextViewA5 != null) {
                                                i = 2131367788;
                                                ThemeTextView themeTextViewA6 = H5.b.a(view, 2131367788);
                                                if (themeTextViewA6 != null) {
                                                    return new C2222jb(frameLayout2, themeTextViewA, themeTextViewA2, themeTextViewA3, themeTextViewA4, linearLayout, viewStub, textView, frameLayout, frameLayout2, imageView, themeTextViewA5, themeTextViewA6);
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
    public FrameLayout getRoot() {
        return this.a;
    }
}
