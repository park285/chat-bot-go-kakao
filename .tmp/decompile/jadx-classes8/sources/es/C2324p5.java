package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: renamed from: es.p5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendFeedChipSkeletonLoadingTimelineViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2324p5 implements H5.a {
    public final ShimmerFrameLayout a;

    public C2324p5(ShimmerFrameLayout shimmerFrameLayout) {
        this.a = shimmerFrameLayout;
    }

    public static C2324p5 a(View view) {
        if (view != null) {
            return new C2324p5((ShimmerFrameLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static C2324p5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559544, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ShimmerFrameLayout getRoot() {
        return this.a;
    }
}
