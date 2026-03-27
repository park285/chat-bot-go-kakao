package ry0;

import Yv0.c;
import mx0.a;
import np.b;

/* JADX INFO: renamed from: op.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GetCommerceBannerLastShownUseCase_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C3010b implements c<C3009a> {
    public final a<b> a;

    public C3010b(a<b> aVar) {
        this.a = aVar;
    }

    public static C3010b a(a<b> aVar) {
        return new C3010b(aVar);
    }

    public static C3009a c(b bVar) {
        return new C3009a(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3009a get() {
        return c((b) this.a.get());
    }
}
