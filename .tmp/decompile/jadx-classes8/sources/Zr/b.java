package Zr;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DateConverter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LZr/b;", "", "<init>", "()V", "", "seconds", "Ljava/util/Date;", "a", "(J)Ljava/util/Date;", "date", "b", "(Ljava/util/Date;)J", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {
    public final Date a(long seconds) {
        return new Date(seconds * 1000);
    }

    public final long b(Date date) {
        Intrinsics.j(date, "date");
        return date.getTime() / 1000;
    }
}
