package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.talk.friendv2.screen.maintab.widget.AspectRatioImageView;

/* JADX INFO: renamed from: es.k5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendFeedChipPostMediaImageViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2234k5 implements H5.a {
    public final FrameLayout a;
    public final AspectRatioImageView b;

    public C2234k5(FrameLayout frameLayout, AspectRatioImageView aspectRatioImageView) {
        this.a = frameLayout;
        this.b = aspectRatioImageView;
    }

    public static C2234k5 a(View view) {
        AspectRatioImageView aspectRatioImageViewA = H5.b.a(view, 2131364230);
        if (aspectRatioImageViewA != null) {
            return new C2234k5((FrameLayout) view, aspectRatioImageViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131364230)));
    }

    public static C2234k5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559539, viewGroup, false);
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
