package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kakao.adfit.ads.focus.FocusAdIconView;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import com.kakao.talk.theme.widget.ThemeFrameLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.r6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendsUpdatedFriendListAdItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2360r6 implements H5.a {
    public final FocusAdIconView a;
    public final ThemeFrameLayout b;
    public final ThemeImageView c;
    public final ThemeTextView d;
    public final ImageView e;
    public final SquircleImageView f;
    public final FrameLayout g;

    public C2360r6(FocusAdIconView focusAdIconView, ThemeFrameLayout themeFrameLayout, ThemeImageView themeImageView, ThemeTextView themeTextView, ImageView imageView, SquircleImageView squircleImageView, FrameLayout frameLayout) {
        this.a = focusAdIconView;
        this.b = themeFrameLayout;
        this.c = themeImageView;
        this.d = themeTextView;
        this.e = imageView;
        this.f = squircleImageView;
        this.g = frameLayout;
    }

    public static C2360r6 a(View view) {
        int i = 2131361955;
        ThemeFrameLayout themeFrameLayoutA = H5.b.a(view, 2131361955);
        if (themeFrameLayoutA != null) {
            i = 2131361956;
            ThemeImageView themeImageViewA = H5.b.a(view, 2131361956);
            if (themeImageViewA != null) {
                i = 2131365411;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131365411);
                if (themeTextViewA != null) {
                    i = 2131365449;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131365449);
                    if (imageView != null) {
                        i = 2131365925;
                        SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131365925);
                        if (squircleImageView != null) {
                            i = 2131365992;
                            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365992);
                            if (frameLayout != null) {
                                return new C2360r6((FocusAdIconView) view, themeFrameLayoutA, themeImageViewA, themeTextViewA, imageView, squircleImageView, frameLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2360r6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559609, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FocusAdIconView getRoot() {
        return this.a;
    }
}
