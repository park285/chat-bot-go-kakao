package ry0;

import HU.h;
import Op.c;
import android.annotation.SuppressLint;
import android.content.Intent;
import com.kakao.talk.connection.exception.ConnectValidationException;
import com.kakao.talk.connection.model.ShortFormShareInfo;
import com.kakao.talk.loco.net.exception.LocoResponseException;
import com.kakao.talk.manager.send.m;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import rx0.a;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.C3093Z;
import ry0.EnumC0700e;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;
import sP.g;

/* JADX INFO: renamed from: Fp.G, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionShortFormForward.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 /2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0015B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0003¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0014\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0016J#\u0010\u001b\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ \u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u001f\u0010 R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R$\u0010.\u001a\u0004\u0018\u00010'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00060"}, d2 = {"LFp/G;", "LFp/k;", "LFp/i;", "LFp/c;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "", "t", "()Z", "Lhp/t;", "chatRoom", "", "receiver", "Lcom/kakao/talk/manager/send/m;", "listener", "", "r", "(Lhp/t;Ljava/lang/Long;Lcom/kakao/talk/manager/send/m;)V", "userId", "a", "(Lcom/kakao/talk/manager/send/m;J)V", "chatRoomId", "b", "", "reason", "d", "(Lcom/kakao/talk/manager/send/m;Ljava/lang/String;)V", "Lcom/kakao/talk/connection/model/ShortFormShareInfo;", "shareInfo", "u", "(Lcom/kakao/talk/connection/model/ShortFormShareInfo;Lhp/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "Lcom/kakao/talk/connection/model/ShortFormShareInfo;", "LOp/c;", "f", "LOp/c;", "chatMessageType", "Lorg/json/JSONObject;", "g", "Lorg/json/JSONObject;", "c", "()Lorg/json/JSONObject;", "setForwardExtra", "(Lorg/json/JSONObject;)V", "forwardExtra", "h", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0643G extends AbstractC0671k implements InterfaceC0669i, InterfaceC0663c {
    public static final int i = 8;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ShortFormShareInfo shareInfo;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public c chatMessageType;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public JSONObject forwardExtra;

    /* JADX INFO: renamed from: Fp.G$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ConnectionShortFormForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionShortFormForward$broadcast$1", f = "ConnectionShortFormForward.kt", l = {61}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2730t D;
        public final /* synthetic */ C0643G E;
        public final /* synthetic */ long F;
        public final /* synthetic */ m G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(C2730t c2730t, C0643G c0643g, long j, m mVar, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = c2730t;
            this.E = c0643g;
            this.F = j;
            this.G = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, this.F, this.G, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    xY.a aVar = xY.a.a;
                    C2730t c2730t = this.D;
                    this.C = 1;
                    if (aVar.b(c2730t, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                this.E.r(this.D, Boxing.e(this.F), this.G);
            } catch (Throwable th) {
                if (th instanceof LocoResponseException) {
                    Boxing.a(g.a.o(th));
                } else {
                    C3093Z.g(2132019360, 1, null, 0L, 12, null);
                }
                m mVar = this.G;
                if (mVar != null) {
                    mVar.onException(th);
                }
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Fp.G$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionShortFormForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionShortFormForward$broadcastToChatRoom$1", f = "ConnectionShortFormForward.kt", l = {91}, m = "invokeSuspend")
    public static final class C0644c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2730t D;
        public final /* synthetic */ C0643G E;
        public final /* synthetic */ m F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0644c(C2730t c2730t, C0643G c0643g, m mVar, Continuation<? super C0644c> continuation) {
            super(2, continuation);
            this.D = c2730t;
            this.E = c0643g;
            this.F = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0644c(this.D, this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    xY.a aVar = xY.a.a;
                    C2730t c2730t = this.D;
                    this.C = 1;
                    if (aVar.b(c2730t, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                C0643G.s(this.E, this.D, null, this.F, 2, null);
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
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Fp.G$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionShortFormForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionShortFormForward$connectToMemoChat$1", f = "ConnectionShortFormForward.kt", l = {122}, m = "invokeSuspend")
    public static final class C0645d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2730t D;
        public final /* synthetic */ C0643G E;
        public final /* synthetic */ m F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0645d(C2730t c2730t, C0643G c0643g, m mVar, Continuation<? super C0645d> continuation) {
            super(2, continuation);
            this.D = c2730t;
            this.E = c0643g;
            this.F = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0645d(this.D, this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    xY.a aVar = xY.a.a;
                    C2730t c2730t = this.D;
                    this.C = 1;
                    if (aVar.b(c2730t, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                C0643G.s(this.E, this.D, null, this.F, 2, null);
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
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Fp.G$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionShortFormForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionShortFormForward$forward$1", f = "ConnectionShortFormForward.kt", l = {154, 155, 160}, m = "invokeSuspend")
    public static final class C0646e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ ShortFormShareInfo E;
        public final /* synthetic */ C2730t F;
        public final /* synthetic */ m G;

        /* JADX INFO: renamed from: Fp.G$e$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: ConnectionShortFormForward.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.connection.ConnectionShortFormForward$forward$1$1", f = "ConnectionShortFormForward.kt", l = {}, m = "invokeSuspend")
        public static final class C0022a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ m D;
            public final /* synthetic */ C2730t E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0022a(m mVar, C2730t c2730t, Continuation<? super C0022a> continuation) {
                super(2, continuation);
                this.D = mVar;
                this.E = c2730t;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0022a(this.D, this.E, continuation);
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
                mVar.onCompleted((com.kakao.talk.db.model.chatlog.c) null, this.E.getId(), EnumC0700e.SHORT_FORM);
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Fp.G$e$b, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: ConnectionShortFormForward.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.connection.ConnectionShortFormForward$forward$1$2", f = "ConnectionShortFormForward.kt", l = {}, m = "invokeSuspend")
        public static final class C0023b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ m D;
            public final /* synthetic */ Throwable E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0023b(m mVar, Throwable th, Continuation<? super C0023b> continuation) {
                super(2, continuation);
                this.D = mVar;
                this.E = th;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0023b(this.D, this.E, continuation);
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
        public C0646e(ShortFormShareInfo shortFormShareInfo, C2730t c2730t, m mVar, Continuation<? super C0646e> continuation) {
            super(2, continuation);
            this.E = shortFormShareInfo;
            this.F = c2730t;
            this.G = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0643G.this.new C0646e(this.E, this.F, this.G, continuation);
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
                Fp.G r8 = ry0.C0643G.this     // Catch: java.lang.Throwable -> L22
                com.kakao.talk.connection.model.ShortFormShareInfo r1 = r7.E     // Catch: java.lang.Throwable -> L22
                hp.t r6 = r7.F     // Catch: java.lang.Throwable -> L22
                r7.C = r5     // Catch: java.lang.Throwable -> L22
                java.lang.Object r8 = ry0.C0643G.q(r8, r1, r6, r7)     // Catch: java.lang.Throwable -> L22
                if (r8 != r0) goto L3a
                goto L66
            L3a:
                ry0.J0 r8 = ry0.d0.c()     // Catch: java.lang.Throwable -> L22
                Fp.G$e$a r1 = new Fp.G$e$a     // Catch: java.lang.Throwable -> L22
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
                Fp.G$e$b r4 = new Fp.G$e$b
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
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0643G.C0646e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Fp.G$f */
    /* JADX INFO: compiled from: ConnectionShortFormForward.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionShortFormForward", f = "ConnectionShortFormForward.kt", l = {171}, m = "requestForwardForShortForm")
    public static final class f extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return C0643G.this.u(null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0643G(Intent intent) throws ConnectValidationException {
        super(intent);
        Intrinsics.j(intent, "intent");
        this.chatMessageType = c.UNDEFINED;
        String stringExtra = intent.getStringExtra("EXTRA_SHORTFORM_SHARE_INFO");
        ShortFormShareInfo shortFormShareInfoA = stringExtra != null ? ShortFormShareInfo.INSTANCE.a(stringExtra) : null;
        this.shareInfo = shortFormShareInfoA;
        if (shortFormShareInfoA == null) {
            throw new ConnectValidationException(2132019379);
        }
        this.chatMessageType = c.Text;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public final void r(C2730t chatRoom, Long receiver, m listener) {
        ShortFormShareInfo shortFormShareInfo = this.shareInfo;
        if (shortFormShareInfo != null) {
            i.d(N.a(d0.b()), (CoroutineContext) null, (O) null, new C0646e(shortFormShareInfo, chatRoom, listener, null), 3, (Object) null);
        } else if (listener != null) {
            listener.onException(new RuntimeException("ShareInfo is null"));
        }
    }

    public static /* synthetic */ void s(C0643G c0643g, C2730t c2730t, Long l, m mVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            l = null;
        }
        c0643g.r(c2730t, l, mVar);
    }

    private final boolean t() {
        return this.shareInfo != null;
    }

    @Override // ry0.InterfaceC0663c
    @SuppressLint({"CheckResult"})
    public void a(m listener, long userId) {
        if (!t()) {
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
            i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new M(c2730tW0, this, userId, listener, null), 3, (Object) null);
        } else {
            r(c2730tW0, Long.valueOf(userId), listener);
        }
    }

    @Override // ry0.InterfaceC0663c
    public void b(m listener, long chatRoomId) {
        if (!t()) {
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
            i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new C0644c(c2730tD0, this, listener, null), 3, (Object) null);
        } else {
            s(this, c2730tD0, null, listener, 2, null);
        }
    }

    @Override // ry0.InterfaceC0663c
    /* JADX INFO: renamed from: c, reason: from getter */
    public JSONObject getForwardExtra() {
        return this.forwardExtra;
    }

    @Override // ry0.InterfaceC0669i
    @SuppressLint({"CheckResult"})
    public void d(m listener, String reason) {
        if (!t()) {
            if (listener != null) {
                listener.onException(new RuntimeException("don't forward because invalid data"));
            }
        } else {
            C2730t c2730tV0 = C2603J0.V0(C2603J0.INSTANCE.j(), 0L, EnumC2843a.Memo, null, 4, null);
            if (c2730tV0.v2()) {
                i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new C0645d(c2730tV0, this, listener, null), 3, (Object) null);
            } else {
                s(this, c2730tV0, null, listener, 2, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(com.kakao.talk.connection.model.ShortFormShareInfo r9, ry0.C2730t r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r11 instanceof ry0.C0643G.f
            if (r0 == 0) goto L14
            r0 = r11
            Fp.G$f r0 = (ry0.C0643G.f) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            Fp.G$f r0 = new Fp.G$f
            r0.<init>(r11)
            goto L12
        L1a:
            java.lang.Object r8 = r5.C
            java.lang.Object r11 = rx0.a.f()
            int r0 = r5.E
            r1 = 1
            if (r0 == 0) goto L39
            if (r0 != r1) goto L31
            kotlin.ResultKt.b(r8)
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r8 = r8.j()
            goto L4d
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            kotlin.ResultKt.b(r8)
            r8 = r1
            xY.a r1 = xY.a.a
            r5.E = r8
            r4 = 0
            r6 = 4
            r7 = 0
            r2 = r9
            r3 = r10
            java.lang.Object r8 = xY.a.g(r1, r2, r3, r4, r5, r6, r7)
            if (r8 != r11) goto L4d
            return r11
        L4d:
            java.lang.Throwable r8 = kotlin.Result.e(r8)
            if (r8 != 0) goto L56
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L56:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C0643G.u(com.kakao.talk.connection.model.ShortFormShareInfo, hp.t, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
