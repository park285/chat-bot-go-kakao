package es;

import android.view.View;
import android.widget.RelativeLayout;
import com.kakao.talk.theme.widget.ThemeToolBar;
import com.kakao.talk.web.EasyWebLayout;

/* JADX INFO: renamed from: es.q8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KakaoAccountSignupLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2345q8 implements H5.a {
    public final RelativeLayout a;
    public final ThemeToolBar b;
    public final EasyWebLayout c;

    public C2345q8(RelativeLayout relativeLayout, ThemeToolBar themeToolBar, EasyWebLayout easyWebLayout) {
        this.a = relativeLayout;
        this.b = themeToolBar;
        this.c = easyWebLayout;
    }

    public static C2345q8 a(View view) {
        int i = 2131367184;
        ThemeToolBar themeToolBarA = H5.b.a(view, 2131367184);
        if (themeToolBarA != null) {
            i = 2131367804;
            EasyWebLayout easyWebLayoutA = H5.b.a(view, 2131367804);
            if (easyWebLayoutA != null) {
                return new C2345q8((RelativeLayout) view, themeToolBarA, easyWebLayoutA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
