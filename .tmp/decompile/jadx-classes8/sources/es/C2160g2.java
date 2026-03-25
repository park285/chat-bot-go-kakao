package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.kakao.talk.activity.chatroom.ConstraintLayoutWithShadow;

/* JADX INFO: renamed from: es.g2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomScrollDownIndicatorBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2160g2 implements H5.a {
    public final ConstraintLayoutWithShadow a;
    public final ImageView b;

    public C2160g2(ConstraintLayoutWithShadow constraintLayoutWithShadow, ImageView imageView) {
        this.a = constraintLayoutWithShadow;
        this.b = imageView;
    }

    public static C2160g2 a(View view) {
        ImageView imageView = (ImageView) H5.b.a(view, 2131364500);
        if (imageView != null) {
            return new C2160g2((ConstraintLayoutWithShadow) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131364500)));
    }

    public static C2160g2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559166, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayoutWithShadow getRoot() {
        return this.a;
    }
}
