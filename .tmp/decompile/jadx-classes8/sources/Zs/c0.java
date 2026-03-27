package Zs;

import Yv0.c;
import Yv0.f;
import com.kakao.talk.drawer.DrawerFeature;
import mx0.a;

/* JADX INFO: compiled from: DrawerFeatureModule_ProvideDrawerFeatureFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class c0 implements c<DrawerFeature> {
    public final a<Y> a;

    public c0(a<Y> aVar) {
        this.a = aVar;
    }

    public static c0 a(a<Y> aVar) {
        return new c0(aVar);
    }

    public static DrawerFeature c(Y y) {
        return (DrawerFeature) f.f(b0.a.a(y));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DrawerFeature get() {
        return c((Y) this.a.get());
    }
}
