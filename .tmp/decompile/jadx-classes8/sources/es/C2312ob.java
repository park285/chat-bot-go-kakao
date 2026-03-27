package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.ob, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PickerSheetBottomMenuItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2312ob implements H5.a {
    public final FrameLayout a;
    public final ConstraintLayout b;
    public final ImageView c;
    public final FrameLayout d;
    public final ThemeTextView e;

    public C2312ob(FrameLayout frameLayout, ConstraintLayout constraintLayout, ImageView imageView, FrameLayout frameLayout2, ThemeTextView themeTextView) {
        this.a = frameLayout;
        this.b = constraintLayout;
        this.c = imageView;
        this.d = frameLayout2;
        this.e = themeTextView;
    }

    public static C2312ob a(View view) {
        int i = 2131362947;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362947);
        if (constraintLayoutA != null) {
            i = 2131364182;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364182);
            if (imageView != null) {
                i = 2131364197;
                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364197);
                if (frameLayout != null) {
                    i = 2131367154;
                    ThemeTextView themeTextViewA = H5.b.a(view, 2131367154);
                    if (themeTextViewA != null) {
                        return new C2312ob((FrameLayout) view, constraintLayoutA, imageView, frameLayout, themeTextViewA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2312ob c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560618, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
