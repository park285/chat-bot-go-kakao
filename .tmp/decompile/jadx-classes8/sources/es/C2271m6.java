package es;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.ProfileView;
import com.kakao.talk.widget.WrapWidthTextView;

/* JADX INFO: renamed from: es.m6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendsListMeItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2271m6 implements H5.a {
    public final ThemeConstraintLayout a;
    public final Barrier b;
    public final ConstraintLayout c;
    public final ViewStub d;
    public final ViewStub e;
    public final WrapWidthTextView f;
    public final ThemeTextView g;
    public final ImageView h;
    public final ProfileView i;

    public C2271m6(ThemeConstraintLayout themeConstraintLayout, Barrier barrier, ConstraintLayout constraintLayout, ViewStub viewStub, ViewStub viewStub2, WrapWidthTextView wrapWidthTextView, ThemeTextView themeTextView, ImageView imageView, ProfileView profileView) {
        this.a = themeConstraintLayout;
        this.b = barrier;
        this.c = constraintLayout;
        this.d = viewStub;
        this.e = viewStub2;
        this.f = wrapWidthTextView;
        this.g = themeTextView;
        this.h = imageView;
        this.i = profileView;
    }

    public static C2271m6 a(View view) {
        int i = 2131362187;
        Barrier barrierA = H5.b.a(view, 2131362187);
        if (barrierA != null) {
            i = 2131362963;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362963);
            if (constraintLayoutA != null) {
                i = 2131364891;
                ViewStub viewStub = (ViewStub) H5.b.a(view, 2131364891);
                if (viewStub != null) {
                    i = 2131364892;
                    ViewStub viewStub2 = (ViewStub) H5.b.a(view, 2131364892);
                    if (viewStub2 != null) {
                        i = 2131365277;
                        WrapWidthTextView wrapWidthTextViewA = H5.b.a(view, 2131365277);
                        if (wrapWidthTextViewA != null) {
                            i = 2131365411;
                            ThemeTextView themeTextViewA = H5.b.a(view, 2131365411);
                            if (themeTextViewA != null) {
                                i = 2131365449;
                                ImageView imageView = (ImageView) H5.b.a(view, 2131365449);
                                if (imageView != null) {
                                    i = 2131365925;
                                    ProfileView profileViewA = H5.b.a(view, 2131365925);
                                    if (profileViewA != null) {
                                        return new C2271m6((ThemeConstraintLayout) view, barrierA, constraintLayoutA, viewStub, viewStub2, wrapWidthTextViewA, themeTextViewA, imageView, profileViewA);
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
    public ThemeConstraintLayout getRoot() {
        return this.a;
    }
}
