package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: FriendPickerItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Y5 implements H5.a {
    public final ThemeLinearLayout a;
    public final RadioButton b;
    public final ThemeConstraintLayout c;
    public final ThemeTextView d;
    public final ImageView e;
    public final ProfileView f;

    public Y5(ThemeLinearLayout themeLinearLayout, RadioButton radioButton, ThemeConstraintLayout themeConstraintLayout, ThemeTextView themeTextView, ImageView imageView, ProfileView profileView) {
        this.a = themeLinearLayout;
        this.b = radioButton;
        this.c = themeConstraintLayout;
        this.d = themeTextView;
        this.e = imageView;
        this.f = profileView;
    }

    public static Y5 a(View view) {
        int i = 2131362680;
        RadioButton radioButton = (RadioButton) H5.b.a(view, 2131362680);
        if (radioButton != null) {
            i = 2131363139;
            ThemeConstraintLayout themeConstraintLayoutA = H5.b.a(view, 2131363139);
            if (themeConstraintLayoutA != null) {
                i = 2131365416;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131365416);
                if (themeTextViewA != null) {
                    i = 2131365590;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131365590);
                    if (imageView != null) {
                        i = 2131366028;
                        ProfileView profileViewA = H5.b.a(view, 2131366028);
                        if (profileViewA != null) {
                            return new Y5((ThemeLinearLayout) view, radioButton, themeConstraintLayoutA, themeTextViewA, imageView, profileViewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Y5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559583, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeLinearLayout getRoot() {
        return this.a;
    }
}
