package ry0;

import kotlin.Metadata;

/* JADX INFO: renamed from: Zq.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CrashReporter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LZq/i;", "", "", "throwable", "", "from", "", "a", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC1569i {

    /* JADX INFO: renamed from: Zq.i$a */
    /* JADX INFO: compiled from: CrashReporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ void a(InterfaceC1569i interfaceC1569i, Throwable th, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report");
            }
            if ((i & 2) != 0) {
                str = null;
            }
            interfaceC1569i.a(th, str);
        }
    }

    void a(Throwable throwable, String from);
}
