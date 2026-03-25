package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.adfit.ads.focus.FocusAdFullView;
import com.kakao.talk.core.ui.widget.TdCircleProgressIndicator;
import com.kakao.talk.widget.CustomWebView;

/* JADX INFO: compiled from: UpdatedProfileAdFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Yg implements H5.a {
    public final FrameLayout a;
    public final FocusAdFullView b;
    public final TdCircleProgressIndicator c;
    public final CustomWebView d;

    public Yg(FrameLayout frameLayout, FocusAdFullView focusAdFullView, TdCircleProgressIndicator tdCircleProgressIndicator, CustomWebView customWebView) {
        this.a = frameLayout;
        this.b = focusAdFullView;
        this.c = tdCircleProgressIndicator;
        this.d = customWebView;
    }

    public static Yg a(View view) {
        int i = 2131363917;
        FocusAdFullView focusAdFullViewA = H5.b.a(view, 2131363917);
        if (focusAdFullViewA != null) {
            i = 2131366047;
            TdCircleProgressIndicator tdCircleProgressIndicator = (TdCircleProgressIndicator) H5.b.a(view, 2131366047);
            if (tdCircleProgressIndicator != null) {
                i = 2131367806;
                CustomWebView customWebViewA = H5.b.a(view, 2131367806);
                if (customWebViewA != null) {
                    return new Yg((FrameLayout) view, focusAdFullViewA, tdCircleProgressIndicator, customWebViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Yg c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Yg d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561642, viewGroup, false);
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
