package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.CircleProgress;

/* JADX INFO: renamed from: es.a4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentChatBackupRestoringBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2053a4 implements H5.a {
    public final ScrollView a;
    public final Barrier b;
    public final TdSquareButton c;
    public final CircleProgress d;
    public final View e;
    public final TextView f;
    public final ThemeTextView g;
    public final ThemeTextView h;
    public final ThemeTextView i;
    public final ImageView j;

    public C2053a4(ScrollView scrollView, Barrier barrier, TdSquareButton tdSquareButton, CircleProgress circleProgress, View view, TextView textView, ThemeTextView themeTextView, ThemeTextView themeTextView2, ThemeTextView themeTextView3, ImageView imageView) {
        this.a = scrollView;
        this.b = barrier;
        this.c = tdSquareButton;
        this.d = circleProgress;
        this.e = view;
        this.f = textView;
        this.g = themeTextView;
        this.h = themeTextView2;
        this.i = themeTextView3;
        this.j = imageView;
    }

    public static C2053a4 a(View view) {
        Barrier barrierA = H5.b.a(view, 2131362187);
        int i = 2131362394;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362394);
        if (tdSquareButton != null) {
            i = 2131362825;
            CircleProgress circleProgressA = H5.b.a(view, 2131362825);
            if (circleProgressA != null) {
                i = 2131362921;
                View viewA = H5.b.a(view, 2131362921);
                if (viewA != null) {
                    i = 2131365759;
                    TextView textView = (TextView) H5.b.a(view, 2131365759);
                    if (textView != null) {
                        i = 2131366216;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131366216);
                        if (themeTextViewA != null) {
                            i = 2131366826;
                            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131366826);
                            if (themeTextViewA2 != null) {
                                i = 2131367154;
                                ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367154);
                                if (themeTextViewA3 != null) {
                                    i = 2131367807;
                                    ImageView imageView = (ImageView) H5.b.a(view, 2131367807);
                                    if (imageView != null) {
                                        return new C2053a4((ScrollView) view, barrierA, tdSquareButton, circleProgressA, viewA, textView, themeTextViewA, themeTextViewA2, themeTextViewA3, imageView);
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

    public static C2053a4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2053a4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559463, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.a;
    }
}
