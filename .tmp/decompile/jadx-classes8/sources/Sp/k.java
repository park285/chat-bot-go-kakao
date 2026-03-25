package Sp;

import com.kakao.talk.core.user.data.remote.service.FriendsUpdateService;

/* JADX INFO: compiled from: UserNetworkModule_ProvideFriendsUpdateServiceFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class k implements Yv0.c<FriendsUpdateService> {
    public final i a;

    public k(i iVar) {
        this.a = iVar;
    }

    public static k a(i iVar) {
        return new k(iVar);
    }

    public static FriendsUpdateService c(i iVar) {
        return (FriendsUpdateService) Yv0.f.f(iVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FriendsUpdateService get() {
        return c(this.a);
    }
}
