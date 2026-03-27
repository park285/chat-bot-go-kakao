package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.core.ui.widget.TdTextButton;

/* JADX INFO: renamed from: es.zb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusAddTemplateButtonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2509zb implements H5.a {
    public final TdTextButton a;
    public final TdTextButton b;

    public C2509zb(TdTextButton tdTextButton, TdTextButton tdTextButton2) {
        this.a = tdTextButton;
        this.b = tdTextButton2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C2509zb a(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        TdTextButton tdTextButton = (TdTextButton) view;
        return new C2509zb(tdTextButton, tdTextButton);
    }

    public static C2509zb c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560640, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TdTextButton getRoot() {
        return this.a;
    }
}
