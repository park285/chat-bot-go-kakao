package es;

import android.view.View;
import androidx.cardview.widget.CardView;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: compiled from: ViewPickerSheetLoadingBannerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class ih implements H5.a {
    public final CardView a;
    public final ShimmerFrameLayout b;

    public ih(CardView cardView, ShimmerFrameLayout shimmerFrameLayout) {
        this.a = cardView;
        this.b = shimmerFrameLayout;
    }

    public static ih a(View view) {
        ShimmerFrameLayout shimmerFrameLayoutA = H5.b.a(view, 2131366529);
        if (shimmerFrameLayoutA != null) {
            return new ih((CardView) view, shimmerFrameLayoutA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366529)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardView getRoot() {
        return this.a;
    }
}
