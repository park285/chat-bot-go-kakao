package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: renamed from: es.b7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemProfilePostLikeBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2075b7 implements H5.a {
    public final ConstraintLayout a;
    public final AppCompatImageView b;
    public final AppCompatTextView c;
    public final ProfileView d;

    public C2075b7(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, ProfileView profileView) {
        this.a = constraintLayout;
        this.b = appCompatImageView;
        this.c = appCompatTextView;
        this.d = profileView;
    }

    public static C2075b7 a(View view) {
        int i = 2131362164;
        AppCompatImageView appCompatImageViewA = H5.b.a(view, 2131362164);
        if (appCompatImageViewA != null) {
            i = 2131365411;
            AppCompatTextView appCompatTextViewA = H5.b.a(view, 2131365411);
            if (appCompatTextViewA != null) {
                i = 2131365925;
                ProfileView profileViewA = H5.b.a(view, 2131365925);
                if (profileViewA != null) {
                    return new C2075b7((ConstraintLayout) view, appCompatImageViewA, appCompatTextViewA, profileViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2075b7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559998, viewGroup, false);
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
