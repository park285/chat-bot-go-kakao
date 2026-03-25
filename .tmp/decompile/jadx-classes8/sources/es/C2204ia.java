package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.imagekiller.RecyclingImageView;

/* JADX INFO: renamed from: es.ia, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabSectionGlobalBannerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2204ia implements H5.a {
    public final LinearLayout a;
    public final RecyclingImageView b;
    public final View c;

    public C2204ia(LinearLayout linearLayout, RecyclingImageView recyclingImageView, View view) {
        this.a = linearLayout;
        this.b = recyclingImageView;
        this.c = view;
    }

    public static C2204ia a(View view) {
        int i = 2131362169;
        RecyclingImageView recyclingImageViewA = H5.b.a(view, 2131362169);
        if (recyclingImageViewA != null) {
            i = 2131363264;
            View viewA = H5.b.a(view, 2131363264);
            if (viewA != null) {
                return new C2204ia((LinearLayout) view, recyclingImageViewA, viewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2204ia c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560453, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
