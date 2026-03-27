package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: es.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityMigrationBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2461x implements H5.a {
    public final FrameLayout a;
    public final TextView b;

    public C2461x(FrameLayout frameLayout, TextView textView) {
        this.a = frameLayout;
        this.b = textView;
    }

    public static C2461x a(View view) {
        TextView textView = (TextView) H5.b.a(view, 2131365114);
        if (textView != null) {
            return new C2461x((FrameLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131365114)));
    }

    public static C2461x c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2461x d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558471, viewGroup, false);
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
