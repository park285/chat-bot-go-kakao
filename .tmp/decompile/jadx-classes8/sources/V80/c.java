package V80;

import W80.h;
import com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: PayAccountSwitchingComponent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\ba\u0018\u00002\u00020\u0001:\u0001\u0003J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LV80/c;", "", "LW80/h;", "a", "()LW80/h;", "Lcom/kakaopay/account/sameci/switching/presentation/PayAccountSwitchingActivity;", "activity", "", "b", "(Lcom/kakaopay/account/sameci/switching/presentation/PayAccountSwitchingActivity;)V", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c {

    /* JADX INFO: compiled from: PayAccountSwitchingComponent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LV80/c$a;", "", "", "tokenTransactionId", "LV80/c;", "create", "(Ljava/lang/String;)LV80/c;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        c create(String tokenTransactionId);
    }

    h a();

    void b(PayAccountSwitchingActivity activity);
}
