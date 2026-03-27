package es;

import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: es.x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatroomCaptureBottomLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2464x2 implements H5.a {
    public final LinearLayout a;
    public final LinearLayout b;
    public final LinearLayout c;
    public final ImageButton d;
    public final ImageButton e;

    public C2464x2(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, ImageButton imageButton, ImageButton imageButton2) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = linearLayout3;
        this.d = imageButton;
        this.e = imageButton2;
    }

    public static C2464x2 a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = 2131362577;
        LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131362577);
        if (linearLayout2 != null) {
            i = 2131366309;
            ImageButton imageButton = (ImageButton) H5.b.a(view, 2131366309);
            if (imageButton != null) {
                i = 2131366517;
                ImageButton imageButton2 = (ImageButton) H5.b.a(view, 2131366517);
                if (imageButton2 != null) {
                    return new C2464x2(linearLayout, linearLayout, linearLayout2, imageButton, imageButton2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
