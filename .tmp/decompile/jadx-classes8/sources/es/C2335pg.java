package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchImageModuleView;

/* JADX INFO: renamed from: es.pg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchImageModuleViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2335pg implements H5.a {
    public final TchImageModuleView a;
    public final TchImageModuleView b;

    public C2335pg(TchImageModuleView tchImageModuleView, TchImageModuleView tchImageModuleView2) {
        this.a = tchImageModuleView;
        this.b = tchImageModuleView2;
    }

    public static C2335pg a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TchImageModuleView tchImageModuleView = (TchImageModuleView) view;
        return new C2335pg(tchImageModuleView, tchImageModuleView);
    }

    public static C2335pg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561586, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TchImageModuleView getRoot() {
        return this.a;
    }
}
