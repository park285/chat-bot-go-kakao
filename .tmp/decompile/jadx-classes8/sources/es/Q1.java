package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.imagekiller.RecyclingImageView;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: ChatRoomListChatLogItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Q1 implements H5.a {
    public final ConstraintLayout a;
    public final RecyclingImageView b;
    public final ThemeTextView c;
    public final ProfileView d;

    public Q1(ConstraintLayout constraintLayout, RecyclingImageView recyclingImageView, ThemeTextView themeTextView, ProfileView profileView) {
        this.a = constraintLayout;
        this.b = recyclingImageView;
        this.c = themeTextView;
        this.d = profileView;
    }

    public static Q1 a(View view) {
        int i = 2131363423;
        RecyclingImageView recyclingImageViewA = H5.b.a(view, 2131363423);
        if (recyclingImageViewA != null) {
            i = 2131365277;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131365277);
            if (themeTextViewA != null) {
                i = 2131365929;
                ProfileView profileViewA = H5.b.a(view, 2131365929);
                if (profileViewA != null) {
                    return new Q1((ConstraintLayout) view, recyclingImageViewA, themeTextViewA, profileViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Q1 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559142, viewGroup, false);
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
