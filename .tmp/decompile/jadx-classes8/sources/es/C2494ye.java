package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.kakao.talk.core.ui.widget.TdCircleProgressIndicator;

/* JADX INFO: renamed from: es.ye, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileEditorStickerListItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2494ye implements H5.a {
    public final LinearLayout a;
    public final TdCircleProgressIndicator b;
    public final ImageView c;
    public final ImageView d;

    public C2494ye(LinearLayout linearLayout, TdCircleProgressIndicator tdCircleProgressIndicator, ImageView imageView, ImageView imageView2) {
        this.a = linearLayout;
        this.b = tdCircleProgressIndicator;
        this.c = imageView;
        this.d = imageView2;
    }

    public static C2494ye a(View view) {
        int i = 2131365115;
        TdCircleProgressIndicator tdCircleProgressIndicator = (TdCircleProgressIndicator) H5.b.a(view, 2131365115);
        if (tdCircleProgressIndicator != null) {
            i = 2131365450;
            ImageView imageView = (ImageView) H5.b.a(view, 2131365450);
            if (imageView != null) {
                i = 2131367136;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131367136);
                if (imageView2 != null) {
                    return new C2494ye((LinearLayout) view, tdCircleProgressIndicator, imageView, imageView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2494ye c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560862, viewGroup, false);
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
