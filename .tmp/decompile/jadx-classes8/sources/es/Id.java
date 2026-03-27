package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.talk.plusfriend.view.PlusHomeWebView;

/* JADX INFO: compiled from: PlusServiceNoticeWebLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Id implements H5.a {
    public final FrameLayout a;
    public final PlusHomeWebView b;

    public Id(FrameLayout frameLayout, PlusHomeWebView plusHomeWebView) {
        this.a = frameLayout;
        this.b = plusHomeWebView;
    }

    public static Id a(View view) {
        PlusHomeWebView plusHomeWebViewA = H5.b.a(view, 2131367802);
        if (plusHomeWebViewA != null) {
            return new Id((FrameLayout) view, plusHomeWebViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131367802)));
    }

    public static Id c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560796, viewGroup, false);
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
