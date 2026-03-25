package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: FriendListChipEventBannerSeasonalViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class N5 implements H5.a {
    public final FrameLayout a;
    public final ViewStub b;
    public final ViewStub c;
    public final ViewStub d;

    public N5(FrameLayout frameLayout, ViewStub viewStub, ViewStub viewStub2, ViewStub viewStub3) {
        this.a = frameLayout;
        this.b = viewStub;
        this.c = viewStub2;
        this.d = viewStub3;
    }

    public static N5 a(View view) {
        int i = 2131367718;
        ViewStub viewStub = (ViewStub) H5.b.a(view, 2131367718);
        if (viewStub != null) {
            i = 2131367719;
            ViewStub viewStub2 = (ViewStub) H5.b.a(view, 2131367719);
            if (viewStub2 != null) {
                i = 2131367720;
                ViewStub viewStub3 = (ViewStub) H5.b.a(view, 2131367720);
                if (viewStub3 != null) {
                    return new N5((FrameLayout) view, viewStub, viewStub2, viewStub3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static N5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559572, viewGroup, false);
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
