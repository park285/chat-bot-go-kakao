package Kz0;

import Kz0.N;
import Kz0.e;
import Kz0.o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Source.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011¨\u0006\u0018"}, d2 = {"Lfq/x;", "LKz0/o;", "LKz0/N;", "source", "", "totalSize", "Lkotlin/Function2;", "", "progressListener", "<init>", "(LKz0/N;JLkotlin/jvm/functions/Function2;)V", "LKz0/e;", "sink", "byteCount", "n2", "(LKz0/e;J)J", "D", "J", "getTotalSize", "()J", "E", "Lkotlin/jvm/functions/Function2;", "F", "size", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class x extends o {

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final long totalSize;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final Function2<Long, Long, Unit> progressListener;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public long size;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public x(N n, long j, Function2<? super Long, ? super Long, Unit> function2) {
        super(n);
        Intrinsics.j(n, "source");
        Intrinsics.j(function2, "progressListener");
        this.totalSize = j;
        this.progressListener = function2;
    }

    public long n2(e sink, long byteCount) {
        Intrinsics.j(sink, "sink");
        long jN2 = super.n2(sink, byteCount);
        if (jN2 != -1) {
            long j = this.size + jN2;
            this.size = j;
            this.progressListener.invoke(Long.valueOf(j), Long.valueOf(this.totalSize));
        }
        return jN2;
    }
}
