package Zs;

import com.kakao.talk.application.App;
import com.kakao.talk.drawer.DrawerFeature;
import com.kakao.talk.drawer.di.DrawerFeatureProvider;
import com.kakao.talk.log.noncrash.DFMNonCrashException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.C1560c;
import ry0.InterfaceC1569i;

/* JADX INFO: compiled from: DrawerFeatureModule.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LZs/b0;", "", "<init>", "()V", "LZs/Y;", "dependencies", "Lcom/kakao/talk/drawer/DrawerFeature;", "a", "(LZs/Y;)Lcom/kakao/talk/drawer/DrawerFeature;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b0 {
    public static final b0 a = new b0();

    public final DrawerFeature a(Y dependencies) {
        Intrinsics.j(dependencies, "dependencies");
        try {
            Object obj = Class.forName("rs.a").getDeclaredField("INSTANCE").get(null);
            Intrinsics.h(obj, "null cannot be cast to non-null type com.kakao.talk.drawer.di.DrawerFeatureProvider");
            return (DrawerFeature) ((DrawerFeatureProvider) obj).get(dependencies);
        } catch (Throwable th) {
            InterfaceC1569i.a.a(C1560c.a.j(), new DFMNonCrashException("Couldn't load the com.kakao.talk.drawer.DaggerDrawerFeatureProvider", th), null, 2, null);
            return new X(App.I.a());
        }
    }
}
