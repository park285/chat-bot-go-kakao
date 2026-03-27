package ry0;

import IZ.B;
import com.kakao.talk.bubble.reaction.LogMeta;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.db.model.chatlog.d;
import eA.C1938i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import js.e;
import js.h;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt___SequencesKt;
import rx0.a;
import ry0.A0;
import ry0.C2698l;
import ry0.N;
import ry0.O;
import ry0.V0;
import ry0.d0;
import ry0.i;

/* JADX INFO: renamed from: hp.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogMetaHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0013\u001a\u00020\n2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0087@¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J,\u0010\u001b\u001a\u00020\n2\u001a\u0010\u001a\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00190\u0006H\u0086@¢\u0006\u0004\b\u001b\u0010\u0014J>\u0010!\u001a\u00020\n2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0083@¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u000f*\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lhp/l;", "", "<init>", "()V", "", "chatRoomId", "", "Ljs/h;", "metaList", "updateDelayMills", "", "n", "(JLjava/util/List;J)V", "fromLogId", "toLogId", "", "desc", "e", "(JJJZ)Ljava/util/List;", "g", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lhp/t;", "chatRoom", "m", "(Lhp/t;)V", "Lkotlin/Pair;", "listChat", "i", "", "syncRev", "metaRev", "", "count", "j", "(Ljava/util/List;Lhp/t;JJILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/db/model/chatlog/c;", "h", "(Lcom/kakao/talk/db/model/chatlog/c;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2698l {
    public static final C2698l a = new C2698l();

    /* JADX INFO: renamed from: hp.l$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ChatLogMetaHelper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lry0/M;", "", "Ljs/h;", "<anonymous>", "(Lry0/M;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatLogMetaHelper$getMeta$1", f = "ChatLogMetaHelper.kt", l = {174, 187}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super List<h>>, Object> {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public int G;
        public final /* synthetic */ long H;
        public final /* synthetic */ long I;
        public final /* synthetic */ long J;
        public final /* synthetic */ boolean K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(long j, long j2, long j3, boolean z, Continuation<? super M> continuation) {
            super(2, continuation);
            this.H = j;
            this.I = j2;
            this.J = j3;
            this.K = z;
        }

        public static final boolean j(LogMeta logMeta) {
            return logMeta.h();
        }

        public static final h l(LogMeta logMeta) {
            return h.INSTANCE.a(logMeta, logMeta.getType() == e.b.Reaction.getValue());
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.H, this.I, this.J, this.K, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x010f, code lost:
        
            if (r0 == r9) goto L30;
         */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00b1  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00ec  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x010f -> B:31:0x0112). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 377
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2698l.M.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super List<h>> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: hp.l$b */
    /* JADX INFO: compiled from: ChatLogMetaHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatLogMetaHelper", f = "ChatLogMetaHelper.kt", l = {221, 229}, m = "restoreChatLogMeta")
    public static final class b extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public Object G;
        public /* synthetic */ Object H;
        public int J;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.H = obj;
            this.J |= Integer.MIN_VALUE;
            return C2698l.this.i(null, this);
        }
    }

    /* JADX INFO: renamed from: hp.l$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogMetaHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "Lcom/kakao/talk/db/model/chatlog/c;", "<anonymous>", "(Lry0/M;)Lcom/kakao/talk/db/model/chatlog/c;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatLogMetaHelper$restoreChatLogMeta$2$chatLog$1", f = "ChatLogMetaHelper.kt", l = {221}, m = "invokeSuspend")
    public static final class C2699c extends SuspendLambda implements Function2<ry0.M, Continuation<? super c>, Object> {
        public int C;
        public final /* synthetic */ Pair<Long, Long> D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2699c(Pair<Long, Long> pair, Continuation<? super C2699c> continuation) {
            super(2, continuation);
            this.D = pair;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2699c(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Exception {
            Object objF = a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            d dVar = d.a;
            long jLongValue = ((Number) this.D.g()).longValue();
            this.C = 1;
            Object objE0 = dVar.E0(jLongValue, this);
            return objE0 == objF ? objF : objE0;
        }

        public final Object invoke(ry0.M m, Continuation<? super c> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: hp.l$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogMetaHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatLogMetaHelper$restoreChatLogMeta$3$1$1$1$1", f = "ChatLogMetaHelper.kt", l = {235}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C2700d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public Object C;
        public Object D;
        public int E;
        public final /* synthetic */ Triple<Long, Long, Long> F;
        public final /* synthetic */ List<h> G;
        public final /* synthetic */ Ref.IntRef H;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2700d(Triple<Long, Long, Long> triple, List<? extends h> list, Ref.IntRef intRef, Continuation<? super C2700d> continuation) {
            super(2, continuation);
            this.F = triple;
            this.G = list;
            this.H = intRef;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2700d(this.F, this.G, this.H, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object next;
            List<h> list;
            Ref.IntRef intRef;
            Object objF = a.f();
            int i = this.E;
            if (i == 0) {
                ResultKt.b(obj);
                C2730t c2730tO = C2706m0.a.o(((Number) this.F.f()).longValue());
                Object next2 = null;
                if (c2730tO == null) {
                    return null;
                }
                List<h> list2 = this.G;
                Ref.IntRef intRef2 = this.H;
                List<h> list3 = list2;
                Iterator<T> it = list3.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        long chatLogId = ((h) next).getChatLogId();
                        do {
                            Object next3 = it.next();
                            long chatLogId2 = ((h) next3).getChatLogId();
                            if (chatLogId < chatLogId2) {
                                next = next3;
                                chatLogId = chatLogId2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                h hVar = (h) next;
                c2730tO.h6(hVar != null ? hVar.getChatLogId() : 0L);
                Iterator<T> it2 = list3.iterator();
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (it2.hasNext()) {
                        long revision = ((h) next2).getRevision();
                        do {
                            Object next4 = it2.next();
                            long revision2 = ((h) next4).getRevision();
                            if (revision < revision2) {
                                next2 = next4;
                                revision = revision2;
                            }
                        } while (it2.hasNext());
                    }
                }
                h hVar2 = (h) next2;
                c2730tO.C5(hVar2 != null ? hVar2.getRevision() : 0L);
                C2698l c2698l = C2698l.a;
                this.C = list2;
                this.D = intRef2;
                this.E = 1;
                if (c2698l.g(list2, this) == objF) {
                    return objF;
                }
                list = list2;
                intRef = intRef2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                intRef = (Ref.IntRef) this.D;
                list = (List) this.C;
                ResultKt.b(obj);
            }
            intRef.C += list.size();
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: hp.l$e */
    /* JADX INFO: compiled from: ChatLogMetaHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatLogMetaHelper", f = "ChatLogMetaHelper.kt", l = {136, 149}, m = "syncLogMeta")
    public static final class e extends ContinuationImpl {
        public Object C;
        public Object D;
        public long E;
        public int F;
        public /* synthetic */ Object G;
        public int I;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return C2698l.this.j(null, null, 0L, 0L, 0, this);
        }
    }

    /* JADX INFO: renamed from: hp.l$f, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogMetaHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatLogMetaHelper$syncMeta$1", f = "ChatLogMetaHelper.kt", l = {109, 124}, m = "invokeSuspend")
    public static final class C2701f extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2730t D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2701f(C2730t c2730t, Continuation<? super C2701f> continuation) {
            super(2, continuation);
            this.D = c2730t;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2701f(this.D, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
        
            if (r0 == r9) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0081, code lost:
        
            if (r0.j(r1, r10, r3, r5, r7, r17) != r9) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0083, code lost:
        
            return r9;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Exception {
            /*
                r17 = this;
                r8 = r17
                java.lang.Object r9 = rx0.a.f()
                int r0 = r8.C
                r1 = 0
                r2 = 2
                r3 = 1
                if (r0 == 0) goto L24
                if (r0 == r3) goto L1e
                if (r0 != r2) goto L16
                kotlin.ResultKt.b(r18)
                goto L84
            L16:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1e:
                kotlin.ResultKt.b(r18)
                r0 = r18
                goto L4a
            L24:
                kotlin.ResultKt.b(r18)
                hp.t r0 = r8.D
                long r13 = r0.s1()
                hp.t r0 = r8.D
                long r15 = r0.S0()
                r4 = 0
                int r0 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
                if (r0 != 0) goto L59
                com.kakao.talk.db.model.chatlog.d r0 = com.kakao.talk.db.model.chatlog.d.a
                hp.t r4 = r8.D
                long r4 = r4.getId()
                r8.C = r3
                java.lang.Object r0 = r0.E0(r4, r8)
                if (r0 != r9) goto L4a
                goto L83
            L4a:
                com.kakao.talk.db.model.chatlog.c r0 = (com.kakao.talk.db.model.chatlog.c) r0
                if (r0 != 0) goto L51
                kotlin.Unit r0 = kotlin.Unit.a
                return r0
            L51:
                long r13 = r0.getId()
            L55:
                r7 = r1
                r3 = r13
                r5 = r3
                goto L71
            L59:
                int r0 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
                if (r0 == 0) goto L55
                int r0 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
                if (r0 > 0) goto L62
                goto L55
            L62:
                js.d r10 = js.d.a
                hp.t r0 = r8.D
                long r11 = r0.getId()
                int r1 = r10.e(r11, r13, r15)
                r7 = r1
                r3 = r13
                r5 = r15
            L71:
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                hp.l r0 = ry0.C2698l.a
                hp.t r10 = r8.D
                r8.C = r2
                r2 = r10
                java.lang.Object r0 = ry0.C2698l.d(r0, r1, r2, r3, r5, r7, r8)
                if (r0 != r9) goto L84
            L83:
                return r9
            L84:
                kotlin.Unit r0 = kotlin.Unit.a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2698l.C2701f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: hp.l$g, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogMetaHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatLogMetaHelper$update$1", f = "ChatLogMetaHelper.kt", l = {62, 82}, m = "invokeSuspend")
    public static final class C2702g extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ List<h> D;
        public final /* synthetic */ long E;
        public final /* synthetic */ long F;

        /* JADX INFO: renamed from: hp.l$g$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: ChatLogMetaHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatLogMetaHelper$update$1$1", f = "ChatLogMetaHelper.kt", l = {}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class C0410a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ List<h> D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0410a(List<? extends h> list, Continuation<? super C0410a> continuation) {
                super(2, continuation);
                this.D = list;
            }

            public static final Pair j(h hVar) {
                return TuplesKt.a(hVar, d.Z(hVar.getChatRoomId(), hVar.getChatLogId()));
            }

            public static final boolean l(Pair pair) {
                return C2698l.a.h((c) pair.d());
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0410a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                for (Pair pair : SequencesKt___SequencesKt.R(SequencesKt___SequencesKt.e0(CollectionsKt.asSequence(this.D), new Function1() { // from class: hp.m
                    public final Object invoke(Object obj2) {
                        return C2698l.C2702g.C0410a.j((h) obj2);
                    }
                }), new Function1() { // from class: hp.n
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(C2698l.C2702g.C0410a.l((Pair) obj2));
                    }
                })) {
                    h hVar = (h) pair.c();
                    c cVar = (c) pair.d();
                    js.d dVar = js.d.a;
                    js.e eVarF = dVar.f(hVar.getChatRoomId(), hVar.getChatLogId());
                    if (eVarF == null) {
                        eVarF = new js.e(hVar.getChatRoomId(), hVar.getChatLogId(), hVar.getLinkId(), null, 8, null);
                    }
                    h hVarD = eVarF.d(hVar.getType());
                    long revision = hVarD != null ? hVarD.getRevision() : 0L;
                    eVarF.i(hVar);
                    if (revision == 0) {
                        dVar.g(eVarF);
                    } else {
                        dVar.i(eVarF);
                    }
                    B b = B.a;
                    Op.b bVarD = null;
                    Long lS1 = cVar != null ? cVar.s1() : null;
                    if (cVar != null) {
                        bVarD = Op.b.d(cVar.getScope());
                    }
                    b.X(eVarF, lS1, bVarD);
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.l$g$b, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: ChatLogMetaHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatLogMetaHelper$update$1$2", f = "ChatLogMetaHelper.kt", l = {}, m = "invokeSuspend")
        public static final class C0411b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ long D;
            public final /* synthetic */ long E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0411b(long j, long j2, Continuation<? super C0411b> continuation) {
                super(2, continuation);
                this.D = j;
                this.E = j2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0411b(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                if (this.D > 0) {
                    Tp.a aVar = Tp.a.a;
                    C1938i c1938i = new C1938i(31, mM.c.h.a(Boxing.e(this.E)));
                    long j = this.D;
                    aVar.e(c1938i, j, j * 2);
                } else {
                    Tp.a.a.b(new C1938i(31, mM.c.h.a(Boxing.e(this.E))));
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2702g(List<? extends h> list, long j, long j2, Continuation<? super C2702g> continuation) {
            super(2, continuation);
            this.D = list;
            this.E = j;
            this.F = j2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2702g(this.D, this.E, this.F, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0055, code lost:
        
            if (ry0.i.g(r10, r3, r9) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r9.C
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.b(r10)
                goto L58
            L12:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1a:
                kotlin.ResultKt.b(r10)
                goto L41
            L1e:
                kotlin.ResultKt.b(r10)
                android.os.Looper r10 = android.os.Looper.myLooper()
                android.os.Looper r1 = android.os.Looper.getMainLooper()
                kotlin.jvm.internal.Intrinsics.e(r10, r1)
                ry0.K r10 = ry0.C1148a.a()
                hp.l$g$a r1 = new hp.l$g$a
                java.util.List<js.h> r4 = r9.D
                r5 = 0
                r1.<init>(r4, r5)
                r9.C = r3
                java.lang.Object r10 = ry0.i.g(r10, r1, r9)
                if (r10 != r0) goto L41
                goto L57
            L41:
                ry0.J0 r10 = ry0.d0.c()
                hp.l$g$b r3 = new hp.l$g$b
                long r4 = r9.E
                long r6 = r9.F
                r8 = 0
                r3.<init>(r4, r6, r8)
                r9.C = r2
                java.lang.Object r9 = ry0.i.g(r10, r3, r9)
                if (r9 != r0) goto L58
            L57:
                return r0
            L58:
                kotlin.Unit r9 = kotlin.Unit.a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2698l.C2702g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    @JvmStatic
    public static final synchronized List<h> e(long chatRoomId, long fromLogId, long toLogId, boolean desc) {
        return (List) i.f((CoroutineContext) null, new M(fromLogId, toLogId, chatRoomId, desc, null), 1, (Object) null);
    }

    public static /* synthetic */ List f(long j, long j2, long j3, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        return e(j, j2, j3, z);
    }

    public static final boolean k(LogMeta logMeta) {
        Intrinsics.j(logMeta, "it");
        return logMeta.h();
    }

    public static final h l(LogMeta logMeta) {
        Intrinsics.j(logMeta, "meta");
        return h.INSTANCE.a(logMeta, logMeta.getType() == e.b.Reaction.getValue());
    }

    @JvmStatic
    public static final void n(long chatRoomId, List<? extends h> metaList, long updateDelayMills) {
        Intrinsics.j(metaList, "metaList");
        i.f((CoroutineContext) null, new C2702g(metaList, updateDelayMills, chatRoomId, null), 1, (Object) null);
    }

    public static /* synthetic */ void o(long j, List list, long j2, int i, Object obj) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        n(j, list, j2);
    }

    public final Object g(List<? extends h> list, Continuation<? super Unit> continuation) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            h hVar = (h) obj;
            Pair pairA = TuplesKt.a(Boxing.e(hVar.getChatRoomId()), Boxing.e(hVar.getChatLogId()));
            Object arrayList = linkedHashMap.get(pairA);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(pairA, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            Pair pair = (Pair) entry.getKey();
            long jLongValue = ((Number) pair.c()).longValue();
            long jLongValue2 = ((Number) pair.d()).longValue();
            List list2 = (List) entry.getValue();
            h hVar2 = (h) CollectionsKt.firstOrNull(list2);
            arrayList2.add(new js.e(jLongValue, jLongValue2, hVar2 != null ? hVar2.getLinkId() : -1L, list2));
        }
        Object objH = js.d.a.h(arrayList2, continuation);
        return objH == a.f() ? objH : Unit.a;
    }

    public final boolean h(c cVar) {
        return (cVar == null || cVar.L1() || cVar.getType() <= 0 || cVar.getType() == Op.c.Alimtalk.getValue()) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0139, code lost:
    
        if (r0 == r2) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00b0 -> B:27:0x00b1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0139 -> B:41:0x013c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(java.util.List<kotlin.Pair<java.lang.Long, java.lang.Long>> r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2698l.i(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d6, code lost:
    
        if (r13.j(r14, r15, r4, r1, r3, r10) == r0) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(java.util.List<js.h> r14, ry0.C2730t r15, long r16, long r18, int r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2698l.j(java.util.List, hp.t, long, long, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void m(C2730t chatRoom) {
        Intrinsics.j(chatRoom, "chatRoom");
        i.d(N.a(d0.b().plus(Y40.b.a()).plus(V0.b((A0) null, 1, (Object) null))), (CoroutineContext) null, (O) null, new C2701f(chatRoom, null), 3, (Object) null);
    }
}
