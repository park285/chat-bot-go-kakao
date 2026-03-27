package an;

import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: an.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LogUtil.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lan/c;", "", "<init>", "()V", "", "len", "", "a", "(I)Ljava/lang/String;", "Ljava/util/Random;", "b", "Ljava/util/Random;", "RANDOM", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1581c {
    public static final C1581c a = new C1581c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static Random RANDOM = new Random();
    public static final int c = 8;

    public final String a(int len) {
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) {
            sb.append("abcdefghijklmnopqrstuvwxyz".charAt(RANDOM.nextInt(26)));
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }
}
