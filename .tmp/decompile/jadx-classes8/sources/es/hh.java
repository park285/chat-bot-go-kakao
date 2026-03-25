package es;

import android.view.View;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;

/* JADX INFO: compiled from: ViewPickerSheetErrorBannerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class hh implements H5.a {
    public final CardView a;
    public final FrameLayout b;

    public hh(CardView cardView, FrameLayout frameLayout) {
        this.a = cardView;
        this.b = frameLayout;
    }

    public static hh a(View view) {
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131366166);
        if (frameLayout != null) {
            return new hh((CardView) view, frameLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366166)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardView getRoot() {
        return this.a;
    }
}
