package es;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.widget.LinearMultiProfileView;

/* JADX INFO: compiled from: LayoutMeMultiProfilesBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class K8 implements H5.a {
    public final ConstraintLayout a;
    public final ThemeImageView b;
    public final LinearMultiProfileView c;
    public final ImageView d;

    public K8(ConstraintLayout constraintLayout, ThemeImageView themeImageView, LinearMultiProfileView linearMultiProfileView, ImageView imageView) {
        this.a = constraintLayout;
        this.b = themeImageView;
        this.c = linearMultiProfileView;
        this.d = imageView;
    }

    public static K8 a(View view) {
        int i = 2131364500;
        ThemeImageView themeImageViewA = H5.b.a(view, 2131364500);
        if (themeImageViewA != null) {
            i = 2131365387;
            LinearMultiProfileView linearMultiProfileViewA = H5.b.a(view, 2131365387);
            if (linearMultiProfileViewA != null) {
                i = 2131365449;
                ImageView imageView = (ImageView) H5.b.a(view, 2131365449);
                if (imageView != null) {
                    return new K8((ConstraintLayout) view, themeImageViewA, linearMultiProfileViewA, imageView);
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
