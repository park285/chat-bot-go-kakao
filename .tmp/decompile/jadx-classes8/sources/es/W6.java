package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.kspanwidget.KSpanTextView;

/* JADX INFO: compiled from: ItemKeyboardToolbarChatbotRecentlyCommandBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class W6 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final FrameLayout c;
    public final ConstraintLayout d;
    public final ImageView e;
    public final KSpanTextView f;

    public W6(ConstraintLayout constraintLayout, ImageView imageView, FrameLayout frameLayout, ConstraintLayout constraintLayout2, ImageView imageView2, KSpanTextView kSpanTextView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = frameLayout;
        this.d = constraintLayout2;
        this.e = imageView2;
        this.f = kSpanTextView;
    }

    public static W6 a(View view) {
        int i = 2131362852;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362852);
        if (imageView != null) {
            i = 2131362855;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362855);
            if (frameLayout != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = 2131365782;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131365782);
                if (imageView2 != null) {
                    i = 2131366136;
                    KSpanTextView kSpanTextViewA = H5.b.a(view, 2131366136);
                    if (kSpanTextViewA != null) {
                        return new W6(constraintLayout, imageView, frameLayout, constraintLayout, imageView2, kSpanTextViewA);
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
