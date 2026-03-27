package ry0;

import java.lang.Thread;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ur.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KakaoThreadFactory.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"LUr/l;", "Ljava/util/concurrent/ThreadFactory;", "", "threadPoolPrefix", "", "priority", "", "catchUncaughtException", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Z)V", "Ljava/lang/Runnable;", "r", "Ljava/lang/Thread;", "newThread", "(Ljava/lang/Runnable;)Ljava/lang/Thread;", "C", "Ljava/lang/String;", "D", "Ljava/lang/Integer;", "Ljava/util/concurrent/atomic/AtomicInteger;", "E", "Ljava/util/concurrent/atomic/AtomicInteger;", "threadNumber", "Ljava/lang/Thread$UncaughtExceptionHandler;", "F", "Ljava/lang/Thread$UncaughtExceptionHandler;", "uncaughtExceptionHandler", "b", "()Ljava/lang/String;", "name", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThreadFactoryC1087l implements ThreadFactory {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final String threadPoolPrefix;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Integer priority;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final AtomicInteger threadNumber;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Thread.UncaughtExceptionHandler uncaughtExceptionHandler;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ThreadFactoryC1087l(String str, Integer num) {
        this(str, num, false, 4, null);
        Intrinsics.j(str, "threadPoolPrefix");
    }

    public final String b() {
        return this.threadPoolPrefix + "-" + this.threadNumber.getAndIncrement();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable r) {
        Intrinsics.j(r, "r");
        Thread thread = new Thread(Thread.currentThread().getThreadGroup(), r, b());
        thread.setDaemon(false);
        Integer num = this.priority;
        if (num != null && num.intValue() >= 1 && this.priority.intValue() <= 10) {
            thread.setPriority(this.priority.intValue());
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.uncaughtExceptionHandler;
        if (uncaughtExceptionHandler != null) {
            thread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
        }
        return thread;
    }

    @JvmOverloads
    public ThreadFactoryC1087l(String str, Integer num, boolean z) {
        Intrinsics.j(str, "threadPoolPrefix");
        this.threadPoolPrefix = str;
        this.priority = num;
        this.threadNumber = new AtomicInteger(1);
        this.uncaughtExceptionHandler = z ? new Thread.UncaughtExceptionHandler() { // from class: Ur.k
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                ThreadFactoryC1087l.c(thread, th);
            }
        } : null;
    }

    public /* synthetic */ ThreadFactoryC1087l(String str, Integer num, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? true : z);
    }

    public static final void c(Thread thread, Throwable th) {
    }
}
