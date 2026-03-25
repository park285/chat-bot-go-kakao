package ry0;

import Dr.a;
import Dr.c;
import android.net.Uri;
import android.webkit.ValueCallback;
import com.kakao.talk.commerce.base.BaseCommerceWebView;
import com.kakao.tv.player.KakaoTVSDK;
import com.kakao.tv.player.model.VideoRequest;
import com.kakao.tv.sis.KakaoTVSis;
import com.kakao.tv.sis.button.RestoreButtonMediator;
import com.kakao.tv.sis.flow.SisFlowDelegate;
import com.kakao.tv.sis.listener.RestoreButtonListener;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Ep.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommercePipHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"LEp/o;", "", "<init>", "()V", "", "url", "", "b", "(Ljava/lang/String;)Z", "videoUrl", "returnUrl", "isMute", "", "d", "(Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/kakao/talk/commerce/base/BaseCommerceWebView;", "webView", "c", "(Lcom/kakao/talk/commerce/base/BaseCommerceWebView;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0633o {
    public static final C0633o a = new C0633o();

    /* JADX INFO: renamed from: Ep.o$a */
    /* JADX INFO: compiled from: CommercePipHelper.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ep/o$a", "Lcom/kakao/tv/sis/button/RestoreButtonMediator;", "Lcom/kakao/tv/sis/button/RestoreButtonMediator$ButtonData;", "b", "()Lcom/kakao/tv/sis/button/RestoreButtonMediator$ButtonData;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends RestoreButtonMediator {
        public final /* synthetic */ String c;

        /* JADX INFO: renamed from: Ep.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CommercePipHelper.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ep/o$a$a", "Lcom/kakao/tv/sis/listener/RestoreButtonListener;", "", "callbackValue", "", "a", "(Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0015a implements RestoreButtonListener {
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public void a(String callbackValue) throws NoWhenBranchMatchedException {
                if (callbackValue != null) {
                    c.a(Uri.parse(callbackValue), KakaoTVSDK.a.j(), null, false, a.b.a);
                }
            }
        }

        public a(String str) {
            this.c = str;
        }

        public RestoreButtonMediator.ButtonData b() {
            return new RestoreButtonMediator.ButtonData(RestoreButtonMediator.CallbackType.ShoppingLive, this.c, new C0015a());
        }
    }

    public static final void e(String str) {
        if (str == null || str.length() == 0 || Intrinsics.e(str, "null")) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            a.d(e50.a.e(jSONObject, "videoUrl"), e50.a.e(jSONObject, "returnUrl"), jSONObject.optBoolean("mute", true));
        } catch (JSONException unused) {
        }
    }

    public final boolean b(String url) {
        return N20.c.g(url, new String[]{".kakao.com", ".daum.net"});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(BaseCommerceWebView webView) {
        if (webView == 0) {
            return;
        }
        webView.evaluateJavascript("webview.commerce.data.pipInfo", new ValueCallback() { // from class: Ep.n
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                C0633o.e((String) obj);
            }
        });
    }

    public final void d(String videoUrl, String returnUrl, boolean isMute) {
        if (videoUrl == null || videoUrl.length() == 0 || !b(returnUrl)) {
            return;
        }
        KakaoTVSis kakaoTVSis = KakaoTVSis.a;
        KakaoTVSis.B(KakaoTVSDK.a.j(), "kakao_shopping_live", new VideoRequest.Builder(videoUrl).build(), (SisFlowDelegate) null, false, new a(returnUrl), 2, Boolean.valueOf(isMute), false, (List) null, 792, (Object) null);
    }
}
