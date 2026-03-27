package ry0;

import Yv0.c;
import mx0.a;
import np.b;

/* JADX INFO: renamed from: op.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UpdateConfigUseCase_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C3020l implements c<C3019k> {
    public final a<b> a;

    public C3020l(a<b> aVar) {
        this.a = aVar;
    }

    public static C3020l a(a<b> aVar) {
        return new C3020l(aVar);
    }

    public static C3019k c(b bVar) {
        return new C3019k(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3019k get() {
        return c((b) this.a.get());
    }
}
