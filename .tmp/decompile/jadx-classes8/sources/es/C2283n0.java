package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.talk.activity.chatroom.MaxSizeConstraintLayoutWithShadow;

/* JADX INFO: renamed from: es.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppBarContentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2283n0 implements H5.a {
    public final FrameLayout a;
    public final FrameLayout b;
    public final MaxSizeConstraintLayoutWithShadow c;

    public C2283n0(FrameLayout frameLayout, FrameLayout frameLayout2, MaxSizeConstraintLayoutWithShadow maxSizeConstraintLayoutWithShadow) {
        this.a = frameLayout;
        this.b = frameLayout2;
        this.c = maxSizeConstraintLayoutWithShadow;
    }

    public static C2283n0 a(View view) {
        int i = 2131362987;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362987);
        if (frameLayout != null) {
            i = 2131365220;
            MaxSizeConstraintLayoutWithShadow maxSizeConstraintLayoutWithShadowA = H5.b.a(view, 2131365220);
            if (maxSizeConstraintLayoutWithShadowA != null) {
                return new C2283n0((FrameLayout) view, frameLayout, maxSizeConstraintLayoutWithShadowA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2283n0 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558537, viewGroup, false);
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
