package ry0;

import com.kakao.talk.core.net.ApiException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import retrofit2.d;
import retrofit2.f;
import retrofit2.w;
import ry0.InterfaceC0704d;

/* JADX INFO: renamed from: Gq.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiCall.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\bH\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\r2\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u001b\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"LGq/a;", "", "T", "Lretrofit2/d;", "LGq/d;", "proxy", "<init>", "(Lretrofit2/d;)V", "Lretrofit2/w;", "execute", "()Lretrofit2/w;", "Lretrofit2/f;", "callback", "", "j0", "(Lretrofit2/f;)V", "", "E2", "()Z", "cancel", "()V", "A", "clone", "()Lretrofit2/d;", "Lokhttp3/Request;", "request", "()Lokhttp3/Request;", "C", "Lretrofit2/d;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0701a<T> implements d<InterfaceC0704d<? extends T>> {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final d<T> proxy;

    public C0701a(d<T> dVar) {
        Intrinsics.j(dVar, "proxy");
        this.proxy = dVar;
    }

    public boolean A() {
        return this.proxy.A();
    }

    public boolean E2() {
        return this.proxy.E2();
    }

    public void cancel() {
        this.proxy.cancel();
    }

    public w<InterfaceC0704d<T>> execute() {
        throw new UnsupportedOperationException();
    }

    public void j0(f<InterfaceC0704d<T>> callback) {
        Intrinsics.j(callback, "callback");
        try {
            w wVarExecute = this.proxy.execute();
            Object objA = wVarExecute.a();
            callback.onResponse(this, w.j((!wVarExecute.g() || objA == null) ? new InterfaceC0704d.Failure(new ApiException(wVarExecute.b(), wVarExecute.h(), null, 4, null)) : InterfaceC0704d.b.a(InterfaceC0704d.b.b(objA))));
        } catch (Exception e) {
            callback.onResponse(this, w.j(new InterfaceC0704d.Failure(e)));
        }
    }

    public Request request() {
        Request request = this.proxy.request();
        Intrinsics.i(request, "request(...)");
        return request;
    }

    public d<InterfaceC0704d<T>> clone() {
        d dVarClone = this.proxy.clone();
        Intrinsics.i(dVarClone, "clone(...)");
        return new C0701a(dVarClone);
    }
}
