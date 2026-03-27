package es;

import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: es.v2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatroomActionSummaryLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2428v2 implements H5.a {
    public final LinearLayout a;
    public final LinearLayout b;
    public final ImageButton c;

    public C2428v2(LinearLayout linearLayout, LinearLayout linearLayout2, ImageButton imageButton) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = imageButton;
    }

    public static C2428v2 a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        ImageButton imageButton = (ImageButton) H5.b.a(view, 2131366845);
        if (imageButton != null) {
            return new C2428v2(linearLayout, linearLayout, imageButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366845)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
