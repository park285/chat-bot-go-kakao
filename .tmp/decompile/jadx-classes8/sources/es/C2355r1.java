package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeView;
import com.kakao.talk.widget.ProfileTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatMemberMentionsPopupListItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2355r1 implements H5.a {
    public final ConstraintLayout a;
    public final ThemeImageView b;
    public final ConstraintLayout c;
    public final ThemeView d;
    public final ProfileTextView e;
    public final ProfileView f;

    public C2355r1(ConstraintLayout constraintLayout, ThemeImageView themeImageView, ConstraintLayout constraintLayout2, ThemeView themeView, ProfileTextView profileTextView, ProfileView profileView) {
        this.a = constraintLayout;
        this.b = themeImageView;
        this.c = constraintLayout2;
        this.d = themeView;
        this.e = profileTextView;
        this.f = profileView;
    }

    public static C2355r1 a(View view) {
        int i = 2131362680;
        ThemeImageView themeImageViewA = H5.b.a(view, 2131362680);
        if (themeImageViewA != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = 2131362954;
            ThemeView themeViewA = H5.b.a(view, 2131362954);
            if (themeViewA != null) {
                i = 2131365416;
                ProfileTextView profileTextViewA = H5.b.a(view, 2131365416);
                if (profileTextViewA != null) {
                    i = 2131366028;
                    ProfileView profileViewA = H5.b.a(view, 2131366028);
                    if (profileViewA != null) {
                        return new C2355r1(constraintLayout, themeImageViewA, constraintLayout, themeViewA, profileTextViewA, profileViewA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2355r1 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558828, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
