package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: es.m8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JpCommonActivityLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2273m8 implements H5.a {
    public final RelativeLayout a;
    public final FrameLayout b;

    public C2273m8(RelativeLayout relativeLayout, FrameLayout frameLayout) {
        this.a = relativeLayout;
        this.b = frameLayout;
    }

    public static C2273m8 a(View view) {
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364874);
        if (frameLayout != null) {
            return new C2273m8((RelativeLayout) view, frameLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131364874)));
    }

    public static C2273m8 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2273m8 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560094, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
