package ry0;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Yr.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MasterDatabaseExecutor.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"LYr/c1;", "Ljava/util/concurrent/ThreadFactory;", "", "namePrefix", "Ljava/lang/ThreadLocal;", "", "threadLocalSetter", "<init>", "(Ljava/lang/String;Ljava/lang/ThreadLocal;)V", "Ljava/lang/Runnable;", "runnable", "Ljava/lang/Thread;", "newThread", "(Ljava/lang/Runnable;)Ljava/lang/Thread;", "C", "Ljava/lang/String;", "D", "Ljava/lang/ThreadLocal;", "Ljava/util/concurrent/atomic/AtomicInteger;", "E", "Ljava/util/concurrent/atomic/AtomicInteger;", "counter", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThreadFactoryC1487c1 implements ThreadFactory {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final String namePrefix;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final ThreadLocal<Boolean> threadLocalSetter;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final AtomicInteger counter;

    public ThreadFactoryC1487c1(String str, ThreadLocal<Boolean> threadLocal) {
        Intrinsics.j(str, "namePrefix");
        Intrinsics.j(threadLocal, "threadLocalSetter");
        this.namePrefix = str;
        this.threadLocalSetter = threadLocal;
        this.counter = new AtomicInteger(1);
    }

    public static final void b(ThreadFactoryC1487c1 threadFactoryC1487c1, Runnable runnable) {
        threadFactoryC1487c1.threadLocalSetter.set(Boolean.TRUE);
        try {
            runnable.run();
        } finally {
            threadFactoryC1487c1.threadLocalSetter.remove();
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        Intrinsics.j(runnable, "runnable");
        return new Thread(new Runnable() { // from class: Yr.b1
            @Override // java.lang.Runnable
            public final void run() {
                ThreadFactoryC1487c1.b(this.C, runnable);
            }
        }, this.namePrefix + "-" + this.counter.getAndIncrement());
    }
}
