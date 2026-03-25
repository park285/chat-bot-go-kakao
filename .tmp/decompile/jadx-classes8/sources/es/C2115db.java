package es;

import android.view.View;
import android.widget.RelativeLayout;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.db, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OpenlinkShoutProfileLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2115db implements H5.a {
    public final RelativeLayout a;
    public final ProfileView b;
    public final RelativeLayout c;

    public C2115db(RelativeLayout relativeLayout, ProfileView profileView, RelativeLayout relativeLayout2) {
        this.a = relativeLayout;
        this.b = profileView;
        this.c = relativeLayout2;
    }

    public static C2115db a(View view) {
        ProfileView profileViewA = H5.b.a(view, 2131365929);
        if (profileViewA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131365929)));
        }
        RelativeLayout relativeLayout = (RelativeLayout) view;
        return new C2115db(relativeLayout, profileViewA, relativeLayout);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
