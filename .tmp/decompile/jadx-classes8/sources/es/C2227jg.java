package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.flexbox.FlexboxLayout;

/* JADX INFO: renamed from: es.jg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchChipsTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2227jg implements H5.a {
    public final FlexboxLayout a;

    public C2227jg(FlexboxLayout flexboxLayout) {
        this.a = flexboxLayout;
    }

    public static C2227jg a(View view) {
        if (view != null) {
            return new C2227jg((FlexboxLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static C2227jg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561580, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FlexboxLayout getRoot() {
        return this.a;
    }
}
