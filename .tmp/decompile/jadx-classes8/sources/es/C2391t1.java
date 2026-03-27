package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.profile.ui.view.ProfileBottomMenuBar;
import com.kakao.talk.profile.ui.view.ProfileTopMenuBar;
import com.kakao.talk.profile.ui.view.PullDownDismissLayout;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatProfileFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2391t1 implements H5.a {
    public final PullDownDismissLayout a;
    public final ProfileBottomMenuBar b;
    public final View c;
    public final AppCompatImageButton d;
    public final ConstraintLayout e;
    public final AppCompatTextView f;
    public final AppCompatTextView g;
    public final View h;
    public final ImageView i;
    public final ProfileView j;
    public final ProfileView k;
    public final ProfileView l;
    public final ProfileView m;
    public final LinearLayout n;
    public final FrameLayout o;
    public final ProfileTopMenuBar p;

    public C2391t1(PullDownDismissLayout pullDownDismissLayout, ProfileBottomMenuBar profileBottomMenuBar, View view, AppCompatImageButton appCompatImageButton, ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, View view2, ImageView imageView, ProfileView profileView, ProfileView profileView2, ProfileView profileView3, ProfileView profileView4, LinearLayout linearLayout, FrameLayout frameLayout, ProfileTopMenuBar profileTopMenuBar) {
        this.a = pullDownDismissLayout;
        this.b = profileBottomMenuBar;
        this.c = view;
        this.d = appCompatImageButton;
        this.e = constraintLayout;
        this.f = appCompatTextView;
        this.g = appCompatTextView2;
        this.h = view2;
        this.i = imageView;
        this.j = profileView;
        this.k = profileView2;
        this.l = profileView3;
        this.m = profileView4;
        this.n = linearLayout;
        this.o = frameLayout;
        this.p = profileTopMenuBar;
    }

    public static C2391t1 a(View view) {
        int i = 2131362314;
        ProfileBottomMenuBar profileBottomMenuBarA = H5.b.a(view, 2131362314);
        if (profileBottomMenuBarA != null) {
            i = 2131362316;
            View viewA = H5.b.a(view, 2131362316);
            if (viewA != null) {
                i = 2131362856;
                AppCompatImageButton appCompatImageButtonA = H5.b.a(view, 2131362856);
                if (appCompatImageButtonA != null) {
                    i = 2131362995;
                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362995);
                    if (constraintLayoutA != null) {
                        i = 2131365239;
                        AppCompatTextView appCompatTextViewA = H5.b.a(view, 2131365239);
                        if (appCompatTextViewA != null) {
                            i = 2131365416;
                            AppCompatTextView appCompatTextViewA2 = H5.b.a(view, 2131365416);
                            if (appCompatTextViewA2 != null) {
                                i = 2131365934;
                                View viewA2 = H5.b.a(view, 2131365934);
                                if (viewA2 != null) {
                                    i = 2131365936;
                                    ImageView imageView = (ImageView) H5.b.a(view, 2131365936);
                                    if (imageView != null) {
                                        i = 2131365997;
                                        ProfileView profileViewA = H5.b.a(view, 2131365997);
                                        if (profileViewA != null) {
                                            i = 2131365998;
                                            ProfileView profileViewA2 = H5.b.a(view, 2131365998);
                                            if (profileViewA2 != null) {
                                                i = 2131365999;
                                                ProfileView profileViewA3 = H5.b.a(view, 2131365999);
                                                if (profileViewA3 != null) {
                                                    i = 2131366000;
                                                    ProfileView profileViewA4 = H5.b.a(view, 2131366000);
                                                    if (profileViewA4 != null) {
                                                        i = 2131366002;
                                                        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131366002);
                                                        if (linearLayout != null) {
                                                            i = 2131367224;
                                                            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131367224);
                                                            if (frameLayout != null) {
                                                                i = 2131367238;
                                                                ProfileTopMenuBar profileTopMenuBarA = H5.b.a(view, 2131367238);
                                                                if (profileTopMenuBarA != null) {
                                                                    return new C2391t1((PullDownDismissLayout) view, profileBottomMenuBarA, viewA, appCompatImageButtonA, constraintLayoutA, appCompatTextViewA, appCompatTextViewA2, viewA2, imageView, profileViewA, profileViewA2, profileViewA3, profileViewA4, linearLayout, frameLayout, profileTopMenuBarA);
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

    public static C2391t1 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2391t1 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558830, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PullDownDismissLayout getRoot() {
        return this.a;
    }
}
