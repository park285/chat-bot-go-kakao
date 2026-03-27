package ry0;

import androidx.lifecycle.X;
import mx0.a;
import ry0.InterfaceC1576a;

/* JADX INFO: renamed from: gu.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaViewModel_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2582l {
    public final a<InterfaceC1576a> a;

    public C2582l(a<InterfaceC1576a> aVar) {
        this.a = aVar;
    }

    public static C2582l a(a<InterfaceC1576a> aVar) {
        return new C2582l(aVar);
    }

    public static C2576k c(X x, InterfaceC1576a interfaceC1576a) {
        return new C2576k(x, interfaceC1576a);
    }

    public C2576k b(X x) {
        return c(x, (InterfaceC1576a) this.a.get());
    }
}
