package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.t6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendsUpdatedFriendListItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2396t6 implements H5.a {
    public final ThemeLinearLayout a;
    public final ThemeTextView b;
    public final ImageView c;
    public final ProfileView d;
    public final FrameLayout e;

    public C2396t6(ThemeLinearLayout themeLinearLayout, ThemeTextView themeTextView, ImageView imageView, ProfileView profileView, FrameLayout frameLayout) {
        this.a = themeLinearLayout;
        this.b = themeTextView;
        this.c = imageView;
        this.d = profileView;
        this.e = frameLayout;
    }

    public static C2396t6 a(View view) {
        int i = 2131365411;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131365411);
        if (themeTextViewA != null) {
            i = 2131365449;
            ImageView imageView = (ImageView) H5.b.a(view, 2131365449);
            if (imageView != null) {
                i = 2131365925;
                ProfileView profileViewA = H5.b.a(view, 2131365925);
                if (profileViewA != null) {
                    i = 2131365992;
                    FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365992);
                    if (frameLayout != null) {
                        return new C2396t6((ThemeLinearLayout) view, themeTextViewA, imageView, profileViewA, frameLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2396t6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559610, viewGroup, false);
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
