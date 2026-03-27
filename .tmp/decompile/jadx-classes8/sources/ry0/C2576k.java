package ry0;

import Au.n;
import IZ.W1;
import Yt.ExpiringMediaAlarmLog;
import Yt.ExpiringMediaFileItem;
import Yt.f;
import androidx.lifecycle.X;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import com.kakao.talk.drawer.DrawerFeature;
import du.b;
import em.t;
import eu.h;
import eu.i;
import eu.j;
import f50.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.w;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rx0.a;
import ry0.C1927c;
import ry0.EnumC1925a;
import ry0.InterfaceC1576a;
import ry0.O;
import ry0.d0;
import uy0.B;
import uy0.C;
import uy0.I;
import uy0.T;

/* JADX INFO: renamed from: gu.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u00018B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020&0%8\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010,R\u0017\u00103\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00069"}, d2 = {"Lgu/k;", "Landroidx/lifecycle/i0;", "Landroidx/lifecycle/X;", "savedStateHandle", "LZt/a;", "repository", "<init>", "(Landroidx/lifecycle/X;LZt/a;)V", "Leu/h;", "item", "", "n2", "(Leu/h;)V", "o2", "q2", "()V", "p2", "LYt/d;", "alarmLog", "m2", "(LYt/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C", "Landroidx/lifecycle/X;", "D", "LZt/a;", "Luy0/C;", "Leu/i;", "E", "Luy0/C;", "_uiState", "F", "k2", "()Luy0/C;", "uiState", "G", "LYt/d;", "selectedAlarmLog", "Luy0/B;", "Ldu/b;", "H", "Luy0/B;", "_uiEvent", "I", "j2", "()Luy0/B;", "uiEvent", "", "J", "Z", "l2", "()Z", "isPaid", "Lcom/kakao/talk/drawer/DrawerFeature;", "i2", "()Lcom/kakao/talk/drawer/DrawerFeature;", "drawerFeature", "b", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2576k extends i0 {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final X savedStateHandle;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final InterfaceC1576a repository;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final C<i> _uiState;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final C<i> uiState;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public ExpiringMediaAlarmLog selectedAlarmLog;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final B<du.b> _uiEvent;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final B<du.b> uiEvent;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final boolean isPaid;

    /* JADX INFO: renamed from: gu.k$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ExpiringMediaViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaViewModel$1", f = "ExpiringMediaViewModel.kt", l = {61, 62}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public Object C;
        public int D;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2576k.this.new M(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0061, code lost:
        
            if (r7.m2(r1, r6) == r0) goto L19;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r6.D
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.b(r7)
                goto L64
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                java.lang.Object r1 = r6.C
                gu.k r1 = (ry0.C2576k) r1
                kotlin.ResultKt.b(r7)
                goto L4d
            L22:
                kotlin.ResultKt.b(r7)
                gu.k r7 = ry0.C2576k.this
                androidx.lifecycle.X r7 = ry0.C2576k.c2(r7)
                java.lang.String r1 = "alarm_log_id"
                java.lang.Object r7 = r7.f(r1)
                java.lang.Long r7 = (java.lang.Long) r7
                if (r7 == 0) goto L3a
                long r4 = r7.longValue()
                goto L3c
            L3a:
                r4 = 0
            L3c:
                gu.k r1 = ry0.C2576k.this
                Zt.a r7 = ry0.C2576k.b2(r1)
                r6.C = r1
                r6.D = r3
                java.lang.Object r7 = r7.g(r4, r6)
                if (r7 != r0) goto L4d
                goto L63
            L4d:
                Yt.d r7 = (Yt.ExpiringMediaAlarmLog) r7
                ry0.C2576k.h2(r1, r7)
                gu.k r7 = ry0.C2576k.this
                Yt.d r1 = ry0.C2576k.d2(r7)
                r3 = 0
                r6.C = r3
                r6.D = r2
                java.lang.Object r6 = ry0.C2576k.g2(r7, r1, r6)
                if (r6 != r0) goto L64
            L63:
                return r0
            L64:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2576k.M.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: gu.k$b */
    /* JADX INFO: compiled from: ExpiringMediaViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lgu/k$b;", "Lf50/c;", "Lgu/k;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface b extends c<C2576k> {
    }

    /* JADX INFO: renamed from: gu.k$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ExpiringMediaViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaViewModel$loadExpiringMediaItems$2", f = "ExpiringMediaViewModel.kt", l = {166}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C2577c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ ExpiringMediaAlarmLog D;
        public final /* synthetic */ C2576k E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2577c(ExpiringMediaAlarmLog expiringMediaAlarmLog, C2576k c2576k, Continuation<? super C2577c> continuation) {
            super(2, continuation);
            this.D = expiringMediaAlarmLog;
            this.E = c2576k;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2577c(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                ExpiringMediaAlarmLog expiringMediaAlarmLog = this.D;
                if (expiringMediaAlarmLog != null) {
                    List<f> listH = expiringMediaAlarmLog.h();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listH) {
                        if (obj2 instanceof Yt.i) {
                            arrayList.add(obj2);
                        }
                    }
                    List<f> listH2 = this.D.h();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : listH2) {
                        if (obj3 instanceof ExpiringMediaFileItem) {
                            arrayList2.add(obj3);
                        }
                    }
                    C c = this.E._uiState;
                    long id = this.D.getId();
                    List<f> listH3 = this.D.h();
                    int size = arrayList.size();
                    Iterator it = arrayList.iterator();
                    long size2 = 0;
                    while (it.hasNext()) {
                        size2 += ((Yt.i) it.next()).getSize();
                    }
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(j.b((Yt.i) it2.next()));
                    }
                    int size3 = arrayList2.size();
                    Iterator it3 = arrayList2.iterator();
                    long size4 = 0;
                    while (it3.hasNext()) {
                        size4 += ((ExpiringMediaFileItem) it3.next()).getSize();
                    }
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(j.a((ExpiringMediaFileItem) it4.next()));
                    }
                    c.setValue(new i.Success(id, listH3, size, size2, arrayList3, size3, size4, arrayList4));
                } else {
                    B b = this.E._uiEvent;
                    b.a aVar = b.a.a;
                    this.C = 1;
                    if (b.emit(aVar, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: gu.k$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ExpiringMediaViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaViewModel$onItemClick$1", f = "ExpiringMediaViewModel.kt", l = {74, 79, 80, 94}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C2578d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ h D;
        public final /* synthetic */ C2576k E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2578d(h hVar, C2576k c2576k, Continuation<? super C2578d> continuation) {
            super(2, continuation);
            this.D = hVar;
            this.E = c2576k;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2578d(this.D, this.E, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
        
            if (r1.emit(r9, r8) == r0) goto L65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00a6, code lost:
        
            if (r9 == r0) goto L65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x014e, code lost:
        
            if (r1.emit(r9, r8) == r0) goto L65;
         */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00b4 A[PHI: r7
          0x00b4: PHI (r7v1 boolean) = (r7v0 boolean), (r7v0 boolean), (r7v2 boolean) binds: [B:32:0x0090, B:37:0x00b0, B:39:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0142  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws kotlin.NoWhenBranchMatchedException {
            /*
                Method dump skipped, instruction units count: 346
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2576k.C2578d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: gu.k$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ExpiringMediaViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaViewModel$onMoveToChatLogClick$1", f = "ExpiringMediaViewModel.kt", l = {103}, m = "invokeSuspend")
    public static final class C2579e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ h D;
        public final /* synthetic */ C2576k E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2579e(h hVar, C2576k c2576k, Continuation<? super C2579e> continuation) {
            super(2, continuation);
            this.D = hVar;
            this.E = c2576k;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2579e(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                h hVar = this.D;
                if ((hVar instanceof h.File) && ((h.File) hVar).getChatLog() != null && (((h.File) this.D).getChatLog() instanceof n)) {
                    B b = this.E._uiEvent;
                    b.MoveToChatLog moveToChatLog = new b.MoveToChatLog((n) ((h.File) this.D).getChatLog());
                    this.C = 1;
                    if (b.emit(moveToChatLog, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: gu.k$f, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ExpiringMediaViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaViewModel$onSaveAllClick$1", f = "ExpiringMediaViewModel.kt", l = {144}, m = "invokeSuspend")
    public static final class C2580f extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public C2580f(Continuation<? super C2580f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2576k.this.new C2580f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                i iVar = (i) C2576k.this._uiState.getValue();
                if (iVar instanceof i.Success) {
                    C1927c c1927cAction = EnumC1925a.C073.action(3);
                    Pair pairA = TuplesKt.a("dt", W1.a.a() ? "s" : "m");
                    Pair pairA2 = TuplesKt.a("u", t.a().i().getDrawerUserInfo().b() ? "p" : "f");
                    i.Success success = (i.Success) iVar;
                    Pair pairA3 = TuplesKt.a("pc", String.valueOf(success.getThumbnailTotalCount()));
                    Pair pairA4 = TuplesKt.a("ps", String.valueOf(success.getThumbnailTotalSize()));
                    Pair pairA5 = TuplesKt.a("fc", String.valueOf(success.getFileTotalCount()));
                    Pair pairA6 = TuplesKt.a("fs", String.valueOf(success.getFileTotalSize()));
                    ExpiringMediaAlarmLog expiringMediaAlarmLog = C2576k.this.selectedAlarmLog;
                    Pair pairA7 = TuplesKt.a("N", String.valueOf(expiringMediaAlarmLog != null ? Boxing.d(expiringMediaAlarmLog.getControlPolicy_n()) : null));
                    ExpiringMediaAlarmLog expiringMediaAlarmLog2 = C2576k.this.selectedAlarmLog;
                    Pair pairA8 = TuplesKt.a("D", String.valueOf(expiringMediaAlarmLog2 != null ? Boxing.d(expiringMediaAlarmLog2.getControlPolicy_d()) : null));
                    ExpiringMediaAlarmLog expiringMediaAlarmLog3 = C2576k.this.selectedAlarmLog;
                    Pair pairA9 = TuplesKt.a("E", String.valueOf(expiringMediaAlarmLog3 != null ? Boxing.d(expiringMediaAlarmLog3.getControlPolicy_e()) : null));
                    ExpiringMediaAlarmLog expiringMediaAlarmLog4 = C2576k.this.selectedAlarmLog;
                    Pair pairA10 = TuplesKt.a("H", String.valueOf(expiringMediaAlarmLog4 != null ? Boxing.d(expiringMediaAlarmLog4.getControlPolicy_h()) : null));
                    ExpiringMediaAlarmLog expiringMediaAlarmLog5 = C2576k.this.selectedAlarmLog;
                    c1927cAction.f(w.n(new Pair[]{pairA, pairA2, pairA3, pairA4, pairA5, pairA6, pairA7, pairA8, pairA9, pairA10, TuplesKt.a("M", String.valueOf(expiringMediaAlarmLog5 != null ? Boxing.d(expiringMediaAlarmLog5.getControlPolicy_m()) : null))})).h();
                    B b = C2576k.this._uiEvent;
                    b.StartSaveAll startSaveAll = new b.StartSaveAll(success.d());
                    this.C = 1;
                    if (b.emit(startSaveAll, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: gu.k$g, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ExpiringMediaViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaViewModel$onSubscriptionClick$1", f = "ExpiringMediaViewModel.kt", l = {119}, m = "invokeSuspend")
    public static final class C2581g extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public C2581g(Continuation<? super C2581g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2576k.this.new C2581g(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                EnumC1925a.C073.action(4).g(TuplesKt.a("dt", W1.a.a() ? "s" : "m")).h();
                Object obj2 = C2576k.this.i2().getDrawerUserInfo().c() ? b.C0354b.a : C2576k.this.i2().getDrawerUserInfo().d() ? b.g.a : b.e.a;
                B b = C2576k.this._uiEvent;
                this.C = 1;
                if (b.emit(obj2, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public C2576k(X x, InterfaceC1576a interfaceC1576a) {
        Intrinsics.j(x, "savedStateHandle");
        Intrinsics.j(interfaceC1576a, "repository");
        this.savedStateHandle = x;
        this.repository = interfaceC1576a;
        C<i> cA = T.a(i.a.a);
        this._uiState = cA;
        this.uiState = cA;
        B<du.b> b2 = I.b(0, 1, ty0.a.DROP_OLDEST, 1, (Object) null);
        this._uiEvent = b2;
        this.uiEvent = b2;
        this.isPaid = i2().getDrawerUserInfo().b();
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new M(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DrawerFeature i2() {
        return t.a().i();
    }

    public final B<du.b> j2() {
        return this.uiEvent;
    }

    public final C<i> k2() {
        return this.uiState;
    }

    /* JADX INFO: renamed from: l2, reason: from getter */
    public final boolean getIsPaid() {
        return this.isPaid;
    }

    public final Object m2(ExpiringMediaAlarmLog expiringMediaAlarmLog, Continuation<? super Unit> continuation) {
        Object objG = i.g(d0.b(), new C2577c(expiringMediaAlarmLog, this, null), continuation);
        return objG == a.f() ? objG : Unit.a;
    }

    public final void n2(h item) {
        Intrinsics.j(item, "item");
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C2578d(item, this, null), 3, (Object) null);
    }

    public final void o2(h item) {
        Intrinsics.j(item, "item");
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C2579e(item, this, null), 3, (Object) null);
    }

    public final void p2() {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C2580f(null), 3, (Object) null);
    }

    public final void q2() {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C2581g(null), 3, (Object) null);
    }
}
