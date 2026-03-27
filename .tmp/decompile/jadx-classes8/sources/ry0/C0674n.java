package ry0;

import HU.h;
import android.annotation.SuppressLint;
import android.content.Intent;
import com.kakao.talk.connection.CommunityThreadShareInfo;
import com.kakao.talk.connection.exception.ConnectValidationException;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.loco.net.exception.LocoResponseException;
import com.kakao.talk.manager.send.m;
import hN.q;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import rx0.a;
import ry0.C2603J0;
import ry0.C2635Z;
import ry0.C2730t;
import ry0.C3093Z;
import ry0.EnumC0700e;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;
import sP.g;

/* JADX INFO: renamed from: Fp.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionCommunityThreadForward.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J!\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0003¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR$\u0010&\u001a\u0004\u0018\u00010\u001f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006'"}, d2 = {"LFp/n;", "LFp/k;", "LFp/c;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "", "u", "()Z", "Lhp/t;", "chatRoom", "s", "(Lhp/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/manager/send/m;", "listener", "", "userId", "", "a", "(Lcom/kakao/talk/manager/send/m;J)V", "chatRoomId", "b", "t", "(Lhp/t;Lcom/kakao/talk/manager/send/m;)V", "Lcom/kakao/talk/connection/CommunityThreadShareInfo;", "shareInfo", "v", "(Lcom/kakao/talk/connection/CommunityThreadShareInfo;Lhp/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "Lcom/kakao/talk/connection/CommunityThreadShareInfo;", "Lorg/json/JSONObject;", "f", "Lorg/json/JSONObject;", "c", "()Lorg/json/JSONObject;", "setForwardExtra", "(Lorg/json/JSONObject;)V", "forwardExtra", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0674n extends AbstractC0671k implements InterfaceC0663c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final CommunityThreadShareInfo shareInfo;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public JSONObject forwardExtra;

    /* JADX INFO: renamed from: Fp.n$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ConnectionCommunityThreadForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionCommunityThreadForward$broadcast$1", f = "ConnectionCommunityThreadForward.kt", l = {62}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2730t E;
        public final /* synthetic */ m F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(C2730t c2730t, m mVar, Continuation<? super M> continuation) {
            super(2, continuation);
            this.E = c2730t;
            this.F = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0674n.this.new M(this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    C0674n c0674n = C0674n.this;
                    C2730t c2730t = this.E;
                    this.C = 1;
                    if (c0674n.s(c2730t, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
            } catch (Throwable th) {
                if (th instanceof LocoResponseException) {
                    Boxing.a(g.a.o(th));
                } else {
                    C3093Z.g(2132019360, 1, null, 0L, 12, null);
                }
                m mVar = this.F;
                if (mVar != null) {
                    mVar.onException(th);
                }
            }
            C0674n.this.t(this.E, this.F);
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Fp.n$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionCommunityThreadForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionCommunityThreadForward$broadcastToChatRoom$1", f = "ConnectionCommunityThreadForward.kt", l = {91}, m = "invokeSuspend")
    public static final class C0675b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2730t E;
        public final /* synthetic */ m F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0675b(C2730t c2730t, m mVar, Continuation<? super C0675b> continuation) {
            super(2, continuation);
            this.E = c2730t;
            this.F = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0674n.this.new C0675b(this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    C0674n c0674n = C0674n.this;
                    C2730t c2730t = this.E;
                    this.C = 1;
                    if (c0674n.s(c2730t, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
            } catch (Throwable th) {
                if (th instanceof LocoResponseException) {
                    Boxing.a(g.a.o(th));
                } else {
                    C3093Z.g(2132019360, 1, null, 0L, 12, null);
                }
                m mVar = this.F;
                if (mVar != null) {
                    mVar.onException(th);
                }
            }
            C0674n.this.t(this.E, this.F);
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Fp.n$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionCommunityThreadForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "Lhp/t;", "<anonymous>", "(Lry0/M;)Lhp/t;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionCommunityThreadForward$createChatRoomIfNeeded$2", f = "ConnectionCommunityThreadForward.kt", l = {}, m = "invokeSuspend")
    public static final class C0676c extends SuspendLambda implements Function2<ry0.M, Continuation<? super C2730t>, Object> {
        public int C;
        public final /* synthetic */ C2730t D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0676c(C2730t c2730t, Continuation<? super C0676c> continuation) {
            super(2, continuation);
            this.D = c2730t;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0676c(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Exception {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            if (!this.D.v2()) {
                return this.D;
            }
            C2635Z.INSTANCE.t0(this.D);
            return this.D;
        }

        public final Object invoke(ry0.M m, Continuation<? super C2730t> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Fp.n$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionCommunityThreadForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionCommunityThreadForward$forward$1", f = "ConnectionCommunityThreadForward.kt", l = {143, 144, 148}, m = "invokeSuspend")
    public static final class C0677d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ CommunityThreadShareInfo E;
        public final /* synthetic */ C2730t F;
        public final /* synthetic */ m G;

        /* JADX INFO: renamed from: Fp.n$d$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: ConnectionCommunityThreadForward.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.connection.ConnectionCommunityThreadForward$forward$1$1", f = "ConnectionCommunityThreadForward.kt", l = {}, m = "invokeSuspend")
        public static final class C0028a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ m D;
            public final /* synthetic */ C2730t E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0028a(m mVar, C2730t c2730t, Continuation<? super C0028a> continuation) {
                super(2, continuation);
                this.D = mVar;
                this.E = c2730t;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0028a(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                m mVar = this.D;
                if (mVar == null) {
                    return null;
                }
                mVar.onCompleted((c) null, this.E.getId(), EnumC0700e.OTHER);
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Fp.n$d$b, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: ConnectionCommunityThreadForward.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.connection.ConnectionCommunityThreadForward$forward$1$2", f = "ConnectionCommunityThreadForward.kt", l = {}, m = "invokeSuspend")
        public static final class C0029b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ m D;
            public final /* synthetic */ Throwable E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0029b(m mVar, Throwable th, Continuation<? super C0029b> continuation) {
                super(2, continuation);
                this.D = mVar;
                this.E = th;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0029b(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                m mVar = this.D;
                if (mVar == null) {
                    return null;
                }
                mVar.onException(this.E);
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0677d(CommunityThreadShareInfo communityThreadShareInfo, C2730t c2730t, m mVar, Continuation<? super C0677d> continuation) {
            super(2, continuation);
            this.E = communityThreadShareInfo;
            this.F = c2730t;
            this.G = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0674n.this.new C0677d(this.E, this.F, this.G, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
        
            if (r8 != r0) goto L27;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r7.C
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L28
                if (r1 == r5) goto L24
                if (r1 == r4) goto L1e
                if (r1 != r3) goto L16
                kotlin.ResultKt.b(r8)
                goto L67
            L16:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1e:
                kotlin.ResultKt.b(r8)     // Catch: java.lang.Throwable -> L22
                goto L50
            L22:
                r8 = move-exception
                goto L53
            L24:
                kotlin.ResultKt.b(r8)     // Catch: java.lang.Throwable -> L22
                goto L3a
            L28:
                kotlin.ResultKt.b(r8)
                Fp.n r8 = ry0.C0674n.this     // Catch: java.lang.Throwable -> L22
                com.kakao.talk.connection.CommunityThreadShareInfo r1 = r7.E     // Catch: java.lang.Throwable -> L22
                hp.t r6 = r7.F     // Catch: java.lang.Throwable -> L22
                r7.C = r5     // Catch: java.lang.Throwable -> L22
                java.lang.Object r8 = ry0.C0674n.r(r8, r1, r6, r7)     // Catch: java.lang.Throwable -> L22
                if (r8 != r0) goto L3a
                goto L66
            L3a:
                ry0.J0 r8 = ry0.d0.c()     // Catch: java.lang.Throwable -> L22
                Fp.n$d$a r1 = new Fp.n$d$a     // Catch: java.lang.Throwable -> L22
                com.kakao.talk.manager.send.m r5 = r7.G     // Catch: java.lang.Throwable -> L22
                hp.t r6 = r7.F     // Catch: java.lang.Throwable -> L22
                r1.<init>(r5, r6, r2)     // Catch: java.lang.Throwable -> L22
                r7.C = r4     // Catch: java.lang.Throwable -> L22
                java.lang.Object r8 = ry0.i.g(r8, r1, r7)     // Catch: java.lang.Throwable -> L22
                if (r8 != r0) goto L50
                goto L66
            L50:
                kotlin.Unit r8 = (kotlin.Unit) r8     // Catch: java.lang.Throwable -> L22
                goto L69
            L53:
                ry0.J0 r1 = ry0.d0.c()
                Fp.n$d$b r4 = new Fp.n$d$b
                com.kakao.talk.manager.send.m r5 = r7.G
                r4.<init>(r5, r8, r2)
                r7.C = r3
                java.lang.Object r8 = ry0.i.g(r1, r4, r7)
                if (r8 != r0) goto L67
            L66:
                return r0
            L67:
                kotlin.Unit r8 = (kotlin.Unit) r8
            L69:
                kotlin.Unit r7 = kotlin.Unit.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0674n.C0677d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0674n(Intent intent) throws ConnectValidationException {
        super(intent);
        Intrinsics.j(intent, "intent");
        CommunityThreadShareInfo communityThreadShareInfo = (CommunityThreadShareInfo) D2.c.c(intent, "EXTRA_COMMUNITY_THREAD_INFO", CommunityThreadShareInfo.class);
        this.shareInfo = communityThreadShareInfo;
        if (communityThreadShareInfo == null) {
            throw new ConnectValidationException(2132019379);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object s(C2730t c2730t, Continuation<? super C2730t> continuation) {
        return i.g(d0.b(), new C0676c(c2730t, null), continuation);
    }

    private final boolean u() {
        return this.shareInfo != null;
    }

    @Override // ry0.InterfaceC0663c
    @SuppressLint({"CheckResult"})
    public void a(m listener, long userId) {
        if (!u()) {
            if (listener != null) {
                listener.onException(new RuntimeException("don't forward because invalid data"));
                return;
            }
            return;
        }
        EnumC2843a enumC2843a = EnumC2843a.NormalDirect;
        if (userId == h.a.t()) {
            enumC2843a = EnumC2843a.Memo;
        }
        C2730t c2730tW0 = C2603J0.INSTANCE.j().W0(enumC2843a, new long[]{userId});
        if (c2730tW0.v2()) {
            i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new M(c2730tW0, listener, null), 3, (Object) null);
        } else {
            t(c2730tW0, listener);
        }
    }

    @Override // ry0.InterfaceC0663c
    public void b(m listener, long chatRoomId) {
        if (!u()) {
            if (listener != null) {
                listener.onException(new RuntimeException("don't forward because invalid data"));
                return;
            }
            return;
        }
        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(chatRoomId);
        if (c2730tD0 == null) {
            if (listener != null) {
                listener.onFailed(-1000, "chatRoom is not found");
            }
        } else if (c2730tD0.v2()) {
            i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new C0675b(c2730tD0, listener, null), 3, (Object) null);
        } else {
            t(c2730tD0, listener);
        }
    }

    @Override // ry0.InterfaceC0663c
    /* JADX INFO: renamed from: c, reason: from getter */
    public JSONObject getForwardExtra() {
        return this.forwardExtra;
    }

    @SuppressLint({"CheckResult"})
    public final void t(C2730t chatRoom, m listener) {
        CommunityThreadShareInfo communityThreadShareInfo = this.shareInfo;
        if (communityThreadShareInfo != null) {
            i.d(N.a(d0.b()), (CoroutineContext) null, (O) null, new C0677d(communityThreadShareInfo, chatRoom, listener, null), 3, (Object) null);
        } else if (listener != null) {
            listener.onException(new RuntimeException("ShareInfo is null"));
        }
    }

    public final Object v(CommunityThreadShareInfo communityThreadShareInfo, C2730t c2730t, Continuation<? super Unit> continuation) {
        Object objF = q.t().f(communityThreadShareInfo.getChatId(), communityThreadShareInfo.getThreadId(), c2730t.getId(), communityThreadShareInfo.getReferrer(), continuation);
        return objF == a.f() ? objF : Unit.a;
    }
}
