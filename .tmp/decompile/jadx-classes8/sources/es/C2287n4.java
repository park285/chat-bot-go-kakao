package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: es.n4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentFullUrlPreviewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2287n4 implements H5.a {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;

    public C2287n4(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.a = linearLayout;
        this.b = textView;
        this.c = textView2;
    }

    public static C2287n4 a(View view) {
        int i = 2131363190;
        TextView textView = (TextView) H5.b.a(view, 2131363190);
        if (textView != null) {
            i = 2131367643;
            TextView textView2 = (TextView) H5.b.a(view, 2131367643);
            if (textView2 != null) {
                return new C2287n4((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2287n4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2287n4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559478, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
