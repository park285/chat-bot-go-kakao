package y90;

import android.content.Context;
import com.kakao.sdk.auth.model.Prompt;
import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PayKakaoTokenManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Deprecated
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J(\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H¦@¢\u0006\u0004\b\b\u0010\tJ8\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00042\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H¦@¢\u0006\u0004\b\f\u0010\rJ2\u0010\u0011\u001a\u00020\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H&¢\u0006\u0004\b\u001c\u0010\u001dJ,\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u001e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u001f\u0010 R\u001e\u0010$\u001a\u0004\u0018\u00010\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010\u001b¨\u0006%"}, d2 = {"Ly90/a;", "", "Landroid/content/Context;", "context", "", "", "serviceTerms", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "l", "(Landroid/content/Context;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/sdk/auth/model/Prompt;", "prompts", "n", "(Landroid/content/Context;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authCode", "scope", "prompt", "m", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "o", "()Z", "kakaoTokenEntity", "", "k", "(Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;)V", "j", "()V", "Lkotlin/Result;", "q", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "()Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "setKakaoToken", "kakaoToken", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: y90.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayKakaoTokenManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0511a {
        public static /* synthetic */ Object a(a aVar, String str, String str2, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getKakaoAuthCode-0E7RQCE");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = "none";
            }
            return aVar.q(str, str2, continuation);
        }

        public static /* synthetic */ Object b(a aVar, String str, String str2, String str3, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loginWithKakaoRestApi");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                str3 = "none";
            }
            return aVar.m(str, str2, str3, continuation);
        }
    }

    PayKakaoTokenEntity c();

    void j();

    void k(PayKakaoTokenEntity kakaoTokenEntity);

    Object l(Context context, List<String> list, Continuation<? super PayKakaoTokenEntity> continuation);

    Object m(String str, String str2, String str3, Continuation<? super PayKakaoTokenEntity> continuation);

    Object n(Context context, List<? extends Prompt> list, List<String> list2, Continuation<? super PayKakaoTokenEntity> continuation);

    boolean o();

    Object p(Continuation<? super PayKakaoTokenEntity> continuation);

    Object q(String str, String str2, Continuation<? super Result<String>> continuation);
}
