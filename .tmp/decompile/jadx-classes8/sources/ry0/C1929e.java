package ry0;

import Xq.y2;
import com.kakao.talk.core.tracker.data.local.S2EventDatabase;
import er.C2042a;
import er.C2043b;
import fr.e;
import gr.TrackEvent;
import hr.C2745a;
import ir.InterfaceC2829a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Random;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C1147l;
import uy0.B;
import uy0.I;

/* JADX INFO: renamed from: dr.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Tracker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ>\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\u0017\u0010\fJ\u0010\u0010\u0018\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\u0018\u0010\fJ\u0010\u0010\u0019\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\u0019\u0010\fJ\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001d2\u0012\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\u0004\"\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0003J\u0018\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b$\u0010\fJ\u0010\u0010%\u001a\u00020\nH\u0082@¢\u0006\u0004\b%\u0010\fJ\u0010\u0010&\u001a\u00020\nH\u0082@¢\u0006\u0004\b&\u0010\fR\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010(R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010+R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010/R\u001b\u00105\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u00102\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Ldr/e;", "Ldr/b;", "<init>", "()V", "", "Lir/a;", "snapshots", "", "d", "([Lir/a;)V", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "pageId", "", "actionId", "", "metaData", "", "timeStamp", "e", "(Ljava/lang/String;ILjava/util/Map;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "g", "b", "f", "(Ljava/lang/String;)V", "excludedPageIds", "", "h", "([Ljava/lang/String;)Ljava/util/List;", "i", "maxEventCount", "p", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "n", "m", "", "Ljava/util/List;", "snapshotList", "Ler/a;", "Ler/a;", "s2EventRepository", "Luy0/B;", "Lgr/e;", "Luy0/B;", "trackEventFlow", "Ler/b;", "Lkotlin/Lazy;", "o", "()Ler/b;", "tracePageRepository", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1929e implements InterfaceC1926b {
    public static final C1929e b = new C1929e();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final List<InterfaceC2829a> snapshotList = new ArrayList();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final C2042a s2EventRepository = new C2042a(new e(S2EventDatabase.INSTANCE.c().P()), new C2745a());

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final B<TrackEvent> trackEventFlow = I.b(200, 0, (ty0.a) null, 6, (Object) null);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Lazy tracePageRepository = LazyKt__LazyJVMKt.b(new Function0() { // from class: dr.d
        public final Object invoke() {
            return C1929e.r();
        }
    });
    public static final int g = 8;

    /* JADX INFO: renamed from: dr.e$a */
    /* JADX INFO: compiled from: Tracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.tracker.TrackerImpl", f = "Tracker.kt", l = {216, 217}, m = "enableEnqueue")
    public static final class a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return C1929e.this.m(this);
        }
    }

    /* JADX INFO: renamed from: dr.e$b */
    /* JADX INFO: compiled from: Tracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.tracker.TrackerImpl", f = "Tracker.kt", l = {116, 120, 125}, m = "isFireTime")
    public static final class b extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C1929e.this.a(this);
        }
    }

    /* JADX INFO: renamed from: dr.e$c */
    /* JADX INFO: compiled from: Tracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.tracker.TrackerImpl", f = "Tracker.kt", l = {167, 169, 170}, m = "saveAndSend")
    public static final class c extends ContinuationImpl {
        public Object C;
        public int D;
        public /* synthetic */ Object E;
        public int G;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return C1929e.this.p(0, this);
        }
    }

    /* JADX INFO: renamed from: dr.e$d */
    /* JADX INFO: compiled from: Tracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.tracker.TrackerImpl", f = "Tracker.kt", l = {160, 163}, m = "sendWithSnapshot")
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
            return C1929e.this.b(this);
        }
    }

    /* JADX INFO: renamed from: dr.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Tracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.tracker.TrackerImpl", f = "Tracker.kt", l = {139, 142}, m = "track")
    public static final class C0352e extends ContinuationImpl {
        public Object C;
        public Object D;
        public int E;
        public long F;
        public /* synthetic */ Object G;
        public int I;

        public C0352e(Continuation<? super C0352e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return C1929e.this.e(null, 0, null, 0L, this);
        }
    }

    public static final C2043b r() {
        return new C2043b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0075, code lost:
    
        if (r11.q(r0) == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008d, code lost:
    
        if (r11.q(r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ry0.InterfaceC1926b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(kotlin.coroutines.Continuation<? super java.lang.Boolean> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof ry0.C1929e.b
            if (r0 == 0) goto L13
            r0 = r12
            dr.e$b r0 = (ry0.C1929e.b) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            dr.e$b r0 = new dr.e$b
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L44
            if (r2 == r6) goto L3c
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            kotlin.ResultKt.b(r12)
            goto L90
        L30:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L38:
            kotlin.ResultKt.b(r12)
            goto L78
        L3c:
            java.lang.Object r11 = r0.C
            dr.e r11 = (ry0.C1929e) r11
            kotlin.ResultKt.b(r12)
            goto L60
        L44:
            kotlin.ResultKt.b(r12)
            Xq.y2 r12 = Xq.y2.C
            Xq.l1 r12 = r12.z()
            Z40.a r12 = r12.Y0()
            uy0.g r12 = r12.invoke()
            r0.C = r11
            r0.F = r6
            java.lang.Object r12 = uy0.i.G(r12, r0)
            if (r12 != r1) goto L60
            goto L8f
        L60:
            java.lang.Number r12 = (java.lang.Number) r12
            long r7 = r12.longValue()
            r9 = 0
            int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r2 = 0
            if (r12 != 0) goto L7d
            r0.C = r2
            r0.F = r5
            java.lang.Object r11 = r11.q(r0)
            if (r11 != r1) goto L78
            goto L8f
        L78:
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            return r11
        L7d:
            long r9 = java.lang.System.currentTimeMillis()
            int r12 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r12 < 0) goto L95
            r0.C = r2
            r0.F = r4
            java.lang.Object r11 = r11.q(r0)
            if (r11 != r1) goto L90
        L8f:
            return r1
        L90:
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.a(r6)
            return r11
        L95:
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1929e.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0075, code lost:
    
        if (r7.p(999, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ry0.InterfaceC1926b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof ry0.C1929e.d
            if (r0 == 0) goto L13
            r0 = r7
            dr.e$d r0 = (ry0.C1929e.d) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            dr.e$d r0 = new dr.e$d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.b(r7)
            goto L78
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.D
            java.util.Iterator r6 = (java.util.Iterator) r6
            java.lang.Object r2 = r0.C
            dr.e r2 = (ry0.C1929e) r2
            kotlin.ResultKt.b(r7)
            r7 = r2
            goto L4f
        L41:
            kotlin.ResultKt.b(r7)
            java.util.List<ir.a> r7 = ry0.C1929e.snapshotList
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
            r5 = r7
            r7 = r6
            r6 = r5
        L4f:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L68
            java.lang.Object r2 = r6.next()
            ir.a r2 = (ir.InterfaceC2829a) r2
            r0.C = r7
            r0.D = r6
            r0.G = r4
            java.lang.Object r2 = r2.a(r0)
            if (r2 != r1) goto L4f
            goto L77
        L68:
            r6 = 0
            r0.C = r6
            r0.D = r6
            r0.G = r3
            r6 = 999(0x3e7, float:1.4E-42)
            java.lang.Object r6 = r7.p(r6, r0)
            if (r6 != r1) goto L78
        L77:
            return r1
        L78:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1929e.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ry0.InterfaceC1926b
    public Object c(Continuation<? super Unit> continuation) {
        Object objE = s2EventRepository.e(continuation);
        return objE == rx0.a.f() ? objE : Unit.a;
    }

    @Override // ry0.InterfaceC1926b
    public void d(InterfaceC2829a... snapshots) {
        Intrinsics.j(snapshots, "snapshots");
        for (InterfaceC2829a interfaceC2829a : snapshots) {
            snapshotList.add(interfaceC2829a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0079, code lost:
    
        if (r6.emit(r5, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ry0.InterfaceC1926b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(java.lang.String r6, int r7, java.util.Map<java.lang.String, java.lang.String> r8, long r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r5 = this;
            boolean r0 = r11 instanceof ry0.C1929e.C0352e
            if (r0 == 0) goto L13
            r0 = r11
            dr.e$e r0 = (ry0.C1929e.C0352e) r0
            int r1 = r0.I
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.I = r1
            goto L18
        L13:
            dr.e$e r0 = new dr.e$e
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.G
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.I
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L46
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.b(r11)
            goto L7c
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            long r9 = r0.F
            int r7 = r0.E
            java.lang.Object r5 = r0.D
            r8 = r5
            java.util.Map r8 = (java.util.Map) r8
            java.lang.Object r5 = r0.C
            r6 = r5
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.b(r11)
            goto L5a
        L46:
            kotlin.ResultKt.b(r11)
            r0.C = r6
            r0.D = r8
            r0.E = r7
            r0.F = r9
            r0.I = r4
            java.lang.Object r11 = r5.m(r0)
            if (r11 != r1) goto L5a
            goto L7b
        L5a:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r5 = r11.booleanValue()
            if (r5 == 0) goto L7f
            gr.e r5 = new gr.e
            r5.<init>(r6, r7, r8, r9)
            er.a r6 = ry0.C1929e.s2EventRepository
            r6.c(r5)
            uy0.B<gr.e> r6 = ry0.C1929e.trackEventFlow
            r7 = 0
            r0.C = r7
            r0.D = r7
            r0.I = r3
            java.lang.Object r5 = r6.emit(r5, r0)
            if (r5 != r1) goto L7c
        L7b:
            return r1
        L7c:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        L7f:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1929e.e(java.lang.String, int, java.util.Map, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ry0.InterfaceC1926b
    public void f(String pageId) {
        Intrinsics.j(pageId, "pageId");
        o().c(pageId);
    }

    @Override // ry0.InterfaceC1926b
    public Object g(Continuation<? super Unit> continuation) {
        Object objP = p(100, continuation);
        return objP == rx0.a.f() ? objP : Unit.a;
    }

    @Override // ry0.InterfaceC1926b
    public List<String> h(String... excludedPageIds) {
        Intrinsics.j(excludedPageIds, "excludedPageIds");
        return o().b((String[]) Arrays.copyOf(excludedPageIds, excludedPageIds.length));
    }

    @Override // ry0.InterfaceC1926b
    public void i() {
        o().a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (r4 == r5) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(kotlin.coroutines.Continuation<? super java.lang.Boolean> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ry0.C1929e.a
            if (r0 == 0) goto L13
            r0 = r5
            dr.e$a r0 = (ry0.C1929e.a) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            dr.e$a r0 = new dr.e$a
            r0.<init>(r5)
        L18:
            java.lang.Object r4 = r0.C
            java.lang.Object r5 = rx0.a.f()
            int r1 = r0.E
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L38
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            kotlin.ResultKt.b(r4)
            goto L6d
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            kotlin.ResultKt.b(r4)
            goto L4e
        L38:
            kotlin.ResultKt.b(r4)
            Kp.b r4 = Kp.b.a
            Vp.i r4 = ry0.C1147l.c(r4)
            Vp.c r4 = r4.b()
            r0.E = r3
            java.lang.Object r4 = r4.m(r0)
            if (r4 != r5) goto L4e
            goto L6c
        L4e:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L77
            Yq.j r4 = Yq.j.C
            Yq.b r4 = r4.k()
            Z40.b r4 = r4.i()
            uy0.g r4 = r4.invoke()
            r0.E = r2
            java.lang.Object r4 = uy0.i.G(r4, r0)
            if (r4 != r5) goto L6d
        L6c:
            return r5
        L6d:
            java.lang.String r5 = "AllDone"
            boolean r4 = kotlin.jvm.internal.Intrinsics.e(r4, r5)
            if (r4 != 0) goto L76
            goto L77
        L76:
            r3 = 0
        L77:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1929e.m(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object n(Continuation<? super Boolean> continuation) {
        return C1147l.c(Kp.b.a).b().m(continuation);
    }

    public final C2043b o() {
        return (C2043b) tracePageRepository.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
    
        if (r7.f(r6, r0) == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(int r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ry0.C1929e.c
            if (r0 == 0) goto L13
            r0 = r8
            dr.e$c r0 = (ry0.C1929e.c) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            dr.e$c r0 = new dr.e$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L47
            if (r2 == r5) goto L3d
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r8)
            goto L79
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            int r6 = r0.D
            kotlin.ResultKt.b(r8)
            goto L66
        L3d:
            int r7 = r0.D
            java.lang.Object r6 = r0.C
            dr.e r6 = (ry0.C1929e) r6
            kotlin.ResultKt.b(r8)
            goto L57
        L47:
            kotlin.ResultKt.b(r8)
            r0.C = r6
            r0.D = r7
            r0.G = r5
            java.lang.Object r8 = r6.c(r0)
            if (r8 != r1) goto L57
            goto L78
        L57:
            r8 = 0
            r0.C = r8
            r0.D = r7
            r0.G = r4
            java.lang.Object r8 = r6.n(r0)
            if (r8 != r1) goto L65
            goto L78
        L65:
            r6 = r7
        L66:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r7 = r8.booleanValue()
            if (r7 == 0) goto L7c
            er.a r7 = ry0.C1929e.s2EventRepository
            r0.G = r3
            java.lang.Object r6 = r7.f(r6, r0)
            if (r6 != r1) goto L79
        L78:
            return r1
        L79:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L7c:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1929e.p(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object q(Continuation<? super Unit> continuation) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getTimeZone("GMT+09:00"));
        calendar.add(5, 1);
        calendar.set(11, 3);
        calendar.set(12, 0);
        calendar.set(13, 0);
        Object obj = y2.C.z().Y0().set(Boxing.e(calendar.getTimeInMillis() + ((new Random(System.currentTimeMillis()).nextLong() & 4294967295L) % 18000000)), continuation);
        return obj == rx0.a.f() ? obj : Unit.a;
    }
}
