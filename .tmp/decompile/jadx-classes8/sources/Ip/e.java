package Ip;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TchAddDialogType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0017\u0010\u0007\u001a\u00020\u0000*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"LIp/d;", "", "b", "(LIp/d;)Ljava/lang/String;", "queryParamString", "a", "(LIp/d;)LIp/d;", "orDefault", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: compiled from: TchAddDialogType.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.FULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.MINI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.CHAT_BUBBLE_MINI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.WITH_COUPON.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public static final d a(d dVar) {
        return dVar == null ? d.FULL : dVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String b(d dVar) throws NoWhenBranchMatchedException {
        Intrinsics.j(dVar, "<this>");
        int i = a.a[dVar.ordinal()];
        if (i == 1) {
            return "default";
        }
        if (i == 2 || i == 3 || i == 4) {
            return "simple";
        }
        throw new NoWhenBranchMatchedException();
    }
}
