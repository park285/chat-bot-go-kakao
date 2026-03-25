package Sp;

import com.kakao.talk.core.user.data.remote.service.FriendsService;

/* JADX INFO: compiled from: UserNetworkModule_ProvideFriendsServiceFactory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class j implements Yv0.c<FriendsService> {
    public final i a;

    public j(i iVar) {
        this.a = iVar;
    }

    public static j a(i iVar) {
        return new j(iVar);
    }

    public static FriendsService c(i iVar) {
        return (FriendsService) Yv0.f.f(iVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FriendsService get() {
        return c(this.a);
    }
}
