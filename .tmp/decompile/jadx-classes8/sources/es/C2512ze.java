package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.ze, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileFeedActionTypeBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2512ze implements H5.a {
    public final LinearLayout a;
    public final TextView b;
    public final LinearLayout c;
    public final ThemeTextView d;
    public final TextView e;
    public final LinearLayout f;
    public final Je g;
    public final FrameLayout h;

    public C2512ze(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, ThemeTextView themeTextView, TextView textView2, LinearLayout linearLayout3, Je je, FrameLayout frameLayout) {
        this.a = linearLayout;
        this.b = textView;
        this.c = linearLayout2;
        this.d = themeTextView;
        this.e = textView2;
        this.f = linearLayout3;
        this.g = je;
        this.h = frameLayout;
    }

    public static C2512ze a(View view) {
        int i = 2131365955;
        TextView textView = (TextView) H5.b.a(view, 2131365955);
        if (textView != null) {
            i = 2131365963;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365963);
            if (linearLayout != null) {
                i = 2131365965;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131365965);
                if (themeTextViewA != null) {
                    i = 2131365968;
                    TextView textView2 = (TextView) H5.b.a(view, 2131365968);
                    if (textView2 != null) {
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
                                    return new C2512ze((LinearLayout) view, textView, linearLayout, themeTextViewA, textView2, linearLayout2, jeA, frameLayout);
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
