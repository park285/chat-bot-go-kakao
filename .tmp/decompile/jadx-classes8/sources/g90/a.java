package g90;

import Kl0.c;
import com.kakaopay.account.sdk.login.data.model.PaySceneType;
import com.kakaopay.shared.error.exception.PayKickOutException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayOAuthKickout.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lg90/b;", "type", "Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "sceneType", "", "foregroundChecked", "Lcom/kakaopay/shared/error/exception/PayKickOutException;", "a", "(Lg90/b;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Z)Lcom/kakaopay/shared/error/exception/PayKickOutException;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final PayKickOutException a(b bVar, PaySceneType paySceneType, boolean z) {
        Intrinsics.j(bVar, "type");
        PayKickOutException payKickOutException = new PayKickOutException((String) null, 1, (DefaultConstructorMarker) null);
        String errorCode = bVar.getErrorCode();
        String name = paySceneType != null ? paySceneType.getName() : null;
        if (name == null) {
            name = "";
        }
        payKickOutException.J(new Kl0.a(errorCode, "로그인 하여 인증 정보를 갱신해주세요.", (c) null, true, true, name, Boolean.valueOf(z), 4, (DefaultConstructorMarker) null));
        return payKickOutException;
    }

    public static /* synthetic */ PayKickOutException b(b bVar, PaySceneType paySceneType, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            paySceneType = null;
        }
        if ((i & 4) != 0) {
            z = com.kakaopay.account.sdk.client.a.INSTANCE.a().getForegroundChecked();
        }
        return a(bVar, paySceneType, z);
    }
}
