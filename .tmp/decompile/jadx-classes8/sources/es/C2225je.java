package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.profile.ui.home.editor.view.ProfileEditorOptionMenu;

/* JADX INFO: renamed from: es.je, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileEditCongratsEditViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2225je implements H5.a {
    public final ConstraintLayout a;
    public final ProfileEditorOptionMenu b;
    public final ProfileEditorOptionMenu c;
    public final ProfileEditorOptionMenu d;
    public final RecyclerView e;
    public final FrameLayout f;
    public final LinearLayout g;
    public final RecyclerView h;
    public final RecyclerView i;
    public final View j;
    public final ImageView k;
    public final X8 l;
    public final C2254l7 m;
    public final ConstraintLayout n;
    public final TextView o;

    public C2225je(ConstraintLayout constraintLayout, ProfileEditorOptionMenu profileEditorOptionMenu, ProfileEditorOptionMenu profileEditorOptionMenu2, ProfileEditorOptionMenu profileEditorOptionMenu3, RecyclerView recyclerView, FrameLayout frameLayout, LinearLayout linearLayout, RecyclerView recyclerView2, RecyclerView recyclerView3, View view, ImageView imageView, X8 x8, C2254l7 c2254l7, ConstraintLayout constraintLayout2, TextView textView) {
        this.a = constraintLayout;
        this.b = profileEditorOptionMenu;
        this.c = profileEditorOptionMenu2;
        this.d = profileEditorOptionMenu3;
        this.e = recyclerView;
        this.f = frameLayout;
        this.g = linearLayout;
        this.h = recyclerView2;
        this.i = recyclerView3;
        this.j = view;
        this.k = imageView;
        this.l = x8;
        this.m = c2254l7;
        this.n = constraintLayout2;
        this.o = textView;
    }

    public static C2225je a(View view) {
        int i = 2131362391;
        ProfileEditorOptionMenu profileEditorOptionMenuA = H5.b.a(view, 2131362391);
        if (profileEditorOptionMenuA != null) {
            i = 2131362407;
            ProfileEditorOptionMenu profileEditorOptionMenuA2 = H5.b.a(view, 2131362407);
            if (profileEditorOptionMenuA2 != null) {
                i = 2131362421;
                ProfileEditorOptionMenu profileEditorOptionMenuA3 = H5.b.a(view, 2131362421);
                if (profileEditorOptionMenuA3 != null) {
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
                                        View viewA = H5.b.a(view, 2131364084);
                                        if (viewA != null) {
                                            i = 2131365936;
                                            ImageView imageView = (ImageView) H5.b.a(view, 2131365936);
                                            if (imageView != null) {
                                                i = 2131366127;
                                                View viewA2 = H5.b.a(view, 2131366127);
                                                if (viewA2 != null) {
                                                    X8 x8A = X8.a(viewA2);
                                                    i = 2131366733;
                                                    View viewA3 = H5.b.a(view, 2131366733);
                                                    if (viewA3 != null) {
                                                        C2254l7 c2254l7A = C2254l7.a(viewA3);
                                                        i = 2131366740;
                                                        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131366740);
                                                        if (constraintLayoutA != null) {
                                                            i = 2131367554;
                                                            TextView textView = (TextView) H5.b.a(view, 2131367554);
                                                            if (textView != null) {
                                                                return new C2225je((ConstraintLayout) view, profileEditorOptionMenuA, profileEditorOptionMenuA2, profileEditorOptionMenuA3, recyclerViewA, frameLayout, linearLayout, recyclerViewA2, recyclerViewA3, viewA, imageView, x8A, c2254l7A, constraintLayoutA, textView);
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
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
