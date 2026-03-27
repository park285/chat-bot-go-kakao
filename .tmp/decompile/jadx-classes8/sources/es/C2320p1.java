package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.kakao.talk.widget.ProfileTextView;
import com.kakao.talk.widget.ProfileView;
import com.kakao.talk.widget.ProfileWrapper;

/* JADX INFO: renamed from: es.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogReactionFriendItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2320p1 implements H5.a {
    public final RelativeLayout a;
    public final ProfileTextView b;
    public final ProfileView c;
    public final ProfileWrapper d;
    public final ImageView e;

    public C2320p1(RelativeLayout relativeLayout, ProfileTextView profileTextView, ProfileView profileView, ProfileWrapper profileWrapper, ImageView imageView) {
        this.a = relativeLayout;
        this.b = profileTextView;
        this.c = profileView;
        this.d = profileWrapper;
        this.e = imageView;
    }

    public static C2320p1 a(View view) {
        int i = 2131365411;
        ProfileTextView profileTextViewA = H5.b.a(view, 2131365411);
        if (profileTextViewA != null) {
            i = 2131365925;
            ProfileView profileViewA = H5.b.a(view, 2131365925);
            if (profileViewA != null) {
                i = 2131366006;
                ProfileWrapper profileWrapperA = H5.b.a(view, 2131366006);
                if (profileWrapperA != null) {
                    i = 2131366129;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131366129);
                    if (imageView != null) {
                        return new C2320p1((RelativeLayout) view, profileTextViewA, profileViewA, profileWrapperA, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2320p1 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558826, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
