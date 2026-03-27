package ry0;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ry0.C1560c;

/* JADX INFO: renamed from: Zq.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LoggerReporter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u001aB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0010¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u000eH\u0010¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0019¨\u0006\u001b"}, d2 = {"LZq/j;", "LZq/c$c;", "Lkotlin/Function0;", "", "shouldReport", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", "context", "", "userId", "", "b", "(Landroid/content/Context;J)V", "", "screen", "category", "state", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "throwable", "from", "d", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "Lkotlin/jvm/functions/Function0;", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1570j extends C1560c.AbstractC0200c {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function0<Boolean> shouldReport;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1570j(Function0<Boolean> function0) {
        super(null, 1, null);
        Intrinsics.j(function0, "shouldReport");
        this.shouldReport = function0;
    }

    @Override // ry0.C1560c.AbstractC0200c
    public void b(Context context, long userId) {
        Intrinsics.j(context, "context");
    }

    @Override // ry0.C1560c.AbstractC0200c
    public void c(String screen, String category, String state) {
        Intrinsics.j(screen, "screen");
        Intrinsics.j(category, "category");
        Intrinsics.j(state, "state");
    }

    @Override // ry0.C1560c.AbstractC0200c
    public void d(Throwable throwable, String from) {
        Intrinsics.j(throwable, "throwable");
        if (((Boolean) this.shouldReport.invoke()).booleanValue()) {
            throwable.getMessage();
        }
    }
}
