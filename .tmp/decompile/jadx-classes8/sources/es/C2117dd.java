package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* JADX INFO: renamed from: es.dd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFullViewKtvPlayerLiveFinishedLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2117dd implements H5.a {
    public final FrameLayout a;
    public final ImageView b;

    public C2117dd(FrameLayout frameLayout, ImageView imageView) {
        this.a = frameLayout;
        this.b = imageView;
    }

    public static C2117dd a(View view) {
        ImageView imageView = (ImageView) H5.b.a(view, 2131364502);
        if (imageView != null) {
            return new C2117dd((FrameLayout) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131364502)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
