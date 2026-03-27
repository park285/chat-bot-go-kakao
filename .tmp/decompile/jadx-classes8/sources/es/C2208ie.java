package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: renamed from: es.ie, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileEditColorItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2208ie implements H5.a {
    public final AppCompatImageView a;

    public C2208ie(AppCompatImageView appCompatImageView) {
        this.a = appCompatImageView;
    }

    public static C2208ie a(View view) {
        if (view != null) {
            return new C2208ie((AppCompatImageView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static C2208ie c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560845, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AppCompatImageView getRoot() {
        return this.a;
    }
}
