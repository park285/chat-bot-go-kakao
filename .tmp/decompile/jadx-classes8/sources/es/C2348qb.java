package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.talk.core.ui.widget.TdChip;

/* JADX INFO: renamed from: es.qb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PickerSheetChipViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2348qb implements H5.a {
    public final FrameLayout a;
    public final TdChip b;

    public C2348qb(FrameLayout frameLayout, TdChip tdChip) {
        this.a = frameLayout;
        this.b = tdChip;
    }

    public static C2348qb a(View view) {
        TdChip tdChip = (TdChip) H5.b.a(view, 2131362797);
        if (tdChip != null) {
            return new C2348qb((FrameLayout) view, tdChip);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131362797)));
    }

    public static C2348qb c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560620, viewGroup, false);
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
