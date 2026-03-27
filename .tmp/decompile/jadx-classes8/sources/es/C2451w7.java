package es;

import android.view.View;
import android.widget.FrameLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: renamed from: es.w7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemProfileZzngShortcutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2451w7 implements H5.a {
    public final FrameLayout a;
    public final TdSquareButton b;

    public C2451w7(FrameLayout frameLayout, TdSquareButton tdSquareButton) {
        this.a = frameLayout;
        this.b = tdSquareButton;
    }

    public static C2451w7 a(View view) {
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362479);
        if (tdSquareButton != null) {
            return new C2451w7((FrameLayout) view, tdSquareButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131362479)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
