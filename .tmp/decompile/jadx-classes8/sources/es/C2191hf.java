package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.widget.ProfileView;
import com.kakao.talk.widget.ProfileWrapper;

/* JADX INFO: renamed from: es.hf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileWithBadgeViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2191hf implements H5.a {
    public final ProfileWrapper a;
    public final ProfileView b;
    public final ProfileWrapper c;

    public C2191hf(ProfileWrapper profileWrapper, ProfileView profileView, ProfileWrapper profileWrapper2) {
        this.a = profileWrapper;
        this.b = profileView;
        this.c = profileWrapper2;
    }

    public static C2191hf a(View view) {
        ProfileView profileViewA = H5.b.a(view, 2131365925);
        if (profileViewA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131365925)));
        }
        ProfileWrapper profileWrapper = (ProfileWrapper) view;
        return new C2191hf(profileWrapper, profileViewA, profileWrapper);
    }

    public static C2191hf c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560904, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProfileWrapper getRoot() {
        return this.a;
    }
}
