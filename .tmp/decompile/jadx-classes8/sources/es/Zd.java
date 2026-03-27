package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.profile.ui.home.viewer.view.ProfileRoundButton;

/* JADX INFO: compiled from: ProfileAppBarBlurButtonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Zd implements H5.a {
    public final View a;
    public final ProfileRoundButton b;

    public Zd(View view, ProfileRoundButton profileRoundButton) {
        this.a = view;
        this.b = profileRoundButton;
    }

    public static Zd a(View view) {
        ProfileRoundButton profileRoundButtonA = H5.b.a(view, 2131362514);
        if (profileRoundButtonA != null) {
            return new Zd(view, profileRoundButtonA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131362514)));
    }

    public static Zd b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(2131560834, viewGroup);
        return a(viewGroup);
    }

    public View getRoot() {
        return this.a;
    }
}
