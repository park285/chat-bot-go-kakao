package ry0;

import android.util.LongSparseArray;
import com.kakao.talk.chat.mention.Mention;
import com.kakao.talk.db.model.chatlog.t;
import com.kakao.talk.openlink.db.model.OpenLink;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.l;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import mf.O3;
import rx0.a;
import ry0.A0;
import ry0.C0989d;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;

/* JADX INFO: renamed from: hp.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UnreadMentionInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001a\u0010\u0010J\r\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0003J\u0018\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010#J#\u0010&\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\r2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0$¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b(\u0010\u0019J\u0018\u0010)\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b)\u0010\u001dJ\u001f\u0010*\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b*\u0010\u0019J \u0010-\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+H\u0082@¢\u0006\u0004\b-\u0010.J\u0013\u0010/\u001a\u00020\u0011*\u00020\u001eH\u0002¢\u0006\u0004\b/\u0010#J\u0013\u00100\u001a\u00020\u0011*\u00020\u001eH\u0002¢\u0006\u0004\b0\u0010#J\u0013\u00101\u001a\u00020\u0011*\u00020\u0004H\u0002¢\u0006\u0004\b1\u0010\u0013J\u0019\u00102\u001a\b\u0012\u0004\u0012\u00020\u00040$*\u00020\tH\u0002¢\u0006\u0004\b2\u00103R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R.\u0010>\u001a\u001c\u0012\u0004\u0012\u00020\r\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\r09j\u0002`:08j\u0002`;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lhp/p1;", "", "<init>", "()V", "Lhp/t;", "chatRoom", "", "w", "(Lhp/t;)V", "Lcom/kakao/talk/openlink/db/model/OpenLink;", "openLink", "z", "(Lcom/kakao/talk/openlink/db/model/OpenLink;)V", "", "key", "l", "(J)V", "", "r", "(Lhp/t;)Z", "q", "(Lcom/kakao/talk/openlink/db/model/OpenLink;)Z", "chatId", "logId", "C", "(JJ)V", "p", "m", "s", "(Lhp/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "n", "(Lcom/kakao/talk/db/model/chatlog/c;)V", "t", "(Lcom/kakao/talk/db/model/chatlog/c;)Z", "", "logIds", "j", "(JLjava/util/List;)V", "B", "x", "i", "", "time", "u", "(Lhp/t;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "A", "E", "v", "o", "(Lcom/kakao/talk/openlink/db/model/OpenLink;)Ljava/util/List;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "b", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/HashSet;", "Lcom/kakao/talk/chatroom/LogIdSet;", "Lcom/kakao/talk/chatroom/UnreadMentionMap;", "c", "Ljava/util/concurrent/ConcurrentHashMap;", "UNREAD_MENTION_MAP", "Landroid/util/LongSparseArray;", "Lry0/A0;", "d", "Landroid/util/LongSparseArray;", "jobCache", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2718p1 {
    public static final C2718p1 a = new C2718p1();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final CoroutineExceptionHandler exceptionHandler = Y40.b.a();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final ConcurrentHashMap<Long, HashSet<Long>> UNREAD_MENTION_MAP = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final LongSparseArray<A0> jobCache = new LongSparseArray<>();
    public static final int e = 8;

    /* JADX INFO: renamed from: hp.p1$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: UnreadMentionInfo.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.UnreadMentionInfo$contains$1", f = "UnreadMentionInfo.kt", l = {135}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
        public int C;
        public final /* synthetic */ C2730t D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(C2730t c2730t, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = c2730t;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C2718p1 c2718p1 = C2718p1.a;
                C2730t c2730t = this.D;
                int lastUpdatedAt = c2730t.getLastUpdatedAt();
                this.C = 1;
                obj = c2718p1.u(c2730t, lastUpdatedAt, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Boxing.a(!((Boolean) obj).booleanValue());
        }

        public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: hp.p1$b */
    /* JADX INFO: compiled from: UnreadMentionInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatroom.UnreadMentionInfo", f = "UnreadMentionInfo.kt", l = {147}, m = "containsSuspend")
    public static final class b extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return C2718p1.this.s(null, this);
        }
    }

    /* JADX INFO: renamed from: hp.p1$c */
    /* JADX INFO: compiled from: UnreadMentionInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatroom.UnreadMentionInfo", f = "UnreadMentionInfo.kt", l = {211, 212}, m = "isAvailableDeleteToAllTime")
    public static final class c extends ContinuationImpl {
        public int C;
        public /* synthetic */ Object D;
        public int F;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C2718p1.this.u(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: hp.p1$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: UnreadMentionInfo.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.UnreadMentionInfo$load$1", f = "UnreadMentionInfo.kt", l = {52}, m = "invokeSuspend")
    public static final class C2719d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2730t D;
        public final /* synthetic */ long E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2719d(C2730t c2730t, long j, Continuation<? super C2719d> continuation) {
            super(2, continuation);
            this.D = c2730t;
            this.E = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2719d(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C2718p1 c2718p1 = C2718p1.a;
                C2730t c2730t = this.D;
                this.C = 1;
                if (c2718p1.x(c2730t, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            C2718p1.jobCache.delete(this.E);
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: hp.p1$e */
    /* JADX INFO: compiled from: UnreadMentionInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatroom.UnreadMentionInfo", f = "UnreadMentionInfo.kt", l = {83, 87}, m = "loadCacheMention")
    public static final class e extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public Object G;
        public Object H;
        public Object I;
        public Object J;
        public long K;
        public int L;
        public /* synthetic */ Object M;
        public int O;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.M = obj;
            this.O |= Integer.MIN_VALUE;
            return C2718p1.this.x(null, this);
        }
    }

    /* JADX INFO: renamed from: hp.p1$f, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: UnreadMentionInfo.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.UnreadMentionInfo$loadOpenLinkChats$1", f = "UnreadMentionInfo.kt", l = {66}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C2720f extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public Object C;
        public Object D;
        public Object E;
        public int F;
        public final /* synthetic */ OpenLink G;
        public final /* synthetic */ long H;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2720f(OpenLink openLink, long j, Continuation<? super C2720f> continuation) {
            super(2, continuation);
            this.G = openLink;
            this.H = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2720f(this.G, this.H, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x005d -> B:15:0x005e). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r5.F
                r2 = 1
                if (r1 == 0) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r5.E
                java.util.Collection r1 = (java.util.Collection) r1
                java.lang.Object r3 = r5.D
                java.util.Iterator r3 = (java.util.Iterator) r3
                java.lang.Object r4 = r5.C
                java.util.Collection r4 = (java.util.Collection) r4
                kotlin.ResultKt.b(r6)
                goto L5e
            L1b:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L23:
                kotlin.ResultKt.b(r6)
                hp.p1 r6 = ry0.C2718p1.a
                com.kakao.talk.openlink.db.model.OpenLink r1 = r5.G
                java.util.List r6 = ry0.C2718p1.d(r6, r1)
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                java.util.ArrayList r1 = new java.util.ArrayList
                r3 = 10
                int r3 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r6, r3)
                r1.<init>(r3)
                java.util.Iterator r6 = r6.iterator()
                r3 = r6
            L40:
                boolean r6 = r3.hasNext()
                if (r6 == 0) goto L65
                java.lang.Object r6 = r3.next()
                hp.t r6 = (ry0.C2730t) r6
                hp.p1 r4 = ry0.C2718p1.a
                r5.C = r1
                r5.D = r3
                r5.E = r1
                r5.F = r2
                java.lang.Object r6 = ry0.C2718p1.h(r4, r6, r5)
                if (r6 != r0) goto L5d
                return r0
            L5d:
                r4 = r1
            L5e:
                kotlin.Unit r6 = kotlin.Unit.a
                r1.add(r6)
                r1 = r4
                goto L40
            L65:
                java.util.List r1 = (java.util.List) r1
                java.util.concurrent.ConcurrentHashMap r6 = ry0.C2718p1.f()
                long r0 = r5.H
                java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.e(r0)
                java.util.HashSet r1 = new java.util.HashSet
                r1.<init>()
                r6.put(r0, r1)
                android.util.LongSparseArray r6 = ry0.C2718p1.e()
                long r0 = r5.H
                r6.delete(r0)
                kotlin.Unit r5 = kotlin.Unit.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2718p1.C2720f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    @JvmStatic
    public static final void C(long chatId, final long logId) {
        HashSet<Long> hashSet = UNREAD_MENTION_MAP.get(Long.valueOf(chatId));
        if (hashSet != null) {
            l.removeAll(hashSet, new Function1() { // from class: hp.o1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C2718p1.D(logId, ((Long) obj).longValue()));
                }
            });
        }
    }

    public static final boolean D(long j, long j2) {
        return j2 <= j;
    }

    public static final boolean k(long j, long j2) {
        return j2 > j;
    }

    @JvmStatic
    public static final void l(long key) {
        LongSparseArray<A0> longSparseArray = jobCache;
        A0 a0 = longSparseArray.get(key);
        if (a0 != null) {
            A0.a.a(a0, (CancellationException) null, 1, (Object) null);
            longSparseArray.delete(key);
        }
    }

    @JvmStatic
    public static final void p(long chatId) {
        HashSet<Long> hashSet = UNREAD_MENTION_MAP.get(Long.valueOf(chatId));
        if (hashSet != null) {
            hashSet.clear();
        }
    }

    @JvmStatic
    public static final boolean q(OpenLink openLink) {
        Intrinsics.j(openLink, "openLink");
        List<C2730t> listO = a.o(openLink);
        if ((listO instanceof Collection) && listO.isEmpty()) {
            return false;
        }
        Iterator<T> it = listO.iterator();
        while (it.hasNext()) {
            if (r((C2730t) it.next())) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean r(C2730t chatRoom) {
        Intrinsics.j(chatRoom, "chatRoom");
        HashSet<Long> hashSet = UNREAD_MENTION_MAP.get(Long.valueOf(chatRoom.getId()));
        if (hashSet != null) {
            if (hashSet.isEmpty()) {
                chatRoom.S4(chatRoom.getLastLogId());
            } else if (((Boolean) i.f((CoroutineContext) null, new M(chatRoom, null), 1, (Object) null)).booleanValue()) {
                chatRoom.S4(((Number) CollectionsKt.last(hashSet)).longValue() - 1);
            }
        }
        return !(hashSet == null || hashSet.isEmpty());
    }

    @JvmStatic
    public static final void w(C2730t chatRoom) {
        Intrinsics.j(chatRoom, "chatRoom");
        if (a.v(chatRoom)) {
            long id = chatRoom.getId();
            if (UNREAD_MENTION_MAP.containsKey(Long.valueOf(id))) {
                return;
            }
            LongSparseArray<A0> longSparseArray = jobCache;
            if (longSparseArray.indexOfKey(id) >= 0) {
                return;
            }
            longSparseArray.put(id, i.d(N.a(d0.b().plus(exceptionHandler)), (CoroutineContext) null, (O) null, new C2719d(chatRoom, id, null), 3, (Object) null));
        }
    }

    public static final boolean y(com.kakao.talk.db.model.chatlog.c cVar) {
        Intrinsics.j(cVar, "it");
        return a.t(cVar);
    }

    @JvmStatic
    public static final void z(OpenLink openLink) {
        Intrinsics.j(openLink, "openLink");
        long jX = openLink.x();
        if (UNREAD_MENTION_MAP.containsKey(Long.valueOf(jX))) {
            return;
        }
        LongSparseArray<A0> longSparseArray = jobCache;
        if (longSparseArray.indexOfKey(jX) >= 0) {
            return;
        }
        longSparseArray.put(jX, i.d(N.a(d0.b().plus(exceptionHandler)), (CoroutineContext) null, (O) null, new C2720f(openLink, jX, null), 3, (Object) null));
    }

    public final boolean A(com.kakao.talk.db.model.chatlog.c cVar) {
        List<Mention> listG = cVar.g();
        if (!(listG instanceof Collection) || !listG.isEmpty()) {
            Iterator<T> it = listG.iterator();
            while (it.hasNext()) {
                if (C0989d.a(Kp.b.a).h(((Mention) it.next()).getUserId())) {
                    return true;
                }
            }
        }
        return cVar.getAllMention() != null;
    }

    public final void B(long chatId, long logId) {
        HashSet<Long> hashSet = UNREAD_MENTION_MAP.get(Long.valueOf(chatId));
        if (hashSet != null) {
            hashSet.remove(Long.valueOf(logId));
        }
    }

    public final boolean E(com.kakao.talk.db.model.chatlog.c cVar) {
        if (cVar instanceof t) {
            return C0989d.a(Kp.b.a).h(((t) cVar).v2().getSrcUserId());
        }
        return false;
    }

    public final void i(long chatId, long logId) {
        HashSet<Long> hashSetPutIfAbsent;
        ConcurrentHashMap<Long, HashSet<Long>> concurrentHashMap = UNREAD_MENTION_MAP;
        Long lValueOf = Long.valueOf(chatId);
        HashSet<Long> hashSet = concurrentHashMap.get(lValueOf);
        if (hashSet == null && (hashSetPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (hashSet = new HashSet<>()))) != null) {
            hashSet = hashSetPutIfAbsent;
        }
        hashSet.add(Long.valueOf(logId));
    }

    public final void j(long chatId, List<Long> logIds) {
        HashSet<Long> hashSetPutIfAbsent;
        Intrinsics.j(logIds, "logIds");
        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(chatId);
        if (c2730tD0 != null) {
            final long jMax = Math.max(c2730tD0.u0(), Math.max(c2730tD0.getLastReadLogId(), c2730tD0.getLastSeenLogIdForUnreadCount()));
            List listS0 = SequencesKt___SequencesKt.s0(SequencesKt___SequencesKt.R(CollectionsKt.asSequence(logIds), new Function1() { // from class: hp.n1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C2718p1.k(jMax, ((Long) obj).longValue()));
                }
            }));
            ConcurrentHashMap<Long, HashSet<Long>> concurrentHashMap = UNREAD_MENTION_MAP;
            Long lValueOf = Long.valueOf(chatId);
            HashSet<Long> hashSet = concurrentHashMap.get(lValueOf);
            if (hashSet == null && (hashSetPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (hashSet = new HashSet<>()))) != null) {
                hashSet = hashSetPutIfAbsent;
            }
            hashSet.addAll(listS0);
            C2681f0.f(c2730tD0.S4(jMax), null, 1, null);
        }
    }

    public final void m() {
        for (int size = jobCache.size() - 1; -1 < size; size--) {
            try {
                Result.Companion companion = Result.D;
                LongSparseArray<A0> longSparseArray = jobCache;
                A0 a0ValueAt = longSparseArray.valueAt(size);
                if (a0ValueAt != null) {
                    A0.a.a(a0ValueAt, (CancellationException) null, 1, (Object) null);
                    longSparseArray.removeAt(size);
                }
                Result.b(Unit.a);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                Result.b(ResultKt.a(th));
            }
        }
    }

    public final void n(com.kakao.talk.db.model.chatlog.c chatLog) {
        Intrinsics.j(chatLog, "chatLog");
        if (t(chatLog)) {
            i(chatLog.getChatRoomId(), chatLog.getId());
        }
    }

    public final List<C2730t> o(OpenLink openLink) {
        return C2603J0.INSTANCE.j().y0(openLink);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(ry0.C2730t r8, kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof ry0.C2718p1.b
            if (r0 == 0) goto L13
            r0 = r9
            hp.p1$b r0 = (ry0.C2718p1.b) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            hp.p1$b r0 = new hp.p1$b
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r7 = r0.D
            java.util.HashSet r7 = (java.util.HashSet) r7
            java.lang.Object r8 = r0.C
            hp.t r8 = (ry0.C2730t) r8
            kotlin.ResultKt.b(r9)
            goto L70
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            kotlin.ResultKt.b(r9)
            java.util.concurrent.ConcurrentHashMap<java.lang.Long, java.util.HashSet<java.lang.Long>> r9 = ry0.C2718p1.UNREAD_MENTION_MAP
            long r4 = r8.getId()
            java.lang.Long r2 = kotlin.coroutines.jvm.internal.Boxing.e(r4)
            java.lang.Object r9 = r9.get(r2)
            java.util.HashSet r9 = (java.util.HashSet) r9
            if (r9 == 0) goto L89
            boolean r2 = r9.isEmpty()
            if (r2 == 0) goto L5c
            long r0 = r8.getLastLogId()
            r8.S4(r0)
            goto L89
        L5c:
            int r2 = r8.getLastUpdatedAt()
            r0.C = r8
            r0.D = r9
            r0.G = r3
            java.lang.Object r7 = r7.u(r8, r2, r0)
            if (r7 != r1) goto L6d
            return r1
        L6d:
            r6 = r9
            r9 = r7
            r7 = r6
        L70:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L88
            java.lang.Object r9 = kotlin.collections.CollectionsKt.last(r7)
            java.lang.Number r9 = (java.lang.Number) r9
            long r0 = r9.longValue()
            r4 = 1
            long r0 = r0 - r4
            r8.S4(r0)
        L88:
            r9 = r7
        L89:
            if (r9 == 0) goto L94
            boolean r7 = r9.isEmpty()
            if (r7 == 0) goto L92
            goto L94
        L92:
            r7 = 0
            goto L95
        L94:
            r7 = r3
        L95:
            r7 = r7 ^ r3
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.a(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2718p1.s(hp.t, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean t(com.kakao.talk.db.model.chatlog.c chatLog) {
        Intrinsics.j(chatLog, "chatLog");
        if (Op.b.i(chatLog.getScope())) {
            return A(chatLog) || E(chatLog);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0072, code lost:
    
        if (r6 == r9) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0092, code lost:
    
        if (r6 == r9) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(ry0.C2730t r7, int r8, kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof ry0.C2718p1.c
            if (r0 == 0) goto L13
            r0 = r9
            hp.p1$c r0 = (ry0.C2718p1.c) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            hp.p1$c r0 = new hp.p1$c
            r0.<init>(r9)
        L18:
            java.lang.Object r6 = r0.D
            java.lang.Object r9 = rx0.a.f()
            int r1 = r0.F
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3c
            if (r1 == r3) goto L36
            if (r1 != r2) goto L2e
            int r8 = r0.C
            kotlin.ResultKt.b(r6)
            goto L95
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            int r8 = r0.C
            kotlin.ResultKt.b(r6)
            goto L75
        L3c:
            kotlin.ResultKt.b(r6)
            boolean r6 = r7.H2()
            if (r6 == 0) goto L56
            em.r r6 = em.t.a()
            com.kakao.talk.drawer.DrawerFeature r6 = r6.i()
            Bs.c r6 = r6.getWarehouseConfig()
            int r6 = r6.c()
            goto L9b
        L56:
            boolean r6 = r7.q2()
            if (r6 == 0) goto L7c
            Xq.y2 r6 = Xq.y2.C
            Xq.r1 r6 = r6.I()
            Z40.a r6 = r6.d()
            uy0.g r6 = r6.invoke()
            r0.C = r8
            r0.F = r3
            java.lang.Object r6 = uy0.i.G(r6, r0)
            if (r6 != r9) goto L75
            goto L94
        L75:
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            goto L9b
        L7c:
            Xq.y2 r6 = Xq.y2.C
            Xq.N0 r6 = r6.y()
            Z40.a r6 = r6.m1()
            uy0.g r6 = r6.invoke()
            r0.C = r8
            r0.F = r2
            java.lang.Object r6 = uy0.i.G(r6, r0)
            if (r6 != r9) goto L95
        L94:
            return r9
        L95:
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
        L9b:
            long r0 = java.lang.System.currentTimeMillis()
            r4 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 / r4
            long r7 = (long) r8
            long r0 = r0 - r7
            r7 = 60
            long r7 = (long) r7
            long r0 = r0 / r7
            long r6 = (long) r6
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 >= 0) goto Lae
            goto Laf
        Lae:
            r3 = 0
        Laf:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2718p1.u(hp.t, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean v(C2730t c2730t) {
        return (c2730t.z1() <= 0 || O3.g(c2730t) || O3.C(c2730t) || O3.r(c2730t) || O3.I(c2730t)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0282 A[PHI: r1
      0x0282: PHI (r1v5 java.lang.Long) = (r1v4 java.lang.Long), (r1v10 java.lang.Long) binds: [B:115:0x027a, B:117:0x0280] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011b A[Catch: all -> 0x0162, CancellationException -> 0x016a, TRY_ENTER, TryCatch #12 {CancellationException -> 0x016a, all -> 0x0162, blocks: (B:37:0x014b, B:39:0x0155, B:46:0x017d, B:33:0x011b, B:45:0x0171), top: B:128:0x014b }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0155 A[Catch: all -> 0x0162, CancellationException -> 0x016a, TryCatch #12 {CancellationException -> 0x016a, all -> 0x0162, blocks: (B:37:0x014b, B:39:0x0155, B:46:0x017d, B:33:0x011b, B:45:0x0171), top: B:128:0x014b }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0171 A[Catch: all -> 0x0162, CancellationException -> 0x016a, TryCatch #12 {CancellationException -> 0x016a, all -> 0x0162, blocks: (B:37:0x014b, B:39:0x0155, B:46:0x017d, B:33:0x011b, B:45:0x0171), top: B:128:0x014b }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x023d A[PHI: r0
      0x023d: PHI (r0v12 java.lang.Long) = (r0v6 java.lang.Long), (r0v8 java.lang.Long) binds: [B:97:0x023b, B:100:0x0246] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0242  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [hp.t] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r13v16, types: [hp.p1] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v21, types: [hp.t, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, kotlin.jvm.internal.Ref$LongRef] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3, types: [kotlin.jvm.internal.Ref$LongRef] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v4, types: [kotlin.jvm.internal.Ref$LongRef] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object, kotlin.jvm.internal.Ref$LongRef] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v3, types: [hp.t] */
    /* JADX WARN: Type inference failed for: r6v4, types: [hp.t] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x010d -> B:134:0x0115). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0147 -> B:128:0x014b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(ry0.C2730t r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 659
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2718p1.x(hp.t, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
