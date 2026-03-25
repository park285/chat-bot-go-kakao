package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.kakao.talk.core.ui.widget.TdRadioButton;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: NotificationSoundDefalutsItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ya implements H5.a {
    public final RelativeLayout a;
    public final TdRadioButton b;
    public final ThemeTextView c;
    public final ThemeTextView d;

    public Ya(RelativeLayout relativeLayout, TdRadioButton tdRadioButton, ThemeTextView themeTextView, ThemeTextView themeTextView2) {
        this.a = relativeLayout;
        this.b = tdRadioButton;
        this.c = themeTextView;
        this.d = themeTextView2;
    }

    public static Ya a(View view) {
        int i = 2131366093;
        TdRadioButton tdRadioButton = (TdRadioButton) H5.b.a(view, 2131366093);
        if (tdRadioButton != null) {
            i = 2131367154;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131367154);
            if (themeTextViewA != null) {
                i = 2131367351;
                ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367351);
                if (themeTextViewA2 != null) {
                    return new Ya((RelativeLayout) view, tdRadioButton, themeTextViewA, themeTextViewA2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Ya c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Ya d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560548, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
