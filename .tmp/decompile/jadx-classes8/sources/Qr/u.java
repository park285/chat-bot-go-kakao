package Qr;

import android.content.Context;

/* JADX INFO: compiled from: UserAddOrUpdateModelMapper_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class u implements Yv0.c<t> {
    public final mx0.a<Context> a;

    public u(mx0.a<Context> aVar) {
        this.a = aVar;
    }

    public static u a(mx0.a<Context> aVar) {
        return new u(aVar);
    }

    public static t c(Context context) {
        return new t(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((Context) this.a.get());
    }
}
