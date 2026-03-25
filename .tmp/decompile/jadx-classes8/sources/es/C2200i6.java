package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: renamed from: es.i6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendTabVideoViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2200i6 implements H5.a {
    public final View a;
    public final AppCompatImageView b;
    public final FrameLayout c;
    public final AppCompatImageView d;
    public final AppCompatImageView e;
    public final AppCompatImageView f;
    public final FrameLayout g;

    public C2200i6(View view, AppCompatImageView appCompatImageView, FrameLayout frameLayout, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, FrameLayout frameLayout2) {
        this.a = view;
        this.b = appCompatImageView;
        this.c = frameLayout;
        this.d = appCompatImageView2;
        this.e = appCompatImageView3;
        this.f = appCompatImageView4;
        this.g = frameLayout2;
    }

    public static C2200i6 a(View view) {
        int i = 2131365827;
        AppCompatImageView appCompatImageViewA = H5.b.a(view, 2131365827);
        if (appCompatImageViewA != null) {
            i = 2131365828;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365828);
            if (frameLayout != null) {
                i = 2131367281;
                AppCompatImageView appCompatImageViewA2 = H5.b.a(view, 2131367281);
                if (appCompatImageViewA2 != null) {
                    i = 2131367282;
                    AppCompatImageView appCompatImageViewA3 = H5.b.a(view, 2131367282);
                    if (appCompatImageViewA3 != null) {
                        i = 2131367708;
                        AppCompatImageView appCompatImageViewA4 = H5.b.a(view, 2131367708);
                        if (appCompatImageViewA4 != null) {
                            i = 2131367771;
                            FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131367771);
                            if (frameLayout2 != null) {
                                return new C2200i6(view, appCompatImageViewA, frameLayout, appCompatImageViewA2, appCompatImageViewA3, appCompatImageViewA4, frameLayout2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2200i6 b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(2131559595, viewGroup);
        return a(viewGroup);
    }

    public View getRoot() {
        return this.a;
    }
}
