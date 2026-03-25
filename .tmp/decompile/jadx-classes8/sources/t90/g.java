package t90;

import com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity;
import com.kakaopay.account.sdk.login.token.paytoken.PayFailToSaveTokenException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import w90.m;

/* JADX INFO: compiled from: PayTokenAuthorizationRepositoryImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000f¨\u0006\u0010"}, d2 = {"Lt90/g;", "Lw90/m;", "Ls90/b;", "encryptedPreferenceStorage", "<init>", "(Ls90/b;)V", "Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "b", "()Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "", "i", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payToken", "a", "(Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ls90/b;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class g implements m {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final s90.b encryptedPreferenceStorage;

    public g(s90.b bVar) {
        Intrinsics.j(bVar, "encryptedPreferenceStorage");
        this.encryptedPreferenceStorage = bVar;
    }

    @Override // w90.m
    public Object a(PayIndependenceTokenEntity payIndependenceTokenEntity, Continuation<? super Unit> continuation) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            s90.b bVar = this.encryptedPreferenceStorage;
            Ry0.b bVarG = zl0.e.a.g();
            bVarG.a();
            bVar.j(bVarG.b(PayIndependenceTokenEntity.INSTANCE.serializer(), payIndependenceTokenEntity));
            objB = Result.b(Unit.a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Throwable thE = Result.e(objB);
        if (thE != null) {
            Bl0.a.d(new PayFailToSaveTokenException(thE));
        }
        return Unit.a;
    }

    @Override // w90.m
    public PayIndependenceTokenEntity b() {
        Object objB;
        if (this.encryptedPreferenceStorage.h().length() == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.D;
            Ry0.b bVarG = zl0.e.a.g();
            String strH = this.encryptedPreferenceStorage.h();
            bVarG.a();
            objB = Result.b((PayIndependenceTokenEntity) bVarG.c(PayIndependenceTokenEntity.INSTANCE.serializer(), strH));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (Result.g(objB)) {
            objB = null;
        }
        PayIndependenceTokenEntity payIndependenceTokenEntity = (PayIndependenceTokenEntity) objB;
        if ((payIndependenceTokenEntity != null ? payIndependenceTokenEntity.getAccessToken() : null) != null) {
            return payIndependenceTokenEntity;
        }
        return null;
    }

    @Override // w90.m
    public Object i(Continuation<? super Unit> continuation) {
        Object objI = this.encryptedPreferenceStorage.i(continuation);
        return objI == rx0.a.f() ? objI : Unit.a;
    }
}
