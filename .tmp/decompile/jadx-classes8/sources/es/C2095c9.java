package es;

import android.view.View;
import androidx.compose.ui.platform.ComposeView;

/* JADX INFO: renamed from: es.c9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutProfilePostKananaTemplatesBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2095c9 implements H5.a {
    public final ComposeView a;
    public final ComposeView b;

    public C2095c9(ComposeView composeView, ComposeView composeView2) {
        this.a = composeView;
        this.b = composeView2;
    }

    public static C2095c9 a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ComposeView composeView = (ComposeView) view;
        return new C2095c9(composeView, composeView);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ComposeView getRoot() {
        return this.a;
    }
}
