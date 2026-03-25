package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.id, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusHomeToolbar2Binding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2207id implements H5.a {
    public final ConstraintLayout a;
    public final FrameLayout b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;
    public final ImageView f;
    public final CheckBox g;
    public final ImageView h;
    public final ImageView i;
    public final ImageView j;
    public final ProfileView k;
    public final ConstraintLayout l;
    public final TextView m;

    public C2207id(ConstraintLayout constraintLayout, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, CheckBox checkBox, ImageView imageView5, ImageView imageView6, ImageView imageView7, ProfileView profileView, ConstraintLayout constraintLayout2, TextView textView) {
        this.a = constraintLayout;
        this.b = frameLayout;
        this.c = imageView;
        this.d = imageView2;
        this.e = imageView3;
        this.f = imageView4;
        this.g = checkBox;
        this.h = imageView5;
        this.i = imageView6;
        this.j = imageView7;
        this.k = profileView;
        this.l = constraintLayout2;
        this.m = textView;
    }

    public static C2207id a(View view) {
        int i = 2131361917;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131361917);
        if (frameLayout != null) {
            i = 2131362164;
            ImageView imageView = (ImageView) H5.b.a(view, 2131362164);
            if (imageView != null) {
                i = 2131362366;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131362366);
                if (imageView2 != null) {
                    i = 2131362372;
                    ImageView imageView3 = (ImageView) H5.b.a(view, 2131362372);
                    if (imageView3 != null) {
                        i = 2131362389;
                        ImageView imageView4 = (ImageView) H5.b.a(view, 2131362389);
                        if (imageView4 != null) {
                            i = 2131362415;
                            CheckBox checkBox = (CheckBox) H5.b.a(view, 2131362415);
                            if (checkBox != null) {
                                i = 2131362439;
                                ImageView imageView5 = (ImageView) H5.b.a(view, 2131362439);
                                if (imageView5 != null) {
                                    i = 2131362482;
                                    ImageView imageView6 = (ImageView) H5.b.a(view, 2131362482);
                                    if (imageView6 != null) {
                                        i = 2131362496;
                                        ImageView imageView7 = (ImageView) H5.b.a(view, 2131362496);
                                        if (imageView7 != null) {
                                            i = 2131366028;
                                            ProfileView profileViewA = H5.b.a(view, 2131366028);
                                            if (profileViewA != null) {
                                                i = 2131366248;
                                                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131366248);
                                                if (constraintLayoutA != null) {
                                                    i = 2131367441;
                                                    TextView textView = (TextView) H5.b.a(view, 2131367441);
                                                    if (textView != null) {
                                                        return new C2207id((ConstraintLayout) view, frameLayout, imageView, imageView2, imageView3, imageView4, checkBox, imageView5, imageView6, imageView7, profileViewA, constraintLayoutA, textView);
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

    public static C2207id c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560764, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
