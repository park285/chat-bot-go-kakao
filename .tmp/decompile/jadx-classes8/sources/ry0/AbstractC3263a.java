package ry0;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.kakao.talk.commerce.ui.gift.BaseCommerceGiftActivity;
import kotlin.Metadata;

/* JADX INFO: renamed from: tp.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseCommerceGiftMiniWebViewActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Ltp/a;", "Lcom/kakao/talk/commerce/ui/gift/BaseCommerceGiftActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/webkit/WebView;", "webView", "P5", "(Landroid/webkit/WebView;)V", "", "V1", "Z", "l6", "()Z", "isGiftMini", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC3263a extends BaseCommerceGiftActivity {

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    public final boolean isGiftMini = true;

    @Override // com.kakao.talk.commerce.ui.gift.BaseCommerceGiftActivity, ry0.AbstractC3052o
    public void P5(WebView webView) {
        WebSettings settings;
        super.P5(webView);
        if (webView != null && (settings = webView.getSettings()) != null) {
            settings.setCacheMode(-1);
        }
        if (webView != null) {
            webView.setVerticalScrollBarEnabled(true);
            webView.setOverScrollMode(2);
            webView.requestDisallowInterceptTouchEvent(true);
        }
    }

    @Override // com.kakao.talk.commerce.ui.gift.BaseCommerceGiftActivity
    /* JADX INFO: renamed from: l6, reason: from getter */
    public boolean getIsGiftMini() {
        return this.isGiftMini;
    }

    @Override // com.kakao.talk.commerce.ui.gift.BaseCommerceGiftActivity, ry0.AbstractC3052o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }
}
