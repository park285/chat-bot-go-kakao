package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: FriendListChipEventBannerBirthdayViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class M5 implements H5.a {
    public final FrameLayout a;
    public final ViewStub b;
    public final ViewStub c;

    public M5(FrameLayout frameLayout, ViewStub viewStub, ViewStub viewStub2) {
        this.a = frameLayout;
        this.b = viewStub;
        this.c = viewStub2;
    }

    public static M5 a(View view) {
        int i = 2131367718;
        ViewStub viewStub = (ViewStub) H5.b.a(view, 2131367718);
        if (viewStub != null) {
            i = 2131367719;
            ViewStub viewStub2 = (ViewStub) H5.b.a(view, 2131367719);
            if (viewStub2 != null) {
                return new M5((FrameLayout) view, viewStub, viewStub2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static M5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559571, viewGroup, false);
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
