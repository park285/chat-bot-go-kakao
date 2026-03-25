package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kakao.talk.activity.chatroom.ConstraintLayoutWithShadow;

/* JADX INFO: compiled from: ThreadEntryLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Tg implements H5.a {
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final ConstraintLayoutWithShadow d;

    public Tg(FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ConstraintLayoutWithShadow constraintLayoutWithShadow) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = constraintLayoutWithShadow;
    }

    public static Tg a(View view) {
        int i = 2131364110;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364110);
        if (imageView != null) {
            i = 2131364182;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131364182);
            if (imageView2 != null) {
                i = 2131367111;
                ConstraintLayoutWithShadow constraintLayoutWithShadowA = H5.b.a(view, 2131367111);
                if (constraintLayoutWithShadowA != null) {
                    return new Tg((FrameLayout) view, imageView, imageView2, constraintLayoutWithShadowA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
