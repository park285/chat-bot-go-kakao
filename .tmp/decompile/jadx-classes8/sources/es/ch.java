package es;

import android.view.View;
import com.kakao.talk.activity.chatroom.ConstraintLayoutWithShadow;

/* JADX INFO: compiled from: ViewChatToolAlbumResolutionButtonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class ch implements H5.a {
    public final ConstraintLayoutWithShadow a;

    public ch(ConstraintLayoutWithShadow constraintLayoutWithShadow) {
        this.a = constraintLayoutWithShadow;
    }

    public static ch a(View view) {
        if (view != null) {
            return new ch((ConstraintLayoutWithShadow) view);
        }
        throw new NullPointerException("rootView");
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayoutWithShadow getRoot() {
        return this.a;
    }
}
