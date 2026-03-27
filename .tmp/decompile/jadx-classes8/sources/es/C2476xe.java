package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: renamed from: es.xe, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileEditorOptionMenuItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2476xe implements H5.a {
    public final FrameLayout a;
    public final AppCompatImageView b;
    public final View c;

    public C2476xe(FrameLayout frameLayout, AppCompatImageView appCompatImageView, View view) {
        this.a = frameLayout;
        this.b = appCompatImageView;
        this.c = view;
    }

    public static C2476xe a(View view) {
        int i = 2131364361;
        AppCompatImageView appCompatImageViewA = H5.b.a(view, 2131364361);
        if (appCompatImageViewA != null) {
            i = 2131364363;
            View viewA = H5.b.a(view, 2131364363);
            if (viewA != null) {
                return new C2476xe((FrameLayout) view, appCompatImageViewA, viewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2476xe c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2476xe d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560861, viewGroup, false);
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
