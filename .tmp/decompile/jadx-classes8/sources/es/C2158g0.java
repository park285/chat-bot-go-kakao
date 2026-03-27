package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.core.ui.widget.TdChip;

/* JADX INFO: renamed from: es.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AiChatBotMentionCommandItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2158g0 implements H5.a {
    public final TdChip a;
    public final TdChip b;

    public C2158g0(TdChip tdChip, TdChip tdChip2) {
        this.a = tdChip;
        this.b = tdChip2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C2158g0 a(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        TdChip tdChip = (TdChip) view;
        return new C2158g0(tdChip, tdChip);
    }

    public static C2158g0 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558530, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TdChip getRoot() {
        return this.a;
    }
}
