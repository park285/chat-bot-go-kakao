package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;

/* JADX INFO: compiled from: LayoutForEasyWebErrorBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class E8 implements H5.a {
    public final LinearLayout a;
    public final ImageView b;
    public final TdEmptyView c;

    public E8(LinearLayout linearLayout, ImageView imageView, TdEmptyView tdEmptyView) {
        this.a = linearLayout;
        this.b = imageView;
        this.c = tdEmptyView;
    }

    public static E8 a(View view) {
        int i = 2131363339;
        ImageView imageView = (ImageView) H5.b.a(view, 2131363339);
        if (imageView != null) {
            i = 2131363340;
            TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363340);
            if (tdEmptyView != null) {
                return new E8((LinearLayout) view, imageView, tdEmptyView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
