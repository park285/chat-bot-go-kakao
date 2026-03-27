package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: ChatRoomListAdChatItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class O1 implements H5.a {
    public final ThemeConstraintLayout a;
    public final LinearLayout b;
    public final ConstraintLayout c;
    public final ThemeConstraintLayout d;
    public final TextView e;
    public final ThemeImageView f;
    public final ThemeImageView g;
    public final ThemeTextView h;
    public final TextView i;
    public final SquircleImageView j;
    public final TdRoundButton k;
    public final ConstraintLayout l;
    public final ThemeTextView m;

    public O1(ThemeConstraintLayout themeConstraintLayout, LinearLayout linearLayout, ConstraintLayout constraintLayout, ThemeConstraintLayout themeConstraintLayout2, TextView textView, ThemeImageView themeImageView, ThemeImageView themeImageView2, ThemeTextView themeTextView, TextView textView2, SquircleImageView squircleImageView, TdRoundButton tdRoundButton, ConstraintLayout constraintLayout2, ThemeTextView themeTextView2) {
        this.a = themeConstraintLayout;
        this.b = linearLayout;
        this.c = constraintLayout;
        this.d = themeConstraintLayout2;
        this.e = textView;
        this.f = themeImageView;
        this.g = themeImageView2;
        this.h = themeTextView;
        this.i = textView2;
        this.j = squircleImageView;
        this.k = tdRoundButton;
        this.l = constraintLayout2;
        this.m = themeTextView2;
    }

    public static O1 a(View view) {
        int i = 2131361958;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131361958);
        if (linearLayout != null) {
            i = 2131361959;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131361959);
            if (constraintLayoutA != null) {
                ThemeConstraintLayout themeConstraintLayout = (ThemeConstraintLayout) view;
                i = 2131363182;
                TextView textView = (TextView) H5.b.a(view, 2131363182);
                if (textView != null) {
                    i = 2131364498;
                    ThemeImageView themeImageViewA = H5.b.a(view, 2131364498);
                    if (themeImageViewA != null) {
                        i = 2131364495;
                        ThemeImageView themeImageViewA2 = H5.b.a(view, 2131364495);
                        if (themeImageViewA2 != null) {
                            i = 2131365411;
                            ThemeTextView themeTextViewA = H5.b.a(view, 2131365411);
                            if (themeTextViewA != null) {
                                i = 2131365412;
                                TextView textView2 = (TextView) H5.b.a(view, 2131365412);
                                if (textView2 != null) {
                                    i = 2131365925;
                                    SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131365925);
                                    if (squircleImageView != null) {
                                        i = 2131366232;
                                        TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131366232);
                                        if (tdRoundButton != null) {
                                            i = 2131366528;
                                            ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131366528);
                                            if (constraintLayoutA2 != null) {
                                                i = 2131367298;
                                                ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367298);
                                                if (themeTextViewA2 != null) {
                                                    return new O1(themeConstraintLayout, linearLayout, constraintLayoutA, themeConstraintLayout, textView, themeImageViewA, themeImageViewA2, themeTextViewA, textView2, squircleImageView, tdRoundButton, constraintLayoutA2, themeTextViewA2);
                                                }
                                            }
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
    public ThemeConstraintLayout getRoot() {
        return this.a;
    }
}
