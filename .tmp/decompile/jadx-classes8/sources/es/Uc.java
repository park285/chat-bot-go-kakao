package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: PlusFriendSubInfoSelectLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Uc implements H5.a {
    public final LinearLayout a;
    public final ThemeTextView b;
    public final ThemeImageView c;
    public final ConstraintLayout d;
    public final ThemeTextView e;
    public final ThemeTextView f;
    public final ThemeTextView g;
    public final TextView h;

    public Uc(LinearLayout linearLayout, ThemeTextView themeTextView, ThemeImageView themeImageView, ConstraintLayout constraintLayout, ThemeTextView themeTextView2, ThemeTextView themeTextView3, ThemeTextView themeTextView4, TextView textView) {
        this.a = linearLayout;
        this.b = themeTextView;
        this.c = themeImageView;
        this.d = constraintLayout;
        this.e = themeTextView2;
        this.f = themeTextView3;
        this.g = themeTextView4;
        this.h = textView;
    }

    public static Uc a(View view) {
        int i = 2131363293;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131363293);
        if (themeTextViewA != null) {
            i = 2131364559;
            ThemeImageView themeImageViewA = H5.b.a(view, 2131364559);
            if (themeImageViewA != null) {
                i = 2131365093;
                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131365093);
                if (constraintLayoutA != null) {
                    i = 2131367331;
                    ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367331);
                    if (themeTextViewA2 != null) {
                        i = 2131367377;
                        ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367377);
                        if (themeTextViewA3 != null) {
                            i = 2131367482;
                            ThemeTextView themeTextViewA4 = H5.b.a(view, 2131367482);
                            if (themeTextViewA4 != null) {
                                i = 2131367504;
                                TextView textView = (TextView) H5.b.a(view, 2131367504);
                                if (textView != null) {
                                    return new Uc((LinearLayout) view, themeTextViewA, themeImageViewA, constraintLayoutA, themeTextViewA2, themeTextViewA3, themeTextViewA4, textView);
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
