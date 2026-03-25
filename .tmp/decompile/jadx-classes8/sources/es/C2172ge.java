package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.profile.ui.home.editor.view.ProfileEditorOptionMenu;
import com.kakao.talk.profile.ui.view.StyledEditText;

/* JADX INFO: renamed from: es.ge, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileEditBannerEditViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2172ge implements H5.a {
    public final LinearLayout a;
    public final RecyclerView b;
    public final ImageView c;
    public final FrameLayout d;
    public final ProfileEditorOptionMenu e;
    public final ProfileEditorOptionMenu f;
    public final ProfileEditorOptionMenu g;
    public final ProfileEditorOptionMenu h;
    public final RecyclerView i;
    public final FrameLayout j;
    public final LinearLayout k;
    public final StyledEditText l;
    public final StyledEditText m;
    public final RecyclerView n;

    public C2172ge(LinearLayout linearLayout, RecyclerView recyclerView, ImageView imageView, FrameLayout frameLayout, ProfileEditorOptionMenu profileEditorOptionMenu, ProfileEditorOptionMenu profileEditorOptionMenu2, ProfileEditorOptionMenu profileEditorOptionMenu3, ProfileEditorOptionMenu profileEditorOptionMenu4, RecyclerView recyclerView2, FrameLayout frameLayout2, LinearLayout linearLayout2, StyledEditText styledEditText, StyledEditText styledEditText2, RecyclerView recyclerView3) {
        this.a = linearLayout;
        this.b = recyclerView;
        this.c = imageView;
        this.d = frameLayout;
        this.e = profileEditorOptionMenu;
        this.f = profileEditorOptionMenu2;
        this.g = profileEditorOptionMenu3;
        this.h = profileEditorOptionMenu4;
        this.i = recyclerView2;
        this.j = frameLayout2;
        this.k = linearLayout2;
        this.l = styledEditText;
        this.m = styledEditText2;
        this.n = recyclerView3;
    }

    public static C2172ge a(View view) {
        int i = 2131362152;
        RecyclerView recyclerViewA = H5.b.a(view, 2131362152);
        if (recyclerViewA != null) {
            i = 2131362173;
            ImageView imageView = (ImageView) H5.b.a(view, 2131362173);
            if (imageView != null) {
                i = 2131362179;
                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362179);
                if (frameLayout != null) {
                    i = 2131362373;
                    ProfileEditorOptionMenu profileEditorOptionMenuA = H5.b.a(view, 2131362373);
                    if (profileEditorOptionMenuA != null) {
                        i = 2131362391;
                        ProfileEditorOptionMenu profileEditorOptionMenuA2 = H5.b.a(view, 2131362391);
                        if (profileEditorOptionMenuA2 != null) {
                            i = 2131362421;
                            ProfileEditorOptionMenu profileEditorOptionMenuA3 = H5.b.a(view, 2131362421);
                            if (profileEditorOptionMenuA3 != null) {
                                i = 2131362487;
                                ProfileEditorOptionMenu profileEditorOptionMenuA4 = H5.b.a(view, 2131362487);
                                if (profileEditorOptionMenuA4 != null) {
                                    i = 2131362881;
                                    RecyclerView recyclerViewA2 = H5.b.a(view, 2131362881);
                                    if (recyclerViewA2 != null) {
                                        i = 2131363373;
                                        FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131363373);
                                        if (frameLayout2 != null) {
                                            i = 2131363382;
                                            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363382);
                                            if (linearLayout != null) {
                                                i = 2131363406;
                                                StyledEditText styledEditTextA = H5.b.a(view, 2131363406);
                                                if (styledEditTextA != null) {
                                                    i = 2131363407;
                                                    StyledEditText styledEditTextA2 = H5.b.a(view, 2131363407);
                                                    if (styledEditTextA2 != null) {
                                                        i = 2131363938;
                                                        RecyclerView recyclerViewA3 = H5.b.a(view, 2131363938);
                                                        if (recyclerViewA3 != null) {
                                                            return new C2172ge((LinearLayout) view, recyclerViewA, imageView, frameLayout, profileEditorOptionMenuA, profileEditorOptionMenuA2, profileEditorOptionMenuA3, profileEditorOptionMenuA4, recyclerViewA2, frameLayout2, linearLayout, styledEditTextA, styledEditTextA2, recyclerViewA3);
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
    public LinearLayout getRoot() {
        return this.a;
    }
}
