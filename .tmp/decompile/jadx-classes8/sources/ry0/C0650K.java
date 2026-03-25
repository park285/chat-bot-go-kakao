package ry0;

import HU.h;
import an.C1587i;
import android.content.Intent;
import com.kakao.talk.bubble.universal.validator.UniversalPublicData;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.manager.ShareManager;
import com.kakao.talk.manager.send.m;
import iq.EnumC2825b;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import rx0.a;
import ry0.C2603J0;
import ry0.C2635Z;
import ry0.C2730t;
import ry0.EnumC0700e;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;
import sn.b;

/* JADX INFO: renamed from: Fp.K, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionUniversalForward.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u0004\u0018\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u0004\u0018\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001fR$\u0010*\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, d2 = {"LFp/K;", "LFp/k;", "LFp/i;", "LFp/c;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Lhp/t;", "chatRoom", "Lcom/kakao/talk/manager/send/m;", "listener", "", "u", "(Lhp/t;Lcom/kakao/talk/manager/send/m;)V", "", "receiver", "a", "(Lcom/kakao/talk/manager/send/m;J)V", "chatRoomId", "b", "t", "(Lhp/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "reason", "d", "(Lcom/kakao/talk/manager/send/m;Ljava/lang/String;)V", "logId", "w", "(Lhp/t;Ljava/lang/Long;)V", "e", "Ljava/lang/String;", "attachmentJsonString", "f", "message", "Lorg/json/JSONObject;", "g", "Lorg/json/JSONObject;", "c", "()Lorg/json/JSONObject;", "setForwardExtra", "(Lorg/json/JSONObject;)V", "forwardExtra", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0650K extends AbstractC0671k implements InterfaceC0669i, InterfaceC0663c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String attachmentJsonString;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String message;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public JSONObject forwardExtra;

    /* JADX INFO: renamed from: Fp.K$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ConnectionUniversalForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionUniversalMessage$broadcast$1", f = "ConnectionUniversalForward.kt", l = {39}, m = "invokeSuspend")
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
            return C0650K.this.new M(this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    C0650K c0650k = C0650K.this;
                    C2730t c2730t = this.E;
                    this.C = 1;
                    if (c0650k.t(c2730t, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                C0650K.this.u(this.E, this.F);
            } catch (Throwable th) {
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

    /* JADX INFO: renamed from: Fp.K$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionUniversalForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionUniversalMessage$broadcastToChatRoom$1", f = "ConnectionUniversalForward.kt", l = {62}, m = "invokeSuspend")
    public static final class C0651b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2730t E;
        public final /* synthetic */ m F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0651b(C2730t c2730t, m mVar, Continuation<? super C0651b> continuation) {
            super(2, continuation);
            this.E = c2730t;
            this.F = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0650K.this.new C0651b(this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    C0650K c0650k = C0650K.this;
                    C2730t c2730t = this.E;
                    this.C = 1;
                    if (c0650k.t(c2730t, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                C0650K.this.u(this.E, this.F);
            } catch (Throwable th) {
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

    /* JADX INFO: renamed from: Fp.K$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionUniversalForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "Lhp/t;", "<anonymous>", "(Lry0/M;)Lhp/t;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionUniversalMessage$createChatRoomIfNeeded$2", f = "ConnectionUniversalForward.kt", l = {}, m = "invokeSuspend")
    public static final class C0652c extends SuspendLambda implements Function2<ry0.M, Continuation<? super C2730t>, Object> {
        public int C;
        public final /* synthetic */ C2730t D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0652c(C2730t c2730t, Continuation<? super C0652c> continuation) {
            super(2, continuation);
            this.D = c2730t;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0652c(this.D, continuation);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0650K(Intent intent) {
        super(intent);
        Intrinsics.j(intent, "intent");
        this.attachmentJsonString = intent.getStringExtra("EXTRA_CHAT_ATTACHMENT");
        this.message = intent.getStringExtra("EXTRA_CHAT_MESSAGE");
    }

    public static final Unit s(m mVar, C2730t c2730t, C0650K c0650k, boolean z, Long l) {
        if (z) {
            if (mVar != null) {
                mVar.onCompleted((c) null, c2730t.getId(), EnumC0700e.INSTANCE.c(Op.c.Universal, new JSONObject(c0650k.attachmentJsonString)));
            }
            c0650k.w(c2730t, l);
        } else if (mVar != null) {
            mVar.onFailed(-1, "Mercury forward failed");
        }
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(final C2730t chatRoom, final m listener) {
        ShareManager shareManager = ShareManager.a;
        String str = this.attachmentJsonString;
        Intrinsics.g(str);
        ShareManager.P(shareManager, str, chatRoom, this.message, (String) null, (Integer) null, (Boolean) null, new Function2() { // from class: Fp.J
            public final Object invoke(Object obj, Object obj2) {
                return C0650K.v(listener, chatRoom, this, ((Boolean) obj).booleanValue(), (Long) obj2);
            }
        }, 56, (Object) null);
    }

    public static final Unit v(m mVar, C2730t c2730t, C0650K c0650k, boolean z, Long l) {
        if (z) {
            if (mVar != null) {
                mVar.onCompleted((c) null, c2730t.getId(), EnumC0700e.INSTANCE.c(Op.c.Universal, new JSONObject(c0650k.attachmentJsonString)));
            }
            c0650k.w(c2730t, l);
        } else if (mVar != null) {
            mVar.onFailed(-1, "Mercury forward failed");
        }
        return Unit.a;
    }

    @Override // ry0.InterfaceC0663c
    public void a(m listener, long receiver) {
        String str = this.attachmentJsonString;
        if (str == null || str.length() == 0) {
            if (listener != null) {
                listener.onFailed(-1, "Attachment is null for Universal Message");
            }
        } else {
            C2730t c2730tW0 = C2603J0.INSTANCE.j().W0(receiver == h.a.t() ? EnumC2843a.Memo : EnumC2843a.NormalDirect, new long[]{receiver});
            if (c2730tW0.v2()) {
                i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new M(c2730tW0, listener, null), 3, (Object) null);
            } else {
                u(c2730tW0, listener);
            }
        }
    }

    @Override // ry0.InterfaceC0663c
    public void b(m listener, long chatRoomId) {
        String str = this.attachmentJsonString;
        if (str == null || str.length() == 0) {
            if (listener != null) {
                listener.onFailed(-1, "Attachment is null for Universal Message");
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
            i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new C0651b(c2730tD0, listener, null), 3, (Object) null);
        } else {
            u(c2730tD0, listener);
        }
    }

    @Override // ry0.InterfaceC0663c
    /* JADX INFO: renamed from: c, reason: from getter */
    public JSONObject getForwardExtra() {
        return this.forwardExtra;
    }

    @Override // ry0.InterfaceC0669i
    public void d(final m listener, String reason) {
        final C2730t c2730tS0 = C2603J0.INSTANCE.j().S0(0L, EnumC2843a.Memo, null);
        ShareManager shareManager = ShareManager.a;
        String str = this.attachmentJsonString;
        Intrinsics.g(str);
        ShareManager.P(shareManager, str, c2730tS0, this.message, (String) null, (Integer) null, (Boolean) null, new Function2() { // from class: Fp.I
            public final Object invoke(Object obj, Object obj2) {
                return C0650K.s(listener, c2730tS0, this, ((Boolean) obj).booleanValue(), (Long) obj2);
            }
        }, 56, (Object) null);
    }

    public final Object t(C2730t c2730t, Continuation<? super C2730t> continuation) {
        return i.g(d0.b(), new C0652c(c2730t, null), continuation);
    }

    public final void w(C2730t chatRoom, Long logId) {
        try {
            Result.Companion companion = Result.D;
            String str = this.attachmentJsonString;
            Intrinsics.g(str);
            JSONObject jSONObject = new JSONObject(str);
            UniversalPublicData universalPublicDataJ = b.a.j(jSONObject);
            Object objOpt = jSONObject.opt("tid");
            String str2 = objOpt instanceof String ? (String) objOpt : null;
            C1587i.a.d(C1587i.a.SHARE, chatRoom, logId, Op.c.Universal.getValue(), Boolean.TRUE, null, new C1587i.UniversalLogData(universalPublicDataJ != null ? universalPublicDataJ.getSID() : null, universalPublicDataJ != null ? universalPublicDataJ.getDID() : null, universalPublicDataJ != null ? universalPublicDataJ.getSDID() : null, universalPublicDataJ != null ? universalPublicDataJ.getTDID() : null, universalPublicDataJ != null ? universalPublicDataJ.getVENDOR() : null, universalPublicDataJ != null ? universalPublicDataJ.getRF() : null, universalPublicDataJ != null ? universalPublicDataJ.getEXT() : null, str2, null), (EnumC2825b.GCM_TAG_BITS_LENGTH & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : null);
            Result.b(Unit.a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            Result.b(ResultKt.a(th));
        }
    }
}
