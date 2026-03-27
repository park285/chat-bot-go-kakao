package es;

import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.kakao.talk.core.ui.widget.TdCircleProgressIndicator;
import com.kakao.talk.profile.ui.home.viewer.view.ProfileHomeRootLayout;
import com.kakao.talk.profile.ui.view.EmojiAnimationLayout;

/* JADX INFO: compiled from: FragmentProfileBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class J4 implements H5.a {
    public final ProfileHomeRootLayout a;
    public final View b;
    public final Guideline c;
    public final ViewStub d;
    public final EmojiAnimationLayout e;
    public final ConstraintLayout f;
    public final ImageView g;
    public final TextView h;
    public final Z8 i;
    public final C2058a9 j;
    public final TdCircleProgressIndicator k;
    public final FrameLayout l;
    public final ViewStub m;

    public J4(ProfileHomeRootLayout profileHomeRootLayout, View view, Guideline guideline, ViewStub viewStub, EmojiAnimationLayout emojiAnimationLayout, ConstraintLayout constraintLayout, ImageView imageView, TextView textView, Z8 z8, C2058a9 c2058a9, TdCircleProgressIndicator tdCircleProgressIndicator, FrameLayout frameLayout, ViewStub viewStub2) {
        this.a = profileHomeRootLayout;
        this.b = view;
        this.c = guideline;
        this.d = viewStub;
        this.e = emojiAnimationLayout;
        this.f = constraintLayout;
        this.g = imageView;
        this.h = textView;
        this.i = z8;
        this.j = c2058a9;
        this.k = tdCircleProgressIndicator;
        this.l = frameLayout;
        this.m = viewStub2;
    }

    public static J4 a(View view) {
        int i = 2131362072;
        View viewA = H5.b.a(view, 2131362072);
        if (viewA != null) {
            i = 2131362310;
            Guideline guidelineA = H5.b.a(view, 2131362310);
            if (guidelineA != null) {
                i = 2131363392;
                ViewStub viewStub = (ViewStub) H5.b.a(view, 2131363392);
                if (viewStub != null) {
                    i = 2131363990;
                    EmojiAnimationLayout emojiAnimationLayoutA = H5.b.a(view, 2131363990);
                    if (emojiAnimationLayoutA != null) {
                        i = 2131365135;
                        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131365135);
                        if (constraintLayoutA != null) {
                            i = 2131365136;
                            ImageView imageView = (ImageView) H5.b.a(view, 2131365136);
                            if (imageView != null) {
                                i = 2131365137;
                                TextView textView = (TextView) H5.b.a(view, 2131365137);
                                if (textView != null) {
                                    i = 2131365993;
                                    View viewA2 = H5.b.a(view, 2131365993);
                                    if (viewA2 != null) {
                                        Z8 z8A = Z8.a(viewA2);
                                        i = 2131365994;
                                        View viewA3 = H5.b.a(view, 2131365994);
                                        if (viewA3 != null) {
                                            C2058a9 c2058a9A = C2058a9.a(viewA3);
                                            i = 2131366018;
                                            TdCircleProgressIndicator tdCircleProgressIndicator = (TdCircleProgressIndicator) H5.b.a(view, 2131366018);
                                            if (tdCircleProgressIndicator != null) {
                                                i = 2131366019;
                                                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131366019);
                                                if (frameLayout != null) {
                                                    i = 2131366778;
                                                    ViewStub viewStub2 = (ViewStub) H5.b.a(view, 2131366778);
                                                    if (viewStub2 != null) {
                                                        return new J4((ProfileHomeRootLayout) view, viewA, guidelineA, viewStub, emojiAnimationLayoutA, constraintLayoutA, imageView, textView, z8A, c2058a9A, tdCircleProgressIndicator, frameLayout, viewStub2);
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
    public ProfileHomeRootLayout getRoot() {
        return this.a;
    }
}
