package Zs;

import Yv0.c;
import Yv0.f;

/* JADX INFO: compiled from: DrawerDependenciesModule_ProvideDrawerFeatureDependenciesFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class O implements c<Y> {
    public final N a;

    public O(N n) {
        this.a = n;
    }

    public static O a(N n) {
        return new O(n);
    }

    public static Y c(N n) {
        return (Y) f.f(n.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Y get() {
        return c(this.a);
    }
}
