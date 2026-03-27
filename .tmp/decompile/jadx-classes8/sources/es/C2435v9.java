package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.activity.chatroom.linkify.LinkifyRiveAnimationView;

/* JADX INFO: renamed from: es.v9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LinkifyRiveContainerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2435v9 implements H5.a {
    public final ConstraintLayout a;
    public final LinkifyRiveAnimationView b;

    public C2435v9(ConstraintLayout constraintLayout, LinkifyRiveAnimationView linkifyRiveAnimationView) {
        this.a = constraintLayout;
        this.b = linkifyRiveAnimationView;
    }

    public static C2435v9 a(View view) {
        LinkifyRiveAnimationView linkifyRiveAnimationViewA = H5.b.a(view, 2131366256);
        if (linkifyRiveAnimationViewA != null) {
            return new C2435v9((ConstraintLayout) view, linkifyRiveAnimationViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366256)));
    }

    public static C2435v9 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560378, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
