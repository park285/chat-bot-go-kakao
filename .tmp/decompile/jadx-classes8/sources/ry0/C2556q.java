package ry0;

import LP.b;
import N20.d;
import android.database.sqlite.SQLiteConstraintException;
import com.kakao.talk.database.SecondaryDatabase;
import com.kakao.talk.drawer.repository.DrawerQuery;
import com.kakao.talk.net.retrofit.service.newscrap.model.ScrapMessagePreviewResponse;
import cs.I;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import rx0.a;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;

/* JADX INFO: renamed from: gs.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UrlLogDaoHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bJ&\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001cH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b \u0010\u0011J\u0015\u0010!\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\rJ\u0018\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b%\u0010\rJ\u0017\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b&\u0010'J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004H\u0086@¢\u0006\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010+¨\u0006-"}, d2 = {"Lgs/q;", "", "<init>", "()V", "", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLogList", "Lgs/o;", "d", "(Ljava/util/List;)Ljava/util/List;", "chatLog", "", "c", "(Lcom/kakao/talk/db/model/chatlog/c;)V", "", "chatlogId", "i", "(J)V", "chatLogIdList", "j", "(Ljava/util/List;)V", "Lcom/kakao/talk/drawer/repository/DrawerQuery$DrawerLocalQuery;", "query", "f", "(Lcom/kakao/talk/drawer/repository/DrawerQuery$DrawerLocalQuery;)J", "chatRoomId", "g", "(J)J", "Lcom/kakao/talk/drawer/repository/DrawerQuery$a;", "params", "h", "(Lcom/kakao/talk/drawer/repository/DrawerQuery$DrawerLocalQuery;Lcom/kakao/talk/drawer/repository/DrawerQuery$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "m", "urlLog", "l", "(Lgs/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "b", "(Lcom/kakao/talk/db/model/chatlog/c;)Lgs/o;", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lgs/p;", "Lgs/p;", "dao", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2556q {
    public static final C2556q a = new C2556q();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final InterfaceC2555p dao = SecondaryDatabase.INSTANCE.c().o0();
    public static final int c = 8;

    /* JADX INFO: renamed from: gs.q$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: UrlLogDaoHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.db.model.UrlLogDaoHelper$createUrlLog$1", f = "UrlLogDaoHelper.kt", l = {47}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ com.kakao.talk.db.model.chatlog.c D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(com.kakao.talk.db.model.chatlog.c cVar, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            I iA;
            Object objF = a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    C2554o c2554oB = C2556q.a.b(this.D);
                    if (c2554oB != null && (iA = I.INSTANCE.a(c2554oB)) != null) {
                        InterfaceC2555p interfaceC2555p = C2556q.dao;
                        this.C = 1;
                        if (interfaceC2555p.j(iA, this) == objF) {
                            return objF;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
            } catch (SQLiteConstraintException unused) {
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: gs.q$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: UrlLogDaoHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.db.model.UrlLogDaoHelper$createUrlLogs$1", f = "UrlLogDaoHelper.kt", l = {35}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C2557b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ List<C2554o> D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2557b(List<C2554o> list, Continuation<? super C2557b> continuation) {
            super(2, continuation);
            this.D = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2557b(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                InterfaceC2555p interfaceC2555p = C2556q.dao;
                List<C2554o> list = this.D;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(I.INSTANCE.a((C2554o) it.next()));
                }
                this.C = 1;
                if (interfaceC2555p.b(arrayList, this) == objF) {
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

    /* JADX INFO: renamed from: gs.q$c */
    /* JADX INFO: compiled from: UrlLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.UrlLogDaoHelper", f = "UrlLogDaoHelper.kt", l = {85}, m = "getUrlLogs")
    public static final class c extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return C2556q.this.h(null, null, this);
        }
    }

    /* JADX INFO: renamed from: gs.q$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: UrlLogDaoHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.db.model.UrlLogDaoHelper$update$1", f = "UrlLogDaoHelper.kt", l = {108}, m = "invokeSuspend")
    public static final class C2558d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ com.kakao.talk.db.model.chatlog.c D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2558d(com.kakao.talk.db.model.chatlog.c cVar, Continuation<? super C2558d> continuation) {
            super(2, continuation);
            this.D = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2558d(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            I iA;
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C2554o c2554oB = C2556q.a.b(this.D);
                if (c2554oB != null && (iA = I.INSTANCE.a(c2554oB)) != null) {
                    InterfaceC2555p interfaceC2555p = C2556q.dao;
                    this.C = 1;
                    if (interfaceC2555p.k(iA, this) == objF) {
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

    /* JADX INFO: renamed from: gs.q$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: UrlLogDaoHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.db.model.UrlLogDaoHelper$updateOrInsert$1", f = "UrlLogDaoHelper.kt", l = {124}, m = "invokeSuspend")
    public static final class C2559e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ com.kakao.talk.db.model.chatlog.c D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2559e(com.kakao.talk.db.model.chatlog.c cVar, Continuation<? super C2559e> continuation) {
            super(2, continuation);
            this.D = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2559e(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            I iA;
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C2554o c2554oB = C2556q.a.b(this.D);
                if (c2554oB != null && (iA = I.INSTANCE.a(c2554oB)) != null) {
                    InterfaceC2555p interfaceC2555p = C2556q.dao;
                    this.C = 1;
                    if (interfaceC2555p.g(iA, this) == objF) {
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

    public final C2554o b(com.kakao.talk.db.model.chatlog.c chatLog) {
        String message;
        Intrinsics.j(chatLog, "chatLog");
        if (chatLog.Q() || chatLog.v() != Op.c.Text || (message = chatLog.getMessage()) == null || StringsKt__StringsKt.z0(message)) {
            return null;
        }
        long id = chatLog.getId();
        long chatRoomId = chatLog.getChatRoomId();
        long userId = chatLog.getUserId();
        int createdAt = chatLog.getCreatedAt();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (chatLog.C1() && RP.c.g.c(chatLog)) {
            C2554o c2554o = new C2554o(id, chatRoomId, userId, createdAt);
            ScrapMessagePreviewResponse universalScrapData = chatLog.getUniversalScrapData();
            if (universalScrapData != null) {
                String strE = universalScrapData.e();
                String strG = universalScrapData.g();
                if (strG == null) {
                    strG = "";
                }
                c2554o.p(strE, strG, universalScrapData.c(), universalScrapData.d(), b.b(universalScrapData) && Intrinsics.e(universalScrapData.f().b(), Boolean.FALSE));
                c2554o = c2554o;
            }
            c2554o.q(chatLog.o1().g() ? -1 : 1);
            objectRef.C = c2554o;
        } else {
            String strC = d.a.c(chatLog.getMessage());
            if (strC != null && !StringsKt__StringsKt.z0(strC)) {
                C2554o c2554o2 = new C2554o(id, chatRoomId, userId, createdAt);
                c2554o2.s(strC);
                objectRef.C = c2554o2;
            }
        }
        return (C2554o) objectRef.C;
    }

    public final void c(com.kakao.talk.db.model.chatlog.c chatLog) {
        Intrinsics.j(chatLog, "chatLog");
        if (chatLog.L1()) {
            return;
        }
        i.d(N.a(d0.b()), (CoroutineContext) null, (O) null, new M(chatLog, null), 3, (Object) null);
    }

    public final List<C2554o> d(List<? extends com.kakao.talk.db.model.chatlog.c> chatLogList) {
        Intrinsics.j(chatLogList, "chatLogList");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = chatLogList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.kakao.talk.db.model.chatlog.c cVar = (com.kakao.talk.db.model.chatlog.c) it.next();
            C2554o c2554oB = cVar.L1() ? null : a.b(cVar);
            if (c2554oB != null) {
                arrayList.add(c2554oB);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        i.d(N.a(d0.b()), (CoroutineContext) null, (O) null, new C2557b(arrayList, null), 3, (Object) null);
        return arrayList;
    }

    public final Object e(Continuation<? super List<Long>> continuation) {
        return dao.d(continuation);
    }

    public final long f(DrawerQuery.DrawerLocalQuery query) {
        Intrinsics.j(query, "query");
        return dao.e(query.k(), query.getUserId(), query.getDate(), query.getKeyword());
    }

    public final long g(long chatRoomId) throws Exception {
        Long lH = dao.h(chatRoomId);
        if (lH != null) {
            return lH.longValue();
        }
        return Long.MAX_VALUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(com.kakao.talk.drawer.repository.DrawerQuery.DrawerLocalQuery r13, com.kakao.talk.drawer.repository.DrawerQuery.LoadParams r14, kotlin.coroutines.Continuation<? super java.util.List<ry0.C2554o>> r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof ry0.C2556q.c
            if (r0 == 0) goto L14
            r0 = r15
            gs.q$c r0 = (ry0.C2556q.c) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r11 = r0
            goto L1a
        L14:
            gs.q$c r0 = new gs.q$c
            r0.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r12 = r11.C
            java.lang.Object r15 = rx0.a.f()
            int r0 = r11.E
            r1 = 1
            if (r0 == 0) goto L33
            if (r0 != r1) goto L2b
            kotlin.ResultKt.b(r12)
            goto L6a
        L2b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L33:
            kotlin.ResultKt.b(r12)
            r12 = r1
            gs.p r1 = ry0.C2556q.dao
            java.util.List r2 = r13.k()
            long r3 = r13.getUserId()
            int r5 = r13.getDate()
            java.lang.String r6 = r13.getKeyword()
            boolean r7 = r14.getIsNext()
            com.kakao.talk.drawer.model.DrawerKey r13 = r14.getKey()
            if (r13 == 0) goto L58
            long r8 = r13.getSortKey()
            goto L5d
        L58:
            r8 = 9223372036854775806(0x7ffffffffffffffe, double:NaN)
        L5d:
            int r10 = r14.getSize()
            r11.E = r12
            java.lang.Object r12 = r1.f(r2, r3, r5, r6, r7, r8, r10, r11)
            if (r12 != r15) goto L6a
            return r15
        L6a:
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.ArrayList r13 = new java.util.ArrayList
            r14 = 10
            int r14 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r12, r14)
            r13.<init>(r14)
            java.util.Iterator r12 = r12.iterator()
        L7b:
            boolean r14 = r12.hasNext()
            if (r14 == 0) goto L91
            java.lang.Object r14 = r12.next()
            cs.I r14 = (cs.I) r14
            gs.o$a r15 = ry0.C2554o.INSTANCE
            gs.o r14 = r15.a(r14)
            r13.add(r14)
            goto L7b
        L91:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2556q.h(com.kakao.talk.drawer.repository.DrawerQuery$DrawerLocalQuery, com.kakao.talk.drawer.repository.DrawerQuery$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void i(long chatlogId) {
        dao.a(chatlogId);
    }

    public final void j(List<Long> chatLogIdList) {
        Intrinsics.j(chatLogIdList, "chatLogIdList");
        dao.c(chatLogIdList);
    }

    public final void k(long chatRoomId) {
        dao.i(chatRoomId);
    }

    public final Object l(C2554o c2554o, Continuation<? super Unit> continuation) {
        Object objK = dao.k(I.INSTANCE.a(c2554o), continuation);
        return objK == a.f() ? objK : Unit.a;
    }

    public final void m(com.kakao.talk.db.model.chatlog.c chatLog) {
        Intrinsics.j(chatLog, "chatLog");
        if (chatLog.L1()) {
            return;
        }
        i.d(N.a(d0.b()), (CoroutineContext) null, (O) null, new C2558d(chatLog, null), 3, (Object) null);
    }

    public final void n(com.kakao.talk.db.model.chatlog.c chatLog) {
        Intrinsics.j(chatLog, "chatLog");
        if (chatLog.L1()) {
            return;
        }
        i.d(N.a(d0.b()), (CoroutineContext) null, (O) null, new C2559e(chatLog, null), 3, (Object) null);
    }
}
