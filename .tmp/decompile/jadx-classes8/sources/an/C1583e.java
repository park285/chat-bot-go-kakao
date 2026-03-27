package an;

import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: an.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusLeverageLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u0016\u0010\b\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"", "len", "", "b", "(I)Ljava/lang/String;", "Ljava/util/Random;", "a", "Ljava/util/Random;", "RANDOM", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C1583e {
    public static Random a = new Random();

    public static final String b(int i) {
        StringBuilder sb = new StringBuilder(i);
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("abcdefghijklmnopqrstuvwxyz".charAt(a.nextInt(26)));
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }
}
