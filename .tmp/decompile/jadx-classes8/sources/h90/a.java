package h90;

import android.content.Context;
import android.content.Intent;
import com.kakaopay.account.sdk.client.kakao.PayKakaoLoginType;
import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity;
import d90.a;
import d90.c;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PayKakaoOAuthClient.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cJ4\u0010\n\u001a\u00020\t2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0004\b\n\u0010\u000bJ<\u0010\u000f\u001a\u00020\t2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0004\b\u000f\u0010\u0010J=\u0010\u0015\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00110\u00022\u0006\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00172\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0012H¦@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\tH¦@¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lh90/a;", "", "Lq/c;", "Ld90/c$b;", "launcher", "Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType;", "type", "", "prompt", "", "c", "(Lq/c;Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Intent;", "Landroid/content/Context;", "context", "f", "(Lq/c;Landroid/content/Context;Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld90/a$b;", "", "requiredTerms", "scopes", "e", "(Lq/c;ZLjava/lang/String;Ljava/lang/String;)V", "Lkotlin/Result;", "b", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refresh", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "a", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: h90.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: PayKakaoOAuthClient.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0007\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Lh90/a$a;", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", "Ljava/lang/String;", "a", "AUTHORIZE_CODE_REDIRECT_URL", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ Companion a;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final String AUTHORIZE_CODE_REDIRECT_URL;

        /* JADX INFO: renamed from: h90.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PayKakaoOAuthClient.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0371a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[El0.b.values().length];
                try {
                    iArr[El0.b.Sandbox.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                a = iArr;
            }
        }

        static {
            Companion companion = new Companion();
            a = companion;
            AUTHORIZE_CODE_REDIRECT_URL = "kakao" + companion.b() + "://oauth";
        }

        public final String a() {
            return AUTHORIZE_CODE_REDIRECT_URL;
        }

        public final String b() {
            return C0371a.a[El0.d.a.c().ordinal()] == 1 ? "74d0c8b76f80b9051f45a167be5ce7ef" : "b24fba66610671dbee7af91dcfc29ac3";
        }
    }

    /* JADX INFO: compiled from: PayKakaoOAuthClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        public static /* synthetic */ Object a(a aVar, String str, String str2, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: authorize-0E7RQCE");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            return aVar.b(str, str2, continuation);
        }

        public static /* synthetic */ Object b(a aVar, q.c cVar, Context context, PayKakaoLoginType payKakaoLoginType, String str, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: login");
            }
            if ((i & 8) != 0) {
                str = null;
            }
            return aVar.f(cVar, context, payKakaoLoginType, str, continuation);
        }

        public static /* synthetic */ Object c(a aVar, q.c cVar, PayKakaoLoginType payKakaoLoginType, String str, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: login");
            }
            if ((i & 4) != 0) {
                str = null;
            }
            return aVar.c(cVar, payKakaoLoginType, str, continuation);
        }
    }

    Object a(boolean z, Continuation<? super PayKakaoTokenEntity> continuation);

    Object b(String str, String str2, Continuation<? super Result<String>> continuation);

    Object c(q.c<c.Input> cVar, PayKakaoLoginType payKakaoLoginType, String str, Continuation<? super Unit> continuation);

    Object d(Continuation<? super Unit> continuation);

    void e(q.c<a.Input> launcher, boolean requiredTerms, String prompt, String scopes);

    Object f(q.c<Intent> cVar, Context context, PayKakaoLoginType payKakaoLoginType, String str, Continuation<? super Unit> continuation);
}
