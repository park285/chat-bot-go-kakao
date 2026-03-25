package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.core.ui.widget.MaxSizeConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.util.view.FontSizeAdjustableThemeTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.d2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomPlusFriendContactPopupBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2106d2 implements H5.a {
    public final MaxSizeConstraintLayout a;
    public final ThemeTextView b;
    public final FontSizeAdjustableThemeTextView c;
    public final MaxSizeConstraintLayout d;
    public final FontSizeAdjustableThemeTextView e;
    public final ProfileView f;
    public final FontSizeAdjustableThemeTextView g;

    public C2106d2(MaxSizeConstraintLayout maxSizeConstraintLayout, ThemeTextView themeTextView, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView, MaxSizeConstraintLayout maxSizeConstraintLayout2, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView2, ProfileView profileView, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView3) {
        this.a = maxSizeConstraintLayout;
        this.b = themeTextView;
        this.c = fontSizeAdjustableThemeTextView;
        this.d = maxSizeConstraintLayout2;
        this.e = fontSizeAdjustableThemeTextView2;
        this.f = profileView;
        this.g = fontSizeAdjustableThemeTextView3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C2106d2 a(View view) {
        int i = 2131362396;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131362396);
        if (themeTextViewA != null) {
            i = 2131362946;
            FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA = H5.b.a(view, 2131362946);
            if (fontSizeAdjustableThemeTextViewA != null) {
                MaxSizeConstraintLayout maxSizeConstraintLayout = (MaxSizeConstraintLayout) view;
                i = 2131365411;
                FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA2 = H5.b.a(view, 2131365411);
                if (fontSizeAdjustableThemeTextViewA2 != null) {
                    i = 2131365925;
                    ProfileView profileViewA = H5.b.a(view, 2131365925);
                    if (profileViewA != null) {
                        i = 2131366161;
                        FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA3 = H5.b.a(view, 2131366161);
                        if (fontSizeAdjustableThemeTextViewA3 != null) {
                            return new C2106d2(maxSizeConstraintLayout, themeTextViewA, fontSizeAdjustableThemeTextViewA, maxSizeConstraintLayout, fontSizeAdjustableThemeTextViewA2, profileViewA, fontSizeAdjustableThemeTextViewA3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2106d2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559162, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MaxSizeConstraintLayout getRoot() {
        return this.a;
    }
}
