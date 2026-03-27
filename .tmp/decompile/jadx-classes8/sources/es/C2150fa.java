package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;

/* JADX INFO: renamed from: es.fa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabSectionAdBigBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2150fa implements H5.a {
    public final FrameLayout a;
    public final CardView b;
    public final View c;

    public C2150fa(FrameLayout frameLayout, CardView cardView, View view) {
        this.a = frameLayout;
        this.b = cardView;
        this.c = view;
    }

    public static C2150fa a(View view) {
        int i = 2131361961;
        CardView cardViewA = H5.b.a(view, 2131361961);
        if (cardViewA != null) {
            i = 2131361962;
            View viewA = H5.b.a(view, 2131361962);
            if (viewA != null) {
                return new C2150fa((FrameLayout) view, cardViewA, viewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2150fa c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560450, viewGroup, false);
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
