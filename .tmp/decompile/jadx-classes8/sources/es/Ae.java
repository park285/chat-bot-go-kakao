package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: ProfileFeedContentTypeBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ae implements H5.a {
    public final LinearLayout a;
    public final FrameLayout b;
    public final Pe c;
    public final Qe d;
    public final LinearLayout e;
    public final ThemeTextView f;
    public final TextView g;
    public final LinearLayout h;
    public final FrameLayout i;

    public Ae(LinearLayout linearLayout, FrameLayout frameLayout, Pe pe, Qe qe, LinearLayout linearLayout2, ThemeTextView themeTextView, TextView textView, LinearLayout linearLayout3, FrameLayout frameLayout2) {
        this.a = linearLayout;
        this.b = frameLayout;
        this.c = pe;
        this.d = qe;
        this.e = linearLayout2;
        this.f = themeTextView;
        this.g = textView;
        this.h = linearLayout3;
        this.i = frameLayout2;
    }

    public static Ae a(View view) {
        int i = 2131365953;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365953);
        if (frameLayout != null) {
            i = 2131365959;
            View viewA = H5.b.a(view, 2131365959);
            if (viewA != null) {
                Pe peA = Pe.a(viewA);
                i = 2131365960;
                View viewA2 = H5.b.a(view, 2131365960);
                if (viewA2 != null) {
                    Qe qeA = Qe.a(viewA2);
                    i = 2131365963;
                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365963);
                    if (linearLayout != null) {
                        i = 2131365965;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131365965);
                        if (themeTextViewA != null) {
                            i = 2131365968;
                            TextView textView = (TextView) H5.b.a(view, 2131365968);
                            if (textView != null) {
                                i = 2131365979;
                                LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131365979);
                                if (linearLayout2 != null) {
                                    i = 2131365981;
                                    FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131365981);
                                    if (frameLayout2 != null) {
                                        return new Ae((LinearLayout) view, frameLayout, peA, qeA, linearLayout, themeTextViewA, textView, linearLayout2, frameLayout2);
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
    public LinearLayout getRoot() {
        return this.a;
    }
}
