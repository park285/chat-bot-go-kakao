package ry0;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: hp.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UnreadCountInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010#\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001eR\u0016\u0010 \u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001fR\u0016\u0010\"\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0016\u0010#\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010!R\u0016\u0010$\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010!R(\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lhp/l1;", "", "Lhp/t;", "chatRoom", "<init>", "(Lhp/t;)V", "Lhp/f0;", "updater", "", "count", "", "readLogId", "lastLogId", "", "f", "(Lhp/f0;IJJ)Z", "logId", "c", "(Lhp/f0;J)Z", "d", "b", "()I", "a", "", "e", "(Lhp/f0;)V", "h", "()V", "i", "(J)V", "Lhp/t;", "I", "unreadCount", "J", "unreadCountReadLogId", "unreadCountLastLogId", "realLastLogId", "", "Ljava/util/Set;", "getUnreadLogIds", "()Ljava/util/Set;", "setUnreadLogIds", "(Ljava/util/Set;)V", "unreadLogIds", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2704l1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final C2730t chatRoom;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int unreadCount;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public long unreadCountReadLogId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long unreadCountLastLogId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long realLastLogId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Set<Long> unreadLogIds;

    public C2704l1(C2730t c2730t) {
        Intrinsics.j(c2730t, "chatRoom");
        this.chatRoom = c2730t;
        this.unreadLogIds = new HashSet();
    }

    public static /* synthetic */ boolean g(C2704l1 c2704l1, C2681f0 c2681f0, int i, long j, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            c2681f0 = null;
        }
        return c2704l1.f(c2681f0, i, j, j2);
    }

    public final synchronized int a() {
        return this.unreadCount + this.unreadLogIds.size();
    }

    public final synchronized int b() {
        return Math.min(this.unreadCount + this.unreadLogIds.size(), 300);
    }

    public final synchronized boolean c(C2681f0 updater, long logId) {
        int iB = b();
        if (logId <= this.unreadCountLastLogId) {
            return false;
        }
        this.realLastLogId = Math.max(this.realLastLogId, logId);
        this.unreadLogIds.add(Long.valueOf(logId));
        if (iB != b()) {
            e(updater);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:3:0x0001, B:8:0x000a, B:10:0x0014, B:17:0x0039, B:19:0x0056, B:20:0x0059, B:14:0x001b, B:16:0x0021), top: B:26:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean d(ry0.C2681f0 r11, long r12) {
        /*
            r10 = this;
            monitor-enter(r10)
            long r0 = r10.unreadCountReadLogId     // Catch: java.lang.Throwable -> L18
            int r0 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r1 = 0
            if (r0 >= 0) goto La
            monitor-exit(r10)
            return r1
        La:
            int r0 = r10.b()     // Catch: java.lang.Throwable -> L18
            long r2 = r10.unreadCountLastLogId     // Catch: java.lang.Throwable -> L18
            int r2 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r2 < 0) goto L1b
            r10.unreadCount = r1     // Catch: java.lang.Throwable -> L18
        L16:
            r8 = r12
            goto L39
        L18:
            r0 = move-exception
            r11 = r0
            goto L5f
        L1b:
            long r2 = r10.unreadCountReadLogId     // Catch: java.lang.Throwable -> L18
            int r2 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r2 <= 0) goto L16
            com.kakao.talk.db.model.chatlog.d r3 = com.kakao.talk.db.model.chatlog.d.a     // Catch: java.lang.Throwable -> L18
            hp.t r2 = r10.chatRoom     // Catch: java.lang.Throwable -> L18
            long r4 = r2.getId()     // Catch: java.lang.Throwable -> L18
            long r6 = r10.unreadCountReadLogId     // Catch: java.lang.Throwable -> L18
            r8 = r12
            int r12 = r3.p1(r4, r6, r8)     // Catch: java.lang.Throwable -> L18
            int r13 = r10.unreadCount     // Catch: java.lang.Throwable -> L18
            int r13 = r13 - r12
            int r12 = java.lang.Math.max(r1, r13)     // Catch: java.lang.Throwable -> L18
            r10.unreadCount = r12     // Catch: java.lang.Throwable -> L18
        L39:
            r10.unreadCountReadLogId = r8     // Catch: java.lang.Throwable -> L18
            long r12 = r10.unreadCountLastLogId     // Catch: java.lang.Throwable -> L18
            long r12 = java.lang.Math.max(r8, r12)     // Catch: java.lang.Throwable -> L18
            r10.unreadCountLastLogId = r12     // Catch: java.lang.Throwable -> L18
            long r12 = r10.realLastLogId     // Catch: java.lang.Throwable -> L18
            long r1 = r10.unreadCountReadLogId     // Catch: java.lang.Throwable -> L18
            long r12 = java.lang.Math.max(r12, r1)     // Catch: java.lang.Throwable -> L18
            r10.realLastLogId = r12     // Catch: java.lang.Throwable -> L18
            r10.h()     // Catch: java.lang.Throwable -> L18
            int r12 = r10.b()     // Catch: java.lang.Throwable -> L18
            if (r0 == r12) goto L59
            r10.e(r11)     // Catch: java.lang.Throwable -> L18
        L59:
            r10.i(r8)     // Catch: java.lang.Throwable -> L18
            monitor-exit(r10)
            r10 = 1
            return r10
        L5f:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L18
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2704l1.d(hp.f0, long):boolean");
    }

    public final void e(C2681f0 updater) {
        if (updater != null) {
            updater.q();
            updater.j("unread_count", b());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x003e A[Catch: all -> 0x0014, TryCatch #0 {, blocks: (B:9:0x000c, B:18:0x001a, B:23:0x0022, B:27:0x002c, B:31:0x0032, B:33:0x003e, B:36:0x0044, B:37:0x004a, B:39:0x0065, B:40:0x0068), top: B:46:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0044 A[Catch: all -> 0x0014, TryCatch #0 {, blocks: (B:9:0x000c, B:18:0x001a, B:23:0x0022, B:27:0x002c, B:31:0x0032, B:33:0x003e, B:36:0x0044, B:37:0x004a, B:39:0x0065, B:40:0x0068), top: B:46:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065 A[Catch: all -> 0x0014, TryCatch #0 {, blocks: (B:9:0x000c, B:18:0x001a, B:23:0x0022, B:27:0x002c, B:31:0x0032, B:33:0x003e, B:36:0x0044, B:37:0x004a, B:39:0x0065, B:40:0x0068), top: B:46:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean f(ry0.C2681f0 r6, int r7, long r8, long r10) {
        /*
            r5 = this;
            monitor-enter(r5)
            r0 = 0
            if (r7 >= 0) goto L6
            monitor-exit(r5)
            return r0
        L6:
            r1 = 1
            int r3 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r3 > 0) goto L16
            long r3 = r5.unreadCountLastLogId     // Catch: java.lang.Throwable -> L14
            int r3 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r3 >= 0) goto L16
            monitor-exit(r5)
            return r0
        L14:
            r6 = move-exception
            goto L6e
        L16:
            int r1 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r1 > 0) goto L22
            long r1 = r5.unreadCountReadLogId     // Catch: java.lang.Throwable -> L14
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 >= 0) goto L22
            monitor-exit(r5)
            return r0
        L22:
            long r1 = r5.unreadCountReadLogId     // Catch: java.lang.Throwable -> L14
            int r3 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r3 != 0) goto L32
            int r1 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r1 != 0) goto L32
            int r1 = r5.unreadCount     // Catch: java.lang.Throwable -> L14
            if (r1 != r7) goto L32
            monitor-exit(r5)
            return r0
        L32:
            int r0 = r5.b()     // Catch: java.lang.Throwable -> L14
            r5.unreadCount = r7     // Catch: java.lang.Throwable -> L14
            r1 = 0
            int r7 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r7 <= 0) goto L40
            r5.unreadCountReadLogId = r8     // Catch: java.lang.Throwable -> L14
        L40:
            int r7 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r7 <= 0) goto L4a
            long r10 = java.lang.Math.max(r10, r8)     // Catch: java.lang.Throwable -> L14
            r5.unreadCountLastLogId = r10     // Catch: java.lang.Throwable -> L14
        L4a:
            long r10 = r5.realLastLogId     // Catch: java.lang.Throwable -> L14
            long r1 = r5.unreadCountReadLogId     // Catch: java.lang.Throwable -> L14
            long r10 = java.lang.Math.max(r10, r1)     // Catch: java.lang.Throwable -> L14
            r5.realLastLogId = r10     // Catch: java.lang.Throwable -> L14
            long r1 = r5.unreadCountLastLogId     // Catch: java.lang.Throwable -> L14
            long r10 = java.lang.Math.max(r10, r1)     // Catch: java.lang.Throwable -> L14
            r5.realLastLogId = r10     // Catch: java.lang.Throwable -> L14
            r5.h()     // Catch: java.lang.Throwable -> L14
            int r7 = r5.b()     // Catch: java.lang.Throwable -> L14
            if (r0 == r7) goto L68
            r5.e(r6)     // Catch: java.lang.Throwable -> L14
        L68:
            r5.i(r8)     // Catch: java.lang.Throwable -> L14
            monitor-exit(r5)
            r5 = 1
            return r5
        L6e:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L14
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2704l1.f(hp.f0, int, long, long):boolean");
    }

    public final void h() {
        Iterator<Long> it = this.unreadLogIds.iterator();
        while (it.hasNext()) {
            long jLongValue = it.next().longValue();
            if (jLongValue <= this.unreadCountLastLogId || jLongValue <= this.unreadCountReadLogId) {
                it.remove();
            }
        }
    }

    public final void i(long readLogId) {
        if (this.unreadCount == 0) {
            C2718p1.p(this.chatRoom.getId());
        } else {
            C2718p1.C(this.chatRoom.getId(), readLogId);
        }
    }
}
