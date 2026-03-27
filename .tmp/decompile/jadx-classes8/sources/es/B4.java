package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.talk.theme.widget.ThemeFrameLayout;

/* JADX INFO: compiled from: FragmentMoreTabGameChipBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class B4 implements H5.a {
    public final ThemeFrameLayout a;
    public final FrameLayout b;

    public B4(ThemeFrameLayout themeFrameLayout, FrameLayout frameLayout) {
        this.a = themeFrameLayout;
        this.b = frameLayout;
    }

    public static B4 a(View view) {
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362796);
        if (frameLayout != null) {
            return new B4((ThemeFrameLayout) view, frameLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131362796)));
    }

    public static B4 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559494, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeFrameLayout getRoot() {
        return this.a;
    }
}
