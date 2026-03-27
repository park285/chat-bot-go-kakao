package f90;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayOAuthClientModule.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lf90/e;", "", "<init>", "()V", "Lmx0/a;", "Lcom/kakaopay/account/sdk/client/kakao/a;", "restClientProvider", "Lh90/e;", "sdkClientProvider", "Lh90/a;", "a", "(Lmx0/a;Lmx0/a;)Lh90/a;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: compiled from: PayOAuthClientModule.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[El0.f.values().length];
            try {
                iArr[El0.f.TALK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[El0.f.APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[El0.f.BIZ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[El0.f.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final h90.a a(mx0.a<com.kakaopay.account.sdk.client.kakao.a> restClientProvider, mx0.a<h90.e> sdkClientProvider) throws NoWhenBranchMatchedException {
        Intrinsics.j(restClientProvider, "restClientProvider");
        Intrinsics.j(sdkClientProvider, "sdkClientProvider");
        int i = a.a[El0.d.a.f().ordinal()];
        if (i == 1) {
            Object obj = restClientProvider.get();
            Intrinsics.i(obj, "get(...)");
            return (h90.a) obj;
        }
        if (i == 2 || i == 3) {
            Object obj2 = sdkClientProvider.get();
            Intrinsics.i(obj2, "get(...)");
            return (h90.a) obj2;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        Object obj3 = restClientProvider.get();
        Intrinsics.i(obj3, "get(...)");
        return (h90.a) obj3;
    }
}
