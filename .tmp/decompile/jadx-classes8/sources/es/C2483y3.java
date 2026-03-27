package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: es.y3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FloatingMetricsCloseLayerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2483y3 implements H5.a {
    public final RelativeLayout a;
    public final RelativeLayout b;
    public final ImageView c;

    public C2483y3(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, ImageView imageView) {
        this.a = relativeLayout;
        this.b = relativeLayout2;
        this.c = imageView;
    }

    public static C2483y3 a(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        ImageView imageView = (ImageView) H5.b.a(view, 2131366258);
        if (imageView != null) {
            return new C2483y3(relativeLayout, relativeLayout, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366258)));
    }

    public static C2483y3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559429, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
