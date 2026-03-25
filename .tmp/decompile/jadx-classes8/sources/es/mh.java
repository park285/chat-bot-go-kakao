package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: ViewSettingInfoboxBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class mh implements H5.a {
    public final LinearLayout a;
    public final ThemeTextView b;
    public final ThemeTextView c;

    public mh(LinearLayout linearLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2) {
        this.a = linearLayout;
        this.b = themeTextView;
        this.c = themeTextView2;
    }

    public static mh a(View view) {
        int i = 2131367561;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131367561);
        if (themeTextViewA != null) {
            i = 2131367592;
            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367592);
            if (themeTextViewA2 != null) {
                return new mh((LinearLayout) view, themeTextViewA, themeTextViewA2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static mh c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561670, viewGroup, false);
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
