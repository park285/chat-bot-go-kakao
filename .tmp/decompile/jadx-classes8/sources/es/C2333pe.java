package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.profile.ui.home.editor.view.ProfileEditorOptionMenu;

/* JADX INFO: renamed from: es.pe, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileEditPollEditViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2333pe implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final CardView c;
    public final ProfileEditorOptionMenu d;
    public final ProfileEditorOptionMenu e;
    public final RecyclerView f;
    public final FrameLayout g;
    public final LinearLayout h;
    public final RecyclerView i;
    public final FrameLayout j;
    public final C2379s7 k;
    public final ConstraintLayout l;
    public final TextView m;

    public C2333pe(ConstraintLayout constraintLayout, ImageView imageView, CardView cardView, ProfileEditorOptionMenu profileEditorOptionMenu, ProfileEditorOptionMenu profileEditorOptionMenu2, RecyclerView recyclerView, FrameLayout frameLayout, LinearLayout linearLayout, RecyclerView recyclerView2, FrameLayout frameLayout2, C2379s7 c2379s7, ConstraintLayout constraintLayout2, TextView textView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = cardView;
        this.d = profileEditorOptionMenu;
        this.e = profileEditorOptionMenu2;
        this.f = recyclerView;
        this.g = frameLayout;
        this.h = linearLayout;
        this.i = recyclerView2;
        this.j = frameLayout2;
        this.k = c2379s7;
        this.l = constraintLayout2;
        this.m = textView;
    }

    public static C2333pe a(View view) {
        int i = 2131362148;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362148);
        if (imageView != null) {
            i = 2131362149;
            CardView cardViewA = H5.b.a(view, 2131362149);
            if (cardViewA != null) {
                i = 2131362391;
                ProfileEditorOptionMenu profileEditorOptionMenuA = H5.b.a(view, 2131362391);
                if (profileEditorOptionMenuA != null) {
                    i = 2131362421;
                    ProfileEditorOptionMenu profileEditorOptionMenuA2 = H5.b.a(view, 2131362421);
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
                                    i = 2131363938;
                                    RecyclerView recyclerViewA2 = H5.b.a(view, 2131363938);
                                    if (recyclerViewA2 != null) {
                                        i = 2131364084;
                                        FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131364084);
                                        if (frameLayout2 != null) {
                                            i = 2131366733;
                                            View viewA = H5.b.a(view, 2131366733);
                                            if (viewA != null) {
                                                C2379s7 c2379s7A = C2379s7.a(viewA);
                                                i = 2131366740;
                                                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131366740);
                                                if (constraintLayoutA != null) {
                                                    i = 2131367554;
                                                    TextView textView = (TextView) H5.b.a(view, 2131367554);
                                                    if (textView != null) {
                                                        return new C2333pe((ConstraintLayout) view, imageView, cardViewA, profileEditorOptionMenuA, profileEditorOptionMenuA2, recyclerViewA, frameLayout, linearLayout, recyclerViewA2, frameLayout2, c2379s7A, constraintLayoutA, textView);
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
