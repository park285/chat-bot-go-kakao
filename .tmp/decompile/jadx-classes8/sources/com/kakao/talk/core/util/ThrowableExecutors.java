package com.kakao.talk.core.util;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThrowableExecutors.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0005\u0015\u0007\f\u0013\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ!\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0012\u0010\bJ\u001f\u0010\u0013\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/kakao/talk/core/util/ThrowableExecutors;", "", "<init>", "()V", "Ljava/util/concurrent/ThreadFactory;", "threadFactory", "Ljava/util/concurrent/ExecutorService;", "a", "(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;", "b", "", "nThreads", "d", "(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;", "corePoolSize", "Ljava/util/concurrent/ScheduledExecutorService;", "e", "(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ScheduledExecutorService;", "f", "c", "(Ljava/util/concurrent/ThreadFactory;I)Ljava/util/concurrent/ExecutorService;", "ThreadPoolException", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThrowableExecutors {
    public static final ThrowableExecutors a = new ThrowableExecutors();

    /* JADX INFO: compiled from: ThrowableExecutors.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/talk/core/util/ThrowableExecutors$ThreadPoolException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ThreadPoolException extends RuntimeException {
    }

    /* JADX INFO: compiled from: ThrowableExecutors.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/util/ThrowableExecutors$a;", "", "", "cause", "", "a", "(Ljava/lang/Throwable;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        void a(Throwable cause);
    }

    /* JADX INFO: compiled from: ThrowableExecutors.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/kakao/talk/core/util/ThrowableExecutors$b;", "", "<init>", "()V", "Ljava/lang/Thread;", "t", "Ljava/lang/Runnable;", "r", "", "b", "(Ljava/lang/Thread;Ljava/lang/Runnable;)V", "", "Lcom/kakao/talk/core/util/ThrowableExecutors$a;", "exceptionListener", "a", "(Ljava/lang/Runnable;Ljava/lang/Throwable;Lcom/kakao/talk/core/util/ThrowableExecutors$a;)V", "Ljava/lang/ThreadLocal;", "", "Ljava/lang/ThreadLocal;", "startTime", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final ThreadLocal<Long> startTime = new ThreadLocal<>();

        /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(java.lang.Runnable r1, java.lang.Throwable r2, com.kakao.talk.core.util.ThrowableExecutors.a r3) {
            /*
                r0 = this;
                java.lang.String r0 = "r"
                kotlin.jvm.internal.Intrinsics.j(r1, r0)
                if (r2 == 0) goto Lc
                boolean r0 = r2 instanceof com.kakao.talk.core.util.ThrowableExecutors.ThreadPoolException
                if (r0 == 0) goto L38
                goto L39
            Lc:
                boolean r0 = r1 instanceof java.util.concurrent.Future
                if (r0 == 0) goto L38
                java.util.concurrent.Future r1 = (java.util.concurrent.Future) r1     // Catch: java.util.concurrent.ExecutionException -> L1c java.lang.Throwable -> L38
                boolean r0 = r1.isDone()     // Catch: java.util.concurrent.ExecutionException -> L1c java.lang.Throwable -> L38
                if (r0 == 0) goto L38
                r1.get()     // Catch: java.util.concurrent.ExecutionException -> L1c java.lang.Throwable -> L38
                goto L38
            L1c:
                r0 = move-exception
                r2 = r0
                java.lang.Throwable r0 = r2.getCause()
                boolean r1 = r0 instanceof com.kakao.talk.core.util.ThrowableExecutors.ThreadPoolException
                if (r1 == 0) goto L27
                goto L39
            L27:
                boolean r0 = r0 instanceof java.lang.Error
                if (r0 != 0) goto L2c
                goto L38
            L2c:
                java.lang.Throwable r0 = r2.getCause()
                java.lang.String r1 = "null cannot be cast to non-null type java.lang.Error"
                kotlin.jvm.internal.Intrinsics.h(r0, r1)
                java.lang.Error r0 = (java.lang.Error) r0
                throw r0
            L38:
                r2 = 0
            L39:
                if (r2 == 0) goto L40
                if (r3 == 0) goto L40
                r3.a(r2)
            L40:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.util.ThrowableExecutors.b.a(java.lang.Runnable, java.lang.Throwable, com.kakao.talk.core.util.ThrowableExecutors$a):void");
        }

        public final void b(Thread t, Runnable r) {
            Intrinsics.j(t, "t");
            Intrinsics.j(r, "r");
            this.startTime.set(Long.valueOf(System.currentTimeMillis()));
        }
    }

    /* JADX INFO: compiled from: ThrowableExecutors.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/kakao/talk/core/util/ThrowableExecutors$c;", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "", "corePoolSize", "Ljava/util/concurrent/ThreadFactory;", "threadFactory", "Lcom/kakao/talk/core/util/ThrowableExecutors$a;", "exceptionListener", "<init>", "(ILjava/util/concurrent/ThreadFactory;Lcom/kakao/talk/core/util/ThrowableExecutors$a;)V", "Ljava/lang/Thread;", "t", "Ljava/lang/Runnable;", "r", "", "beforeExecute", "(Ljava/lang/Thread;Ljava/lang/Runnable;)V", "", "afterExecute", "(Ljava/lang/Runnable;Ljava/lang/Throwable;)V", "Lcom/kakao/talk/core/util/ThrowableExecutors$b;", "C", "Lcom/kakao/talk/core/util/ThrowableExecutors$b;", "jobs", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends ScheduledThreadPoolExecutor implements AutoCloseable {

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final b jobs;

        public c(int i, ThreadFactory threadFactory, a aVar) {
            super(i, threadFactory);
            this.jobs = new b();
            setKeepAliveTime(60L, TimeUnit.SECONDS);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void afterExecute(Runnable r, Throwable t) {
            Intrinsics.j(r, "r");
            super.afterExecute(r, t);
            this.jobs.a(r, t, null);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void beforeExecute(Thread t, Runnable r) {
            Intrinsics.j(t, "t");
            Intrinsics.j(r, "r");
            super.beforeExecute(t, r);
            this.jobs.b(t, r);
        }

        @Override // java.lang.AutoCloseable
        public /* synthetic */ void close() {
            T.c.a(this);
        }
    }

    /* JADX INFO: compiled from: ThrowableExecutors.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/kakao/talk/core/util/ThrowableExecutors$d;", "Ljava/util/concurrent/ThreadPoolExecutor;", "", "corePoolSize", "maximumPoolSize", "", "keepAliveTime", "Ljava/util/concurrent/TimeUnit;", "unit", "Ljava/util/concurrent/BlockingQueue;", "Ljava/lang/Runnable;", "workQueue", "Ljava/util/concurrent/ThreadFactory;", "factory", "Lcom/kakao/talk/core/util/ThrowableExecutors$a;", "exceptionListener", "<init>", "(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;Lcom/kakao/talk/core/util/ThrowableExecutors$a;)V", "Ljava/lang/Thread;", "t", "r", "", "beforeExecute", "(Ljava/lang/Thread;Ljava/lang/Runnable;)V", "", "afterExecute", "(Ljava/lang/Runnable;Ljava/lang/Throwable;)V", "Lcom/kakao/talk/core/util/ThrowableExecutors$b;", "C", "Lcom/kakao/talk/core/util/ThrowableExecutors$b;", "jobs", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends ThreadPoolExecutor implements AutoCloseable {
        public static final int D = 8;

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final b jobs;

        public d(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, a aVar) {
            super(i, i2, j, timeUnit, blockingQueue, threadFactory);
            this.jobs = new b();
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void afterExecute(Runnable r, Throwable t) {
            Intrinsics.j(r, "r");
            super.afterExecute(r, t);
            this.jobs.a(r, t, null);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void beforeExecute(Thread t, Runnable r) {
            Intrinsics.j(t, "t");
            Intrinsics.j(r, "r");
            super.beforeExecute(t, r);
            this.jobs.b(t, r);
        }

        @Override // java.lang.AutoCloseable
        public /* synthetic */ void close() {
            T.c.a(this);
        }
    }

    @JvmStatic
    public static final ExecutorService a(ThreadFactory threadFactory) {
        return new d(0, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory, null);
    }

    @JvmStatic
    public static final ExecutorService b(ThreadFactory threadFactory) {
        return new d(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory, null);
    }

    @JvmStatic
    public static final ExecutorService d(int nThreads, ThreadFactory threadFactory) {
        return new d(nThreads, nThreads, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, null);
    }

    @JvmStatic
    public static final ScheduledExecutorService e(int corePoolSize, ThreadFactory threadFactory) {
        return new c(corePoolSize, threadFactory, null);
    }

    public final ExecutorService c(ThreadFactory threadFactory, int corePoolSize) {
        return new d(corePoolSize, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory, null);
    }

    public final ExecutorService f(ThreadFactory threadFactory) {
        return new d(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, null);
    }
}
