package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.core.ui.widget.TdRadioButton;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.oc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendFragmentDialogPostScheduledItemMenuBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2313oc implements H5.a {
    public final LinearLayout a;
    public final TdRadioButton b;
    public final TdRadioButton c;
    public final TdRadioButton d;
    public final LinearLayout e;
    public final LinearLayout f;
    public final LinearLayout g;
    public final LinearLayout h;
    public final ThemeTextView i;
    public final ThemeTextView j;
    public final ThemeTextView k;

    public C2313oc(LinearLayout linearLayout, TdRadioButton tdRadioButton, TdRadioButton tdRadioButton2, TdRadioButton tdRadioButton3, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, ThemeTextView themeTextView, ThemeTextView themeTextView2, ThemeTextView themeTextView3) {
        this.a = linearLayout;
        this.b = tdRadioButton;
        this.c = tdRadioButton2;
        this.d = tdRadioButton3;
        this.e = linearLayout2;
        this.f = linearLayout3;
        this.g = linearLayout4;
        this.h = linearLayout5;
        this.i = themeTextView;
        this.j = themeTextView2;
        this.k = themeTextView3;
    }

    public static C2313oc a(View view) {
        int i = 2131362690;
        TdRadioButton tdRadioButton = (TdRadioButton) H5.b.a(view, 2131362690);
        if (tdRadioButton != null) {
            i = 2131362691;
            TdRadioButton tdRadioButton2 = (TdRadioButton) H5.b.a(view, 2131362691);
            if (tdRadioButton2 != null) {
                i = 2131362693;
                TdRadioButton tdRadioButton3 = (TdRadioButton) H5.b.a(view, 2131362693);
                if (tdRadioButton3 != null) {
                    i = 2131364859;
                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131364859);
                    if (linearLayout != null) {
                        i = 2131364870;
                        LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131364870);
                        if (linearLayout2 != null) {
                            i = 2131364871;
                            LinearLayout linearLayout3 = (LinearLayout) H5.b.a(view, 2131364871);
                            if (linearLayout3 != null) {
                                i = 2131364895;
                                LinearLayout linearLayout4 = (LinearLayout) H5.b.a(view, 2131364895);
                                if (linearLayout4 != null) {
                                    i = 2131367011;
                                    ThemeTextView themeTextViewA = H5.b.a(view, 2131367011);
                                    if (themeTextViewA != null) {
                                        i = 2131367015;
                                        ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367015);
                                        if (themeTextViewA2 != null) {
                                            i = 2131367088;
                                            ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367088);
                                            if (themeTextViewA3 != null) {
                                                return new C2313oc((LinearLayout) view, tdRadioButton, tdRadioButton2, tdRadioButton3, linearLayout, linearLayout2, linearLayout3, linearLayout4, themeTextViewA, themeTextViewA2, themeTextViewA3);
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

    public static C2313oc c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2313oc d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560697, viewGroup, false);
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
