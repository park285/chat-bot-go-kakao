package es;

import android.view.View;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomDisabledInputWindowBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2427v1 implements H5.a {
    public final ThemeConstraintLayout a;
    public final ThemeImageView b;
    public final ThemeTextView c;

    public C2427v1(ThemeConstraintLayout themeConstraintLayout, ThemeImageView themeImageView, ThemeTextView themeTextView) {
        this.a = themeConstraintLayout;
        this.b = themeImageView;
        this.c = themeTextView;
    }

    public static C2427v1 a(View view) {
        int i = 2131362656;
        ThemeImageView themeImageViewA = H5.b.a(view, 2131362656);
        if (themeImageViewA != null) {
            i = 2131362657;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131362657);
            if (themeTextViewA != null) {
                return new C2427v1((ThemeConstraintLayout) view, themeImageViewA, themeTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeConstraintLayout getRoot() {
        return this.a;
    }
}
