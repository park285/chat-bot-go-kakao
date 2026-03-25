package ry0;

import Es.b;
import HU.h;
import android.annotation.SuppressLint;
import android.content.Intent;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.drawer.DrawerFeature;
import com.kakao.talk.drawer.error.DrawerForwardException;
import com.kakao.talk.drawer.model.DrawerChatLogForForward;
import com.kakao.talk.drawer.model.DrawerForwardData;
import com.kakao.talk.drawer.model.share.DriveShareInfo;
import com.kakao.talk.loco.exception.LocoStatusException;
import com.kakao.talk.loco.net.exception.LocoResponseException;
import com.kakao.talk.manager.send.ChatSendingLogRequest;
import com.kakao.talk.manager.send.m;
import com.kakao.talk.manager.send.sending.ChatSendingLog;
import com.kakao.talk.net.okhttp.exception.HttpServerError;
import em.t;
import java.util.Collection;
import java.util.List;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.AbstractC0671k;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.C3093Z;
import ry0.EnumC0700e;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;
import sP.g;

/* JADX INFO: renamed from: Fp.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionDrawerForward.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\rJ#\u0010\u0012\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00162\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00162\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0019J3\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\u001f\u0010 J+\u0010!\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"LFp/p;", "LFp/H;", "LFp/i;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Lcom/kakao/talk/manager/send/m;", "listener", "", "userId", "", "a", "(Lcom/kakao/talk/manager/send/m;J)V", "chatRoomId", "b", "", "reason", "d", "(Lcom/kakao/talk/manager/send/m;Ljava/lang/String;)V", "Lhp/t;", "chatRoom", "", "mediaIds", "s", "(Lhp/t;Ljava/util/List;Lcom/kakao/talk/manager/send/m;)V", "Lcom/kakao/talk/drawer/model/share/DriveShareInfo;", "cloudShareList", "u", "contentLogId", "receiver", "q", "(Lhp/t;JLjava/lang/Long;Lcom/kakao/talk/manager/send/m;)V", "K", "(Lhp/t;Ljava/lang/Long;Lcom/kakao/talk/manager/send/m;)V", "Lcom/kakao/talk/drawer/DrawerFeature;", "J", "()Lcom/kakao/talk/drawer/DrawerFeature;", "drawerFeature", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0679p extends AbstractC0647H implements InterfaceC0669i {

    /* JADX INFO: renamed from: Fp.p$a */
    /* JADX INFO: compiled from: ConnectionDrawerForward.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LFp/p$a;", "", "", "Lcom/kakao/talk/drawer/model/DrawerForwardData;", "result", "", "b", "(Ljava/util/List;)V", "", "throwable", "a", "(Ljava/lang/Throwable;)V", "onComplete", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        void a(Throwable throwable);

        void b(List<DrawerForwardData> result);

        void onComplete();
    }

    /* JADX INFO: renamed from: Fp.p$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ConnectionDrawerForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionDrawerForward$broadcast$1", f = "ConnectionDrawerForward.kt", l = {57}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2730t E;
        public final /* synthetic */ m F;
        public final /* synthetic */ long G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(C2730t c2730t, m mVar, long j, Continuation<? super M> continuation) {
            super(2, continuation);
            this.E = c2730t;
            this.F = mVar;
            this.G = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0679p.this.new M(this.E, this.F, this.G, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    b drawerShare = C0679p.this.J().getDrawerShare();
                    C2730t c2730t = this.E;
                    this.C = 1;
                    if (drawerShare.a(c2730t, this) == objF) {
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
                } else if (!(th instanceof LocoStatusException)) {
                    C3093Z.g(2132019360, 1, null, 0L, 12, null);
                }
                m mVar = this.F;
                if (mVar != null) {
                    mVar.onException(th);
                }
            }
            C0679p.this.r(this.E, Boxing.e(this.G), this.F);
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Fp.p$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionDrawerForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionDrawerForward$broadcastToChatRoom$1", f = "ConnectionDrawerForward.kt", l = {89}, m = "invokeSuspend")
    public static final class C0680c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2730t E;
        public final /* synthetic */ m F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0680c(C2730t c2730t, m mVar, Continuation<? super C0680c> continuation) {
            super(2, continuation);
            this.E = c2730t;
            this.F = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0679p.this.new C0680c(this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    b drawerShare = C0679p.this.J().getDrawerShare();
                    C2730t c2730t = this.E;
                    this.C = 1;
                    if (drawerShare.a(c2730t, this) == objF) {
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
                } else if (!(th instanceof LocoStatusException)) {
                    C3093Z.g(2132019360, 1, null, 0L, 12, null);
                }
                m mVar = this.F;
                if (mVar != null) {
                    mVar.onException(th);
                }
            }
            AbstractC0647H.t(C0679p.this, this.E, null, this.F, 2, null);
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Fp.p$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionDrawerForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionDrawerForward$connectToMemoChat$1", f = "ConnectionDrawerForward.kt", l = {121}, m = "invokeSuspend")
    public static final class C0681d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2730t E;
        public final /* synthetic */ m F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0681d(C2730t c2730t, m mVar, Continuation<? super C0681d> continuation) {
            super(2, continuation);
            this.E = c2730t;
            this.F = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0679p.this.new C0681d(this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    b drawerShare = C0679p.this.J().getDrawerShare();
                    C2730t c2730t = this.E;
                    this.C = 1;
                    if (drawerShare.a(c2730t, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                AbstractC0647H.t(C0679p.this, this.E, null, this.F, 2, null);
            } catch (Throwable th) {
                if (th instanceof LocoResponseException) {
                    Boxing.a(g.a.o(th));
                } else if (!(th instanceof LocoStatusException)) {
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

    /* JADX INFO: renamed from: Fp.p$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionDrawerForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionDrawerForward$forward$1", f = "ConnectionDrawerForward.kt", l = {150, 154, 175}, m = "invokeSuspend")
    public static final class C0682e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ List<String> E;
        public final /* synthetic */ C2730t F;
        public final /* synthetic */ m G;

        /* JADX INFO: renamed from: Fp.p$e$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: ConnectionDrawerForward.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.connection.ConnectionDrawerForward$forward$1$1", f = "ConnectionDrawerForward.kt", l = {}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class C0030a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ List<DrawerForwardData> D;
            public final /* synthetic */ m E;
            public final /* synthetic */ C2730t F;
            public final /* synthetic */ C0679p G;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0030a(List<DrawerForwardData> list, m mVar, C2730t c2730t, C0679p c0679p, Continuation<? super C0030a> continuation) {
                super(2, continuation);
                this.D = list;
                this.E = mVar;
                this.F = c2730t;
                this.G = c0679p;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0030a(this.D, this.E, this.F, this.G, continuation);
            }

            public final Object invokeSuspend(Object obj) throws JSONException {
                String attachment;
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                DrawerForwardData drawerForwardData = (DrawerForwardData) CollectionsKt.firstOrNull(this.D);
                DrawerChatLogForForward chatLog = drawerForwardData != null ? drawerForwardData.getChatLog() : null;
                List<DrawerForwardData> list = this.D;
                boolean z = true;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (DrawerForwardData drawerForwardData2 : list) {
                        if (chatLog == null || drawerForwardData2.getChatLog().getType() != chatLog.getType()) {
                            z = false;
                            break;
                        }
                    }
                }
                if (chatLog != null) {
                    C0679p c0679p = this.G;
                    c0679p.p(chatLog.getType(), chatLog.getAttachment());
                    c0679p.H(chatLog.getType(), chatLog.getAttachment());
                }
                m mVar = this.E;
                if (mVar == null) {
                    return null;
                }
                mVar.onCompleted((c) null, this.F.getId(), z ? EnumC0700e.INSTANCE.c(chatLog != null ? Op.c.INSTANCE.b(chatLog.getType()) : null, (chatLog == null || (attachment = chatLog.getAttachment()) == null) ? null : new JSONObject(attachment)) : EnumC0700e.OTHER);
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Fp.p$e$b, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: ConnectionDrawerForward.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.connection.ConnectionDrawerForward$forward$1$2", f = "ConnectionDrawerForward.kt", l = {}, m = "invokeSuspend")
        public static final class C0031b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ m D;
            public final /* synthetic */ Throwable E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0031b(m mVar, Throwable th, Continuation<? super C0031b> continuation) {
                super(2, continuation);
                this.D = mVar;
                this.E = th;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0031b(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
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
        public C0682e(List<String> list, C2730t c2730t, m mVar, Continuation<? super C0682e> continuation) {
            super(2, continuation);
            this.E = list;
            this.F = c2730t;
            this.G = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0679p.this.new C0682e(this.E, this.F, this.G, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x0088, code lost:
        
            if (r12 != r1) goto L33;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r1 = rx0.a.f()
                int r0 = r11.C
                r2 = 3
                r3 = 2
                r4 = 1
                if (r0 == 0) goto L2c
                if (r0 == r4) goto L27
                if (r0 == r3) goto L1e
                if (r0 != r2) goto L16
                kotlin.ResultKt.b(r12)
                goto L8b
            L16:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1e:
                kotlin.ResultKt.b(r12)     // Catch: java.lang.Throwable -> L23
                r10 = r11
                goto L6d
            L23:
                r0 = move-exception
                r12 = r0
                r10 = r11
                goto L76
            L27:
                kotlin.ResultKt.b(r12)     // Catch: java.lang.Throwable -> L23
                r10 = r11
                goto L51
            L2c:
                kotlin.ResultKt.b(r12)
                Fp.p r12 = ry0.C0679p.this     // Catch: java.lang.Throwable -> L73
                com.kakao.talk.drawer.DrawerFeature r12 = ry0.C0679p.I(r12)     // Catch: java.lang.Throwable -> L73
                Es.b r5 = r12.getDrawerShare()     // Catch: java.lang.Throwable -> L73
                java.util.List<java.lang.String> r6 = r11.E     // Catch: java.lang.Throwable -> L73
                hp.t r12 = r11.F     // Catch: java.lang.Throwable -> L73
                long r7 = r12.getId()     // Catch: java.lang.Throwable -> L73
                HU.f r12 = HU.f.a     // Catch: java.lang.Throwable -> L73
                boolean r9 = r12.w2()     // Catch: java.lang.Throwable -> L73
                r11.C = r4     // Catch: java.lang.Throwable -> L73
                r10 = r11
                java.lang.Object r12 = r5.h(r6, r7, r9, r10)     // Catch: java.lang.Throwable -> L70
                if (r12 != r1) goto L51
                goto L8a
            L51:
                r5 = r12
                java.util.List r5 = (java.util.List) r5     // Catch: java.lang.Throwable -> L70
                ry0.J0 r11 = ry0.d0.c()     // Catch: java.lang.Throwable -> L70
                Fp.p$e$a r4 = new Fp.p$e$a     // Catch: java.lang.Throwable -> L70
                com.kakao.talk.manager.send.m r6 = r10.G     // Catch: java.lang.Throwable -> L70
                hp.t r7 = r10.F     // Catch: java.lang.Throwable -> L70
                Fp.p r8 = ry0.C0679p.this     // Catch: java.lang.Throwable -> L70
                r9 = 0
                r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L70
                r10.C = r3     // Catch: java.lang.Throwable -> L70
                java.lang.Object r12 = ry0.i.g(r11, r4, r10)     // Catch: java.lang.Throwable -> L70
                if (r12 != r1) goto L6d
                goto L8a
            L6d:
                kotlin.Unit r12 = (kotlin.Unit) r12     // Catch: java.lang.Throwable -> L70
                goto L8d
            L70:
                r0 = move-exception
            L71:
                r12 = r0
                goto L76
            L73:
                r0 = move-exception
                r10 = r11
                goto L71
            L76:
                ry0.J0 r11 = ry0.d0.c()
                Fp.p$e$b r0 = new Fp.p$e$b
                com.kakao.talk.manager.send.m r3 = r10.G
                r4 = 0
                r0.<init>(r3, r12, r4)
                r10.C = r2
                java.lang.Object r12 = ry0.i.g(r11, r0, r10)
                if (r12 != r1) goto L8b
            L8a:
                return r1
            L8b:
                kotlin.Unit r12 = (kotlin.Unit) r12
            L8d:
                kotlin.Unit r11 = kotlin.Unit.a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0679p.C0682e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Fp.p$f, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionDrawerForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionDrawerForward$forward$2", f = "ConnectionDrawerForward.kt", l = {263, 272}, m = "invokeSuspend")
    public static final class C0683f extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2730t E;
        public final /* synthetic */ long F;
        public final /* synthetic */ m G;

        /* JADX INFO: renamed from: Fp.p$f$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: ConnectionDrawerForward.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.connection.ConnectionDrawerForward$forward$2$1", f = "ConnectionDrawerForward.kt", l = {}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class C0032a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ List<DrawerForwardData> D;
            public final /* synthetic */ m E;
            public final /* synthetic */ C2730t F;
            public final /* synthetic */ C0679p G;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0032a(List<DrawerForwardData> list, m mVar, C2730t c2730t, C0679p c0679p, Continuation<? super C0032a> continuation) {
                super(2, continuation);
                this.D = list;
                this.E = mVar;
                this.F = c2730t;
                this.G = c0679p;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0032a(this.D, this.E, this.F, this.G, continuation);
            }

            public final Object invokeSuspend(Object obj) throws JSONException {
                String attachment;
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                DrawerForwardData drawerForwardData = (DrawerForwardData) CollectionsKt.firstOrNull(this.D);
                DrawerChatLogForForward chatLog = drawerForwardData != null ? drawerForwardData.getChatLog() : null;
                List<DrawerForwardData> list = this.D;
                boolean z = true;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (DrawerForwardData drawerForwardData2 : list) {
                        if (chatLog == null || drawerForwardData2.getChatLog().getType() != chatLog.getType()) {
                            z = false;
                            break;
                        }
                    }
                }
                if (chatLog != null) {
                    C0679p c0679p = this.G;
                    c0679p.p(chatLog.getType(), chatLog.getAttachment());
                    c0679p.H(chatLog.getType(), chatLog.getAttachment());
                }
                m mVar = this.E;
                if (mVar == null) {
                    return null;
                }
                mVar.onCompleted((c) null, this.F.getId(), z ? EnumC0700e.INSTANCE.c(chatLog != null ? Op.c.INSTANCE.b(chatLog.getType()) : null, (chatLog == null || (attachment = chatLog.getAttachment()) == null) ? null : new JSONObject(attachment)) : EnumC0700e.OTHER);
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0683f(C2730t c2730t, long j, m mVar, Continuation<? super C0683f> continuation) {
            super(2, continuation);
            this.E = c2730t;
            this.F = j;
            this.G = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0679p.this.new C0683f(this.E, this.F, this.G, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0075, code lost:
        
            if (r15 == r0) goto L22;
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r14.C
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L25
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                kotlin.ResultKt.b(r15)     // Catch: java.lang.Throwable -> L13
                r13 = r14
                goto L78
            L13:
                r0 = move-exception
                r15 = r0
                r13 = r14
                goto L81
            L18:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L20:
                kotlin.ResultKt.b(r15)     // Catch: java.lang.Throwable -> L13
                r13 = r14
                goto L5c
            L25:
                kotlin.ResultKt.b(r15)
                Fp.p r15 = ry0.C0679p.this     // Catch: java.lang.Throwable -> L7e
                com.kakao.talk.drawer.DrawerFeature r15 = ry0.C0679p.I(r15)     // Catch: java.lang.Throwable -> L7e
                Es.b r4 = r15.getDrawerShare()     // Catch: java.lang.Throwable -> L7e
                hp.t r15 = r14.E     // Catch: java.lang.Throwable -> L7e
                long r5 = r15.getId()     // Catch: java.lang.Throwable -> L7e
                long r7 = r14.F     // Catch: java.lang.Throwable -> L7e
                Fp.p r15 = ry0.C0679p.this     // Catch: java.lang.Throwable -> L7e
                java.util.List r9 = r15.A()     // Catch: java.lang.Throwable -> L7e
                Fp.p r15 = ry0.C0679p.this     // Catch: java.lang.Throwable -> L7e
                java.lang.String r10 = r15.getMessage()     // Catch: java.lang.Throwable -> L7e
                Fp.p r15 = ry0.C0679p.this     // Catch: java.lang.Throwable -> L7e
                boolean r11 = r15.getMarkdown()     // Catch: java.lang.Throwable -> L7e
                Fp.p r15 = ry0.C0679p.this     // Catch: java.lang.Throwable -> L7e
                java.util.List r12 = r15.z()     // Catch: java.lang.Throwable -> L7e
                r14.C = r3     // Catch: java.lang.Throwable -> L7e
                r13 = r14
                java.lang.Object r15 = r4.c(r5, r7, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L7b
                if (r15 != r0) goto L5c
                goto L77
            L5c:
                r4 = r15
                java.util.List r4 = (java.util.List) r4     // Catch: java.lang.Throwable -> L7b
                ry0.J0 r14 = ry0.d0.c()     // Catch: java.lang.Throwable -> L7b
                Fp.p$f$a r3 = new Fp.p$f$a     // Catch: java.lang.Throwable -> L7b
                com.kakao.talk.manager.send.m r5 = r13.G     // Catch: java.lang.Throwable -> L7b
                hp.t r6 = r13.E     // Catch: java.lang.Throwable -> L7b
                Fp.p r7 = ry0.C0679p.this     // Catch: java.lang.Throwable -> L7b
                r8 = 0
                r3.<init>(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L7b
                r13.C = r2     // Catch: java.lang.Throwable -> L7b
                java.lang.Object r15 = ry0.i.g(r14, r3, r13)     // Catch: java.lang.Throwable -> L7b
                if (r15 != r0) goto L78
            L77:
                return r0
            L78:
                kotlin.Unit r15 = (kotlin.Unit) r15     // Catch: java.lang.Throwable -> L7b
                goto L88
            L7b:
                r0 = move-exception
            L7c:
                r15 = r0
                goto L81
            L7e:
                r0 = move-exception
                r13 = r14
                goto L7c
            L81:
                com.kakao.talk.manager.send.m r14 = r13.G
                if (r14 == 0) goto L88
                r14.onException(r15)
            L88:
                kotlin.Unit r14 = kotlin.Unit.a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0679p.C0683f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Fp.p$g, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionDrawerForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionDrawerForward$forwardForCloud$2", f = "ConnectionDrawerForward.kt", l = {192}, m = "invokeSuspend")
    public static final class C0684g extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ List<DriveShareInfo> E;
        public final /* synthetic */ C2730t F;
        public final /* synthetic */ m G;

        /* JADX INFO: renamed from: Fp.p$g$a */
        /* JADX INFO: compiled from: ConnectionDrawerForward.kt */
        @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Fp/p$g$a", "LFp/p$a;", "", "Lcom/kakao/talk/drawer/model/DrawerForwardData;", "result", "", "b", "(Ljava/util/List;)V", "", "throwable", "a", "(Ljava/lang/Throwable;)V", "onComplete", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements a {
            public final /* synthetic */ m a;
            public final /* synthetic */ C2730t b;
            public final /* synthetic */ C0679p c;
            public final /* synthetic */ List<DriveShareInfo> d;

            /* JADX INFO: renamed from: Fp.p$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ConnectionDrawerForward.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class C0033a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[Au.c.values().length];
                    try {
                        iArr[Au.c.IMAGE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Au.c.VIDEO.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Au.c.FILE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    a = iArr;
                }
            }

            public a(m mVar, C2730t c2730t, C0679p c0679p, List<DriveShareInfo> list) {
                this.a = mVar;
                this.b = c2730t;
                this.c = c0679p;
                this.d = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r2v2, types: [com.kakao.talk.drawer.error.DrawerForwardException] */
            @Override // ry0.C0679p.a
            public void a(Throwable throwable) {
                Intrinsics.j((Object) throwable, "throwable");
                HttpServerError httpServerError = throwable instanceof HttpServerError ? (HttpServerError) throwable : null;
                if (httpServerError != null) {
                    throwable = new DrawerForwardException(httpServerError);
                }
                m mVar = this.a;
                if (mVar != null) {
                    mVar.onException((Throwable) throwable);
                }
            }

            @Override // ry0.C0679p.a
            public void b(List<DrawerForwardData> result) throws JSONException {
                String attachment;
                Intrinsics.j(result, "result");
                DrawerForwardData drawerForwardData = (DrawerForwardData) CollectionsKt.firstOrNull(result);
                DrawerChatLogForForward chatLog = drawerForwardData != null ? drawerForwardData.getChatLog() : null;
                List<DrawerForwardData> list = result;
                boolean z = true;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (DrawerForwardData drawerForwardData2 : list) {
                        if (chatLog == null || drawerForwardData2.getChatLog().getType() != chatLog.getType()) {
                            z = false;
                            break;
                        }
                    }
                }
                if (chatLog != null) {
                    C0679p c0679p = this.c;
                    c0679p.p(chatLog.getType(), chatLog.getAttachment());
                    c0679p.H(chatLog.getType(), chatLog.getAttachment());
                }
                m mVar = this.a;
                if (mVar != null) {
                    mVar.onCompleted((c) null, this.b.getId(), z ? EnumC0700e.INSTANCE.c(chatLog != null ? Op.c.INSTANCE.b(chatLog.getType()) : null, (chatLog == null || (attachment = chatLog.getAttachment()) == null) ? null : new JSONObject(attachment)) : EnumC0700e.OTHER);
                }
            }

            @Override // ry0.C0679p.a
            public void onComplete() {
                DriveShareInfo driveShareInfo = (DriveShareInfo) CollectionsKt.firstOrNull(this.d);
                Au.c contentType = driveShareInfo != null ? driveShareInfo.getContentType() : null;
                int i = contentType == null ? -1 : C0033a.a[contentType.ordinal()];
                EnumC0700e enumC0700e = i != 1 ? i != 2 ? i != 3 ? EnumC0700e.OTHER : EnumC0700e.FILE : EnumC0700e.VIDEO : EnumC0700e.PHOTO;
                m mVar = this.a;
                if (mVar != null) {
                    mVar.onCompleted((c) null, this.b.getId(), enumC0700e);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0684g(List<DriveShareInfo> list, C2730t c2730t, m mVar, Continuation<? super C0684g> continuation) {
            super(2, continuation);
            this.E = list;
            this.F = c2730t;
            this.G = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0679p.this.new C0684g(this.E, this.F, this.G, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                Es.c driveShare = C0679p.this.J().getDriveShare();
                List<DriveShareInfo> list = this.E;
                long id = this.F.getId();
                String value = this.F.y1().getValue();
                a aVar = new a(this.G, this.F, C0679p.this, this.E);
                this.C = 1;
                if (driveShare.a(list, id, value, aVar, this) == objF) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0679p(Intent intent) {
        super(intent);
        Intrinsics.j(intent, "intent");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DrawerFeature J() {
        return t.a().i();
    }

    public final void K(C2730t chatRoom, Long receiver, m listener) {
        String string;
        if (getType() == AbstractC0671k.b.File) {
            JSONObject attachmentCache = getAttachmentCache();
            if (attachmentCache == null || (string = attachmentCache.getString("name")) == null) {
                string = "";
            }
            G(string);
        }
        ChatSendingLogRequest.f.u(chatRoom, new ChatSendingLog.b(chatRoom.getId(), getChatMessageType(), 0, (Long) null, false, 28, (DefaultConstructorMarker) null).d(k()).j(getMessage()).c(getAttachmentCache()).f(getForwardExtra()).k(C0679p.class).b(), ChatSendingLogRequest.c.Connect, listener, true);
    }

    @Override // ry0.InterfaceC0663c
    @SuppressLint({"CheckResult"})
    public void a(m listener, long userId) {
        if (!E()) {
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
            i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new M(c2730tW0, listener, userId, null), 3, (Object) null);
        } else {
            r(c2730tW0, Long.valueOf(userId), listener);
        }
    }

    @Override // ry0.InterfaceC0663c
    public void b(m listener, long chatRoomId) {
        if (!E()) {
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
            i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new C0680c(c2730tD0, listener, null), 3, (Object) null);
        } else {
            AbstractC0647H.t(this, c2730tD0, null, listener, 2, null);
        }
    }

    @Override // ry0.InterfaceC0669i
    @SuppressLint({"CheckResult"})
    public void d(m listener, String reason) {
        if (!E()) {
            if (listener != null) {
                listener.onException(new RuntimeException("don't forward because invalid data"));
            }
        } else {
            C2730t c2730tV0 = C2603J0.V0(C2603J0.INSTANCE.j(), 0L, EnumC2843a.Memo, null, 4, null);
            if (c2730tV0.v2()) {
                i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new C0681d(c2730tV0, listener, null), 3, (Object) null);
            } else {
                AbstractC0647H.t(this, c2730tV0, null, listener, 2, null);
            }
        }
    }

    @Override // ry0.AbstractC0647H
    @SuppressLint({"CheckResult"})
    public void q(C2730t chatRoom, long contentLogId, Long receiver, m listener) {
        Intrinsics.j(chatRoom, "chatRoom");
        if (getAttachmentCache() != null) {
            K(chatRoom, receiver, listener);
        } else {
            i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new C0683f(chatRoom, contentLogId, listener, null), 3, (Object) null);
        }
    }

    @Override // ry0.AbstractC0647H
    @SuppressLint({"CheckResult"})
    public void s(C2730t chatRoom, List<String> mediaIds, m listener) {
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(mediaIds, "mediaIds");
        if (getAttachmentCache() != null) {
            K(chatRoom, null, listener);
        } else {
            i.d(N.a(d0.b()), (CoroutineContext) null, (O) null, new C0682e(mediaIds, chatRoom, listener, null), 3, (Object) null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    @Override // ry0.AbstractC0647H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void u(ry0.C2730t r9, java.util.List<com.kakao.talk.drawer.model.share.DriveShareInfo> r10, com.kakao.talk.manager.send.m r11) {
        /*
            r8 = this;
            java.lang.String r0 = "chatRoom"
            kotlin.jvm.internal.Intrinsics.j(r9, r0)
            java.lang.String r0 = "cloudShareList"
            kotlin.jvm.internal.Intrinsics.j(r10, r0)
            r0 = r10
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L1b
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L1b
            goto L32
        L1b:
            java.util.Iterator r0 = r0.iterator()
        L1f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L32
            java.lang.Object r1 = r0.next()
            com.kakao.talk.drawer.model.share.DriveShareInfo r1 = (com.kakao.talk.drawer.model.share.DriveShareInfo) r1
            boolean r1 = r1.getSendOriginalFile()
            if (r1 == 0) goto L1f
            goto L3d
        L32:
            org.json.JSONObject r0 = r8.getAttachmentCache()
            if (r0 == 0) goto L3d
            r10 = 0
            r8.K(r9, r10, r11)
            return
        L3d:
            ry0.K r0 = ry0.d0.b()
            ry0.M r1 = ry0.N.a(r0)
            Fp.p$g r2 = new Fp.p$g
            r7 = 0
            r3 = r8
            r5 = r9
            r4 = r10
            r6 = r11
            r2.<init>(r4, r5, r6, r7)
            r5 = 3
            r6 = 0
            r4 = r2
            r2 = 0
            r3 = 0
            ry0.i.d(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C0679p.u(hp.t, java.util.List, com.kakao.talk.manager.send.m):void");
    }
}
