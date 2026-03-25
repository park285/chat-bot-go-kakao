package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: es.s2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatroomActionBottomLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2374s2 implements H5.a {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;

    public C2374s2(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.a = linearLayout;
        this.b = textView;
        this.c = textView2;
    }

    public static C2374s2 a(View view) {
        int i = 2131361904;
        TextView textView = (TextView) H5.b.a(view, 2131361904);
        if (textView != null) {
            i = 2131361936;
            TextView textView2 = (TextView) H5.b.a(view, 2131361936);
            if (textView2 != null) {
                return new C2374s2((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
