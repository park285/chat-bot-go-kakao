package ry0;

import HU.h;
import Jp.d;
import Y40.b;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import com.kakao.talk.activity.chatroom.c;
import com.kakao.talk.manager.send.ChatSendingLogRequest;
import com.kakao.talk.manager.send.m;
import com.kakao.talk.manager.send.sending.ChatSendingLog;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import rx0.a;
import ry0.A0;
import ry0.AbstractC0671k;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.C3230H;
import ry0.J0;
import ry0.N;
import ry0.O;
import ry0.V0;
import ry0.d0;
import ry0.i;

/* JADX INFO: renamed from: Fp.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionOsContact.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0012\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0018\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\"\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010$R$\u0010)\u001a\u0004\u0018\u00010\u001c8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010!¨\u0006*"}, d2 = {"LFp/v;", "LFp/k;", "LFp/j;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Lcom/kakao/talk/activity/chatroom/c;", "chatRoom", "", "e", "(Lcom/kakao/talk/activity/chatroom/c;)V", "Lcom/kakao/talk/manager/send/m;", "listener", "", "reason", "", "fromFileChatLog", "f", "(Lcom/kakao/talk/manager/send/m;Ljava/lang/String;Z)V", "", "userId", "a", "(Lcom/kakao/talk/manager/send/m;J)V", "chatRoomId", "b", "s", "()V", "Lorg/json/JSONObject;", "Lorg/json/JSONObject;", "r", "()Lorg/json/JSONObject;", "setAttachment", "(Lorg/json/JSONObject;)V", "attachment", "Landroid/net/Uri;", "Landroid/net/Uri;", "data", "g", "c", "setForwardExtra", "forwardExtra", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0691v extends AbstractC0671k implements InterfaceC0670j {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public JSONObject attachment;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Uri data;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public JSONObject forwardExtra;

    /* JADX INFO: renamed from: Fp.v$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ConnectionOsContact.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionOsContact$connect$1", f = "ConnectionOsContact.kt", l = {49}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Dialog D;
        public final /* synthetic */ C0691v E;
        public final /* synthetic */ c F;

        /* JADX INFO: renamed from: Fp.v$a$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: ConnectionOsContact.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.connection.ConnectionOsContact$connect$1$1", f = "ConnectionOsContact.kt", l = {}, m = "invokeSuspend")
        public static final class C0034a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ c D;
            public final /* synthetic */ C0691v E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0034a(c cVar, C0691v c0691v, Continuation<? super C0034a> continuation) {
                super(2, continuation);
                this.D = cVar;
                this.E = c0691v;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0034a(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                c.df(this.D, this.E.data, AbstractC0671k.b.INSTANCE.c(this.E.getType()), this.E.getAttachment(), (JSONObject) null, ChatSendingLogRequest.c.Connect, (Function1) null, 32, (Object) null);
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(Dialog dialog, C0691v c0691v, c cVar, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = dialog;
            this.E = c0691v;
            this.F = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C3230H.D(this.D, false, 2, null);
                try {
                    this.E.s();
                } catch (JSONException unused) {
                } catch (Throwable th) {
                    C3230H.o(this.D);
                    throw th;
                }
                C3230H.o(this.D);
                J0 j0C = d0.c();
                C0034a c0034a = new C0034a(this.F, this.E, null);
                this.C = 1;
                if (i.g(j0C, c0034a, this) == objF) {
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
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a A[Catch: Exception -> 0x0094, TryCatch #0 {Exception -> 0x0094, blocks: (B:3:0x0018, B:5:0x0020, B:8:0x0027, B:9:0x002e, B:11:0x0034, B:14:0x0043, B:17:0x004d, B:20:0x0069, B:22:0x0081, B:25:0x008e, B:26:0x0093, B:19:0x005a, B:13:0x003a), top: B:29:0x0018 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0691v(android.content.Intent r13) throws com.kakao.talk.connection.exception.ConnectValidationException {
        /*
            r12 = this;
            java.lang.Class<android.net.Uri> r0 = android.net.Uri.class
            java.lang.String r1 = "android.intent.extra.STREAM"
            java.lang.String r2 = "EXTRA_PACKAGE"
            java.lang.String r3 = "intent"
            kotlin.jvm.internal.Intrinsics.j(r13, r3)
            r12.<init>(r13)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            r12.attachment = r3
            r3 = 2132019378(0x7f1408b2, float:1.967709E38)
            java.lang.String r4 = "EXTRA_CHAT_ATTACHMENT"
            java.lang.String r4 = r13.getStringExtra(r4)     // Catch: java.lang.Exception -> L94
            if (r4 == 0) goto L2e
            boolean r5 = kotlin.text.StringsKt__StringsKt.z0(r4)     // Catch: java.lang.Exception -> L94
            if (r5 == 0) goto L27
            goto L2e
        L27:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Exception -> L94
            r5.<init>(r4)     // Catch: java.lang.Exception -> L94
            r12.attachment = r5     // Catch: java.lang.Exception -> L94
        L2e:
            java.lang.String r4 = r13.getStringExtra(r2)     // Catch: java.lang.Exception -> L94
            if (r4 == 0) goto L3a
            boolean r5 = kotlin.text.StringsKt__StringsKt.z0(r4)     // Catch: java.lang.Exception -> L94
            if (r5 == 0) goto L43
        L3a:
            L00.a2 r4 = L00.a2.a     // Catch: java.lang.Exception -> L94
            java.lang.String r4 = r4.a()     // Catch: java.lang.Exception -> L94
            r13.putExtra(r2, r4)     // Catch: java.lang.Exception -> L94
        L43:
            java.lang.Object r2 = D2.c.c(r13, r1, r0)     // Catch: java.lang.Exception -> L94
            android.net.Uri r2 = (android.net.Uri) r2     // Catch: java.lang.Exception -> L94
            java.lang.String r5 = "toString(...)"
            if (r2 == 0) goto L5a
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Exception -> L94
            kotlin.jvm.internal.Intrinsics.i(r6, r5)     // Catch: java.lang.Exception -> L94
            boolean r6 = kotlin.text.StringsKt__StringsKt.z0(r6)     // Catch: java.lang.Exception -> L94
            if (r6 == 0) goto L69
        L5a:
            java.util.ArrayList r13 = D2.c.b(r13, r1, r0)     // Catch: java.lang.Exception -> L94
            kotlin.jvm.internal.Intrinsics.g(r13)     // Catch: java.lang.Exception -> L94
            r0 = 0
            java.lang.Object r13 = r13.get(r0)     // Catch: java.lang.Exception -> L94
            r2 = r13
            android.net.Uri r2 = (android.net.Uri) r2     // Catch: java.lang.Exception -> L94
        L69:
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Exception -> L94
            kotlin.jvm.internal.Intrinsics.i(r6, r5)     // Catch: java.lang.Exception -> L94
            java.lang.String r7 = "as_vcard"
            java.lang.String r8 = "lookup"
            r10 = 4
            r11 = 0
            r9 = 0
            java.lang.String r13 = iy0.s.S(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L94
            android.net.Uri r13 = android.net.Uri.parse(r13)     // Catch: java.lang.Exception -> L94
            if (r13 == 0) goto L8e
            r12.data = r13     // Catch: java.lang.Exception -> L94
            org.json.JSONObject r12 = r12.attachment     // Catch: java.lang.Exception -> L94
            java.lang.String r13 = "callingPkg"
            org.json.JSONObject r12 = r12.put(r13, r4)     // Catch: java.lang.Exception -> L94
            if (r12 == 0) goto L8e
            return
        L8e:
            com.kakao.talk.connection.exception.ConnectValidationException r12 = new com.kakao.talk.connection.exception.ConnectValidationException     // Catch: java.lang.Exception -> L94
            r12.<init>(r3)     // Catch: java.lang.Exception -> L94
            throw r12     // Catch: java.lang.Exception -> L94
        L94:
            com.kakao.talk.connection.exception.ConnectValidationException r12 = new com.kakao.talk.connection.exception.ConnectValidationException
            r12.<init>(r3)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C0691v.<init>(android.content.Intent):void");
    }

    @Override // ry0.InterfaceC0663c
    public void a(m listener, long userId) throws Exception {
        s();
        EnumC2843a enumC2843a = EnumC2843a.NormalDirect;
        if (userId == h.a.t()) {
            enumC2843a = EnumC2843a.Memo;
        }
        C2730t c2730tW0 = C2603J0.INSTANCE.j().W0(enumC2843a, new long[]{userId});
        ChatSendingLogRequest.f.u(c2730tW0, new ChatSendingLog.b(c2730tW0.getId(), AbstractC0671k.b.INSTANCE.c(getType()), 0, (Long) null, false, 28, (DefaultConstructorMarker) null).c(this.attachment).d(this.data).l(C0691v.class, "B").b(), ChatSendingLogRequest.c.Connect, listener, true);
    }

    @Override // ry0.InterfaceC0663c
    public void b(m listener, long chatRoomId) throws JSONException {
        s();
        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(chatRoomId);
        if (c2730tD0 != null) {
            ChatSendingLogRequest.f.u(c2730tD0, new ChatSendingLog.b(c2730tD0.getId(), AbstractC0671k.b.INSTANCE.c(getType()), 0, (Long) null, false, 28, (DefaultConstructorMarker) null).c(this.attachment).d(this.data).l(C0691v.class, "B").b(), ChatSendingLogRequest.c.Connect, listener, true);
        } else if (listener != null) {
            listener.onFailed(-1000, "chatRoom is not found");
        }
    }

    @Override // ry0.InterfaceC0663c
    /* JADX INFO: renamed from: c, reason: from getter */
    public JSONObject getForwardExtra() {
        return this.forwardExtra;
    }

    @Override // ry0.InterfaceC0670j
    public void e(c chatRoom) {
        Intrinsics.j(chatRoom, "chatRoom");
        Context contextRequireContext = chatRoom.requireContext();
        Intrinsics.i(contextRequireContext, "requireContext(...)");
        i.d(N.a(d0.b().plus(V0.b((A0) null, 1, (Object) null)).plus(b.a())), (CoroutineContext) null, (O) null, new M(C3230H.u(contextRequireContext, null, false, 6, null), this, chatRoom, null), 3, (Object) null);
    }

    @Override // ry0.InterfaceC0670j
    public void f(m listener, String reason, boolean fromFileChatLog) {
        C2730t c2730tV0 = C2603J0.V0(C2603J0.INSTANCE.j(), 0L, EnumC2843a.Memo, null, 4, null);
        try {
            s();
            ChatSendingLogRequest.f.u(c2730tV0, new ChatSendingLog.b(c2730tV0.getId(), AbstractC0671k.b.INSTANCE.c(getType()), 0, (Long) null, false, 28, (DefaultConstructorMarker) null).c(this.attachment).d(this.data).l(C0691v.class, "C").b(), ChatSendingLogRequest.c.Connect, listener, false);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final JSONObject getAttachment() {
        return this.attachment;
    }

    public final void s() throws JSONException {
        if (this.attachment.has("name")) {
            return;
        }
        this.attachment.put("name", d.h(this.data));
    }
}
