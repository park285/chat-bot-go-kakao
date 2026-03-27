package com.kakao.talk.core.loco;

import com.kakao.talk.core.loco.b;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import ry0.C1298d;
import uy0.C;
import uy0.Q;

/* JADX INFO: compiled from: LocoContext.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a#\u0010\b\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\f\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\" \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0015\u0010\u0017\u001a\u00020\u000f*\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Luy0/Q;", "Lcom/kakao/talk/core/loco/b$a;", "", "f", "(Luy0/Q;)V", "e", "", "blocked", "a", "(Luy0/Q;Z)V", "Lkotlin/time/Duration;", "current", "g", "(Luy0/Q;J)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/kakao/talk/core/loco/b;", "Ljava/util/concurrent/atomic/AtomicReference;", "d", "()Ljava/util/concurrent/atomic/AtomicReference;", "locoContext", "LXp/d;", "c", "(LXp/d;)Lcom/kakao/talk/core/loco/b;", "context", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class c {
    public static final AtomicReference<b> a = new AtomicReference<>(null);

    public static final void a(Q<b.Availability> q, boolean z) {
        Intrinsics.j(q, "<this>");
        C c = (C) q;
        while (true) {
            Object value = c.getValue();
            boolean z2 = z;
            if (c.compareAndSet(value, b.Availability.b((b.Availability) value, false, z2, false, null, 13, null))) {
                return;
            } else {
                z = z2;
            }
        }
    }

    public static /* synthetic */ void b(Q q, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        a(q, z);
    }

    public static final b c(C1298d c1298d) {
        Intrinsics.j(c1298d, "<this>");
        b bVar = a.get();
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalStateException("context can't be null");
    }

    public static final AtomicReference<b> d() {
        return a;
    }

    public static final void e(Q<b.Availability> q) {
        Object value;
        Intrinsics.j(q, "<this>");
        C c = (C) q;
        do {
            value = c.getValue();
        } while (!c.compareAndSet(value, b.Availability.b((b.Availability) value, false, false, true, null, 11, null)));
    }

    public static final void f(Q<b.Availability> q) {
        Object value;
        Intrinsics.j(q, "<this>");
        C c = (C) q;
        do {
            value = c.getValue();
        } while (!c.compareAndSet(value, b.Availability.b((b.Availability) value, true, false, false, null, 14, null)));
    }

    public static final void g(Q<b.Availability> q, long j) {
        Object value;
        Intrinsics.j(q, "$this$underMaintenance");
        C c = (C) q;
        do {
            value = c.getValue();
        } while (!c.compareAndSet(value, b.Availability.b((b.Availability) value, false, false, false, Duration.f(j), 7, null)));
    }

    public static /* synthetic */ void h(Q q, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            Duration.Companion companion = Duration.D;
            j = DurationKt.t(System.currentTimeMillis(), DurationUnit.MILLISECONDS);
        }
        g(q, j);
    }
}
