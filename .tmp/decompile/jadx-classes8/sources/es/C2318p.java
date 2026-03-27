package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: es.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityFriendPickerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2318p implements H5.a {
    public final LinearLayout a;
    public final FrameLayout b;
    public final LinearLayout c;

    public C2318p(LinearLayout linearLayout, FrameLayout frameLayout, LinearLayout linearLayout2) {
        this.a = linearLayout;
        this.b = frameLayout;
        this.c = linearLayout2;
    }

    public static C2318p a(View view) {
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131361986);
        if (frameLayout == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131361986)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new C2318p(linearLayout, frameLayout, linearLayout);
    }

    public static C2318p c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2318p d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558461, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
