package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.kakao.talk.theme.widget.ThemeView;

/* JADX INFO: renamed from: es.y9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemFriendTabGlobalAdBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2489y9 implements H5.a {
    public final LinearLayout a;
    public final FrameLayout b;
    public final ThemeView c;
    public final LinearLayout d;

    public C2489y9(LinearLayout linearLayout, FrameLayout frameLayout, ThemeView themeView, LinearLayout linearLayout2) {
        this.a = linearLayout;
        this.b = frameLayout;
        this.c = themeView;
        this.d = linearLayout2;
    }

    public static C2489y9 a(View view) {
        int i = 2131361957;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131361957);
        if (frameLayout != null) {
            i = 2131363264;
            ThemeView themeViewA = H5.b.a(view, 2131363264);
            if (themeViewA != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                return new C2489y9(linearLayout, frameLayout, themeViewA, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2489y9 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560388, viewGroup, false);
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
