package ry0;

import androidx.lifecycle.X;
import mx0.a;
import ry0.InterfaceC1576a;

/* JADX INFO: renamed from: gu.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaViewDetailViewModel_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2574i {
    public final a<InterfaceC1576a> a;

    public C2574i(a<InterfaceC1576a> aVar) {
        this.a = aVar;
    }

    public static C2574i a(a<InterfaceC1576a> aVar) {
        return new C2574i(aVar);
    }

    public static C2573h c(X x, InterfaceC1576a interfaceC1576a) {
        return new C2573h(x, interfaceC1576a);
    }

    public C2573h b(X x) {
        return c(x, (InterfaceC1576a) this.a.get());
    }
}
