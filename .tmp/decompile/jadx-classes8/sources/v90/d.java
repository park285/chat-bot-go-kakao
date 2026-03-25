package v90;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayKeyModule.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lv90/d;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "kakaoKey", "b", "(Ljava/lang/String;)Ljava/lang/String;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d {

    /* JADX INFO: compiled from: PayKeyModule.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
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

    public final String a() {
        return a.a[El0.d.a.c().ordinal()] == 1 ? "74d0c8b76f80b9051f45a167be5ce7ef" : "b24fba66610671dbee7af91dcfc29ac3";
    }

    public final String b(String kakaoKey) {
        Intrinsics.j(kakaoKey, "kakaoKey");
        return "kakao" + kakaoKey + "://oauth";
    }
}
