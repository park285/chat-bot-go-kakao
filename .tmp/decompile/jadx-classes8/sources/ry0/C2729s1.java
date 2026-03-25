package ry0;

import Tp.a;
import com.kakao.talk.core.util.ThrowableExecutors;
import eA.C1938i;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.ThreadFactoryC1087l;

/* JADX INFO: renamed from: hp.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: WatermarkBatchJobs.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eR.\u0010\u0011\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010R(\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00120\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0016¨\u0006\u0018"}, d2 = {"Lhp/s1;", "", "<init>", "()V", "Lhp/t;", "chatRoom", "", "userId", "watermark", "", "b", "(Lhp/t;JJ)V", "chatId", "d", "(J)V", "", "Ljava/util/Map;", "watermarkJobs", "Ljava/util/concurrent/ScheduledFuture;", "c", "futureList", "Ljava/util/concurrent/ScheduledExecutorService;", "Ljava/util/concurrent/ScheduledExecutorService;", "executor", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2729s1 {
    public static final C2729s1 a = new C2729s1();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Map<Long, Map<Long, Long>> watermarkJobs = new HashMap();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static Map<Long, ScheduledFuture<?>> futureList = new HashMap();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static ScheduledExecutorService executor = ThrowableExecutors.e(3, new ThreadFactoryC1087l("WatermarkBatchJobThread", null, false, 6, null));
    public static final int e = 8;

    public static final void c(long j) {
        a.d(j);
    }

    public final synchronized void b(C2730t chatRoom, long userId, long watermark) {
        try {
            Intrinsics.j(chatRoom, "chatRoom");
            final long id = chatRoom.getId();
            Map<Long, Map<Long, Long>> map = watermarkJobs;
            Map<Long, Long> map2 = map.get(Long.valueOf(id));
            if (map2 == null) {
                HashMap map3 = new HashMap();
                map3.put(Long.valueOf(userId), Long.valueOf(watermark));
                map.put(Long.valueOf(id), map3);
                long j = chatRoom.U0().getActiveMembersCount() <= 5 ? 2000L : chatRoom.U0().getActiveMembersCount() <= 10 ? 4000L : 6000L;
                ScheduledFuture<?> scheduledFuture = futureList.get(Long.valueOf(id));
                if (scheduledFuture == null || scheduledFuture.isDone() || scheduledFuture.isCancelled()) {
                    futureList.put(Long.valueOf(id), executor.schedule(new Runnable() { // from class: hp.r1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C2729s1.c(id);
                        }
                    }, j, TimeUnit.MILLISECONDS));
                }
            } else {
                map2.put(Long.valueOf(userId), Long.valueOf(watermark));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d(long chatId) {
        try {
            try {
                try {
                    Map<Long, Map<Long, Long>> map = watermarkJobs;
                    Map<Long, Long> map2 = map.get(Long.valueOf(chatId));
                    if (map2 != null && !map2.isEmpty()) {
                        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(chatId);
                        if (c2730tD0 != null) {
                            C2681f0.f(c2730tD0.O3(map2), null, 1, null).get();
                            a.a.b(new C1938i(34, Long.valueOf(chatId)));
                        }
                        map2.clear();
                    }
                    futureList.put(Long.valueOf(chatId), null);
                    map.put(Long.valueOf(chatId), null);
                } catch (Exception unused) {
                    futureList.put(Long.valueOf(chatId), null);
                    watermarkJobs.put(Long.valueOf(chatId), null);
                }
            } catch (Throwable th) {
                futureList.put(Long.valueOf(chatId), null);
                watermarkJobs.put(Long.valueOf(chatId), null);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
