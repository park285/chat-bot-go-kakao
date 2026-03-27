package p90;

import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenAuthEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PayKakaoAuthCodeException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0007\n\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lp90/i;", "", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenAuthEntity;", "response", "<init>", "(Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenAuthEntity;)V", "C", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenAuthEntity;", "c", "()Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenAuthEntity;", "Lp90/a;", "Lp90/b;", "Lp90/e;", "Lp90/f;", "Lp90/g;", "Lp90/h;", "Lp90/l;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class i extends Throwable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final PayKakaoTokenAuthEntity response;

    public /* synthetic */ i(PayKakaoTokenAuthEntity payKakaoTokenAuthEntity, DefaultConstructorMarker defaultConstructorMarker) {
        this(payKakaoTokenAuthEntity);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final PayKakaoTokenAuthEntity getResponse() {
        return this.response;
    }

    public i(PayKakaoTokenAuthEntity payKakaoTokenAuthEntity) {
        this.response = payKakaoTokenAuthEntity;
    }
}
