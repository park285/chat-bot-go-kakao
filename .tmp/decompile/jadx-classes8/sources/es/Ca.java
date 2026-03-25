package es;

import android.view.View;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: MultiProfileChatMemberFriendItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ca implements H5.a {
    public final ThemeLinearLayout a;
    public final ThemeTextView b;
    public final ProfileView c;

    public Ca(ThemeLinearLayout themeLinearLayout, ThemeTextView themeTextView, ProfileView profileView) {
        this.a = themeLinearLayout;
        this.b = themeTextView;
        this.c = profileView;
    }

    public static Ca a(View view) {
        int i = 2131365411;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131365411);
        if (themeTextViewA != null) {
            i = 2131365925;
            ProfileView profileViewA = H5.b.a(view, 2131365925);
            if (profileViewA != null) {
                return new Ca((ThemeLinearLayout) view, themeTextViewA, profileViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeLinearLayout getRoot() {
        return this.a;
    }
}
