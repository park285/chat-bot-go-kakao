package r90;

import android.net.Uri;
import com.kakaopay.account.sdk.login.data.net.response.PayKakaoTokenAuthResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayKakaoTokenAuthResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroid/net/Uri;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoTokenAuthResponse;", "a", "(Landroid/net/Uri;)Lcom/kakaopay/account/sdk/login/data/net/response/PayKakaoTokenAuthResponse;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class b {
    public static final PayKakaoTokenAuthResponse a(Uri uri) {
        Intrinsics.j(uri, "<this>");
        String queryParameter = uri.getQueryParameter("code");
        if (queryParameter == null) {
            queryParameter = "";
        }
        String queryParameter2 = uri.getQueryParameter("state");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        String queryParameter3 = uri.getQueryParameter("error");
        if (queryParameter3 == null) {
            queryParameter3 = "";
        }
        String queryParameter4 = uri.getQueryParameter("error_description");
        return new PayKakaoTokenAuthResponse(queryParameter, queryParameter2, queryParameter3, queryParameter4 != null ? queryParameter4 : "");
    }
}
