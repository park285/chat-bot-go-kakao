package es;

import android.view.View;
import com.kakao.talk.theme.widget.ThemeFrameLayout;

/* JADX INFO: renamed from: es.mb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PickerSelectAllBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2276mb implements H5.a {
    public final ThemeFrameLayout a;
    public final Ef b;

    public C2276mb(ThemeFrameLayout themeFrameLayout, Ef ef) {
        this.a = themeFrameLayout;
        this.b = ef;
    }

    public static C2276mb a(View view) {
        View viewA = H5.b.a(view, 2131364916);
        if (viewA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131364916)));
        }
        return new C2276mb((ThemeFrameLayout) view, Ef.a(viewA));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeFrameLayout getRoot() {
        return this.a;
    }
}
