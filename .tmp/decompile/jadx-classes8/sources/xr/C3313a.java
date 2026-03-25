package xr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xr.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultBubbleBehavior.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\f¨\u0006\r"}, d2 = {"Lxr/a;", "Lxr/c;", "Lxr/d;", "animationManager", "<init>", "(Lxr/d;)V", "", "a", "()V", "c", "d", "b", "Lxr/d;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3313a implements InterfaceC3315c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final C3316d animationManager;

    public C3313a(C3316d c3316d) {
        Intrinsics.j(c3316d, "animationManager");
        this.animationManager = c3316d;
    }

    @Override // xr.InterfaceC3315c
    public void a() {
        this.animationManager.e();
    }

    @Override // xr.InterfaceC3315c
    public void c() {
        this.animationManager.c();
    }

    @Override // xr.InterfaceC3315c
    public void b() {
    }

    @Override // xr.InterfaceC3315c
    public void d() {
    }
}
