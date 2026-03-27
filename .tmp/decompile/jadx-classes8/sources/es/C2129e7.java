package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.e7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemProfileReactionListCongratsBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2129e7 implements H5.a {
    public final ConstraintLayout a;
    public final LinearLayoutCompat b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;
    public final ImageView f;
    public final ProfileView g;
    public final AppCompatTextView h;

    public C2129e7(ConstraintLayout constraintLayout, LinearLayoutCompat linearLayoutCompat, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ProfileView profileView, AppCompatTextView appCompatTextView) {
        this.a = constraintLayout;
        this.b = linearLayoutCompat;
        this.c = imageView;
        this.d = imageView2;
        this.e = imageView3;
        this.f = imageView4;
        this.g = profileView;
        this.h = appCompatTextView;
    }

    public static C2129e7 a(View view) {
        int i = 2131363418;
        LinearLayoutCompat linearLayoutCompatA = H5.b.a(view, 2131363418);
        if (linearLayoutCompatA != null) {
            i = 2131364314;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364314);
            if (imageView != null) {
                i = 2131364315;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131364315);
                if (imageView2 != null) {
                    i = 2131364316;
                    ImageView imageView3 = (ImageView) H5.b.a(view, 2131364316);
                    if (imageView3 != null) {
                        i = 2131364352;
                        ImageView imageView4 = (ImageView) H5.b.a(view, 2131364352);
                        if (imageView4 != null) {
                            i = 2131365925;
                            ProfileView profileViewA = H5.b.a(view, 2131365925);
                            if (profileViewA != null) {
                                i = 2131367543;
                                AppCompatTextView appCompatTextViewA = H5.b.a(view, 2131367543);
                                if (appCompatTextViewA != null) {
                                    return new C2129e7((ConstraintLayout) view, linearLayoutCompatA, imageView, imageView2, imageView3, imageView4, profileViewA, appCompatTextViewA);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2129e7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560001, viewGroup, false);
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
