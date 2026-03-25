package v90;

import android.content.Context;
import kotlin.Metadata;
import ry0.C2995f;
import ry0.InterfaceC2882d;

/* JADX INFO: compiled from: OAuthComponent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001:\u0001\u001dJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lv90/c;", "", "Ln90/f;", "oAuthManager", "", "b", "(Ln90/f;)V", "Lw90/b;", "j", "()Lw90/b;", "Lw90/f;", "c", "()Lw90/f;", "Lk90/d;", "h", "()Lk90/d;", "Lj90/a;", "g", "()Lj90/a;", "Lcom/kakaopay/account/sdk/client/pay/a;", "d", "()Lcom/kakaopay/account/sdk/client/pay/a;", "Lh90/a;", "e", "()Lh90/a;", "Ll90/a;", "f", "()Ll90/a;", "Lm90/a;", "a", "()Lm90/a;", "Le90/a;", "i", "()Le90/a;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c {

    /* JADX INFO: compiled from: OAuthComponent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lv90/c$a;", "", "Landroid/content/Context;", "applicationContext", "Lv90/c;", "create", "(Landroid/content/Context;)Lv90/c;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        c create(Context applicationContext);
    }

    m90.a a();

    void b(C2995f oAuthManager);

    w90.f c();

    com.kakaopay.account.sdk.client.pay.a d();

    h90.a e();

    l90.a f();

    j90.a g();

    InterfaceC2882d h();

    e90.a i();

    w90.b j();
}
