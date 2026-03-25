package es;

import android.view.View;
import android.widget.ImageView;
import com.kakao.talk.activity.chatroom.ConstraintLayoutWithShadow;

/* JADX INFO: renamed from: es.ah, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ViewChatToolAlbumAllButtonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2066ah implements H5.a {
    public final ConstraintLayoutWithShadow a;
    public final ImageView b;

    public C2066ah(ConstraintLayoutWithShadow constraintLayoutWithShadow, ImageView imageView) {
        this.a = constraintLayoutWithShadow;
        this.b = imageView;
    }

    public static C2066ah a(View view) {
        ImageView imageView = (ImageView) H5.b.a(view, 2131364182);
        if (imageView != null) {
            return new C2066ah((ConstraintLayoutWithShadow) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131364182)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayoutWithShadow getRoot() {
        return this.a;
    }
}
