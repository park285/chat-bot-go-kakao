package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;

/* JADX INFO: renamed from: es.h5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendFeedChipFetchNextViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2181h5 implements H5.a {
    public final LinearLayout a;
    public final ProgressBar b;

    public C2181h5(LinearLayout linearLayout, ProgressBar progressBar) {
        this.a = linearLayout;
        this.b = progressBar;
    }

    public static C2181h5 a(View view) {
        ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131366033);
        if (progressBar != null) {
            return new C2181h5((LinearLayout) view, progressBar);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366033)));
    }

    public static C2181h5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559536, viewGroup, false);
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
