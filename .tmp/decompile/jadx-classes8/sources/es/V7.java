package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: ItemSettingProfileAreaBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class V7 implements H5.a {
    public final ConstraintLayout a;
    public final ProfileView b;
    public final ImageView c;
    public final FrameLayout d;
    public final TextView e;
    public final TextView f;
    public final TdRoundButton g;

    public V7(ConstraintLayout constraintLayout, ProfileView profileView, ImageView imageView, FrameLayout frameLayout, TextView textView, TextView textView2, TdRoundButton tdRoundButton) {
        this.a = constraintLayout;
        this.b = profileView;
        this.c = imageView;
        this.d = frameLayout;
        this.e = textView;
        this.f = textView2;
        this.g = tdRoundButton;
    }

    public static V7 a(View view) {
        int i = 2131365925;
        ProfileView profileViewA = H5.b.a(view, 2131365925);
        if (profileViewA != null) {
            i = 2131365945;
            ImageView imageView = (ImageView) H5.b.a(view, 2131365945);
            if (imageView != null) {
                i = 2131366006;
                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131366006);
                if (frameLayout != null) {
                    i = 2131366010;
                    TextView textView = (TextView) H5.b.a(view, 2131366010);
                    if (textView != null) {
                        i = 2131366015;
                        TextView textView2 = (TextView) H5.b.a(view, 2131366015);
                        if (textView2 != null) {
                            i = 2131366021;
                            TdRoundButton tdRoundButton = (TdRoundButton) H5.b.a(view, 2131366021);
                            if (tdRoundButton != null) {
                                return new V7((ConstraintLayout) view, profileViewA, imageView, frameLayout, textView, textView2, tdRoundButton);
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
