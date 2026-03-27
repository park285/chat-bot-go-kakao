package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeView;
import com.kakao.talk.widget.ProfileTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AllMentionPopupListItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2265m0 implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final ThemeView c;
    public final ProfileTextView d;
    public final ProfileView e;

    public C2265m0(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ThemeView themeView, ProfileTextView profileTextView, ProfileView profileView) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = themeView;
        this.d = profileTextView;
        this.e = profileView;
    }

    public static C2265m0 a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = 2131362954;
        ThemeView themeViewA = H5.b.a(view, 2131362954);
        if (themeViewA != null) {
            i = 2131365416;
            ProfileTextView profileTextViewA = H5.b.a(view, 2131365416);
            if (profileTextViewA != null) {
                i = 2131366028;
                ProfileView profileViewA = H5.b.a(view, 2131366028);
                if (profileViewA != null) {
                    return new C2265m0(constraintLayout, constraintLayout, themeViewA, profileTextViewA, profileViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2265m0 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558536, viewGroup, false);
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
