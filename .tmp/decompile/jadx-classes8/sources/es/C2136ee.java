package es;

import android.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: renamed from: es.ee, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileBottomMenuItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2136ee implements H5.a {
    public final RelativeLayout a;
    public final AppCompatImageView b;
    public final AppCompatImageView c;
    public final TextView d;

    public C2136ee(RelativeLayout relativeLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, TextView textView) {
        this.a = relativeLayout;
        this.b = appCompatImageView;
        this.c = appCompatImageView2;
        this.d = textView;
    }

    public static C2136ee a(View view) {
        int i = R.id.icon;
        AppCompatImageView appCompatImageViewA = H5.b.a(view, R.id.icon);
        if (appCompatImageViewA != null) {
            i = R.id.icon2;
            AppCompatImageView appCompatImageViewA2 = H5.b.a(view, R.id.icon2);
            if (appCompatImageViewA2 != null) {
                i = R.id.title;
                TextView textView = (TextView) H5.b.a(view, R.id.title);
                if (textView != null) {
                    return new C2136ee((RelativeLayout) view, appCompatImageViewA, appCompatImageViewA2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2136ee c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560839, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
