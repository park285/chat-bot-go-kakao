package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: es.ue, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileEditorDecoSubTabBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2422ue implements H5.a {
    public final FrameLayout a;
    public final View b;
    public final TextView c;

    public C2422ue(FrameLayout frameLayout, View view, TextView textView) {
        this.a = frameLayout;
        this.b = view;
        this.c = textView;
    }

    public static C2422ue a(View view) {
        int i = 2131363154;
        View viewA = H5.b.a(view, 2131363154);
        if (viewA != null) {
            i = 2131363155;
            TextView textView = (TextView) H5.b.a(view, 2131363155);
            if (textView != null) {
                return new C2422ue((FrameLayout) view, viewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2422ue c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2422ue d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560858, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
