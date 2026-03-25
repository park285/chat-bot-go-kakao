package es;

import android.view.View;
import android.widget.LinearLayout;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: ChatRoomListOpenLinkAdChatItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class V1 implements H5.a {
    public final ThemeConstraintLayout a;
    public final LinearLayout b;
    public final ThemeConstraintLayout c;
    public final ThemeImageView d;
    public final ThemeTextView e;
    public final ThemeTextView f;
    public final ProfileView g;
    public final ThemeTextView h;
    public final ThemeTextView i;

    public V1(ThemeConstraintLayout themeConstraintLayout, LinearLayout linearLayout, ThemeConstraintLayout themeConstraintLayout2, ThemeImageView themeImageView, ThemeTextView themeTextView, ThemeTextView themeTextView2, ProfileView profileView, ThemeTextView themeTextView3, ThemeTextView themeTextView4) {
        this.a = themeConstraintLayout;
        this.b = linearLayout;
        this.c = themeConstraintLayout2;
        this.d = themeImageView;
        this.e = themeTextView;
        this.f = themeTextView2;
        this.g = profileView;
        this.h = themeTextView3;
        this.i = themeTextView4;
    }

    public static V1 a(View view) {
        int i = 2131361959;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131361959);
        if (linearLayout != null) {
            ThemeConstraintLayout themeConstraintLayout = (ThemeConstraintLayout) view;
            i = 2131364499;
            ThemeImageView themeImageViewA = H5.b.a(view, 2131364499);
            if (themeImageViewA != null) {
                i = 2131365277;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131365277);
                if (themeTextViewA != null) {
                    i = 2131365411;
                    ThemeTextView themeTextViewA2 = H5.b.a(view, 2131365411);
                    if (themeTextViewA2 != null) {
                        i = 2131365925;
                        ProfileView profileViewA = H5.b.a(view, 2131365925);
                        if (profileViewA != null) {
                            i = 2131367298;
                            ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367298);
                            if (themeTextViewA3 != null) {
                                i = 2131367299;
                                ThemeTextView themeTextViewA4 = H5.b.a(view, 2131367299);
                                if (themeTextViewA4 != null) {
                                    return new V1(themeConstraintLayout, linearLayout, themeConstraintLayout, themeImageViewA, themeTextViewA, themeTextViewA2, profileViewA, themeTextViewA3, themeTextViewA4);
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
