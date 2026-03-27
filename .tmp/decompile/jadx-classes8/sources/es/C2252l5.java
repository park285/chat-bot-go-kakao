package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.talk.friendv2.widget.FriendTabVideoView;

/* JADX INFO: renamed from: es.l5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendFeedChipPostMediaListVideoViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2252l5 implements H5.a {
    public final FrameLayout a;
    public final FriendTabVideoView b;

    public C2252l5(FrameLayout frameLayout, FriendTabVideoView friendTabVideoView) {
        this.a = frameLayout;
        this.b = friendTabVideoView;
    }

    public static C2252l5 a(View view) {
        FriendTabVideoView friendTabVideoViewA = H5.b.a(view, 2131367710);
        if (friendTabVideoViewA != null) {
            return new C2252l5((FrameLayout) view, friendTabVideoViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131367710)));
    }

    public static C2252l5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559540, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
