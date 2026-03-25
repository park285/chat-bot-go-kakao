package u90;

import com.kakaopay.account.sdk.login.data.net.response.PayAccountResponse;
import com.kakaopay.account.sdk.login.data.net.response.PayMeHashResponse;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p90.PayAccountEntity;
import p90.PayMeHashEntity;

/* JADX INFO: compiled from: PayAccountMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/kakaopay/account/sdk/login/data/net/response/PayMeHashResponse;", "Lp90/o;", "c", "(Lcom/kakaopay/account/sdk/login/data/net/response/PayMeHashResponse;)Lp90/o;", "Lcom/kakaopay/account/sdk/login/data/net/response/PayAccountResponse;", "Lp90/c;", "b", "(Lcom/kakaopay/account/sdk/login/data/net/response/PayAccountResponse;)Lp90/c;", "", "a", "(Ljava/lang/String;)Ljava/lang/String;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final String a(String str) {
        String str2 = new SimpleDateFormat("yyyy.MM.dd HH:mm").format(new Date(Long.parseLong(str)));
        Intrinsics.i(str2, "format(...)");
        return str2;
    }

    public static final PayAccountEntity b(PayAccountResponse payAccountResponse) {
        Intrinsics.j(payAccountResponse, "<this>");
        String payAccountId = payAccountResponse.getPayAccountId();
        String email = payAccountResponse.getEmail();
        if (email == null) {
            email = "";
        }
        return new PayAccountEntity(payAccountId, email, a(payAccountResponse.getLastAccessAt()), payAccountResponse.getPayAccountStatusCode(), payAccountResponse.getStatusText());
    }

    public static final PayMeHashEntity c(PayMeHashResponse payMeHashResponse) {
        Intrinsics.j(payMeHashResponse, "<this>");
        return new PayMeHashEntity(payMeHashResponse.getResult());
    }
}
