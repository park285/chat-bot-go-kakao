package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.SquircleImageView;
import com.kakao.talk.profile.ui.home.viewer.view.ProfileAppBarBlurButton;

/* JADX INFO: renamed from: es.a9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutProfileHomeDeactivatedBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2058a9 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ProfileAppBarBlurButton c;
    public final TextView d;
    public final TextView e;
    public final View f;
    public final ConstraintLayout g;
    public final SquircleImageView h;

    public C2058a9(ConstraintLayout constraintLayout, ImageView imageView, ProfileAppBarBlurButton profileAppBarBlurButton, TextView textView, TextView textView2, View view, ConstraintLayout constraintLayout2, SquircleImageView squircleImageView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = profileAppBarBlurButton;
        this.d = textView;
        this.e = textView2;
        this.f = view;
        this.g = constraintLayout2;
        this.h = squircleImageView;
    }

    public static C2058a9 a(View view) {
        int i = 2131363135;
        ImageView imageView = (ImageView) H5.b.a(view, 2131363135);
        if (imageView != null) {
            i = 2131363136;
            ProfileAppBarBlurButton profileAppBarBlurButtonA = H5.b.a(view, 2131363136);
            if (profileAppBarBlurButtonA != null) {
                i = 2131363137;
                TextView textView = (TextView) H5.b.a(view, 2131363137);
                if (textView != null) {
                    i = 2131363138;
                    TextView textView2 = (TextView) H5.b.a(view, 2131363138);
                    if (textView2 != null) {
                        i = 2131364066;
                        View viewA = H5.b.a(view, 2131364066);
                        if (viewA != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                            i = 2131366029;
                            SquircleImageView squircleImageView = (SquircleImageView) H5.b.a(view, 2131366029);
                            if (squircleImageView != null) {
                                return new C2058a9(constraintLayout, imageView, profileAppBarBlurButtonA, textView, textView2, viewA, constraintLayout, squircleImageView);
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
