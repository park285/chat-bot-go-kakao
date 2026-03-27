package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.profile.ui.home.editor.view.ProfileEditorOptionMenu;

/* JADX INFO: renamed from: es.ke, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileEditContinuousReactionEditViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2243ke implements H5.a {
    public final ConstraintLayout a;
    public final C2272m7 b;
    public final ProfileEditorOptionMenu c;
    public final ProfileEditorOptionMenu d;
    public final RecyclerView e;
    public final FrameLayout f;
    public final LinearLayout g;
    public final RecyclerView h;
    public final FrameLayout i;
    public final C2290n7 j;
    public final ImageView k;
    public final TextView l;
    public final C2308o7 m;

    public C2243ke(ConstraintLayout constraintLayout, C2272m7 c2272m7, ProfileEditorOptionMenu profileEditorOptionMenu, ProfileEditorOptionMenu profileEditorOptionMenu2, RecyclerView recyclerView, FrameLayout frameLayout, LinearLayout linearLayout, RecyclerView recyclerView2, FrameLayout frameLayout2, C2290n7 c2290n7, ImageView imageView, TextView textView, C2308o7 c2308o7) {
        this.a = constraintLayout;
        this.b = c2272m7;
        this.c = profileEditorOptionMenu;
        this.d = profileEditorOptionMenu2;
        this.e = recyclerView;
        this.f = frameLayout;
        this.g = linearLayout;
        this.h = recyclerView2;
        this.i = frameLayout2;
        this.j = c2290n7;
        this.k = imageView;
        this.l = textView;
        this.m = c2308o7;
    }

    public static C2243ke a(View view) {
        int i = 2131362338;
        View viewA = H5.b.a(view, 2131362338);
        if (viewA != null) {
            C2272m7 c2272m7A = C2272m7.a(viewA);
            i = 2131362391;
            ProfileEditorOptionMenu profileEditorOptionMenuA = H5.b.a(view, 2131362391);
            if (profileEditorOptionMenuA != null) {
                i = 2131362407;
                ProfileEditorOptionMenu profileEditorOptionMenuA2 = H5.b.a(view, 2131362407);
                if (profileEditorOptionMenuA2 != null) {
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
                                    i = 2131364084;
                                    FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131364084);
                                    if (frameLayout2 != null) {
                                        i = 2131364160;
                                        View viewA2 = H5.b.a(view, 2131364160);
                                        if (viewA2 != null) {
                                            C2290n7 c2290n7A = C2290n7.a(viewA2);
                                            i = 2131365936;
                                            ImageView imageView = (ImageView) H5.b.a(view, 2131365936);
                                            if (imageView != null) {
                                                i = 2131367554;
                                                TextView textView = (TextView) H5.b.a(view, 2131367554);
                                                if (textView != null) {
                                                    i = 2131367678;
                                                    View viewA3 = H5.b.a(view, 2131367678);
                                                    if (viewA3 != null) {
                                                        return new C2243ke((ConstraintLayout) view, c2272m7A, profileEditorOptionMenuA, profileEditorOptionMenuA2, recyclerViewA, frameLayout, linearLayout, recyclerViewA2, frameLayout2, c2290n7A, imageView, textView, C2308o7.a(viewA3));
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
