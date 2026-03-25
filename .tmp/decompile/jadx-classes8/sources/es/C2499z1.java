package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.theme.widget.ThemeImageView;

/* JADX INFO: renamed from: es.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomInputWindowActionButtonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2499z1 implements H5.a {
    public final View a;
    public final ThemeImageView b;
    public final ThemeImageView c;

    public C2499z1(View view, ThemeImageView themeImageView, ThemeImageView themeImageView2) {
        this.a = view;
        this.b = themeImageView;
        this.c = themeImageView2;
    }

    public static C2499z1 a(View view) {
        int i = 2131361905;
        ThemeImageView themeImageViewA = H5.b.a(view, 2131361905);
        if (themeImageViewA != null) {
            i = 2131361906;
            ThemeImageView themeImageViewA2 = H5.b.a(view, 2131361906);
            if (themeImageViewA2 != null) {
                return new C2499z1(view, themeImageViewA, themeImageViewA2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2499z1 b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(2131558839, viewGroup);
        return a(viewGroup);
    }

    public View getRoot() {
        return this.a;
    }
}
