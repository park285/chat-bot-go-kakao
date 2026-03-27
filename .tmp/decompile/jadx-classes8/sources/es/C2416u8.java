package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.kakao.talk.core.ui.widget.TdRadioButton;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.u8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutAlertPositionBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2416u8 implements H5.a {
    public final LinearLayout a;
    public final TdRadioButton b;
    public final TdRadioButton c;
    public final RelativeLayout d;
    public final RelativeLayout e;
    public final ThemeTextView f;
    public final ThemeTextView g;

    public C2416u8(LinearLayout linearLayout, TdRadioButton tdRadioButton, TdRadioButton tdRadioButton2, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, ThemeTextView themeTextView, ThemeTextView themeTextView2) {
        this.a = linearLayout;
        this.b = tdRadioButton;
        this.c = tdRadioButton2;
        this.d = relativeLayout;
        this.e = relativeLayout2;
        this.f = themeTextView;
        this.g = themeTextView2;
    }

    public static C2416u8 a(View view) {
        int i = 2131362812;
        TdRadioButton tdRadioButton = (TdRadioButton) H5.b.a(view, 2131362812);
        if (tdRadioButton != null) {
            i = 2131362813;
            TdRadioButton tdRadioButton2 = (TdRadioButton) H5.b.a(view, 2131362813);
            if (tdRadioButton2 != null) {
                i = 2131363088;
                RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131363088);
                if (relativeLayout != null) {
                    i = 2131363089;
                    RelativeLayout relativeLayout2 = (RelativeLayout) H5.b.a(view, 2131363089);
                    if (relativeLayout2 != null) {
                        i = 2131367004;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131367004);
                        if (themeTextViewA != null) {
                            i = 2131367005;
                            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367005);
                            if (themeTextViewA2 != null) {
                                return new C2416u8((LinearLayout) view, tdRadioButton, tdRadioButton2, relativeLayout, relativeLayout2, themeTextViewA, themeTextViewA2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2416u8 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2416u8 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560211, viewGroup, false);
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
