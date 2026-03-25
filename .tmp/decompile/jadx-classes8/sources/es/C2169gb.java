package es;

import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.kakao.talk.activity.setting.ParagraphView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.gb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PcsettingAuthPcBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2169gb implements H5.a {
    public final ScrollView a;
    public final RelativeLayout b;
    public final TextView c;
    public final Button d;
    public final ScrollView e;
    public final ParagraphView f;
    public final ParagraphView g;
    public final TextView h;
    public final ThemeTextView i;

    public C2169gb(ScrollView scrollView, RelativeLayout relativeLayout, TextView textView, Button button, ScrollView scrollView2, ParagraphView paragraphView, ParagraphView paragraphView2, TextView textView2, ThemeTextView themeTextView) {
        this.a = scrollView;
        this.b = relativeLayout;
        this.c = textView;
        this.d = button;
        this.e = scrollView2;
        this.f = paragraphView;
        this.g = paragraphView2;
        this.h = textView2;
        this.i = themeTextView;
    }

    public static C2169gb a(View view) {
        int i = 2131361877;
        RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131361877);
        if (relativeLayout != null) {
            i = 2131361879;
            TextView textView = (TextView) H5.b.a(view, 2131361879);
            if (textView != null) {
                i = 2131362120;
                Button button = (Button) H5.b.a(view, 2131362120);
                if (button != null) {
                    ScrollView scrollView = (ScrollView) view;
                    i = 2131363185;
                    ParagraphView paragraphViewA = H5.b.a(view, 2131363185);
                    if (paragraphViewA != null) {
                        i = 2131363186;
                        ParagraphView paragraphViewA2 = H5.b.a(view, 2131363186);
                        if (paragraphViewA2 != null) {
                            i = 2131365159;
                            TextView textView2 = (TextView) H5.b.a(view, 2131365159);
                            if (textView2 != null) {
                                i = 2131367154;
                                ThemeTextView themeTextViewA = H5.b.a(view, 2131367154);
                                if (themeTextViewA != null) {
                                    return new C2169gb(scrollView, relativeLayout, textView, button, scrollView, paragraphViewA, paragraphViewA2, textView2, themeTextViewA);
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
