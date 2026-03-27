package es;

import android.view.View;
import com.kakao.talk.widget.ProfileView;
import com.kakao.talk.widget.ProfileWrapper;

/* JADX INFO: compiled from: BubbleProfileWrapperBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class V0 implements H5.a {
    public final ProfileWrapper a;
    public final ProfileView b;
    public final ProfileWrapper c;

    public V0(ProfileWrapper profileWrapper, ProfileView profileView, ProfileWrapper profileWrapper2) {
        this.a = profileWrapper;
        this.b = profileView;
        this.c = profileWrapper2;
    }

    public static V0 a(View view) {
        ProfileView profileViewA = H5.b.a(view, 2131365925);
        if (profileViewA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131365925)));
        }
        ProfileWrapper profileWrapper = (ProfileWrapper) view;
        return new V0(profileWrapper, profileViewA, profileWrapper);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProfileWrapper getRoot() {
        return this.a;
    }
}
