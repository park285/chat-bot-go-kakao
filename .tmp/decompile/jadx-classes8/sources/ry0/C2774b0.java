package ry0;

import IZ.B;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rx0.a;
import ry0.i;
import u00.b;
import w00.g;
import w00.p;
import w00.v;

/* JADX INFO: renamed from: hs.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogTransaction.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\r\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\bJ\u001d\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u0003J\u0013\u0010\u001a\u001a\u00020\u0006*\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\bJ\u0018\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00040\tH\u0002¢\u0006\u0004\b\u001d\u0010\fJ\u001a\u0010\u001e\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00040\tH\u0082@¢\u0006\u0004\b\u001e\u0010\u000eJ\u001e\u0010\u001f\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0082@¢\u0006\u0004\b\u001f\u0010\u000eJ\u0013\u0010 \u001a\u00020\u0006*\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\bJ\u0013\u0010!\u001a\u00020\u0006*\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\bJ\u0019\u0010\"\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00040\tH\u0002¢\u0006\u0004\b\"\u0010\fR\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b0\u00101R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010%\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"Lhs/b0;", "", "<init>", "()V", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "B", "(Lcom/kakao/talk/db/model/chatlog/c;)V", "", "chatLogs", "w", "(Ljava/util/List;)V", "v", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E", "", "deletedAt", "l", "(Lcom/kakao/talk/db/model/chatlog/c;J)V", "m", "(Ljava/util/List;J)V", "chatId", "n", "(J)V", "j", "C", "z", "(Lcom/kakao/talk/db/model/chatlog/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x", "y", "u", "F", "p", "o", "Lr00/c;", "a", "Lkotlin/Lazy;", "q", "()Lr00/c;", "chatThreadRepository", "Lw00/p;", "b", "s", "()Lw00/p;", "insertChatLogInThreadUseCase", "Lw00/v;", "c", "t", "()Lw00/v;", "updateChatLogInThreadUseCase", "Lw00/g;", "d", "r", "()Lw00/g;", "deleteChatLogInThreadUseCase", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2774b0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy chatThreadRepository = LazyKt__LazyJVMKt.b(new Function0() { // from class: hs.X
        public final Object invoke() {
            return C2774b0.i();
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy insertChatLogInThreadUseCase = LazyKt__LazyJVMKt.b(new Function0() { // from class: hs.Y
        public final Object invoke() {
            return C2774b0.A(this.C);
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy updateChatLogInThreadUseCase = LazyKt__LazyJVMKt.b(new Function0() { // from class: hs.Z
        public final Object invoke() {
            return C2774b0.D(this.C);
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy deleteChatLogInThreadUseCase = LazyKt__LazyJVMKt.b(new Function0() { // from class: hs.a0
        public final Object invoke() {
            return C2774b0.k(this.C);
        }
    });

    /* JADX INFO: renamed from: hs.b0$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ChatLogTransaction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogTransaction$deletedAllWithChatThread$3", f = "ChatLogTransaction.kt", l = {136}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ List<com.kakao.talk.db.model.chatlog.c> E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public M(List<? extends com.kakao.talk.db.model.chatlog.c> list, Continuation<? super M> continuation) {
            super(2, continuation);
            this.E = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2774b0.this.new M(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                g gVarR = C2774b0.this.r();
                List<com.kakao.talk.db.model.chatlog.c> list = this.E;
                this.C = 1;
                obj = gVarR.b(list, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            for (b bVar : CollectionsKt.filterNotNull((Iterable) obj)) {
                B.a.P1(bVar.d(), bVar.m(), bVar.e());
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: hs.b0$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogTransaction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogTransaction$deletedWithChatThread$1", f = "ChatLogTransaction.kt", l = {117}, m = "invokeSuspend")
    public static final class C2775b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ com.kakao.talk.db.model.chatlog.c E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2775b(com.kakao.talk.db.model.chatlog.c cVar, Continuation<? super C2775b> continuation) {
            super(2, continuation);
            this.E = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2774b0.this.new C2775b(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                g gVarR = C2774b0.this.r();
                com.kakao.talk.db.model.chatlog.c cVar = this.E;
                this.C = 1;
                obj = g.c(gVarR, cVar, (Long) null, this, 2, (Object) null);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            b bVar = (b) obj;
            if (bVar != null) {
                B.a.P1(bVar.d(), bVar.m(), bVar.e());
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: hs.b0$c */
    /* JADX INFO: compiled from: ChatLogTransaction.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogTransaction", f = "ChatLogTransaction.kt", l = {66}, m = "insertAllChatLogInThread")
    public static final class c extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return C2774b0.this.u(null, this);
        }
    }

    /* JADX INFO: renamed from: hs.b0$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogTransaction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogTransaction$insertAllSyncWithChatThread$1", f = "ChatLogTransaction.kt", l = {54}, m = "invokeSuspend")
    public static final class C2776d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ List<com.kakao.talk.db.model.chatlog.c> E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2776d(List<? extends com.kakao.talk.db.model.chatlog.c> list, Continuation<? super C2776d> continuation) {
            super(2, continuation);
            this.E = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2774b0.this.new C2776d(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C2774b0 c2774b0 = C2774b0.this;
                List<com.kakao.talk.db.model.chatlog.c> list = this.E;
                this.C = 1;
                if (c2774b0.u(list, this) == objF) {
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

    /* JADX INFO: renamed from: hs.b0$e */
    /* JADX INFO: compiled from: ChatLogTransaction.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogTransaction", f = "ChatLogTransaction.kt", l = {32}, m = "insertChatLogInThread")
    public static final class e extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C2774b0.this.z(null, this);
        }
    }

    /* JADX INFO: renamed from: hs.b0$f, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogTransaction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogTransaction$insertSyncWithChatThread$1", f = "ChatLogTransaction.kt", l = {27}, m = "invokeSuspend")
    public static final class C2777f extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ com.kakao.talk.db.model.chatlog.c E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2777f(com.kakao.talk.db.model.chatlog.c cVar, Continuation<? super C2777f> continuation) {
            super(2, continuation);
            this.E = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2774b0.this.new C2777f(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C2774b0 c2774b0 = C2774b0.this;
                com.kakao.talk.db.model.chatlog.c cVar = this.E;
                this.C = 1;
                if (c2774b0.z(cVar, this) == objF) {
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

    /* JADX INFO: renamed from: hs.b0$g, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogTransaction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogTransaction$updatedWithChatThread$1", f = "ChatLogTransaction.kt", l = {96}, m = "invokeSuspend")
    public static final class C2778g extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ com.kakao.talk.db.model.chatlog.c E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2778g(com.kakao.talk.db.model.chatlog.c cVar, Continuation<? super C2778g> continuation) {
            super(2, continuation);
            this.E = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2774b0.this.new C2778g(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                v vVarT = C2774b0.this.t();
                com.kakao.talk.db.model.chatlog.c cVar = this.E;
                this.C = 1;
                if (vVarT.a(cVar, this) == objF) {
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

    public static final p A(C2774b0 c2774b0) {
        return new p(c2774b0.q());
    }

    public static final v D(C2774b0 c2774b0) {
        return new v(c2774b0.q());
    }

    public static final r00.c i() {
        return new r00.c();
    }

    public static final g k(C2774b0 c2774b0) {
        return new g(c2774b0.q());
    }

    public final void B(com.kakao.talk.db.model.chatlog.c chatLog) {
        Intrinsics.j(chatLog, "chatLog");
        C(chatLog);
    }

    public final void C(com.kakao.talk.db.model.chatlog.c cVar) {
        if (cVar.M1()) {
            return;
        }
        i.f((CoroutineContext) null, new C2777f(cVar, null), 1, (Object) null);
    }

    public final void E(com.kakao.talk.db.model.chatlog.c chatLog) {
        Intrinsics.j(chatLog, "chatLog");
        F(chatLog);
    }

    public final void F(com.kakao.talk.db.model.chatlog.c cVar) {
        if (cVar.M1()) {
            B.a.Q1(cVar);
        } else {
            i.f((CoroutineContext) null, new C2778g(cVar, null), 1, (Object) null);
        }
    }

    public final void j() {
        q().x();
    }

    public final void l(com.kakao.talk.db.model.chatlog.c chatLog, long deletedAt) {
        Intrinsics.j(chatLog, "chatLog");
        p(chatLog);
        chatLog.k2(deletedAt);
    }

    public final void m(List<? extends com.kakao.talk.db.model.chatlog.c> chatLogs, long deletedAt) {
        Intrinsics.j(chatLogs, "chatLogs");
        o(chatLogs);
        Iterator<T> it = chatLogs.iterator();
        while (it.hasNext()) {
            ((com.kakao.talk.db.model.chatlog.c) it.next()).k2(deletedAt);
        }
    }

    public final void n(long chatId) {
        q().y(chatId);
    }

    public final void o(List<? extends com.kakao.talk.db.model.chatlog.c> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((com.kakao.talk.db.model.chatlog.c) obj).M1()) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list2 = (List) pair.c();
        List list3 = (List) pair.d();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            B.a.Q1((com.kakao.talk.db.model.chatlog.c) it.next());
        }
        if (list3.isEmpty()) {
            return;
        }
        i.f((CoroutineContext) null, new M(list3, null), 1, (Object) null);
    }

    public final void p(com.kakao.talk.db.model.chatlog.c cVar) {
        if (cVar.M1()) {
            B.a.Q1(cVar);
        } else {
            i.f((CoroutineContext) null, new C2775b(cVar, null), 1, (Object) null);
        }
    }

    public final r00.c q() {
        return (r00.c) this.chatThreadRepository.getValue();
    }

    public final g r() {
        return (g) this.deleteChatLogInThreadUseCase.getValue();
    }

    public final p s() {
        return (p) this.insertChatLogInThreadUseCase.getValue();
    }

    public final v t() {
        return (v) this.updateChatLogInThreadUseCase.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(java.util.List<? extends com.kakao.talk.db.model.chatlog.c> r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof ry0.C2774b0.c
            if (r0 == 0) goto L13
            r0 = r11
            hs.b0$c r0 = (ry0.C2774b0.c) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            hs.b0$c r0 = new hs.b0$c
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r11)
            goto L41
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L31:
            kotlin.ResultKt.b(r11)
            w00.p r9 = r9.s()
            r0.E = r3
            java.lang.Object r11 = r9.b(r10, r0)
            if (r11 != r1) goto L41
            return r1
        L41:
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.List r9 = kotlin.collections.CollectionsKt.filterNotNull(r11)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r9 = r9.iterator()
        L52:
            boolean r11 = r9.hasNext()
            if (r11 == 0) goto L80
            java.lang.Object r11 = r9.next()
            kotlin.Pair r11 = (kotlin.Pair) r11
            java.lang.Object r0 = r11.c()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            java.lang.Object r11 = r11.d()
            u00.b r11 = (u00.b) r11
            if (r11 == 0) goto L79
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.e(r0)
            kotlin.Pair r11 = kotlin.TuplesKt.a(r0, r11)
            goto L7a
        L79:
            r11 = 0
        L7a:
            if (r11 == 0) goto L52
            r10.add(r11)
            goto L52
        L80:
            java.util.Iterator r9 = r10.iterator()
        L84:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto Lb2
            java.lang.Object r10 = r9.next()
            kotlin.Pair r10 = (kotlin.Pair) r10
            java.lang.Object r11 = r10.c()
            java.lang.Number r11 = (java.lang.Number) r11
            long r7 = r11.longValue()
            java.lang.Object r10 = r10.d()
            u00.b r10 = (u00.b) r10
            IZ.B r0 = IZ.B.a
            long r1 = r10.d()
            long r3 = r10.m()
            long r5 = r10.e()
            r0.J0(r1, r3, r5, r7)
            goto L84
        Lb2:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2774b0.u(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object v(List<? extends com.kakao.talk.db.model.chatlog.c> list, Continuation<? super Unit> continuation) {
        Object objY = y(list, continuation);
        return objY == a.f() ? objY : Unit.a;
    }

    public final void w(List<? extends com.kakao.talk.db.model.chatlog.c> chatLogs) {
        Intrinsics.j(chatLogs, "chatLogs");
        x(chatLogs);
    }

    public final void x(List<? extends com.kakao.talk.db.model.chatlog.c> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((com.kakao.talk.db.model.chatlog.c) obj).M1()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        i.f((CoroutineContext) null, new C2776d(arrayList, null), 1, (Object) null);
    }

    public final Object y(List<? extends com.kakao.talk.db.model.chatlog.c> list, Continuation<? super Unit> continuation) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((com.kakao.talk.db.model.chatlog.c) obj).M1()) {
                arrayList.add(obj);
            }
        }
        Object objU = u(arrayList, continuation);
        return objU == a.f() ? objU : Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object z(com.kakao.talk.db.model.chatlog.c r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof ry0.C2774b0.e
            if (r0 == 0) goto L14
            r0 = r11
            hs.b0$e r0 = (ry0.C2774b0.e) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.F = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            hs.b0$e r0 = new hs.b0$e
            r0.<init>(r11)
            goto L12
        L1a:
            java.lang.Object r11 = r4.D
            java.lang.Object r0 = rx0.a.f()
            int r1 = r4.F
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L30
            java.lang.Object r9 = r4.C
            r10 = r9
            com.kakao.talk.db.model.chatlog.c r10 = (com.kakao.talk.db.model.chatlog.c) r10
            kotlin.ResultKt.b(r11)
            goto L4f
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            kotlin.ResultKt.b(r11)
            w00.p r1 = r9.s()
            r4.C = r10
            r4.F = r2
            r3 = 0
            r5 = 2
            r6 = 0
            r2 = r10
            java.lang.Object r11 = w00.p.c(r1, r2, r3, r4, r5, r6)
            if (r11 != r0) goto L4e
            return r0
        L4e:
            r10 = r2
        L4f:
            u00.b r11 = (u00.b) r11
            if (r11 != 0) goto L56
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        L56:
            IZ.B r0 = IZ.B.a
            long r1 = r11.d()
            long r3 = r11.m()
            long r5 = r11.e()
            long r7 = r10.getId()
            r0.J0(r1, r3, r5, r7)
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2774b0.z(com.kakao.talk.db.model.chatlog.c, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
