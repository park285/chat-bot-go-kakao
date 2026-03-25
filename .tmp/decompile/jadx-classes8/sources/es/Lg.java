package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.flexbox.FlexboxLayout;

/* JADX INFO: compiled from: TchTagsTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Lg implements H5.a {
    public final FlexboxLayout a;

    public Lg(FlexboxLayout flexboxLayout) {
        this.a = flexboxLayout;
    }

    public static Lg a(View view) {
        if (view != null) {
            return new Lg((FlexboxLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static Lg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561611, viewGroup, false);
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
