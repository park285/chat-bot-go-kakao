package es;

import android.view.View;
import android.widget.ImageView;
import com.kakao.talk.activity.chatroom.ConstraintLayoutWithShadow;

/* JADX INFO: renamed from: es.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogBookmarkIndicatorBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2266m1 implements H5.a {
    public final ConstraintLayoutWithShadow a;
    public final ImageView b;
    public final ImageView c;

    public C2266m1(ConstraintLayoutWithShadow constraintLayoutWithShadow, ImageView imageView, ImageView imageView2) {
        this.a = constraintLayoutWithShadow;
        this.b = imageView;
        this.c = imageView2;
    }

    public static C2266m1 a(View view) {
        int i = 2131365385;
        ImageView imageView = (ImageView) H5.b.a(view, 2131365385);
        if (imageView != null) {
            i = 2131366582;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131366582);
            if (imageView2 != null) {
                return new C2266m1((ConstraintLayoutWithShadow) view, imageView, imageView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayoutWithShadow getRoot() {
        return this.a;
    }
}
