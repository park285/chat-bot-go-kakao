package ry0;

import Yv0.c;
import mx0.a;
import np.b;

/* JADX INFO: renamed from: op.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GetCommerceBannerUseCase_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C3012d implements c<C3011c> {
    public final a<b> a;

    public C3012d(a<b> aVar) {
        this.a = aVar;
    }

    public static C3012d a(a<b> aVar) {
        return new C3012d(aVar);
    }

    public static C3011c c(b bVar) {
        return new C3011c(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3011c get() {
        return c((b) this.a.get());
    }
}
