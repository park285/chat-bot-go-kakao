package es;

import android.view.View;
import com.kakao.talk.activity.chatroom.ConstraintLayoutWithShadow;

/* JADX INFO: compiled from: ViewChatToolAlbumEditButtonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class bh implements H5.a {
    public final ConstraintLayoutWithShadow a;

    public bh(ConstraintLayoutWithShadow constraintLayoutWithShadow) {
        this.a = constraintLayoutWithShadow;
    }

    public static bh a(View view) {
        if (view != null) {
            return new bh((ConstraintLayoutWithShadow) view);
        }
        throw new NullPointerException("rootView");
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayoutWithShadow getRoot() {
        return this.a;
    }
}
