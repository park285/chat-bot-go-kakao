package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.kakao.talk.activity.chatroom.BannerLayout;
import com.kakao.talk.util.view.FontSizeAdjustableThemeTextView;

/* JADX INFO: renamed from: es.cb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OpenlinkShoutLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2097cb implements H5.a {
    public final BannerLayout a;
    public final FontSizeAdjustableThemeTextView b;
    public final ProgressBar c;

    public C2097cb(BannerLayout bannerLayout, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView, ProgressBar progressBar) {
        this.a = bannerLayout;
        this.b = fontSizeAdjustableThemeTextView;
        this.c = progressBar;
    }

    public static C2097cb a(View view) {
        int i = 2131366556;
        FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA = H5.b.a(view, 2131366556);
        if (fontSizeAdjustableThemeTextViewA != null) {
            i = 2131367153;
            ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131367153);
            if (progressBar != null) {
                return new C2097cb((BannerLayout) view, fontSizeAdjustableThemeTextViewA, progressBar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2097cb c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2097cb d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560587, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BannerLayout getRoot() {
        return this.a;
    }
}
