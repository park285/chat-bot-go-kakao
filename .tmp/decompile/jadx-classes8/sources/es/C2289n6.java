package es;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.kakao.talk.theme.widget.ThemeLinearLayout;

/* JADX INFO: renamed from: es.n6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendsListPublicAnnouncementBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2289n6 implements H5.a {
    public final ThemeLinearLayout a;
    public final ViewPager2 b;

    public C2289n6(ThemeLinearLayout themeLinearLayout, ViewPager2 viewPager2) {
        this.a = themeLinearLayout;
        this.b = viewPager2;
    }

    public static C2289n6 a(View view) {
        ViewPager2 viewPager2A = H5.b.a(view, 2131365670);
        if (viewPager2A != null) {
            return new C2289n6((ThemeLinearLayout) view, viewPager2A);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131365670)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeLinearLayout getRoot() {
        return this.a;
    }
}
