package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.widget.RoundedFrameLayout;

/* JADX INFO: renamed from: es.h7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemProfileReactionListPollCloseHeaderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2183h7 implements H5.a {
    public final RoundedFrameLayout a;

    public C2183h7(RoundedFrameLayout roundedFrameLayout) {
        this.a = roundedFrameLayout;
    }

    public static C2183h7 a(View view) {
        if (view != null) {
            return new C2183h7((RoundedFrameLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static C2183h7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560004, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RoundedFrameLayout getRoot() {
        return this.a;
    }
}
