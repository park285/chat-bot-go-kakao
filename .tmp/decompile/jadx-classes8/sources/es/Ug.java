package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;

/* JADX INFO: compiled from: TimeChatUserGuideAppBarContentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ug implements H5.a {
    public final ScrollView a;

    public Ug(ScrollView scrollView) {
        this.a = scrollView;
    }

    public static Ug a(View view) {
        if (view != null) {
            return new Ug((ScrollView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static Ug c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Ug d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561635, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.a;
    }
}
