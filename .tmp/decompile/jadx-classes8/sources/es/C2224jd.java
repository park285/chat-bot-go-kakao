package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.talk.plusfriend.view.PlusHomeWebView;

/* JADX INFO: renamed from: es.jd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusHomeWebLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2224jd implements H5.a {
    public final FrameLayout a;
    public final FrameLayout b;
    public final PlusHomeWebView c;

    public C2224jd(FrameLayout frameLayout, FrameLayout frameLayout2, PlusHomeWebView plusHomeWebView) {
        this.a = frameLayout;
        this.b = frameLayout2;
        this.c = plusHomeWebView;
    }

    public static C2224jd a(View view) {
        int i = 2131363969;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131363969);
        if (frameLayout != null) {
            i = 2131367802;
            PlusHomeWebView plusHomeWebViewA = H5.b.a(view, 2131367802);
            if (plusHomeWebViewA != null) {
                return new C2224jd((FrameLayout) view, frameLayout, plusHomeWebViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2224jd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560765, viewGroup, false);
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
