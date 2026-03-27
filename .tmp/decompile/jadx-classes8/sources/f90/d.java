package f90;

import android.content.Context;
import c3.h;

/* JADX INFO: compiled from: PayOAuthStorageProviderModule_ProvideDataStoreFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class d implements Yv0.c<h<h3.f>> {
    public final b a;
    public final mx0.a<Context> b;

    public d(b bVar, mx0.a<Context> aVar) {
        this.a = bVar;
        this.b = aVar;
    }

    public static d a(b bVar, mx0.a<Context> aVar) {
        return new d(bVar, aVar);
    }

    public static h<h3.f> c(b bVar, Context context) {
        return (h) Yv0.f.f(bVar.b(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h<h3.f> get() {
        return c(this.a, (Context) this.b.get());
    }
}
