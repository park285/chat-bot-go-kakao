package ry0;

import com.kakao.talk.commerce.api.response.ShopperBanner;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import np.b;
import ry0.d0;
import uy0.g;
import uy0.i;

/* JADX INFO: renamed from: op.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GetCommerceBannerUseCase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0086\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\u000b"}, d2 = {"Lop/c;", "", "Lnp/b;", "shopperRepository", "<init>", "(Lnp/b;)V", "Luy0/g;", "Lcom/kakao/talk/commerce/api/response/ShopperBanner;", "a", "()Luy0/g;", "Lnp/b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3011c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final b shopperRepository;

    /* JADX INFO: renamed from: op.c$a */
    /* JADX INFO: compiled from: GetCommerceBannerUseCase.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/kakao/talk/commerce/api/response/ShopperBanner;", "banner", "consumed", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.commerce.api.usecase.GetCommerceBannerUseCase$invoke$1", f = "GetCommerceBannerUseCase.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class a extends SuspendLambda implements Function3<ShopperBanner, Long, Continuation<? super ShopperBanner>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public /* synthetic */ long E;

        public a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        public final Object a(ShopperBanner shopperBanner, long j, Continuation<? super ShopperBanner> continuation) {
            a aVar = new a(continuation);
            aVar.D = shopperBanner;
            aVar.E = j;
            return aVar.invokeSuspend(Unit.a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((ShopperBanner) obj, ((Number) obj2).longValue(), (Continuation) obj3);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            ShopperBanner shopperBanner = (ShopperBanner) this.D;
            long j = this.E;
            if (shopperBanner == null || shopperBanner.getUid() <= j) {
                return null;
            }
            return shopperBanner;
        }
    }

    public C3011c(b bVar) {
        Intrinsics.j(bVar, "shopperRepository");
        this.shopperRepository = bVar;
    }

    public final g<ShopperBanner> a() {
        return i.V(i.S(this.shopperRepository.d(), this.shopperRepository.e(), new a(null)), d0.b());
    }
}
