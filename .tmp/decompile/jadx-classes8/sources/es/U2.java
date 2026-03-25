package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.InputLineWidget;

/* JADX INFO: compiled from: DialogBookmarkEditBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class U2 implements H5.a {
    public final LinearLayout a;
    public final InputLineWidget b;
    public final ThemeTextView c;

    public U2(LinearLayout linearLayout, InputLineWidget inputLineWidget, ThemeTextView themeTextView) {
        this.a = linearLayout;
        this.b = inputLineWidget;
        this.c = themeTextView;
    }

    public static U2 a(View view) {
        int i = 2131362268;
        InputLineWidget inputLineWidgetA = H5.b.a(view, 2131362268);
        if (inputLineWidgetA != null) {
            i = 2131366978;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131366978);
            if (themeTextViewA != null) {
                return new U2((LinearLayout) view, inputLineWidgetA, themeTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static U2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static U2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559349, viewGroup, false);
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
