package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: LayoutOuterBorderProfileBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class O8 implements H5.a {
    public final ConstraintLayout a;
    public final SquircleImageView b;
    public final ConstraintLayout c;
    public final ProfileView d;

    public O8(ConstraintLayout constraintLayout, SquircleImageView squircleImageView, ConstraintLayout constraintLayout2, ProfileView profileView) {
        this.a = constraintLayout;
        this.b = squircleImageView;
        this.c = constraintLayout2;
        this.d = profileView;
    }

    public static O8 a(View view) {
        int i = 2131365940;
        SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131365940);
        if (squircleImageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            ProfileView profileViewA = H5.b.a(view, 2131365996);
            if (profileViewA != null) {
                return new O8(constraintLayout, squircleImageView, constraintLayout, profileViewA);
            }
            i = 2131365996;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static O8 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560292, viewGroup, false);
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
