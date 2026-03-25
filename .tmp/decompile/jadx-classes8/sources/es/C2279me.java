package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.profile.ui.home.editor.view.ProfileEditorOptionMenu;

/* JADX INFO: renamed from: es.me, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileEditEmpathyBarEditViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2279me implements H5.a {
    public final ConstraintLayout a;
    public final ProfileEditorOptionMenu b;
    public final ProfileEditorOptionMenu c;
    public final ProfileEditorOptionMenu d;
    public final ProfileEditorOptionMenu e;
    public final RecyclerView f;
    public final FrameLayout g;
    public final LinearLayout h;
    public final RecyclerView i;
    public final RecyclerView j;
    public final FrameLayout k;
    public final ImageView l;
    public final C2326p7 m;
    public final TextView n;

    public C2279me(ConstraintLayout constraintLayout, ProfileEditorOptionMenu profileEditorOptionMenu, ProfileEditorOptionMenu profileEditorOptionMenu2, ProfileEditorOptionMenu profileEditorOptionMenu3, ProfileEditorOptionMenu profileEditorOptionMenu4, RecyclerView recyclerView, FrameLayout frameLayout, LinearLayout linearLayout, RecyclerView recyclerView2, RecyclerView recyclerView3, FrameLayout frameLayout2, ImageView imageView, C2326p7 c2326p7, TextView textView) {
        this.a = constraintLayout;
        this.b = profileEditorOptionMenu;
        this.c = profileEditorOptionMenu2;
        this.d = profileEditorOptionMenu3;
        this.e = profileEditorOptionMenu4;
        this.f = recyclerView;
        this.g = frameLayout;
        this.h = linearLayout;
        this.i = recyclerView2;
        this.j = recyclerView3;
        this.k = frameLayout2;
        this.l = imageView;
        this.m = c2326p7;
        this.n = textView;
    }

    public static C2279me a(View view) {
        int i = 2131362391;
        ProfileEditorOptionMenu profileEditorOptionMenuA = H5.b.a(view, 2131362391);
        if (profileEditorOptionMenuA != null) {
            i = 2131362407;
            ProfileEditorOptionMenu profileEditorOptionMenuA2 = H5.b.a(view, 2131362407);
            if (profileEditorOptionMenuA2 != null) {
                i = 2131362421;
                ProfileEditorOptionMenu profileEditorOptionMenuA3 = H5.b.a(view, 2131362421);
                if (profileEditorOptionMenuA3 != null) {
                    i = 2131362487;
                    ProfileEditorOptionMenu profileEditorOptionMenuA4 = H5.b.a(view, 2131362487);
                    if (profileEditorOptionMenuA4 != null) {
                        i = 2131362881;
                        RecyclerView recyclerViewA = H5.b.a(view, 2131362881);
                        if (recyclerViewA != null) {
                            i = 2131363373;
                            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131363373);
                            if (frameLayout != null) {
                                i = 2131363382;
                                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363382);
                                if (linearLayout != null) {
                                    i = 2131363419;
                                    RecyclerView recyclerViewA2 = H5.b.a(view, 2131363419);
                                    if (recyclerViewA2 != null) {
                                        i = 2131363938;
                                        RecyclerView recyclerViewA3 = H5.b.a(view, 2131363938);
                                        if (recyclerViewA3 != null) {
                                            i = 2131364084;
                                            FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131364084);
                                            if (frameLayout2 != null) {
                                                i = 2131365936;
                                                ImageView imageView = (ImageView) H5.b.a(view, 2131365936);
                                                if (imageView != null) {
                                                    i = 2131366733;
                                                    View viewA = H5.b.a(view, 2131366733);
                                                    if (viewA != null) {
                                                        C2326p7 c2326p7A = C2326p7.a(viewA);
                                                        i = 2131367554;
                                                        TextView textView = (TextView) H5.b.a(view, 2131367554);
                                                        if (textView != null) {
                                                            return new C2279me((ConstraintLayout) view, profileEditorOptionMenuA, profileEditorOptionMenuA2, profileEditorOptionMenuA3, profileEditorOptionMenuA4, recyclerViewA, frameLayout, linearLayout, recyclerViewA2, recyclerViewA3, frameLayout2, imageView, c2326p7A, textView);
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
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
