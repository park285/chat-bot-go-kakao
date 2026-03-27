package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.chatbot.webview.DisallowInterceptTouchLayout;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.web.EasyWebLayout;

/* JADX INFO: compiled from: ContentTalkBotWebBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class I2 implements H5.a {
    public final ConstraintLayout a;
    public final TdEmptyView b;
    public final EasyWebLayout c;
    public final DisallowInterceptTouchLayout d;

    public I2(ConstraintLayout constraintLayout, TdEmptyView tdEmptyView, EasyWebLayout easyWebLayout, DisallowInterceptTouchLayout disallowInterceptTouchLayout) {
        this.a = constraintLayout;
        this.b = tdEmptyView;
        this.c = easyWebLayout;
        this.d = disallowInterceptTouchLayout;
    }

    public static I2 a(View view) {
        int i = 2131363504;
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363504);
        if (tdEmptyView != null) {
            i = 2131366937;
            EasyWebLayout easyWebLayoutA = H5.b.a(view, 2131366937);
            if (easyWebLayoutA != null) {
                i = 2131367813;
                DisallowInterceptTouchLayout disallowInterceptTouchLayout = (DisallowInterceptTouchLayout) H5.b.a(view, 2131367813);
                if (disallowInterceptTouchLayout != null) {
                    return new I2((ConstraintLayout) view, tdEmptyView, easyWebLayoutA, disallowInterceptTouchLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static I2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static I2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559307, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
