package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.q6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendsPickerSelectedItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2343q6 implements H5.a {
    public final ConstraintLayout a;
    public final ThemeTextView b;
    public final ProfileView c;

    public C2343q6(ConstraintLayout constraintLayout, ThemeTextView themeTextView, ProfileView profileView) {
        this.a = constraintLayout;
        this.b = themeTextView;
        this.c = profileView;
    }

    public static C2343q6 a(View view) {
        int i = 2131365416;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131365416);
        if (themeTextViewA != null) {
            i = 2131366028;
            ProfileView profileViewA = H5.b.a(view, 2131366028);
            if (profileViewA != null) {
                return new C2343q6((ConstraintLayout) view, themeTextViewA, profileViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2343q6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559606, viewGroup, false);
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
