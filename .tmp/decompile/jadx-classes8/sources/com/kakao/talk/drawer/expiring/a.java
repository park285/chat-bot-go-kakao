package com.kakao.talk.drawer.expiring;

import com.kakao.talk.drawer.DrawerFeature;
import com.kakao.talk.drawer.expiring.ExpiringMediaException;
import com.kakao.talk.drawer.expiring.a;
import em.t;
import iy0.l;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.InterfaceC1576a;

/* JADX INFO: compiled from: ExpiringMediaConditionChecker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u001d\u0010\u0018J\u0010\u0010\u001e\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u001e\u0010\u0018J\u001b\u0010!\u001a\n  *\u0004\u0018\u00010\u001f0\u001f*\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001b\u0010.\u001a\u00020\u001f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010-R#\u00103\u001a\n  *\u0004\u0018\u00010/0/8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010'\u001a\u0004\b1\u00102R\u001b\u00106\u001a\u00020\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010'\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/kakao/talk/drawer/expiring/a;", "", "LZt/a;", "alarmLogRepository", "<init>", "(LZt/a;)V", "", "", "alertOffVersion", "", "f", "(Ljava/util/List;)V", "Lcom/kakao/talk/featureconfig/model/TargetUser;", "targetUser", "l", "(Lcom/kakao/talk/featureconfig/model/TargetUser;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "minIntervalDays", "k", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "alertTriggerHour", "e", "", "i", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mediaCount", "minMediaCountForAlert", "j", "(II)V", "g", "h", "Ljava/time/LocalDateTime;", "kotlin.jvm.PlatformType", "s", "(J)Ljava/time/LocalDateTime;", "a", "LZt/a;", "Lcom/kakao/talk/drawer/DrawerFeature;", "b", "Lkotlin/Lazy;", "getDrawerFeature", "()Lcom/kakao/talk/drawer/DrawerFeature;", "drawerFeature", "c", "p", "()Ljava/time/LocalDateTime;", "now", "Ljava/time/ZoneId;", "d", "q", "()Ljava/time/ZoneId;", "zoneId", "o", "()J", "currentTimeMilli", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {
    public static final int g = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC1576a alarmLogRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy drawerFeature;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy now;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy zoneId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy currentTimeMilli;

    /* JADX INFO: compiled from: ExpiringMediaConditionChecker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ExpiringMediaConditionChecker", f = "ExpiringMediaConditionChecker.kt", l = {202, 119, 203}, m = "checkAlertTime")
    public static final class b extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public Object G;
        public int H;
        public boolean I;
        public boolean J;
        public /* synthetic */ Object K;
        public int M;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.K = obj;
            this.M |= Integer.MIN_VALUE;
            return a.this.e(0, this);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaConditionChecker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ExpiringMediaConditionChecker", f = "ExpiringMediaConditionChecker.kt", l = {160}, m = "checkCollectPastTime")
    public static final class c extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return a.this.g(this);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaConditionChecker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ExpiringMediaConditionChecker", f = "ExpiringMediaConditionChecker.kt", l = {202}, m = "checkDuplicateNotification")
    public static final class d extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return a.this.h(this);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaConditionChecker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ExpiringMediaConditionChecker", f = "ExpiringMediaConditionChecker.kt", l = {202, 203}, m = "checkMinInterval")
    public static final class e extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public int G;
        public long H;
        public /* synthetic */ Object I;
        public int K;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.I = obj;
            this.K |= Integer.MIN_VALUE;
            return a.this.k(0, this);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaConditionChecker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ExpiringMediaConditionChecker", f = "ExpiringMediaConditionChecker.kt", l = {202}, m = "checkTargetUser")
    public static final class f extends ContinuationImpl {
        public Object C;
        public Object D;
        public boolean E;
        public /* synthetic */ Object F;
        public int H;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return a.this.l(null, this);
        }
    }

    public a(InterfaceC1576a interfaceC1576a) {
        Intrinsics.j(interfaceC1576a, "alarmLogRepository");
        this.alarmLogRepository = interfaceC1576a;
        this.drawerFeature = LazyKt__LazyJVMKt.b(new Function0() { // from class: Vt.a
            public final Object invoke() {
                return a.n();
            }
        });
        this.now = LazyKt__LazyJVMKt.b(new Function0() { // from class: Vt.b
            public final Object invoke() {
                return a.r();
            }
        });
        this.zoneId = LazyKt__LazyJVMKt.b(new Function0() { // from class: Vt.c
            public final Object invoke() {
                return a.t();
            }
        });
        this.currentTimeMilli = LazyKt__LazyJVMKt.b(new Function0() { // from class: Vt.d
            public final Object invoke() {
                return Long.valueOf(a.m(this.C));
            }
        });
    }

    public static final long m(a aVar) {
        return aVar.p().atZone(aVar.q()).toInstant().toEpochMilli();
    }

    public static final DrawerFeature n() {
        return t.a().i();
    }

    public static final LocalDateTime r() {
        return LocalDateTime.now();
    }

    public static final ZoneId t() {
        return ZoneId.systemDefault();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00cb, code lost:
    
        if (r10.H(r11, r0) == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(int r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) throws com.kakao.talk.drawer.expiring.ExpiringMediaException.SkippedByAlertTimeNotReached {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.a.e(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void f(List<String> alertOffVersion) {
        Intrinsics.j(alertOffVersion, "alertOffVersion");
        if (alertOffVersion.contains("26.2.1")) {
            throw new ExpiringMediaException.DeniedAppVersion(l.o("\n                | current : 26.2.1\n                | denied : " + alertOffVersion + "\n            ", (String) null, 1, (Object) null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) throws com.kakao.talk.drawer.expiring.ExpiringMediaException.CannotCollectPastTime {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.kakao.talk.drawer.expiring.a.c
            if (r0 == 0) goto L13
            r0 = r7
            com.kakao.talk.drawer.expiring.a$c r0 = (com.kakao.talk.drawer.expiring.a.c) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            com.kakao.talk.drawer.expiring.a$c r0 = new com.kakao.talk.drawer.expiring.a$c
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r6 = r0.C
            com.kakao.talk.drawer.expiring.a r6 = (com.kakao.talk.drawer.expiring.a) r6
            kotlin.ResultKt.b(r7)
            goto L49
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.ResultKt.b(r7)
            Zt.a r7 = r6.alarmLogRepository
            uy0.g r7 = r7.c()
            r0.C = r6
            r0.F = r3
            java.lang.Object r7 = uy0.i.G(r7, r0)
            if (r7 != r1) goto L49
            return r1
        L49:
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r7 = kotlin.collections.CollectionsKt.firstOrNull(r7)
            Yt.d r7 = (Yt.ExpiringMediaAlarmLog) r7
            if (r7 == 0) goto L95
            long r0 = r7.getCreatedAt()
            long r4 = r6.o()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 > 0) goto L60
            goto L95
        L60:
            com.kakao.talk.drawer.expiring.ExpiringMediaException$CannotCollectPastTime r0 = new com.kakao.talk.drawer.expiring.ExpiringMediaException$CannotCollectPastTime
            java.time.LocalDateTime r1 = r6.p()
            long r4 = r7.getCreatedAt()
            java.time.LocalDateTime r6 = r6.s(r4)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r2 = "\n                | 최신 알람 로그가 현재 시간보다 미래입니다.\n                | 현재 : "
            r7.append(r2)
            r7.append(r1)
            java.lang.String r1 = "\n                | 마지막 로그 : "
            r7.append(r1)
            r7.append(r6)
            java.lang.String r6 = "\n            "
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r7 = 0
            java.lang.String r6 = iy0.l.o(r6, r7, r3, r7)
            r0.<init>(r6)
            throw r0
        L95:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.a.g(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) throws com.kakao.talk.drawer.expiring.DuplicateExpiringMediaAlarmException {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.a.h(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object i(Continuation<? super Long> continuation) throws ExpiringMediaException.MediaBackupActive {
        throw new ExpiringMediaException.MediaBackupActive("6차는 서랍유저 수집하지 않는다.");
    }

    public final void j(int mediaCount, int minMediaCountForAlert) throws ExpiringMediaException.EmptyMedia, ExpiringMediaException.NotEnoughMediaCount {
        if (mediaCount == 0) {
            throw new ExpiringMediaException.EmptyMedia("Expiring media is empty");
        }
        if (mediaCount >= minMediaCountForAlert) {
            return;
        }
        throw new ExpiringMediaException.NotEnoughMediaCount("mediaCount: " + mediaCount + ", minMediaCountForAlert: " + minMediaCountForAlert);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(int r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws com.kakao.talk.drawer.expiring.ExpiringMediaException.SkippedByMinInterval {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.a.k(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(com.kakao.talk.featureconfig.model.TargetUser r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.a.l(com.kakao.talk.featureconfig.model.TargetUser, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final long o() {
        return ((Number) this.currentTimeMilli.getValue()).longValue();
    }

    public final LocalDateTime p() {
        Object value = this.now.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (LocalDateTime) value;
    }

    public final ZoneId q() {
        return (ZoneId) this.zoneId.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.time.LocalDateTime] */
    public final LocalDateTime s(long j) {
        return Instant.ofEpochMilli(j).atZone(q()).toLocalDateTime();
    }
}
