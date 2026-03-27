package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.theme.widget.ThemeImageButton;
import com.kakao.talk.theme.widget.ThemeRelativeLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.y7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemRecommendedUserBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2487y7 implements H5.a {
    public final ThemeRelativeLayout a;
    public final ThemeImageButton b;
    public final ThemeTextView c;
    public final ThemeTextView d;
    public final ThemeRelativeLayout e;
    public final ThemeTextView f;
    public final ThemeImageButton g;
    public final ProfileView h;

    public C2487y7(ThemeRelativeLayout themeRelativeLayout, ThemeImageButton themeImageButton, ThemeTextView themeTextView, ThemeTextView themeTextView2, ThemeRelativeLayout themeRelativeLayout2, ThemeTextView themeTextView3, ThemeImageButton themeImageButton2, ProfileView profileView) {
        this.a = themeRelativeLayout;
        this.b = themeImageButton;
        this.c = themeTextView;
        this.d = themeTextView2;
        this.e = themeRelativeLayout2;
        this.f = themeTextView3;
        this.g = themeImageButton2;
        this.h = profileView;
    }

    public static C2487y7 a(View view) {
        int i = 2131361970;
        ThemeImageButton themeImageButtonA = H5.b.a(view, 2131361970);
        if (themeImageButtonA != null) {
            i = 2131362944;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131362944);
            if (themeTextViewA != null) {
                i = 2131363008;
                ThemeTextView themeTextViewA2 = H5.b.a(view, 2131363008);
                if (themeTextViewA2 != null) {
                    ThemeRelativeLayout themeRelativeLayout = (ThemeRelativeLayout) view;
                    i = 2131365411;
                    ThemeTextView themeTextViewA3 = H5.b.a(view, 2131365411);
                    if (themeTextViewA3 != null) {
                        i = 2131365584;
                        ThemeImageButton themeImageButtonA2 = H5.b.a(view, 2131365584);
                        if (themeImageButtonA2 != null) {
                            i = 2131365925;
                            ProfileView profileViewA = H5.b.a(view, 2131365925);
                            if (profileViewA != null) {
                                return new C2487y7(themeRelativeLayout, themeImageButtonA, themeTextViewA, themeTextViewA2, themeRelativeLayout, themeTextViewA3, themeImageButtonA2, profileViewA);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2487y7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560024, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeRelativeLayout getRoot() {
        return this.a;
    }
}
