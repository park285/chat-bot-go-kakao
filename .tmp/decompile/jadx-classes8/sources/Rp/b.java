package Rp;

import Xq.y2;

/* JADX INFO: compiled from: PreferencesModule_ProvideTalkPreferencesFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class b implements Yv0.c<y2> {
    public final a a;

    public b(a aVar) {
        this.a = aVar;
    }

    public static b a(a aVar) {
        return new b(aVar);
    }

    public static y2 c(a aVar) {
        return (y2) Yv0.f.f(aVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y2 get() {
        return c(this.a);
    }
}
