package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.legacy.widget.Space;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.ed, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFullViewKtvPlayerVodFinishedLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2135ed implements H5.a {
    public final FrameLayout a;
    public final ImageView b;
    public final ConstraintLayout c;
    public final ConstraintLayout d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final ProfileView h;
    public final Space i;
    public final TextView j;
    public final TextView k;
    public final TextView l;
    public final TextView m;

    public C2135ed(FrameLayout frameLayout, ImageView imageView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ProfileView profileView, Space space, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = constraintLayout;
        this.d = constraintLayout2;
        this.e = constraintLayout3;
        this.f = constraintLayout4;
        this.g = constraintLayout5;
        this.h = profileView;
        this.i = space;
        this.j = textView;
        this.k = textView2;
        this.l = textView3;
        this.m = textView4;
    }

    public static C2135ed a(View view) {
        int i = 2131364502;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364502);
        if (imageView != null) {
            i = 2131364503;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364503);
            if (constraintLayoutA != null) {
                i = 2131364817;
                ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131364817);
                if (constraintLayoutA2 != null) {
                    i = 2131364832;
                    ConstraintLayout constraintLayoutA3 = H5.b.a(view, 2131364832);
                    if (constraintLayoutA3 != null) {
                        i = 2131364835;
                        ConstraintLayout constraintLayoutA4 = H5.b.a(view, 2131364835);
                        if (constraintLayoutA4 != null) {
                            i = 2131364840;
                            ConstraintLayout constraintLayoutA5 = H5.b.a(view, 2131364840);
                            if (constraintLayoutA5 != null) {
                                i = 2131366028;
                                ProfileView profileViewA = H5.b.a(view, 2131366028);
                                if (profileViewA != null) {
                                    i = 2131366646;
                                    Space spaceA = H5.b.a(view, 2131366646);
                                    if (spaceA != null) {
                                        i = 2131367368;
                                        TextView textView = (TextView) H5.b.a(view, 2131367368);
                                        if (textView != null) {
                                            i = 2131367441;
                                            TextView textView2 = (TextView) H5.b.a(view, 2131367441);
                                            if (textView2 != null) {
                                                i = 2131367453;
                                                TextView textView3 = (TextView) H5.b.a(view, 2131367453);
                                                if (textView3 != null) {
                                                    i = 2131367458;
                                                    TextView textView4 = (TextView) H5.b.a(view, 2131367458);
                                                    if (textView4 != null) {
                                                        return new C2135ed((FrameLayout) view, imageView, constraintLayoutA, constraintLayoutA2, constraintLayoutA3, constraintLayoutA4, constraintLayoutA5, profileViewA, spaceA, textView, textView2, textView3, textView4);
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
    public FrameLayout getRoot() {
        return this.a;
    }
}
