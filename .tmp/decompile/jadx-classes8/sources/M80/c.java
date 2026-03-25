package M80;

import com.kakaopay.account.sameci.PaySameCiActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: SameCiComponent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\ba\u0018\u00002\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LM80/c;", "", "Lcom/kakaopay/account/sameci/PaySameCiActivity;", "paySameCiActivity", "", "a", "(Lcom/kakaopay/account/sameci/PaySameCiActivity;)V", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c {

    /* JADX INFO: compiled from: SameCiComponent.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J-\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LM80/c$a;", "", "", "tokenTransactionId", "", "startContacts", "fromAccountSwitching", "LM80/c;", "a", "(Ljava/lang/String;ZZ)LM80/c;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        c a(String tokenTransactionId, boolean startContacts, boolean fromAccountSwitching);
    }

    void a(PaySameCiActivity paySameCiActivity);
}
