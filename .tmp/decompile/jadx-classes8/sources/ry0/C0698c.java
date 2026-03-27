package ry0;

import Sz0.t;
import com.kakao.talk.core.exception.NonCrashLogException;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.manager.ShareManager;
import com.kakao.talk.manager.send.ChatSendingLogRequest;
import com.kakao.talk.manager.send.m;
import com.kakao.talk.manager.send.sending.ChatSendingLog;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C1560c;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.InterfaceC0663c;
import ry0.InterfaceC0696a;
import ry0.InterfaceC0697b;
import ry0.InterfaceC1569i;
import ry0.K;
import ry0.d0;
import ry0.i;
import ry0.n;
import ry0.p;

/* JADX INFO: renamed from: Gp.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SendBroadcastUseCase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JJ\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0086B¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001b\u001a\u0004\u0018\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"LGp/c;", "", "Lry0/K;", "ioDispatcher", "<init>", "(Lry0/K;)V", "LFp/c;", "connection", "", "LGp/a;", "targetIds", "", "message", "Lkotlin/Function1;", "LGp/e;", "", "onCompleteEachChatLog", "LGp/b;", "g", "(LFp/c;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetId", "Lcom/kakao/talk/manager/send/m;", "listener", "e", "(LFp/c;LGp/a;Lcom/kakao/talk/manager/send/m;)V", "", "index", "f", "(Ljava/util/List;I)LGp/a;", "selectedSize", "", "i", "(I)Z", "", "chatRoomId", "j", "(JLjava/lang/String;)V", "a", "Lry0/K;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0698c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final K ioDispatcher;

    /* JADX INFO: renamed from: Gp.c$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: SendBroadcastUseCase.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "LGp/b;", "<anonymous>", "(Lry0/M;)LGp/b;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.domain.SendBroadcastUseCase$invoke$2", f = "SendBroadcastUseCase.kt", l = {343}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super InterfaceC0697b>, Object> {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public Object G;
        public int H;
        public final /* synthetic */ List<InterfaceC0696a> J;
        public final /* synthetic */ InterfaceC0663c K;
        public final /* synthetic */ Function1<EnumC0700e, Unit> L;
        public final /* synthetic */ String M;

        /* JADX INFO: renamed from: Gp.c$a$a */
        /* JADX INFO: compiled from: SendBroadcastUseCase.kt */
        @Metadata(d1 = {"\u0000I\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0018¨\u0006\""}, d2 = {"Gp/c$a$a", "Lcom/kakao/talk/manager/send/m;", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "chatRoomId", "LGp/e;", "sharedChatType", "", "onCompleted", "(Lcom/kakao/talk/db/model/chatlog/c;JLGp/e;)V", "", "status", "", "message", "onFailed", "(ILjava/lang/String;)V", "", "e", "onException", "(Ljava/lang/Throwable;)V", "a", "()V", "", "Ljava/util/Set;", "additionalMessageSentSet", "Ljava/util/concurrent/atomic/AtomicInteger;", "b", "Ljava/util/concurrent/atomic/AtomicInteger;", "failureCount", "c", "sharedChatTypes", "d", "sharedChatRoomIds", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements m {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final Set<Long> additionalMessageSentSet = new LinkedHashSet();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final AtomicInteger failureCount = new AtomicInteger();

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public Set<EnumC0700e> sharedChatTypes = new LinkedHashSet();

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public final Set<Long> sharedChatRoomIds = new LinkedHashSet();
            public final /* synthetic */ n<InterfaceC0697b> e;
            public final /* synthetic */ InterfaceC0663c f;
            public final /* synthetic */ AtomicInteger g;
            public final /* synthetic */ List<InterfaceC0696a> h;
            public final /* synthetic */ C0698c i;
            public final /* synthetic */ Function1<EnumC0700e, Unit> j;
            public final /* synthetic */ String k;

            /* JADX WARN: Multi-variable type inference failed */
            public a(n<? super InterfaceC0697b> nVar, InterfaceC0663c interfaceC0663c, AtomicInteger atomicInteger, List<? extends InterfaceC0696a> list, C0698c c0698c, Function1<? super EnumC0700e, Unit> function1, String str) {
                this.e = nVar;
                this.f = interfaceC0663c;
                this.g = atomicInteger;
                this.h = list;
                this.i = c0698c;
                this.j = function1;
                this.k = str;
            }

            /* JADX WARN: Removed duplicated region for block: B:42:0x009b  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void a() {
                /*
                    Method dump skipped, instruction units count: 273
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C0698c.M.a.a():void");
            }

            public void onCompleted(c chatLog, long chatRoomId, EnumC0700e sharedChatType) {
                Intrinsics.j(sharedChatType, "sharedChatType");
                Function1<EnumC0700e, Unit> function1 = this.j;
                if (function1 != null) {
                    function1.invoke(sharedChatType);
                }
                if (chatLog != null) {
                    chatRoomId = chatLog.getChatRoomId();
                }
                if (t.u(this.k) && !this.additionalMessageSentSet.contains(Long.valueOf(chatRoomId))) {
                    this.i.j(chatRoomId, this.k);
                    this.additionalMessageSentSet.add(Long.valueOf(chatRoomId));
                }
                this.sharedChatTypes.add(sharedChatType);
                this.sharedChatRoomIds.add(Long.valueOf(chatRoomId));
                a();
            }

            public void onException(Throwable e) {
                Intrinsics.j(e, "e");
                this.failureCount.incrementAndGet();
                a();
            }

            public void onFailed(int status, String message) {
                this.failureCount.incrementAndGet();
                a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public M(List<? extends InterfaceC0696a> list, InterfaceC0663c interfaceC0663c, Function1<? super EnumC0700e, Unit> function1, String str, Continuation<? super M> continuation) {
            super(2, continuation);
            this.J = list;
            this.K = interfaceC0663c;
            this.L = function1;
            this.M = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0698c.this.new M(this.J, this.K, this.L, this.M, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.H;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            C0698c c0698c = C0698c.this;
            List<InterfaceC0696a> list = this.J;
            InterfaceC0663c interfaceC0663c = this.K;
            Function1<EnumC0700e, Unit> function1 = this.L;
            String str = this.M;
            this.C = c0698c;
            this.D = list;
            this.E = interfaceC0663c;
            this.F = function1;
            this.G = str;
            this.H = 1;
            p pVar = new p(IntrinsicsKt__IntrinsicsJvmKt.c(this), 1);
            pVar.A();
            if (c0698c.i(list.size())) {
                AtomicInteger atomicInteger = new AtomicInteger();
                a aVar = new a(pVar, interfaceC0663c, atomicInteger, list, c0698c, function1, str);
                InterfaceC0696a interfaceC0696aF = c0698c.f(list, atomicInteger.get());
                if (interfaceC0696aF != null) {
                    c0698c.e(interfaceC0663c, interfaceC0696aF, aVar);
                }
            } else {
                Result.Companion companion = Result.D;
                pVar.resumeWith(Result.b(InterfaceC0697b.a.a));
            }
            Object objT = pVar.t();
            if (objT == rx0.a.f()) {
                DebugProbesKt.c(this);
            }
            return objT == objF ? objF : objT;
        }

        public final Object invoke(ry0.M m, Continuation<? super InterfaceC0697b> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0698c() {
        K k = null;
        this(k, 1, k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object h(C0698c c0698c, InterfaceC0663c interfaceC0663c, List list, String str, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        return c0698c.g(interfaceC0663c, list, str, function1, continuation);
    }

    public final void e(InterfaceC0663c connection, InterfaceC0696a targetId, m listener) {
        try {
            if (targetId instanceof InterfaceC0696a.UserId) {
                connection.a(listener, ((InterfaceC0696a.UserId) targetId).getId());
            } else {
                if (!(targetId instanceof InterfaceC0696a.ChatRoomId)) {
                    throw new NoWhenBranchMatchedException();
                }
                connection.b(listener, ((InterfaceC0696a.ChatRoomId) targetId).getId());
            }
        } catch (Throwable th) {
            listener.onException(th);
            InterfaceC1569i.a.a(C1560c.a, new NonCrashLogException(th), null, 2, null);
        }
    }

    public final InterfaceC0696a f(List<? extends InterfaceC0696a> targetIds, int index) {
        if (index < targetIds.size()) {
            return targetIds.get(index);
        }
        return null;
    }

    public final Object g(InterfaceC0663c interfaceC0663c, List<? extends InterfaceC0696a> list, String str, Function1<? super EnumC0700e, Unit> function1, Continuation<? super InterfaceC0697b> continuation) {
        return i.g(this.ioDispatcher, new M(list, interfaceC0663c, function1, str, null), continuation);
    }

    public final boolean i(int selectedSize) {
        return selectedSize <= 10;
    }

    public final void j(long chatRoomId, String message) {
        ChatSendingLog.b bVar = new ChatSendingLog.b(chatRoomId, Op.c.Text, 0, (Long) null, false, 28, (DefaultConstructorMarker) null);
        bVar.j(message);
        bVar.l(ShareManager.class, "FM");
        C2730t c2730tL0 = C2603J0.INSTANCE.j().l0(chatRoomId);
        if (c2730tL0 != null) {
            ChatSendingLogRequest.f.u(c2730tL0, bVar.b(), (ChatSendingLogRequest.c) null, new b(), false);
        }
    }

    public C0698c(K k) {
        Intrinsics.j(k, "ioDispatcher");
        this.ioDispatcher = k;
    }

    public /* synthetic */ C0698c(K k, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? d0.b() : k);
    }

    /* JADX INFO: renamed from: Gp.c$b */
    /* JADX INFO: compiled from: SendBroadcastUseCase.kt */
    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Gp/c$b", "Lcom/kakao/talk/manager/send/m;", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "chatRoomId", "LGp/e;", "sharedChatType", "", "onCompleted", "(Lcom/kakao/talk/db/model/chatlog/c;JLGp/e;)V", "", "e", "onException", "(Ljava/lang/Throwable;)V", "", "status", "", "message", "onFailed", "(ILjava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements m {
        public void onCompleted(c chatLog, long chatRoomId, EnumC0700e sharedChatType) {
            Intrinsics.j(sharedChatType, "sharedChatType");
        }

        public void onException(Throwable e) {
            Intrinsics.j(e, "e");
        }

        public void onFailed(int status, String message) {
        }
    }
}
