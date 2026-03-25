package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.ra, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabSectionWeatherBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2364ra implements H5.a {
    public final ThemeConstraintLayout a;
    public final ThemeImageView b;
    public final ThemeConstraintLayout c;
    public final FrameLayout d;
    public final ThemeTextView e;
    public final FrameLayout f;
    public final C2436va g;
    public final C2436va h;

    public C2364ra(ThemeConstraintLayout themeConstraintLayout, ThemeImageView themeImageView, ThemeConstraintLayout themeConstraintLayout2, FrameLayout frameLayout, ThemeTextView themeTextView, FrameLayout frameLayout2, C2436va c2436va, C2436va c2436va2) {
        this.a = themeConstraintLayout;
        this.b = themeImageView;
        this.c = themeConstraintLayout2;
        this.d = frameLayout;
        this.e = themeTextView;
        this.f = frameLayout2;
        this.g = c2436va;
        this.h = c2436va2;
    }

    public static C2364ra a(View view) {
        int i = 2131362432;
        ThemeImageView themeImageViewA = H5.b.a(view, 2131362432);
        if (themeImageViewA != null) {
            ThemeConstraintLayout themeConstraintLayout = (ThemeConstraintLayout) view;
            i = 2131365157;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365157);
            if (frameLayout != null) {
                i = 2131367376;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131367376);
                if (themeTextViewA != null) {
                    i = 2131367795;
                    FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131367795);
                    if (frameLayout2 != null) {
                        i = 2131367796;
                        View viewA = H5.b.a(view, 2131367796);
                        if (viewA != null) {
                            C2436va c2436vaA = C2436va.a(viewA);
                            i = 2131367799;
                            View viewA2 = H5.b.a(view, 2131367799);
                            if (viewA2 != null) {
                                return new C2364ra(themeConstraintLayout, themeImageViewA, themeConstraintLayout, frameLayout, themeTextViewA, frameLayout2, c2436vaA, C2436va.a(viewA2));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2364ra c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560462, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeConstraintLayout getRoot() {
        return this.a;
    }
}
