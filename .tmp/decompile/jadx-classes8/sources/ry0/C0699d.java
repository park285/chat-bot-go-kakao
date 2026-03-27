package ry0;

import Yv0.c;
import mx0.a;
import ry0.K;

/* JADX INFO: renamed from: Gp.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SendBroadcastUseCase_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C0699d implements c<C0698c> {
    public final a<K> a;

    public C0699d(a<K> aVar) {
        this.a = aVar;
    }

    public static C0699d a(a<K> aVar) {
        return new C0699d(aVar);
    }

    public static C0698c c(K k) {
        return new C0698c(k);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0698c get() {
        return c((K) this.a.get());
    }
}
