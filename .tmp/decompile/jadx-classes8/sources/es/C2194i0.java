package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.theme.widget.ThemeView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AiChatBotShortcutCommandItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2194i0 implements H5.a {
    public final ConstraintLayout a;
    public final ThemeView b;
    public final ThemeTextView c;
    public final ProfileView d;

    public C2194i0(ConstraintLayout constraintLayout, ThemeView themeView, ThemeTextView themeTextView, ProfileView profileView) {
        this.a = constraintLayout;
        this.b = themeView;
        this.c = themeTextView;
        this.d = profileView;
    }

    public static C2194i0 a(View view) {
        int i = 2131362200;
        ThemeView themeViewA = H5.b.a(view, 2131362200);
        if (themeViewA != null) {
            i = 2131362893;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131362893);
            if (themeTextViewA != null) {
                i = 2131365925;
                ProfileView profileViewA = H5.b.a(view, 2131365925);
                if (profileViewA != null) {
                    return new C2194i0((ConstraintLayout) view, themeViewA, themeTextViewA, profileViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2194i0 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558532, viewGroup, false);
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
