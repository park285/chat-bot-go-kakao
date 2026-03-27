package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: ProfileFeedDdayTypeBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ce implements H5.a {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final LinearLayout e;
    public final ThemeTextView f;
    public final TextView g;
    public final LinearLayout h;
    public final Je i;
    public final FrameLayout j;

    public Ce(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout2, ThemeTextView themeTextView, TextView textView4, LinearLayout linearLayout3, Je je, FrameLayout frameLayout) {
        this.a = linearLayout;
        this.b = textView;
        this.c = textView2;
        this.d = textView3;
        this.e = linearLayout2;
        this.f = themeTextView;
        this.g = textView4;
        this.h = linearLayout3;
        this.i = je;
        this.j = frameLayout;
    }

    public static Ce a(View view) {
        int i = 2131365955;
        TextView textView = (TextView) H5.b.a(view, 2131365955);
        if (textView != null) {
            i = 2131365956;
            TextView textView2 = (TextView) H5.b.a(view, 2131365956);
            if (textView2 != null) {
                i = 2131365957;
                TextView textView3 = (TextView) H5.b.a(view, 2131365957);
                if (textView3 != null) {
                    i = 2131365963;
                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365963);
                    if (linearLayout != null) {
                        i = 2131365965;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131365965);
                        if (themeTextViewA != null) {
                            i = 2131365968;
                            TextView textView4 = (TextView) H5.b.a(view, 2131365968);
                            if (textView4 != null) {
                                i = 2131365977;
                                LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131365977);
                                if (linearLayout2 != null) {
                                    i = 2131365978;
                                    View viewA = H5.b.a(view, 2131365978);
                                    if (viewA != null) {
                                        Je jeA = Je.a(viewA);
                                        i = 2131365981;
                                        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365981);
                                        if (frameLayout != null) {
                                            return new Ce((LinearLayout) view, textView, textView2, textView3, linearLayout, themeTextViewA, textView4, linearLayout2, jeA, frameLayout);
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
    public LinearLayout getRoot() {
        return this.a;
    }
}
