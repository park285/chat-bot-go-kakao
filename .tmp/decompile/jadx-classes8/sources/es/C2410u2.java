package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: es.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatroomActionDescriptionLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2410u2 implements H5.a {
    public final LinearLayout a;
    public final TextView b;
    public final LinearLayout c;

    public C2410u2(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2) {
        this.a = linearLayout;
        this.b = textView;
        this.c = linearLayout2;
    }

    public static C2410u2 a(View view) {
        TextView textView = (TextView) H5.b.a(view, 2131361912);
        if (textView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131361912)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new C2410u2(linearLayout, textView, linearLayout);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
