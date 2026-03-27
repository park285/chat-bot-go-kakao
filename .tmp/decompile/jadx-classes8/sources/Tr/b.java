package Tr;

import Yv0.c;

/* JADX INFO: compiled from: UserProfileLocalDataSource_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class b implements c<a> {
    public final mx0.a<Sr.b> a;

    public b(mx0.a<Sr.b> aVar) {
        this.a = aVar;
    }

    public static b a(mx0.a<Sr.b> aVar) {
        return new b(aVar);
    }

    public static a c(Sr.b bVar) {
        return new a(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Sr.b) this.a.get());
    }
}
