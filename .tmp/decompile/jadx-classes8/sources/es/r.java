package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: ActivityHelloPassBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class r implements H5.a {
    public final ConstraintLayout a;
    public final AppCompatImageButton b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final FrameLayout e;

    public r(ConstraintLayout constraintLayout, AppCompatImageButton appCompatImageButton, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3) {
        this.a = constraintLayout;
        this.b = appCompatImageButton;
        this.c = frameLayout;
        this.d = frameLayout2;
        this.e = frameLayout3;
    }

    public static r a(View view) {
        int i = 2131362856;
        AppCompatImageButton appCompatImageButtonA = H5.b.a(view, 2131362856);
        if (appCompatImageButtonA != null) {
            i = 2131362947;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362947);
            if (frameLayout != null) {
                i = 2131366050;
                FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131366050);
                if (frameLayout2 != null) {
                    i = 2131367198;
                    FrameLayout frameLayout3 = (FrameLayout) H5.b.a(view, 2131367198);
                    if (frameLayout3 != null) {
                        return new r((ConstraintLayout) view, appCompatImageButtonA, frameLayout, frameLayout2, frameLayout3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static r c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static r d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558463, viewGroup, false);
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
