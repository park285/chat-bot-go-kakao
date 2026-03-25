package es;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: es.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogStickerLoadFailedBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2089c3 implements H5.a {
    public final LinearLayout a;
    public final Button b;

    public C2089c3(LinearLayout linearLayout, Button button) {
        this.a = linearLayout;
        this.b = button;
    }

    public static C2089c3 a(View view) {
        Button button = (Button) H5.b.a(view, 2131362927);
        if (button != null) {
            return new C2089c3((LinearLayout) view, button);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131362927)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
