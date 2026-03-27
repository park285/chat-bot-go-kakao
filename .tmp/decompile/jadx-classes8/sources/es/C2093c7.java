package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.c7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemProfileReactionEmpathyListBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2093c7 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ProfileView c;
    public final AppCompatSeekBar d;
    public final AppCompatTextView e;

    public C2093c7(ConstraintLayout constraintLayout, ImageView imageView, ProfileView profileView, AppCompatSeekBar appCompatSeekBar, AppCompatTextView appCompatTextView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = profileView;
        this.d = appCompatSeekBar;
        this.e = appCompatTextView;
    }

    public static C2093c7 a(View view) {
        int i = 2131364352;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364352);
        if (imageView != null) {
            i = 2131365925;
            ProfileView profileViewA = H5.b.a(view, 2131365925);
            if (profileViewA != null) {
                i = 2131366404;
                AppCompatSeekBar appCompatSeekBarA = H5.b.a(view, 2131366404);
                if (appCompatSeekBarA != null) {
                    i = 2131367543;
                    AppCompatTextView appCompatTextViewA = H5.b.a(view, 2131367543);
                    if (appCompatTextViewA != null) {
                        return new C2093c7((ConstraintLayout) view, imageView, profileViewA, appCompatSeekBarA, appCompatTextViewA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2093c7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559999, viewGroup, false);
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
