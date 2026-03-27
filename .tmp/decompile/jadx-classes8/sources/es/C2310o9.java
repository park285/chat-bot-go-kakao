package es;

import android.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.kakao.talk.widget.CheckableFrameLayout;

/* JADX INFO: renamed from: es.o9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LegacyProfileTopMenuItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2310o9 implements H5.a {
    public final CheckableFrameLayout a;
    public final AppCompatImageView b;
    public final AppCompatImageView c;

    public C2310o9(CheckableFrameLayout checkableFrameLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2) {
        this.a = checkableFrameLayout;
        this.b = appCompatImageView;
        this.c = appCompatImageView2;
    }

    public static C2310o9 a(View view) {
        int i = R.id.icon;
        AppCompatImageView appCompatImageViewA = H5.b.a(view, R.id.icon);
        if (appCompatImageViewA != null) {
            i = R.id.icon2;
            AppCompatImageView appCompatImageViewA2 = H5.b.a(view, R.id.icon2);
            if (appCompatImageViewA2 != null) {
                return new C2310o9((CheckableFrameLayout) view, appCompatImageViewA, appCompatImageViewA2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2310o9 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560365, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CheckableFrameLayout getRoot() {
        return this.a;
    }
}
