package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: es.t9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LinkifyMultiEffectTriggerButtonViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2399t9 implements H5.a {
    public final RelativeLayout a;
    public final ImageView b;
    public final RelativeLayout c;

    public C2399t9(RelativeLayout relativeLayout, ImageView imageView, RelativeLayout relativeLayout2) {
        this.a = relativeLayout;
        this.b = imageView;
        this.c = relativeLayout2;
    }

    public static C2399t9 a(View view) {
        ImageView imageView = (ImageView) H5.b.a(view, 2131364182);
        if (imageView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131364182)));
        }
        RelativeLayout relativeLayout = (RelativeLayout) view;
        return new C2399t9(relativeLayout, imageView, relativeLayout);
    }

    public static C2399t9 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560376, viewGroup, false);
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
