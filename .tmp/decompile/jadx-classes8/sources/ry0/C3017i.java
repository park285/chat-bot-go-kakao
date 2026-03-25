package ry0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import np.b;
import rx0.a;

/* JADX INFO: renamed from: op.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UpdateCommerceBannerLastShownUseCase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086B¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lop/i;", "", "Lnp/b;", "shopperRepository", "<init>", "(Lnp/b;)V", "", "uid", "", "a", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lnp/b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3017i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final b shopperRepository;

    public C3017i(b bVar) {
        Intrinsics.j(bVar, "shopperRepository");
        this.shopperRepository = bVar;
    }

    public final Object a(long j, Continuation<? super Unit> continuation) {
        Object objM = this.shopperRepository.m(j, continuation);
        return objM == a.f() ? objM : Unit.a;
    }
}
