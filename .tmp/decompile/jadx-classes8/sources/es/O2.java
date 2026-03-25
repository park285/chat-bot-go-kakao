package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.activity.kakaoaccount.KakaoAccountWebView;

/* JADX INFO: compiled from: CreateAccountWebActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class O2 implements H5.a {
    public final ConstraintLayout a;
    public final KakaoAccountWebView b;

    public O2(ConstraintLayout constraintLayout, KakaoAccountWebView kakaoAccountWebView) {
        this.a = constraintLayout;
        this.b = kakaoAccountWebView;
    }

    public static O2 a(View view) {
        KakaoAccountWebView kakaoAccountWebViewA = H5.b.a(view, 2131367806);
        if (kakaoAccountWebViewA != null) {
            return new O2((ConstraintLayout) view, kakaoAccountWebViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131367806)));
    }

    public static O2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static O2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559314, viewGroup, false);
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
