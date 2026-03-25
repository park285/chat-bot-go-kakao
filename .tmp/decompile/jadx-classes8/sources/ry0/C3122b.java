package ry0;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* JADX INFO: renamed from: rA.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DailyRandomTimeScheduler.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rR#\u0010\u0014\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0017\u001a\n \u000f*\u0004\u0018\u00010\b0\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"LrA/b;", "", "<init>", "()V", "", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isToday", "Ljava/time/LocalDateTime;", "c", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateToday", "d", "(Z)Ljava/time/LocalDateTime;", "Ljava/time/ZoneId;", "kotlin.jvm.PlatformType", "a", "Lkotlin/Lazy;", "f", "()Ljava/time/ZoneId;", "zoneId", "e", "()Ljava/time/LocalDateTime;", "now", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3122b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy zoneId = LazyKt__LazyJVMKt.b(new Function0() { // from class: rA.a
        public final Object invoke() {
            return C3122b.h();
        }
    });

    /* JADX INFO: renamed from: rA.b$a */
    /* JADX INFO: compiled from: DailyRandomTimeScheduler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.featureconfig.DailyRandomTimeScheduler", f = "DailyRandomTimeScheduler.kt", l = {53}, m = "fetchRandomTime")
    public static final class a extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C3122b.this.c(false, this);
        }
    }

    /* JADX INFO: renamed from: rA.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DailyRandomTimeScheduler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.featureconfig.DailyRandomTimeScheduler", f = "DailyRandomTimeScheduler.kt", l = {27, 31, 39}, m = "isScheduledTimeReached")
    public static final class C0469b extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public C0469b(Continuation<? super C0469b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C3122b.this.g(this);
        }
    }

    public static final ZoneId h() {
        return ZoneId.systemDefault();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(boolean r7, kotlin.coroutines.Continuation<? super java.time.LocalDateTime> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ry0.C3122b.a
            if (r0 == 0) goto L13
            r0 = r8
            rA.b$a r0 = (ry0.C3122b.a) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            rA.b$a r0 = new rA.b$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r6 = r0.C
            java.time.LocalDateTime r6 = (java.time.LocalDateTime) r6
            kotlin.ResultKt.b(r8)
            return r6
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.ResultKt.b(r8)
            java.time.LocalDateTime r7 = r6.d(r7)
            java.util.Objects.toString(r7)
            java.time.ZoneId r6 = r6.f()
            java.time.ZonedDateTime r6 = r7.atZone(r6)
            java.time.Instant r6 = r6.toInstant()
            long r4 = r6.toEpochMilli()
            Xq.y2 r6 = Xq.y2.C
            Xq.l1 r6 = r6.z()
            Z40.a r6 = r6.S()
            java.lang.Long r8 = kotlin.coroutines.jvm.internal.Boxing.e(r4)
            r0.C = r7
            r0.F = r3
            java.lang.Object r6 = r6.set(r8, r0)
            if (r6 != r1) goto L68
            return r1
        L68:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C3122b.c(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final LocalDateTime d(boolean generateToday) {
        LocalDateTime localDateTimeE = e();
        if (!generateToday) {
            localDateTimeE = localDateTimeE.plusDays(1L);
        }
        LocalDateTime localDateTimeAtTime = localDateTimeE.toLocalDate().atTime(0, 0, 0);
        LocalDateTime localDateTimeAtTime2 = localDateTimeE.toLocalDate().atTime(23, 59, 59, 999000000);
        ChronoUnit chronoUnit = ChronoUnit.MILLIS;
        LocalDateTime localDateTimePlus = localDateTimeAtTime.plus(Random.C.r(chronoUnit.between(localDateTimeAtTime, localDateTimeAtTime2) + 1), (TemporalUnit) chronoUnit);
        if (localDateTimePlus.isAfter(localDateTimeAtTime2)) {
            Intrinsics.g(localDateTimeAtTime2);
            return localDateTimeAtTime2;
        }
        Intrinsics.g(localDateTimePlus);
        return localDateTimePlus;
    }

    public final LocalDateTime e() {
        return LocalDateTime.now(f());
    }

    public final ZoneId f() {
        return (ZoneId) this.zoneId.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0081, code lost:
    
        if (r9 == r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009f, code lost:
    
        if (r8.c(false, r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof ry0.C3122b.C0469b
            if (r0 == 0) goto L13
            r0 = r9
            rA.b$b r0 = (ry0.C3122b.C0469b) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            rA.b$b r0 = new rA.b$b
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L48
            if (r2 == r5) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            kotlin.ResultKt.b(r9)
            goto La2
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            java.lang.Object r8 = r0.C
            rA.b r8 = (ry0.C3122b) r8
            kotlin.ResultKt.b(r9)
            goto L84
        L40:
            java.lang.Object r8 = r0.C
            rA.b r8 = (ry0.C3122b) r8
            kotlin.ResultKt.b(r9)
            goto L64
        L48:
            kotlin.ResultKt.b(r9)
            Xq.y2 r9 = Xq.y2.C
            Xq.l1 r9 = r9.z()
            Z40.a r9 = r9.S()
            uy0.g r9 = r9.invoke()
            r0.C = r8
            r0.F = r5
            java.lang.Object r9 = uy0.i.I(r9, r0)
            if (r9 != r1) goto L64
            goto La1
        L64:
            java.lang.Long r9 = (java.lang.Long) r9
            if (r9 == 0) goto L79
            long r6 = r9.longValue()
            java.time.Instant r9 = java.time.Instant.ofEpochMilli(r6)
            java.time.ZoneId r2 = r8.f()
            java.time.LocalDateTime r9 = java.time.LocalDateTime.ofInstant(r9, r2)
            goto L86
        L79:
            r0.C = r8
            r0.F = r4
            java.lang.Object r9 = r8.c(r5, r0)
            if (r9 != r1) goto L84
            goto La1
        L84:
            java.time.LocalDateTime r9 = (java.time.LocalDateTime) r9
        L86:
            java.util.Objects.toString(r9)
            java.time.LocalDateTime r2 = r8.e()
            boolean r9 = r2.isBefore(r9)
            r2 = 0
            if (r9 == 0) goto L96
            r5 = r2
            goto La2
        L96:
            r9 = 0
            r0.C = r9
            r0.F = r3
            java.lang.Object r8 = r8.c(r2, r0)
            if (r8 != r1) goto La2
        La1:
            return r1
        La2:
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C3122b.g(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
