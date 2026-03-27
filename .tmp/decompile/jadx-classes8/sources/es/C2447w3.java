package es;

import android.view.View;
import android.widget.Button;
import android.widget.ScrollView;
import com.kakao.talk.activity.setting.ParagraphView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.w3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FindPcAuthenticationNumberLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2447w3 implements H5.a {
    public final ScrollView a;
    public final Button b;
    public final ParagraphView c;
    public final ParagraphView d;
    public final Button e;
    public final ScrollView f;
    public final ThemeTextView g;

    public C2447w3(ScrollView scrollView, Button button, ParagraphView paragraphView, ParagraphView paragraphView2, Button button2, ScrollView scrollView2, ThemeTextView themeTextView) {
        this.a = scrollView;
        this.b = button;
        this.c = paragraphView;
        this.d = paragraphView2;
        this.e = button2;
        this.f = scrollView2;
        this.g = themeTextView;
    }

    public static C2447w3 a(View view) {
        int i = 2131362129;
        Button button = (Button) H5.b.a(view, 2131362129);
        if (button != null) {
            i = 2131363185;
            ParagraphView paragraphViewA = H5.b.a(view, 2131363185);
            if (paragraphViewA != null) {
                i = 2131363186;
                ParagraphView paragraphViewA2 = H5.b.a(view, 2131363186);
                if (paragraphViewA2 != null) {
                    i = 2131363977;
                    Button button2 = (Button) H5.b.a(view, 2131363977);
                    if (button2 != null) {
                        ScrollView scrollView = (ScrollView) view;
                        i = 2131367154;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131367154);
                        if (themeTextViewA != null) {
                            return new C2447w3(scrollView, button, paragraphViewA, paragraphViewA2, button2, scrollView, themeTextViewA);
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
