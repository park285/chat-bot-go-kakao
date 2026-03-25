package ry0;

import com.kakao.talk.commerce.api.response.ShopperGnb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np.b;
import uy0.g;

/* JADX INFO: renamed from: op.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GetCommerceOptionsMenuUseCase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lop/e;", "", "Lnp/b;", "shopperRepository", "<init>", "(Lnp/b;)V", "Luy0/g;", "Lcom/kakao/talk/commerce/api/response/ShopperGnb;", "a", "()Luy0/g;", "Lnp/b;", "getShopperRepository", "()Lnp/b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3013e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final b shopperRepository;

    public C3013e(b bVar) {
        Intrinsics.j(bVar, "shopperRepository");
        this.shopperRepository = bVar;
    }

    public final g<ShopperGnb> a() {
        return this.shopperRepository.i();
    }
}
