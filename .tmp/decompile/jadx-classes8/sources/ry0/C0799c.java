package ry0;

import android.content.Context;
import com.kakao.talk.activity.bot.plugin.image.AiChatBotImagePluginActivity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;

/* JADX INFO: renamed from: Ko.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AiChatBotController.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JM\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LKo/c;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "botId", "termUrl", "Lcf/a;", "actionType", "puid", "", "botUserId", "chatRoomId", "", "chatRoomTitle", "", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcf/a;Ljava/lang/String;JJLjava/lang/CharSequence;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0799c {

    /* JADX INFO: renamed from: Ko.c$a */
    /* JADX INFO: compiled from: AiChatBotController.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"LKo/c$a;", "", "Landroid/content/Context;", "context", "", "botId", "termUrl", "Lcf/a;", "actionType", "puid", "", "botUserId", "chatRoomId", "", "chatRoomTitle", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcf/a;Ljava/lang/String;JJLjava/lang/CharSequence;)V", "", "d", "()V", "c", "e", "a", "Landroid/content/Context;", "b", "Ljava/lang/String;", "Lcf/a;", "f", "J", "g", "h", "Ljava/lang/CharSequence;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Context context;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String botId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String termUrl;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final cf.a actionType;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String puid;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final long botUserId;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final long chatRoomId;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final CharSequence chatRoomTitle;

        /* JADX INFO: renamed from: Ko.c$a$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: AiChatBotController.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatbot.AiChatBotController$AiChatBotUploadBuilder$checkAndStartUploadActivity$1", f = "AiChatBotController.kt", l = {50, 56}, m = "invokeSuspend")
        public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;

            /* JADX INFO: renamed from: Ko.c$a$a$a, reason: from Kotlin metadata and collision with other inner class name */
            /* JADX INFO: compiled from: AiChatBotController.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatbot.AiChatBotController$AiChatBotUploadBuilder$checkAndStartUploadActivity$1$1", f = "AiChatBotController.kt", l = {}, m = "invokeSuspend")
            public static final class C0070a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ a D;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0070a(a aVar, Continuation<? super C0070a> continuation) {
                    super(2, continuation);
                    this.D = aVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0070a(this.D, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    rx0.a.f();
                    if (this.C != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                    this.D.e();
                    return Unit.a;
                }

                public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                    return create(m, continuation).invokeSuspend(Unit.a);
                }
            }

            public M(Continuation<? super M> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return a.this.new M(continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
            
                if (ry0.i.g(r6, r1, r5) == r0) goto L22;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = rx0.a.f()
                    int r1 = r5.C
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.b(r6)
                    goto L73
                L12:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L1a:
                    kotlin.ResultKt.b(r6)     // Catch: java.lang.Exception -> L35
                    goto L32
                L1e:
                    kotlin.ResultKt.b(r6)
                    No.b r6 = No.b.a     // Catch: java.lang.Exception -> L35
                    Ko.c$a r1 = ry0.C0799c.a.this     // Catch: java.lang.Exception -> L35
                    java.lang.String r1 = ry0.C0799c.a.a(r1)     // Catch: java.lang.Exception -> L35
                    r5.C = r3     // Catch: java.lang.Exception -> L35
                    java.lang.Object r6 = r6.a(r1, r5)     // Catch: java.lang.Exception -> L35
                    if (r6 != r0) goto L32
                    goto L69
                L32:
                    com.kakao.talk.chatbot.model.CheckSecureImageResponseModel r6 = (com.kakao.talk.chatbot.model.CheckSecureImageResponseModel) r6     // Catch: java.lang.Exception -> L35
                    goto L49
                L35:
                    com.kakao.talk.chatbot.model.CheckSecureImageResponseModel r6 = new com.kakao.talk.chatbot.model.CheckSecureImageResponseModel
                    com.kakao.talk.application.App$a r1 = com.kakao.talk.application.App.I
                    com.kakao.talk.application.App r1 = r1.a()
                    r4 = 2132017784(0x7f140278, float:1.9673856E38)
                    java.lang.String r1 = r1.getString(r4)
                    java.lang.String r4 = "FAIL"
                    r6.<init>(r4, r1)
                L49:
                    java.lang.String r1 = r6.getResult()
                    java.lang.String r4 = "OK"
                    boolean r1 = iy0.s.J(r1, r4, r3)
                    r3 = 0
                    if (r1 == 0) goto L6a
                    ry0.J0 r6 = ry0.d0.c()
                    Ko.c$a$a$a r1 = new Ko.c$a$a$a
                    Ko.c$a r4 = ry0.C0799c.a.this
                    r1.<init>(r4, r3)
                    r5.C = r2
                    java.lang.Object r5 = ry0.i.g(r6, r1, r5)
                    if (r5 != r0) goto L73
                L69:
                    return r0
                L6a:
                    java.lang.String r5 = r6.getMessage()
                    r6 = 0
                    r0 = 6
                    ry0.C3093Z.h(r5, r6, r3, r0, r3)
                L73:
                    kotlin.Unit r5 = kotlin.Unit.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C0799c.a.M.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public a(Context context, String str, String str2, cf.a aVar, String str3, long j, long j2, CharSequence charSequence) {
            Intrinsics.j(context, "context");
            Intrinsics.j(str, "botId");
            Intrinsics.j(str2, "termUrl");
            Intrinsics.j(aVar, "actionType");
            Intrinsics.j(str3, "puid");
            Intrinsics.j(charSequence, "chatRoomTitle");
            this.context = context;
            this.botId = str;
            this.termUrl = str2;
            this.actionType = aVar;
            this.puid = str3;
            this.botUserId = j;
            this.chatRoomId = j2;
            this.chatRoomTitle = charSequence;
        }

        public final void c() {
            i.d(N.a(d0.b()), (CoroutineContext) null, (O) null, new M(null), 3, (Object) null);
        }

        public final void d() {
            if (this.actionType == cf.a.CHECK) {
                c();
            } else {
                e();
            }
        }

        public final void e() {
            AiChatBotImagePluginActivity.Y.a(this.context, this.botId, this.chatRoomId, this.termUrl, this.chatRoomTitle, this.actionType, this.botUserId, this.puid);
        }
    }

    public final void a(Context context, String botId, String termUrl, cf.a actionType, String puid, long botUserId, long chatRoomId, CharSequence chatRoomTitle) {
        Intrinsics.j(context, "context");
        Intrinsics.j(botId, "botId");
        Intrinsics.j(termUrl, "termUrl");
        Intrinsics.j(actionType, "actionType");
        Intrinsics.j(puid, "puid");
        Intrinsics.j(chatRoomTitle, "chatRoomTitle");
        new a(context, botId, termUrl, actionType, puid, botUserId, chatRoomId, chatRoomTitle).d();
    }
}
