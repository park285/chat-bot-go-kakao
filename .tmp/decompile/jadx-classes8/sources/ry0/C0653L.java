package ry0;

import Es.d;
import HU.h;
import android.annotation.SuppressLint;
import android.content.Intent;
import com.kakao.talk.chat.spoiler.Spoiler;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.drawer.DrawerFeature;
import com.kakao.talk.drawer.warehouse.repository.api.data.ChatLogForShare;
import com.kakao.talk.drawer.warehouse.repository.api.data.Message;
import com.kakao.talk.loco.exception.LocoStatusException;
import com.kakao.talk.loco.net.exception.LocoResponseException;
import com.kakao.talk.manager.send.ChatSendingLogRequest;
import com.kakao.talk.manager.send.m;
import com.kakao.talk.manager.send.sending.ChatSendingLog;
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
import org.json.JSONObject;
import rx0.a;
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

/* JADX INFO: renamed from: Fp.L, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionWarehouseForward.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ#\u0010\u0011\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"LFp/L;", "LFp/H;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Lcom/kakao/talk/manager/send/m;", "listener", "", "userId", "", "a", "(Lcom/kakao/talk/manager/send/m;J)V", "chatRoomId", "b", "", "reason", "d", "(Lcom/kakao/talk/manager/send/m;Ljava/lang/String;)V", "Lhp/t;", "chatRoom", "", "mediaIds", "s", "(Lhp/t;Ljava/util/List;Lcom/kakao/talk/manager/send/m;)V", "targetChatRoom", "contentLogId", "receiver", "q", "(Lhp/t;JLjava/lang/Long;Lcom/kakao/talk/manager/send/m;)V", "o", "J", "originChatId", "Lcom/kakao/talk/drawer/DrawerFeature;", "K", "()Lcom/kakao/talk/drawer/DrawerFeature;", "drawerFeature", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0653L extends AbstractC0647H {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public long originChatId;

    /* JADX INFO: renamed from: Fp.L$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ConnectionWarehouseForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionWarehouseForward$broadcast$1", f = "ConnectionWarehouseForward.kt", l = {56}, m = "invokeSuspend")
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
            return C0653L.this.new M(this.E, this.F, this.G, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    d warehouseShare = C0653L.this.K().getWarehouseShare();
                    C2730t c2730t = this.E;
                    this.C = 1;
                    if (warehouseShare.a(c2730t, this) == objF) {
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
            C0653L.this.r(this.E, Boxing.e(this.G), this.F);
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Fp.L$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionWarehouseForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionWarehouseForward$broadcastToChatRoom$1", f = "ConnectionWarehouseForward.kt", l = {87}, m = "invokeSuspend")
    public static final class C0654b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2730t E;
        public final /* synthetic */ m F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0654b(C2730t c2730t, m mVar, Continuation<? super C0654b> continuation) {
            super(2, continuation);
            this.E = c2730t;
            this.F = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0653L.this.new C0654b(this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    d warehouseShare = C0653L.this.K().getWarehouseShare();
                    C2730t c2730t = this.E;
                    this.C = 1;
                    if (warehouseShare.a(c2730t, this) == objF) {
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
            AbstractC0647H.t(C0653L.this, this.E, null, this.F, 2, null);
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Fp.L$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionWarehouseForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionWarehouseForward$connectToMemoChat$1", f = "ConnectionWarehouseForward.kt", l = {120}, m = "invokeSuspend")
    public static final class C0655c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2730t E;
        public final /* synthetic */ m F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0655c(C2730t c2730t, m mVar, Continuation<? super C0655c> continuation) {
            super(2, continuation);
            this.E = c2730t;
            this.F = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0653L.this.new C0655c(this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    d warehouseShare = C0653L.this.K().getWarehouseShare();
                    C2730t c2730t = this.E;
                    this.C = 1;
                    if (warehouseShare.a(c2730t, this) == objF) {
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
            AbstractC0647H.t(C0653L.this, this.E, null, this.F, 2, null);
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Fp.L$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionWarehouseForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionWarehouseForward$forward$1", f = "ConnectionWarehouseForward.kt", l = {166}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C0656d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2730t E;
        public final /* synthetic */ List<String> F;
        public final /* synthetic */ m G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0656d(C2730t c2730t, List<String> list, m mVar, Continuation<? super C0656d> continuation) {
            super(2, continuation);
            this.E = c2730t;
            this.F = list;
            this.G = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0653L.this.new C0656d(this.E, this.F, this.G, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:60:0x00e7  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 237
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0653L.C0656d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Fp.L$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionWarehouseForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionWarehouseForward$forward$2", f = "ConnectionWarehouseForward.kt", l = {221}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C0657e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2730t E;
        public final /* synthetic */ long F;
        public final /* synthetic */ m G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0657e(C2730t c2730t, long j, m mVar, Continuation<? super C0657e> continuation) {
            super(2, continuation);
            this.E = c2730t;
            this.F = j;
            this.G = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0653L.this.new C0657e(this.E, this.F, this.G, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objC;
            String attachment;
            Object objF = a.f();
            int i = this.C;
            boolean z = true;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    d warehouseShare = C0653L.this.K().getWarehouseShare();
                    long j = C0653L.this.originChatId;
                    long id = this.E.getId();
                    long j2 = this.F;
                    List<String> listA = C0653L.this.A();
                    String message = C0653L.this.getMessage();
                    boolean markdown = C0653L.this.getMarkdown();
                    List<Spoiler> listZ = C0653L.this.z();
                    this.C = 1;
                    objC = warehouseShare.c(j, id, j2, listA, message, markdown, listZ, this);
                    if (objC == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                    objC = obj;
                }
                List list = (List) objC;
                Message message2 = (Message) CollectionsKt.firstOrNull(list);
                ChatLogForShare chatLog = message2 != null ? message2.getChatLog() : null;
                List<Message> list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (Message message3 : list2) {
                        if (chatLog == null || message3.getChatLog().getType() != chatLog.getType()) {
                            z = false;
                            break;
                        }
                    }
                }
                if (chatLog != null) {
                    C0653L c0653l = C0653L.this;
                    c0653l.H(chatLog.getType(), chatLog.getAttachment());
                    c0653l.p(chatLog.getType(), chatLog.getAttachment());
                }
                m mVar = this.G;
                if (mVar != null) {
                    mVar.onCompleted((c) null, this.E.getId(), z ? EnumC0700e.INSTANCE.c(chatLog != null ? Op.c.INSTANCE.b(chatLog.getType()) : null, (chatLog == null || (attachment = chatLog.getAttachment()) == null) ? null : new JSONObject(attachment)) : EnumC0700e.OTHER);
                }
            } catch (Exception e) {
                m mVar2 = this.G;
                if (mVar2 != null) {
                    mVar2.onException(e);
                }
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0653L(Intent intent) {
        super(intent);
        Intrinsics.j(intent, "intent");
        this.originChatId = -1L;
        JSONObject forwardExtra = getForwardExtra();
        this.originChatId = forwardExtra != null ? forwardExtra.optLong("chatId", -1L) : -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DrawerFeature K() {
        return t.a().i();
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
            i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new C0654b(c2730tD0, listener, null), 3, (Object) null);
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
                i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new C0655c(c2730tV0, listener, null), 3, (Object) null);
            } else {
                AbstractC0647H.t(this, c2730tV0, null, listener, 2, null);
            }
        }
    }

    @Override // ry0.AbstractC0647H
    public void q(C2730t targetChatRoom, long contentLogId, Long receiver, m listener) {
        String string;
        Intrinsics.j(targetChatRoom, "targetChatRoom");
        if (getAttachmentCache() == null) {
            i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new C0657e(targetChatRoom, contentLogId, listener, null), 3, (Object) null);
            return;
        }
        if (getType() == AbstractC0671k.b.File) {
            JSONObject attachmentCache = getAttachmentCache();
            if (attachmentCache == null || (string = attachmentCache.getString("name")) == null) {
                string = "";
            }
            G(string);
        }
        ChatSendingLogRequest.f.u(targetChatRoom, new ChatSendingLog.b(targetChatRoom.getId(), getChatMessageType(), 0, (Long) null, false, 28, (DefaultConstructorMarker) null).d(k()).j(getMessage()).c(getAttachmentCache()).f(getForwardExtra()).k(C0653L.class).b(), ChatSendingLogRequest.c.Connect, listener, true);
    }

    @Override // ry0.AbstractC0647H
    @SuppressLint({"CheckResult"})
    public void s(C2730t chatRoom, List<String> mediaIds, m listener) {
        String string;
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(mediaIds, "mediaIds");
        if (getAttachmentCache() == null) {
            i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new C0656d(chatRoom, mediaIds, listener, null), 3, (Object) null);
            return;
        }
        if (getType() == AbstractC0671k.b.File) {
            JSONObject attachmentCache = getAttachmentCache();
            if (attachmentCache == null || (string = attachmentCache.getString("name")) == null) {
                string = "";
            }
            G(string);
        }
        ChatSendingLogRequest.f.u(chatRoom, new ChatSendingLog.b(chatRoom.getId(), getChatMessageType(), 0, (Long) null, false, 28, (DefaultConstructorMarker) null).d(k()).j(getMessage()).c(getAttachmentCache()).f(getForwardExtra()).k(C0653L.class).b(), ChatSendingLogRequest.c.Connect, listener, true);
    }
}
