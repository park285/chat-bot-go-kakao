package es;

import android.view.View;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: ProfileImageBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class We implements H5.a {
    public final ProfileView a;
    public final ProfileView b;

    public We(ProfileView profileView, ProfileView profileView2) {
        this.a = profileView;
        this.b = profileView2;
    }

    public static We a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ProfileView profileView = (ProfileView) view;
        return new We(profileView, profileView);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProfileView getRoot() {
        return this.a;
    }
}
