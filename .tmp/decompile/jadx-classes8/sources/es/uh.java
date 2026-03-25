package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: VoxPreviewMemberItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class uh implements H5.a {
    public final LinearLayoutCompat a;
    public final AppCompatImageView b;
    public final ThemeTextView c;
    public final ProfileView d;

    public uh(LinearLayoutCompat linearLayoutCompat, AppCompatImageView appCompatImageView, ThemeTextView themeTextView, ProfileView profileView) {
        this.a = linearLayoutCompat;
        this.b = appCompatImageView;
        this.c = themeTextView;
        this.d = profileView;
    }

    public static uh a(View view) {
        int i = 2131365307;
        AppCompatImageView appCompatImageViewA = H5.b.a(view, 2131365307);
        if (appCompatImageViewA != null) {
            i = 2131365411;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131365411);
            if (themeTextViewA != null) {
                i = 2131365925;
                ProfileView profileViewA = H5.b.a(view, 2131365925);
                if (profileViewA != null) {
                    return new uh((LinearLayoutCompat) view, appCompatImageViewA, themeTextViewA, profileViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static uh c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561683, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayoutCompat getRoot() {
        return this.a;
    }
}
