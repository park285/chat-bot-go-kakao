package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.kakao.talk.activity.chatroom.ConstraintLayoutWithShadow;
import com.kakao.talk.widget.ReactionAnimationLayout;

/* JADX INFO: compiled from: ChatRoomOpenlinkReactionButtonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Y1 implements H5.a {
    public final RelativeLayout a;
    public final ConstraintLayoutWithShadow b;
    public final FrameLayout c;
    public final ReactionAnimationLayout d;

    public Y1(RelativeLayout relativeLayout, ConstraintLayoutWithShadow constraintLayoutWithShadow, FrameLayout frameLayout, ReactionAnimationLayout reactionAnimationLayout) {
        this.a = relativeLayout;
        this.b = constraintLayoutWithShadow;
        this.c = frameLayout;
        this.d = reactionAnimationLayout;
    }

    public static Y1 a(View view) {
        int i = 2131364240;
        ConstraintLayoutWithShadow constraintLayoutWithShadowA = H5.b.a(view, 2131364240);
        if (constraintLayoutWithShadowA != null) {
            i = 2131364844;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364844);
            if (frameLayout != null) {
                i = 2131364847;
                ReactionAnimationLayout reactionAnimationLayoutA = H5.b.a(view, 2131364847);
                if (reactionAnimationLayoutA != null) {
                    return new Y1((RelativeLayout) view, constraintLayoutWithShadowA, frameLayout, reactionAnimationLayoutA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
