package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.theme.widget.ThemeRelativeLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.w9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemFriendPickerMultiProfileDesignateBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2453w9 implements H5.a {
    public final ThemeRelativeLayout a;
    public final FrameLayout b;
    public final ImageView c;
    public final TdCheckBox d;
    public final ProfileView e;
    public final LinearLayout f;
    public final ThemeTextView g;
    public final ThemeTextView h;
    public final ProfileView i;

    public C2453w9(ThemeRelativeLayout themeRelativeLayout, FrameLayout frameLayout, ImageView imageView, TdCheckBox tdCheckBox, ProfileView profileView, LinearLayout linearLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2, ProfileView profileView2) {
        this.a = themeRelativeLayout;
        this.b = frameLayout;
        this.c = imageView;
        this.d = tdCheckBox;
        this.e = profileView;
        this.f = linearLayout;
        this.g = themeTextView;
        this.h = themeTextView2;
        this.i = profileView2;
    }

    public static C2453w9 a(View view) {
        int i = 2131361921;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131361921);
        if (frameLayout != null) {
            i = 2131361970;
            ImageView imageView = (ImageView) H5.b.a(view, 2131361970);
            if (imageView != null) {
                i = 2131362680;
                TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362680);
                if (tdCheckBox != null) {
                    i = 2131363215;
                    ProfileView profileViewA = H5.b.a(view, 2131363215);
                    if (profileViewA != null) {
                        i = 2131363216;
                        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363216);
                        if (linearLayout != null) {
                            i = 2131363217;
                            ThemeTextView themeTextViewA = H5.b.a(view, 2131363217);
                            if (themeTextViewA != null) {
                                i = 2131365411;
                                ThemeTextView themeTextViewA2 = H5.b.a(view, 2131365411);
                                if (themeTextViewA2 != null) {
                                    i = 2131365925;
                                    ProfileView profileViewA2 = H5.b.a(view, 2131365925);
                                    if (profileViewA2 != null) {
                                        return new C2453w9((ThemeRelativeLayout) view, frameLayout, imageView, tdCheckBox, profileViewA, linearLayout, themeTextViewA, themeTextViewA2, profileViewA2);
                                    }
                                }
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
