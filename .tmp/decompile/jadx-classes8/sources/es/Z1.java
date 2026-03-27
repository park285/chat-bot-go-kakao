package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: ChatRoomPickerActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Z1 implements H5.a {
    public final LinearLayout a;
    public final FrameLayout b;
    public final LinearLayout c;

    public Z1(LinearLayout linearLayout, FrameLayout frameLayout, LinearLayout linearLayout2) {
        this.a = linearLayout;
        this.b = frameLayout;
        this.c = linearLayout2;
    }

    public static Z1 a(View view) {
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365775);
        if (frameLayout == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131365775)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new Z1(linearLayout, frameLayout, linearLayout);
    }

    public static Z1 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Z1 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559157, viewGroup, false);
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
