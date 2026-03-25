package es;

import android.view.View;
import android.widget.TextView;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.widget.RoundedImageView;

/* JADX INFO: compiled from: ItemSettingOpenChatRoomBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Q7 implements H5.a {
    public final ThemeConstraintLayout a;
    public final RoundedImageView b;
    public final TextView c;
    public final TdRoundButton d;
    public final TextView e;
    public final TextView f;

    public Q7(ThemeConstraintLayout themeConstraintLayout, RoundedImageView roundedImageView, TextView textView, TdRoundButton tdRoundButton, TextView textView2, TextView textView3) {
        this.a = themeConstraintLayout;
        this.b = roundedImageView;
        this.c = textView;
        this.d = tdRoundButton;
        this.e = textView2;
        this.f = textView3;
    }

    public static Q7 a(View view) {
        int i = 2131363051;
        RoundedImageView roundedImageViewA = H5.b.a(view, 2131363051);
        if (roundedImageViewA != null) {
            i = 2131363178;
            TextView textView = (TextView) H5.b.a(view, 2131363178);
            if (textView != null) {
                i = 2131363345;
                TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131363345);
                if (tdRoundButton != null) {
                    i = 2131365642;
                    TextView textView2 = (TextView) H5.b.a(view, 2131365642);
                    if (textView2 != null) {
                        i = 2131367154;
                        TextView textView3 = (TextView) H5.b.a(view, 2131367154);
                        if (textView3 != null) {
                            return new Q7((ThemeConstraintLayout) view, roundedImageViewA, textView, tdRoundButton, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeConstraintLayout getRoot() {
        return this.a;
    }
}
