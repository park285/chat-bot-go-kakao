package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.theme.widget.ThemeRelativeLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.ProfileView;
import com.kakao.talk.widget.WrapWidthTextView;

/* JADX INFO: renamed from: es.r9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LinkifyMemberItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2363r9 implements H5.a {
    public final ThemeRelativeLayout a;
    public final ImageView b;
    public final ThemeRelativeLayout c;
    public final WrapWidthTextView d;
    public final ThemeTextView e;
    public final LinearLayout f;
    public final ProfileView g;
    public final TdRoundButton h;

    public C2363r9(ThemeRelativeLayout themeRelativeLayout, ImageView imageView, ThemeRelativeLayout themeRelativeLayout2, WrapWidthTextView wrapWidthTextView, ThemeTextView themeTextView, LinearLayout linearLayout, ProfileView profileView, TdRoundButton tdRoundButton) {
        this.a = themeRelativeLayout;
        this.b = imageView;
        this.c = themeRelativeLayout2;
        this.d = wrapWidthTextView;
        this.e = themeTextView;
        this.f = linearLayout;
        this.g = profileView;
        this.h = tdRoundButton;
    }

    public static C2363r9 a(View view) {
        int i = 2131362230;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362230);
        if (imageView != null) {
            ThemeRelativeLayout themeRelativeLayout = (ThemeRelativeLayout) view;
            i = 2131365277;
            WrapWidthTextView wrapWidthTextViewA = H5.b.a(view, 2131365277);
            if (wrapWidthTextViewA != null) {
                i = 2131365411;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131365411);
                if (themeTextViewA != null) {
                    i = 2131365413;
                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365413);
                    if (linearLayout != null) {
                        i = 2131365925;
                        ProfileView profileViewA = H5.b.a(view, 2131365925);
                        if (profileViewA != null) {
                            i = 2131366408;
                            TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131366408);
                            if (tdRoundButton != null) {
                                return new C2363r9(themeRelativeLayout, imageView, themeRelativeLayout, wrapWidthTextViewA, themeTextViewA, linearLayout, profileViewA, tdRoundButton);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeRelativeLayout getRoot() {
        return this.a;
    }
}
