package ry0;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.b;

/* JADX INFO: renamed from: Ur.C, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ThreadUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u00060\u0011j\u0002`\u00122\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"LUr/C;", "", "<init>", "()V", "", "maxDepth", "", "b", "(I)Ljava/lang/String;", "startIdx", "c", "(II)Ljava/lang/String;", "", "millis", "", "d", "(J)Z", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sb", "Ljava/lang/StackTraceElement;", "element", "a", "(Ljava/lang/StringBuilder;Ljava/lang/StackTraceElement;)Ljava/lang/StringBuilder;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1066C {
    public static final C1066C a = new C1066C();

    @JvmStatic
    public static final String b(int maxDepth) {
        return c(2, maxDepth);
    }

    @JvmStatic
    public static final String c(int startIdx, int maxDepth) {
        StringBuilder sb = new StringBuilder("\n");
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int iM = b.m(maxDepth, stackTrace.length);
        if (startIdx > iM) {
            startIdx = iM;
        }
        while (startIdx < iM) {
            C1066C c1066c = a;
            sb.append("\t");
            Intrinsics.i(sb, "append(...)");
            StackTraceElement stackTraceElement = stackTrace[startIdx];
            Intrinsics.i(stackTraceElement, "get(...)");
            c1066c.a(sb, stackTraceElement).append("\n");
            startIdx++;
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final boolean d(long millis) {
        try {
            Thread.sleep(millis);
            return true;
        } catch (InterruptedException unused) {
            return false;
        }
    }

    public final StringBuilder a(StringBuilder sb, StackTraceElement element) {
        sb.append(element.getClassName() + ".");
        sb.append(element.getMethodName());
        sb.append(" (");
        sb.append(element.getFileName());
        sb.append(":");
        sb.append(element.getLineNumber() + ")");
        return sb;
    }
}
