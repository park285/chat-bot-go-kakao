package ry0;

import HU.h;
import android.content.Intent;
import com.kakao.talk.drawer.DrawerFeature;
import com.kakao.talk.manager.send.m;
import em.t;
import java.util.ArrayList;
import java.util.List;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;

/* JADX INFO: renamed from: Fp.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionFaceGroupForward.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 32\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\rB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ#\u0010\u0013\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\"\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#R$\u0010.\u001a\u0004\u0018\u00010'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00064"}, d2 = {"LFp/q;", "LFp/k;", "LFp/i;", "LFp/c;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Lcom/kakao/talk/manager/send/m;", "listener", "", "userId", "", "a", "(Lcom/kakao/talk/manager/send/m;J)V", "chatRoomId", "b", "", "reason", "d", "(Lcom/kakao/talk/manager/send/m;Ljava/lang/String;)V", "Lhp/t;", "chatRoom", "v", "(Lhp/t;Lcom/kakao/talk/manager/send/m;)V", "x", "(Lhp/t;Lcom/kakao/talk/manager/send/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "e", "Ljava/util/List;", "faceFileIds", "f", "largeFileCloudObjectIds", "", "g", "Z", "origin", "h", "bundled", "Lorg/json/JSONObject;", "i", "Lorg/json/JSONObject;", "c", "()Lorg/json/JSONObject;", "setForwardExtra", "(Lorg/json/JSONObject;)V", "forwardExtra", "Lcom/kakao/talk/drawer/DrawerFeature;", "w", "()Lcom/kakao/talk/drawer/DrawerFeature;", "drawerFeature", "j", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0685q extends AbstractC0671k implements InterfaceC0669i, InterfaceC0663c {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int k = 8;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List<String> faceFileIds;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final List<String> largeFileCloudObjectIds;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean origin;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final boolean bundled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public JSONObject forwardExtra;

    /* JADX INFO: renamed from: Fp.q$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ConnectionFaceGroupForward.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"LFp/q$a;", "", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "a", "(Landroid/content/Intent;)Z", "", "EXTRA_FACE_GROUP_FORWARD", "Ljava/lang/String;", "EXTRA_FACE_FILE_IDS", "EXTRA_LARGE_FILE_CLOUD_OBJECT_IDS", "EXTRA_ORIGIN", "EXTRA_BUNDLED", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(Intent intent) {
            Intrinsics.j(intent, "intent");
            return intent.getBooleanExtra("extra_face_group_forward", false);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: Fp.q$b */
    /* JADX INFO: compiled from: ConnectionFaceGroupForward.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnumC2843a.values().length];
            try {
                iArr[EnumC2843a.PlusDirect.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2843a.OpenMulti.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2843a.OpenDirect.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: Fp.q$c, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ConnectionFaceGroupForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionFaceGroupForward$forwardChatRoom$1", f = "ConnectionFaceGroupForward.kt", l = {82, 84}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2730t D;
        public final /* synthetic */ C0685q E;
        public final /* synthetic */ m F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(C2730t c2730t, C0685q c0685q, m mVar, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = c2730t;
            this.E = c0685q;
            this.F = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, this.F, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
        
            if (r7.x(r1, r3, r6) == r0) goto L22;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r6.C
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.b(r7)     // Catch: java.lang.Throwable -> L13
                goto L7f
            L13:
                r0 = move-exception
                r7 = r0
                r1 = r7
                goto L52
            L17:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1f:
                kotlin.ResultKt.b(r7)     // Catch: java.lang.Throwable -> L13
                goto L43
            L23:
                kotlin.ResultKt.b(r7)
                hp.t r7 = r6.D     // Catch: java.lang.Throwable -> L13
                boolean r7 = r7.v2()     // Catch: java.lang.Throwable -> L13
                if (r7 == 0) goto L43
                Fp.q r7 = r6.E     // Catch: java.lang.Throwable -> L13
                com.kakao.talk.drawer.DrawerFeature r7 = ry0.C0685q.q(r7)     // Catch: java.lang.Throwable -> L13
                Es.b r7 = r7.getDrawerShare()     // Catch: java.lang.Throwable -> L13
                hp.t r1 = r6.D     // Catch: java.lang.Throwable -> L13
                r6.C = r3     // Catch: java.lang.Throwable -> L13
                java.lang.Object r7 = r7.a(r1, r6)     // Catch: java.lang.Throwable -> L13
                if (r7 != r0) goto L43
                goto L51
            L43:
                Fp.q r7 = r6.E     // Catch: java.lang.Throwable -> L13
                hp.t r1 = r6.D     // Catch: java.lang.Throwable -> L13
                com.kakao.talk.manager.send.m r3 = r6.F     // Catch: java.lang.Throwable -> L13
                r6.C = r2     // Catch: java.lang.Throwable -> L13
                java.lang.Object r6 = ry0.C0685q.u(r7, r1, r3, r6)     // Catch: java.lang.Throwable -> L13
                if (r6 != r0) goto L7f
            L51:
                return r0
            L52:
                boolean r7 = r1 instanceof com.kakao.talk.loco.net.exception.LocoResponseException
                if (r7 == 0) goto L63
                sP.g r7 = sP.g.a
                r0 = r1
                com.kakao.talk.loco.net.exception.LocoResponseException r0 = (com.kakao.talk.loco.net.exception.LocoResponseException) r0
                boolean r7 = r7.o(r0)
                kotlin.coroutines.jvm.internal.Boxing.a(r7)
                goto L78
            L63:
                boolean r7 = r1 instanceof com.kakao.talk.loco.exception.LocoStatusException
                if (r7 != 0) goto L78
                Fp.q r7 = r6.E
                com.kakao.talk.drawer.DrawerFeature r7 = ry0.C0685q.q(r7)
                Gs.b r0 = r7.getDrawerModuleUtils()
                r4 = 6
                r5 = 0
                r2 = 0
                r3 = 0
                Gs.b.a.a(r0, r1, r2, r3, r4, r5)
            L78:
                com.kakao.talk.manager.send.m r6 = r6.F
                if (r6 == 0) goto L7f
                r6.onException(r1)
            L7f:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0685q.M.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Fp.q$d */
    /* JADX INFO: compiled from: ConnectionFaceGroupForward.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionFaceGroupForward", f = "ConnectionFaceGroupForward.kt", l = {112}, m = "transferFaceFiles")
    public static final class d extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public /* synthetic */ Object F;
        public int H;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return C0685q.this.x(null, null, this);
        }
    }

    /* JADX INFO: renamed from: Fp.q$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionFaceGroupForward.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionFaceGroupForward$transferFaceFiles$hasSuccess$1", f = "ConnectionFaceGroupForward.kt", l = {116, 124}, m = "invokeSuspend")
    public static final class C0686e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
        public int C;
        public int D;
        public final /* synthetic */ C2730t F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0686e(C2730t c2730t, Continuation<? super C0686e> continuation) {
            super(2, continuation);
            this.F = c2730t;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0685q.this.new C0686e(this.F, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0051, code lost:
        
            if (r0.c(r2, r4, r14) == r10) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0097, code lost:
        
            if (r0 == r10) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0099, code lost:
        
            return r10;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0065  */
        /* JADX WARN: Type inference failed for: r13v4 */
        /* JADX WARN: Type inference failed for: r13v6 */
        /* JADX WARN: Type inference failed for: r13v8 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r10 = rx0.a.f()
                int r0 = r14.D
                r11 = 0
                r1 = 2
                r12 = 1
                if (r0 == 0) goto L24
                if (r0 == r12) goto L20
                if (r0 != r1) goto L18
                int r0 = r14.C
                kotlin.ResultKt.b(r15)
                r13 = r0
                r0 = r15
                goto L9a
            L18:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L20:
                kotlin.ResultKt.b(r15)
                goto L54
            L24:
                kotlin.ResultKt.b(r15)
                Fp.q r0 = ry0.C0685q.this
                java.util.List r0 = ry0.C0685q.s(r0)
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L56
                Fp.q r0 = ry0.C0685q.this
                com.kakao.talk.drawer.DrawerFeature r0 = ry0.C0685q.q(r0)
                Es.a r0 = r0.getDrawerConnection()
                hp.t r2 = r14.F
                long r2 = r2.getId()
                Fp.q r4 = ry0.C0685q.this
                java.util.List r4 = ry0.C0685q.s(r4)
                r14.D = r12
                java.lang.Object r0 = r0.c(r2, r4, r14)
                if (r0 != r10) goto L54
                goto L99
            L54:
                r13 = r12
                goto L57
            L56:
                r13 = r11
            L57:
                Fp.q r0 = ry0.C0685q.this
                java.util.List r0 = ry0.C0685q.r(r0)
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto La8
                Fp.q r0 = ry0.C0685q.this
                com.kakao.talk.drawer.DrawerFeature r0 = ry0.C0685q.q(r0)
                Es.a r0 = r0.getDrawerConnection()
                hp.t r2 = r14.F
                long r2 = r2.getId()
                Fp.q r4 = ry0.C0685q.this
                java.util.List r4 = ry0.C0685q.r(r4)
                Fp.q r5 = ry0.C0685q.this
                boolean r5 = ry0.C0685q.t(r5)
                Fp.q r6 = ry0.C0685q.this
                boolean r6 = ry0.C0685q.p(r6)
                r14.C = r13
                r14.D = r1
                r1 = r2
                r3 = r4
                r4 = r5
                r5 = 0
                r8 = 8
                r9 = 0
                r7 = r14
                java.lang.Object r0 = Es.a.C0021a.a(r0, r1, r3, r4, r5, r6, r7, r8, r9)
                if (r0 != r10) goto L9a
            L99:
                return r10
            L9a:
                java.util.List r0 = (java.util.List) r0
                if (r13 != 0) goto La6
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto La7
            La6:
                r11 = r12
            La7:
                r13 = r11
            La8:
                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.a(r13)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0685q.C0686e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0685q(Intent intent) {
        List<String> list;
        List<String> list2;
        super(intent);
        Intrinsics.j(intent, "intent");
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("extra_face_file_ids");
        this.faceFileIds = (stringArrayListExtra == null || (list2 = CollectionsKt.toList(stringArrayListExtra)) == null) ? CollectionsKt.emptyList() : list2;
        ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("extra_large_file_cloud_object_ids");
        this.largeFileCloudObjectIds = (stringArrayListExtra2 == null || (list = CollectionsKt.toList(stringArrayListExtra2)) == null) ? CollectionsKt.emptyList() : list;
        this.origin = intent.getBooleanExtra("extra_origin", false);
        this.bundled = intent.getBooleanExtra("extra_bundled", true);
    }

    @Override // ry0.InterfaceC0663c
    public void a(m listener, long userId) {
        if (this.faceFileIds.isEmpty() && this.largeFileCloudObjectIds.isEmpty()) {
            if (listener != null) {
                listener.onException(new RuntimeException("No files to transfer"));
            }
        } else {
            EnumC2843a enumC2843a = EnumC2843a.NormalDirect;
            if (userId == h.a.t()) {
                enumC2843a = EnumC2843a.Memo;
            }
            v(C2603J0.INSTANCE.j().W0(enumC2843a, new long[]{userId}), listener);
        }
    }

    @Override // ry0.InterfaceC0663c
    public void b(m listener, long chatRoomId) {
        if (this.faceFileIds.isEmpty() && this.largeFileCloudObjectIds.isEmpty()) {
            if (listener != null) {
                listener.onException(new RuntimeException("No files to transfer"));
                return;
            }
            return;
        }
        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(chatRoomId);
        if (c2730tD0 != null) {
            v(c2730tD0, listener);
        } else if (listener != null) {
            listener.onFailed(-1000, "chatRoom is not found");
        }
    }

    @Override // ry0.InterfaceC0663c
    /* JADX INFO: renamed from: c, reason: from getter */
    public JSONObject getForwardExtra() {
        return this.forwardExtra;
    }

    @Override // ry0.InterfaceC0669i
    public void d(m listener, String reason) {
        if (!this.faceFileIds.isEmpty() || !this.largeFileCloudObjectIds.isEmpty()) {
            v(C2603J0.V0(C2603J0.INSTANCE.j(), 0L, EnumC2843a.Memo, null, 4, null), listener);
        } else if (listener != null) {
            listener.onException(new RuntimeException("No files to transfer"));
        }
    }

    public final void v(C2730t chatRoom, m listener) {
        i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new M(chatRoom, this, listener, null), 3, (Object) null);
    }

    public final DrawerFeature w() {
        return t.a().i();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(ry0.C2730t r7, com.kakao.talk.manager.send.m r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws com.kakao.talk.drawer.error.DriveError {
        /*
            r6 = this;
            boolean r0 = r9 instanceof ry0.C0685q.d
            if (r0 == 0) goto L13
            r0 = r9
            Fp.q$d r0 = (ry0.C0685q.d) r0
            int r1 = r0.H
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.H = r1
            goto L18
        L13:
            Fp.q$d r0 = new Fp.q$d
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.F
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.H
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r6 = r0.E
            r8 = r6
            com.kakao.talk.manager.send.m r8 = (com.kakao.talk.manager.send.m) r8
            java.lang.Object r6 = r0.D
            r7 = r6
            hp.t r7 = (ry0.C2730t) r7
            java.lang.Object r6 = r0.C
            Fp.q r6 = (ry0.C0685q) r6
            kotlin.ResultKt.b(r9)
            goto L8a
        L38:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L40:
            kotlin.ResultKt.b(r9)
            java.util.List<java.lang.String> r9 = r6.largeFileCloudObjectIds
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L72
            jp.a r9 = r7.y1()
            int[] r2 = ry0.C0685q.b.a
            int r9 = r9.ordinal()
            r9 = r2[r9]
            r2 = 2
            if (r9 == r3) goto L6a
            if (r9 == r2) goto L62
            r5 = 3
            if (r9 == r5) goto L62
            goto L72
        L62:
            com.kakao.talk.drawer.error.DriveError r6 = new com.kakao.talk.drawer.error.DriveError
            Tt.k r7 = Tt.k.LargeFileOpenLinkChatType
            r6.<init>(r7, r4, r2, r4)
            throw r6
        L6a:
            com.kakao.talk.drawer.error.DriveError r6 = new com.kakao.talk.drawer.error.DriveError
            Tt.k r7 = Tt.k.LargeFileChannelChatType
            r6.<init>(r7, r4, r2, r4)
            throw r6
        L72:
            ry0.K r9 = ry0.d0.b()
            Fp.q$e r2 = new Fp.q$e
            r2.<init>(r7, r4)
            r0.C = r6
            r0.D = r7
            r0.E = r8
            r0.H = r3
            java.lang.Object r9 = ry0.i.g(r9, r2, r0)
            if (r9 != r1) goto L8a
            return r1
        L8a:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto La5
            if (r8 == 0) goto Lad
            long r0 = r7.getId()
            boolean r6 = r6.bundled
            if (r6 == 0) goto L9f
            Gp.e r6 = ry0.EnumC0700e.PHOTO
            goto La1
        L9f:
            Gp.e r6 = ry0.EnumC0700e.OTHER
        La1:
            r8.onCompleted(r4, r0, r6)
            goto Lad
        La5:
            if (r8 == 0) goto Lad
            r6 = -1
            java.lang.String r7 = "transfer failed: empty response"
            r8.onFailed(r6, r7)
        Lad:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C0685q.x(hp.t, com.kakao.talk.manager.send.m, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
