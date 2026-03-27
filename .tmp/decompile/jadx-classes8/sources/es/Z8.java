package es;

import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import com.kakao.talk.core.ui.widget.TdAppBar;
import com.kakao.talk.core.ui.widget.TdLinearProgressIndicator;
import com.kakao.talk.core.ui.widget.TdSwipeRefreshLayout;
import com.kakao.talk.profile.ui.home.viewer.view.SquircleFrameLayout;
import com.kakao.talk.profile.ui.view.CustomAlignImageView;
import com.kakao.talk.profile.ui.view.EmojiAnimationLayout;
import com.kakao.talk.profile.ui.view.ProfileDecorationView;
import com.kakao.talk.profile.ui.view.ProfileNoticeView;
import eightbitlab.com.blurview.BlurTarget;

/* JADX INFO: compiled from: LayoutProfileHomeBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Z8 implements H5.a {
    public final TextView A;
    public final TdLinearProgressIndicator B;
    public final ImageView C;
    public final ImageView D;
    public final ImageView E;
    public final TdSwipeRefreshLayout F;
    public final Guideline G;
    public final ImageView H;
    public final SquircleFrameLayout I;
    public final ViewStub J;
    public final SquircleImageView K;
    public final ImageView L;
    public final RecyclerView M;
    public final TextView N;
    public final ConstraintLayout O;
    public final ImageView P;
    public final ImageView Q;
    public final C2203i9 R;
    public final ProfileNoticeView S;
    public final TdSwipeRefreshLayout a;
    public final FrameLayout b;
    public final ImageView c;
    public final AppBarLayout d;
    public final EmojiAnimationLayout e;
    public final ImageView f;
    public final ImageView g;
    public final FrameLayout h;
    public final ViewStub i;
    public final CustomAlignImageView j;
    public final BlurTarget k;
    public final TdAppBar l;
    public final CollapsingToolbarLayout m;
    public final CoordinatorLayout n;
    public final ProfileDecorationView o;
    public final Se p;
    public final ProfileNoticeView q;
    public final SquircleImageView r;
    public final EmojiAnimationLayout s;
    public final ImageView t;
    public final AppCompatImageView u;
    public final Ve v;
    public final FrameLayout w;
    public final AppCompatImageView x;
    public final ImageView y;
    public final ProfileNoticeView z;

    public Z8(TdSwipeRefreshLayout tdSwipeRefreshLayout, FrameLayout frameLayout, ImageView imageView, AppBarLayout appBarLayout, EmojiAnimationLayout emojiAnimationLayout, ImageView imageView2, ImageView imageView3, FrameLayout frameLayout2, ViewStub viewStub, CustomAlignImageView customAlignImageView, BlurTarget blurTarget, TdAppBar tdAppBar, CollapsingToolbarLayout collapsingToolbarLayout, CoordinatorLayout coordinatorLayout, ProfileDecorationView profileDecorationView, Se se, ProfileNoticeView profileNoticeView, SquircleImageView squircleImageView, EmojiAnimationLayout emojiAnimationLayout2, ImageView imageView4, AppCompatImageView appCompatImageView, Ve ve, FrameLayout frameLayout3, AppCompatImageView appCompatImageView2, ImageView imageView5, ProfileNoticeView profileNoticeView2, TextView textView, TdLinearProgressIndicator tdLinearProgressIndicator, ImageView imageView6, ImageView imageView7, ImageView imageView8, TdSwipeRefreshLayout tdSwipeRefreshLayout2, Guideline guideline, ImageView imageView9, SquircleFrameLayout squircleFrameLayout, ViewStub viewStub2, SquircleImageView squircleImageView2, ImageView imageView10, RecyclerView recyclerView, TextView textView2, ConstraintLayout constraintLayout, ImageView imageView11, ImageView imageView12, C2203i9 c2203i9, ProfileNoticeView profileNoticeView3) {
        this.a = tdSwipeRefreshLayout;
        this.b = frameLayout;
        this.c = imageView;
        this.d = appBarLayout;
        this.e = emojiAnimationLayout;
        this.f = imageView2;
        this.g = imageView3;
        this.h = frameLayout2;
        this.i = viewStub;
        this.j = customAlignImageView;
        this.k = blurTarget;
        this.l = tdAppBar;
        this.m = collapsingToolbarLayout;
        this.n = coordinatorLayout;
        this.o = profileDecorationView;
        this.p = se;
        this.q = profileNoticeView;
        this.r = squircleImageView;
        this.s = emojiAnimationLayout2;
        this.t = imageView4;
        this.u = appCompatImageView;
        this.v = ve;
        this.w = frameLayout3;
        this.x = appCompatImageView2;
        this.y = imageView5;
        this.z = profileNoticeView2;
        this.A = textView;
        this.B = tdLinearProgressIndicator;
        this.C = imageView6;
        this.D = imageView7;
        this.E = imageView8;
        this.F = tdSwipeRefreshLayout2;
        this.G = guideline;
        this.H = imageView9;
        this.I = squircleFrameLayout;
        this.J = viewStub2;
        this.K = squircleImageView2;
        this.L = imageView10;
        this.M = recyclerView;
        this.N = textView2;
        this.O = constraintLayout;
        this.P = imageView11;
        this.Q = imageView12;
        this.R = c2203i9;
        this.S = profileNoticeView3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Z8 a(View view) {
        int i = 2131362080;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362080);
        if (frameLayout != null) {
            i = 2131362081;
            ImageView imageView = (ImageView) H5.b.a(view, 2131362081);
            if (imageView != null) {
                i = 2131362088;
                AppBarLayout appBarLayoutA = H5.b.a(view, 2131362088);
                if (appBarLayoutA != null) {
                    i = 2131362147;
                    EmojiAnimationLayout emojiAnimationLayoutA = H5.b.a(view, 2131362147);
                    if (emojiAnimationLayoutA != null) {
                        i = 2131362148;
                        ImageView imageView2 = (ImageView) H5.b.a(view, 2131362148);
                        if (imageView2 != null) {
                            i = 2131362153;
                            ImageView imageView3 = (ImageView) H5.b.a(view, 2131362153);
                            if (imageView3 != null) {
                                i = 2131362156;
                                FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131362156);
                                if (frameLayout2 != null) {
                                    i = 2131362157;
                                    ViewStub viewStub = (ViewStub) H5.b.a(view, 2131362157);
                                    if (viewStub != null) {
                                        i = 2131362212;
                                        CustomAlignImageView customAlignImageViewA = H5.b.a(view, 2131362212);
                                        if (customAlignImageViewA != null) {
                                            i = 2131362258;
                                            BlurTarget blurTargetA = H5.b.a(view, 2131362258);
                                            if (blurTargetA != null) {
                                                i = 2131362874;
                                                TdAppBar tdAppBar = (TdAppBar) H5.b.a(view, 2131362874);
                                                if (tdAppBar != null) {
                                                    i = 2131362878;
                                                    CollapsingToolbarLayout collapsingToolbarLayoutA = H5.b.a(view, 2131362878);
                                                    if (collapsingToolbarLayoutA != null) {
                                                        i = 2131363019;
                                                        CoordinatorLayout coordinatorLayoutA = H5.b.a(view, 2131363019);
                                                        if (coordinatorLayoutA != null) {
                                                            i = 2131363160;
                                                            ProfileDecorationView profileDecorationViewA = H5.b.a(view, 2131363160);
                                                            if (profileDecorationViewA != null) {
                                                                i = 2131363584;
                                                                View viewA = H5.b.a(view, 2131363584);
                                                                if (viewA != null) {
                                                                    Se seA = Se.a(viewA);
                                                                    i = 2131363608;
                                                                    ProfileNoticeView profileNoticeViewA = H5.b.a(view, 2131363608);
                                                                    if (profileNoticeViewA != null) {
                                                                        i = 2131363609;
                                                                        SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131363609);
                                                                        if (squircleImageView != null) {
                                                                            i = 2131363947;
                                                                            EmojiAnimationLayout emojiAnimationLayoutA2 = H5.b.a(view, 2131363947);
                                                                            if (emojiAnimationLayoutA2 != null) {
                                                                                i = 2131364333;
                                                                                ImageView imageView4 = (ImageView) H5.b.a(view, 2131364333);
                                                                                if (imageView4 != null) {
                                                                                    i = 2131364406;
                                                                                    AppCompatImageView appCompatImageViewA = H5.b.a(view, 2131364406);
                                                                                    if (appCompatImageViewA != null) {
                                                                                        i = 2131365175;
                                                                                        View viewA2 = H5.b.a(view, 2131365175);
                                                                                        if (viewA2 != null) {
                                                                                            Ve veA = Ve.a(viewA2);
                                                                                            i = 2131365176;
                                                                                            FrameLayout frameLayout3 = (FrameLayout) H5.b.a(view, 2131365176);
                                                                                            if (frameLayout3 != null) {
                                                                                                i = 2131365222;
                                                                                                AppCompatImageView appCompatImageViewA2 = H5.b.a(view, 2131365222);
                                                                                                if (appCompatImageViewA2 != null) {
                                                                                                    i = 2131365251;
                                                                                                    ImageView imageView5 = (ImageView) H5.b.a(view, 2131365251);
                                                                                                    if (imageView5 != null) {
                                                                                                        i = 2131365252;
                                                                                                        ProfileNoticeView profileNoticeViewA2 = H5.b.a(view, 2131365252);
                                                                                                        if (profileNoticeViewA2 != null) {
                                                                                                            i = 2131365561;
                                                                                                            TextView textView = (TextView) H5.b.a(view, 2131365561);
                                                                                                            if (textView != null) {
                                                                                                                i = 2131365896;
                                                                                                                TdLinearProgressIndicator tdLinearProgressIndicator = (TdLinearProgressIndicator) H5.b.a(view, 2131365896);
                                                                                                                if (tdLinearProgressIndicator != null) {
                                                                                                                    i = 2131365932;
                                                                                                                    ImageView imageView6 = (ImageView) H5.b.a(view, 2131365932);
                                                                                                                    if (imageView6 != null) {
                                                                                                                        i = 2131365933;
                                                                                                                        ImageView imageView7 = (ImageView) H5.b.a(view, 2131365933);
                                                                                                                        if (imageView7 != null) {
                                                                                                                            i = 2131365935;
                                                                                                                            ImageView imageView8 = (ImageView) H5.b.a(view, 2131365935);
                                                                                                                            if (imageView8 != null) {
                                                                                                                                TdSwipeRefreshLayout tdSwipeRefreshLayout = (TdSwipeRefreshLayout) view;
                                                                                                                                i = 2131366004;
                                                                                                                                Guideline guidelineA = H5.b.a(view, 2131366004);
                                                                                                                                if (guidelineA != null) {
                                                                                                                                    i = 2131366014;
                                                                                                                                    ImageView imageView9 = (ImageView) H5.b.a(view, 2131366014);
                                                                                                                                    if (imageView9 != null) {
                                                                                                                                        i = 2131366026;
                                                                                                                                        SquircleFrameLayout squircleFrameLayoutA = H5.b.a(view, 2131366026);
                                                                                                                                        if (squircleFrameLayoutA != null) {
                                                                                                                                            i = 2131366027;
                                                                                                                                            ViewStub viewStub2 = (ViewStub) H5.b.a(view, 2131366027);
                                                                                                                                            if (viewStub2 != null) {
                                                                                                                                                i = 2131366028;
                                                                                                                                                SquircleImageView squircleImageView2 = (SquircleImageView) H5.b.a(view, 2131366028);
                                                                                                                                                if (squircleImageView2 != null) {
                                                                                                                                                    i = 2131366058;
                                                                                                                                                    ImageView imageView10 = (ImageView) H5.b.a(view, 2131366058);
                                                                                                                                                    if (imageView10 != null) {
                                                                                                                                                        i = 2131366152;
                                                                                                                                                        RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
                                                                                                                                                        if (recyclerViewA != null) {
                                                                                                                                                            i = 2131366723;
                                                                                                                                                            TextView textView2 = (TextView) H5.b.a(view, 2131366723);
                                                                                                                                                            if (textView2 != null) {
                                                                                                                                                                i = 2131366724;
                                                                                                                                                                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131366724);
                                                                                                                                                                if (constraintLayoutA != null) {
                                                                                                                                                                    i = 2131366728;
                                                                                                                                                                    ImageView imageView11 = (ImageView) H5.b.a(view, 2131366728);
                                                                                                                                                                    if (imageView11 != null) {
                                                                                                                                                                        i = 2131366729;
                                                                                                                                                                        ImageView imageView12 = (ImageView) H5.b.a(view, 2131366729);
                                                                                                                                                                        if (imageView12 != null) {
                                                                                                                                                                            i = 2131366855;
                                                                                                                                                                            View viewA3 = H5.b.a(view, 2131366855);
                                                                                                                                                                            if (viewA3 != null) {
                                                                                                                                                                                C2203i9 c2203i9A = C2203i9.a(viewA3);
                                                                                                                                                                                i = 2131367631;
                                                                                                                                                                                ProfileNoticeView profileNoticeViewA3 = H5.b.a(view, 2131367631);
                                                                                                                                                                                if (profileNoticeViewA3 != null) {
                                                                                                                                                                                    return new Z8(tdSwipeRefreshLayout, frameLayout, imageView, appBarLayoutA, emojiAnimationLayoutA, imageView2, imageView3, frameLayout2, viewStub, customAlignImageViewA, blurTargetA, tdAppBar, collapsingToolbarLayoutA, coordinatorLayoutA, profileDecorationViewA, seA, profileNoticeViewA, squircleImageView, emojiAnimationLayoutA2, imageView4, appCompatImageViewA, veA, frameLayout3, appCompatImageViewA2, imageView5, profileNoticeViewA2, textView, tdLinearProgressIndicator, imageView6, imageView7, imageView8, tdSwipeRefreshLayout, guidelineA, imageView9, squircleFrameLayoutA, viewStub2, squircleImageView2, imageView10, recyclerViewA, textView2, constraintLayoutA, imageView11, imageView12, c2203i9A, profileNoticeViewA3);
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
    public TdSwipeRefreshLayout getRoot() {
        return this.a;
    }
}
