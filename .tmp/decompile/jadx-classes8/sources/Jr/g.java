package Jr;

import Ir.j;

/* JADX INFO: compiled from: UserLocalDataSourceImpl_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class g implements Yv0.c<f> {
    public final mx0.a<j> a;

    public g(mx0.a<j> aVar) {
        this.a = aVar;
    }

    public static g a(mx0.a<j> aVar) {
        return new g(aVar);
    }

    public static f c(j jVar) {
        return new f(jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((j) this.a.get());
    }
}
