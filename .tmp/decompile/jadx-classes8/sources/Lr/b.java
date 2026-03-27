package Lr;

import Yv0.c;
import com.kakao.talk.core.user.data.remote.service.FriendsService;
import com.kakao.talk.core.user.data.remote.service.FriendsUpdateService;

/* JADX INFO: compiled from: UserRemoteDataSource_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class b implements c<a> {
    public final mx0.a<FriendsService> a;
    public final mx0.a<Nr.a> b;
    public final mx0.a<FriendsUpdateService> c;

    public b(mx0.a<FriendsService> aVar, mx0.a<Nr.a> aVar2, mx0.a<FriendsUpdateService> aVar3) {
        this.a = aVar;
        this.b = aVar2;
        this.c = aVar3;
    }

    public static b a(mx0.a<FriendsService> aVar, mx0.a<Nr.a> aVar2, mx0.a<FriendsUpdateService> aVar3) {
        return new b(aVar, aVar2, aVar3);
    }

    public static a c(FriendsService friendsService, Nr.a aVar, FriendsUpdateService friendsUpdateService) {
        return new a(friendsService, aVar, friendsUpdateService);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((FriendsService) this.a.get(), (Nr.a) this.b.get(), (FriendsUpdateService) this.c.get());
    }
}
