package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.theme.widget.ThemeEditText;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.theme.widget.ThemeView;

/* JADX INFO: renamed from: es.nc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendFragmentDialogLinkInputBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2295nc implements H5.a {
    public final LinearLayout a;
    public final ThemeEditText b;
    public final ThemeImageView c;
    public final LinearLayout d;
    public final ThemeTextView e;
    public final ThemeLinearLayout f;
    public final ThemeImageView g;
    public final ThemeTextView h;
    public final ThemeTextView i;
    public final ThemeTextView j;
    public final ThemeTextView k;
    public final ThemeTextView l;
    public final ThemeView m;
    public final ThemeView n;

    public C2295nc(LinearLayout linearLayout, ThemeEditText themeEditText, ThemeImageView themeImageView, LinearLayout linearLayout2, ThemeTextView themeTextView, ThemeLinearLayout themeLinearLayout, ThemeImageView themeImageView2, ThemeTextView themeTextView2, ThemeTextView themeTextView3, ThemeTextView themeTextView4, ThemeTextView themeTextView5, ThemeTextView themeTextView6, ThemeView themeView, ThemeView themeView2) {
        this.a = linearLayout;
        this.b = themeEditText;
        this.c = themeImageView;
        this.d = linearLayout2;
        this.e = themeTextView;
        this.f = themeLinearLayout;
        this.g = themeImageView2;
        this.h = themeTextView2;
        this.i = themeTextView3;
        this.j = themeTextView4;
        this.k = themeTextView5;
        this.l = themeTextView6;
        this.m = themeView;
        this.n = themeView2;
    }

    public static C2295nc a(View view) {
        int i = 2131363402;
        ThemeEditText themeEditTextA = H5.b.a(view, 2131363402);
        if (themeEditTextA != null) {
            i = 2131364260;
            ThemeImageView themeImageViewA = H5.b.a(view, 2131364260);
            if (themeImageViewA != null) {
                i = 2131364859;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131364859);
                if (linearLayout != null) {
                    i = 2131365036;
                    ThemeTextView themeTextViewA = H5.b.a(view, 2131365036);
                    if (themeTextViewA != null) {
                        i = 2131365046;
                        ThemeLinearLayout themeLinearLayoutA = H5.b.a(view, 2131365046);
                        if (themeLinearLayoutA != null) {
                            i = 2131365063;
                            ThemeImageView themeImageViewA2 = H5.b.a(view, 2131365063);
                            if (themeImageViewA2 != null) {
                                i = 2131365065;
                                ThemeTextView themeTextViewA2 = H5.b.a(view, 2131365065);
                                if (themeTextViewA2 != null) {
                                    i = 2131365068;
                                    ThemeTextView themeTextViewA3 = H5.b.a(view, 2131365068);
                                    if (themeTextViewA3 != null) {
                                        i = 2131367011;
                                        ThemeTextView themeTextViewA4 = H5.b.a(view, 2131367011);
                                        if (themeTextViewA4 != null) {
                                            i = 2131367015;
                                            ThemeTextView themeTextViewA5 = H5.b.a(view, 2131367015);
                                            if (themeTextViewA5 != null) {
                                                i = 2131367032;
                                                ThemeTextView themeTextViewA6 = H5.b.a(view, 2131367032);
                                                if (themeTextViewA6 != null) {
                                                    i = 2131367134;
                                                    ThemeView themeViewA = H5.b.a(view, 2131367134);
                                                    if (themeViewA != null) {
                                                        i = 2131367759;
                                                        ThemeView themeViewA2 = H5.b.a(view, 2131367759);
                                                        if (themeViewA2 != null) {
                                                            return new C2295nc((LinearLayout) view, themeEditTextA, themeImageViewA, linearLayout, themeTextViewA, themeLinearLayoutA, themeImageViewA2, themeTextViewA2, themeTextViewA3, themeTextViewA4, themeTextViewA5, themeTextViewA6, themeViewA, themeViewA2);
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

    public static C2295nc c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2295nc d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560696, viewGroup, false);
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
