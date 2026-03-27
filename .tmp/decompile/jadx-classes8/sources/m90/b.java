package m90;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2995f;
import ry0.InterfaceC2882d;

/* JADX INFO: compiled from: PayUuidProviderImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u000f"}, d2 = {"Lm90/b;", "Lm90/a;", "Lk90/d;", "storage", "<init>", "(Lk90/d;)V", "", "a", "()Ljava/lang/String;", "b", "", "g", "()V", "c", "Lk90/d;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC2882d storage;

    public b(InterfaceC2882d interfaceC2882d) {
        Intrinsics.j(interfaceC2882d, "storage");
        this.storage = interfaceC2882d;
    }

    @Override // m90.a
    public String a() {
        return com.kakaopay.account.sdk.client.a.INSTANCE.a().p() ? this.storage.a() : C2995f.INSTANCE.a().q();
    }

    @Override // m90.a
    public String b() {
        return com.kakaopay.account.sdk.client.a.INSTANCE.a().p() ? this.storage.m() : C2995f.INSTANCE.a().E();
    }

    @Override // m90.a
    public void c() {
        if (com.kakaopay.account.sdk.client.a.INSTANCE.a().p()) {
            this.storage.l();
        } else {
            C2995f.INSTANCE.a().p0();
        }
    }

    @Override // m90.a
    public void g() {
        if (com.kakaopay.account.sdk.client.a.INSTANCE.a().p()) {
            this.storage.g();
        } else {
            C2995f.INSTANCE.a().m();
        }
    }
}
