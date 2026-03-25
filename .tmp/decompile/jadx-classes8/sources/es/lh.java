package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: ViewPickerSheetThumbnailBannerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class lh implements H5.a {
    public final MaterialCardView a;
    public final ImageView b;
    public final TextView c;
    public final ImageView d;
    public final TextView e;

    public lh(MaterialCardView materialCardView, ImageView imageView, TextView textView, ImageView imageView2, TextView textView2) {
        this.a = materialCardView;
        this.b = imageView;
        this.c = textView;
        this.d = imageView2;
        this.e = textView2;
    }

    public static lh a(View view) {
        int i = 2131362143;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362143);
        if (imageView != null) {
            i = 2131362177;
            TextView textView = (TextView) H5.b.a(view, 2131362177);
            if (textView != null) {
                i = 2131362180;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131362180);
                if (imageView2 != null) {
                    i = 2131362182;
                    TextView textView2 = (TextView) H5.b.a(view, 2131362182);
                    if (textView2 != null) {
                        return new lh((MaterialCardView) view, imageView, textView, imageView2, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MaterialCardView getRoot() {
        return this.a;
    }
}
