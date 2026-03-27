package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: MyPlusFriendsManageListItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ta implements H5.a {
    public final RelativeLayout a;
    public final ImageView b;
    public final ImageView c;
    public final ThemeTextView d;
    public final ProfileView e;
    public final FrameLayout f;
    public final RelativeLayout g;
    public final ThemeTextView h;
    public final ThemeTextView i;
    public final TextView j;
    public final ThemeTextView k;
    public final View l;
    public final View m;

    public Ta(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, ThemeTextView themeTextView, ProfileView profileView, FrameLayout frameLayout, RelativeLayout relativeLayout2, ThemeTextView themeTextView2, ThemeTextView themeTextView3, TextView textView, ThemeTextView themeTextView4, View view, View view2) {
        this.a = relativeLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = themeTextView;
        this.e = profileView;
        this.f = frameLayout;
        this.g = relativeLayout2;
        this.h = themeTextView2;
        this.i = themeTextView3;
        this.j = textView;
        this.k = themeTextView4;
        this.l = view;
        this.m = view2;
    }

    public static Ta a(View view) {
        int i = 2131364574;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364574);
        if (imageView != null) {
            i = 2131365449;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131365449);
            if (imageView2 != null) {
                i = 2131365861;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131365861);
                if (themeTextViewA != null) {
                    i = 2131365925;
                    ProfileView profileViewA = H5.b.a(view, 2131365925);
                    if (profileViewA != null) {
                        i = 2131365992;
                        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365992);
                        if (frameLayout != null) {
                            i = 2131366259;
                            RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131366259);
                            if (relativeLayout != null) {
                                i = 2131366262;
                                ThemeTextView themeTextViewA2 = H5.b.a(view, 2131366262);
                                if (themeTextViewA2 != null) {
                                    i = 2131367318;
                                    ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367318);
                                    if (themeTextViewA3 != null) {
                                        i = 2131367319;
                                        TextView textView = (TextView) H5.b.a(view, 2131367319);
                                        if (textView != null) {
                                            i = 2131367649;
                                            ThemeTextView themeTextViewA4 = H5.b.a(view, 2131367649);
                                            if (themeTextViewA4 != null) {
                                                i = 2131367652;
                                                View viewA = H5.b.a(view, 2131367652);
                                                if (viewA != null) {
                                                    i = 2131367653;
                                                    View viewA2 = H5.b.a(view, 2131367653);
                                                    if (viewA2 != null) {
                                                        return new Ta((RelativeLayout) view, imageView, imageView2, themeTextViewA, profileViewA, frameLayout, relativeLayout, themeTextViewA2, themeTextViewA3, textView, themeTextViewA4, viewA, viewA2);
                                                    }
                                                }
                                            }
                                        }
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
    public RelativeLayout getRoot() {
        return this.a;
    }
}
