package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.k6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendsListButtonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2235k6 implements H5.a {
    public final ThemeLinearLayout a;
    public final TdRoundButton b;
    public final ImageButton c;
    public final ThemeTextView d;
    public final ProfileView e;
    public final ThemeImageView f;

    public C2235k6(ThemeLinearLayout themeLinearLayout, TdRoundButton tdRoundButton, ImageButton imageButton, ThemeTextView themeTextView, ProfileView profileView, ThemeImageView themeImageView) {
        this.a = themeLinearLayout;
        this.b = tdRoundButton;
        this.c = imageButton;
        this.d = themeTextView;
        this.e = profileView;
        this.f = themeImageView;
    }

    public static C2235k6 a(View view) {
        int i = 2131362514;
        TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131362514);
        if (tdRoundButton != null) {
            i = 2131363317;
            ImageButton imageButton = (ImageButton) H5.b.a(view, 2131363317);
            if (imageButton != null) {
                i = 2131365411;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131365411);
                if (themeTextViewA != null) {
                    i = 2131365925;
                    ProfileView profileViewA = H5.b.a(view, 2131365925);
                    if (profileViewA != null) {
                        i = 2131367600;
                        ThemeImageView themeImageViewA = H5.b.a(view, 2131367600);
                        if (themeImageViewA != null) {
                            return new C2235k6((ThemeLinearLayout) view, tdRoundButton, imageButton, themeTextViewA, profileViewA, themeImageViewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2235k6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559597, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeLinearLayout getRoot() {
        return this.a;
    }
}
