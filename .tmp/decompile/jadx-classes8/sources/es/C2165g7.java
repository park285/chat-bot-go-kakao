package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.g7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemProfileReactionListPollBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2165g7 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ProfileView c;
    public final AppCompatTextView d;
    public final AppCompatTextView e;

    public C2165g7(ConstraintLayout constraintLayout, ImageView imageView, ProfileView profileView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = profileView;
        this.d = appCompatTextView;
        this.e = appCompatTextView2;
    }

    public static C2165g7 a(View view) {
        int i = 2131364352;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364352);
        if (imageView != null) {
            i = 2131365925;
            ProfileView profileViewA = H5.b.a(view, 2131365925);
            if (profileViewA != null) {
                i = 2131367576;
                AppCompatTextView appCompatTextViewA = H5.b.a(view, 2131367576);
                if (appCompatTextViewA != null) {
                    i = 2131367598;
                    AppCompatTextView appCompatTextViewA2 = H5.b.a(view, 2131367598);
                    if (appCompatTextViewA2 != null) {
                        return new C2165g7((ConstraintLayout) view, imageView, profileViewA, appCompatTextViewA, appCompatTextViewA2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2165g7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560003, viewGroup, false);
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
