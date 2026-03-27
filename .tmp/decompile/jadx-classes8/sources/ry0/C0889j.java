package ry0;

import L00.U1;
import No.b;
import Ro.ChatBotListUiModel;
import Ro.l;
import androidx.lifecycle.H;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import com.kakao.talk.application.App;
import com.kakao.talk.chatbot.model.ChatBotModel;
import com.kakao.talk.net.okhttp.exception.TalkStatusError;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineExceptionHandler;
import rx0.a;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.EnumC1925a;
import ry0.O;
import ry0.i;
import ty0.j;

/* JADX INFO: renamed from: Po.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatBotManagingViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0082@¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u0003J\r\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010\u0003J\u0015\u0010\"\u001a\u00020\u00152\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\t2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\u00020\t2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\t2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\t2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b,\u0010'R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00105\u001a\b\u0012\u0004\u0012\u000202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001d\u0010;\u001a\b\u0012\u0004\u0012\u000202068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001c\u0010>\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001c\u0010@\u001a\b\u0012\u0004\u0012\u00020 0\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010=R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020$0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020$0D8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00150\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010BR\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00150D8\u0006¢\u0006\f\n\u0004\bL\u0010F\u001a\u0004\bM\u0010HR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010BR\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020\r0D8\u0006¢\u0006\f\n\u0004\bQ\u0010F\u001a\u0004\bR\u0010HR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010BR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00070D8\u0006¢\u0006\f\n\u0004\bV\u0010F\u001a\u0004\bW\u0010HR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010BR\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00070D8\u0006¢\u0006\f\n\u0004\b[\u0010F\u001a\u0004\b\\\u0010HR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010BR\u001d\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00070D8\u0006¢\u0006\f\n\u0004\b`\u0010F\u001a\u0004\ba\u0010HR\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010BR\u001d\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00070D8\u0006¢\u0006\f\n\u0004\be\u0010F\u001a\u0004\bf\u0010HR\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020h0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010BR\u001d\u0010m\u001a\b\u0012\u0004\u0012\u00020h0D8\u0006¢\u0006\f\n\u0004\bk\u0010F\u001a\u0004\bl\u0010HR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010BR\u001d\u0010r\u001a\b\u0012\u0004\u0012\u00020\t0D8\u0006¢\u0006\f\n\u0004\bp\u0010F\u001a\u0004\bq\u0010HR\"\u0010w\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010J\u001a\u0004\bt\u0010u\"\u0004\bv\u0010+R\u001d\u0010}\u001a\u0004\u0018\u00010x8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u0010|R\u0016\u0010\u0081\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0017\u0010\u0083\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0080\u0001¨\u0006\u0084\u0001"}, d2 = {"LPo/j;", "Landroidx/lifecycle/i0;", "<init>", "()V", "", "throwable", "Lty0/g;", "", "target", "", "T2", "(Ljava/lang/Throwable;Lty0/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/kakao/talk/chatbot/model/ChatBotModel;", "addedChatBots", "notAddedChatBots", "LRo/e;", "Q2", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "U2", "chatBotName", "", "isAdded", "s2", "(Ljava/lang/String;Z)Ljava/lang/String;", "title", "useDivider", "LRo/j;", "R2", "(Ljava/lang/String;Z)LRo/j;", "L2", "P2", "", "chatBotProfileId", "N2", "(J)Z", "LRo/l;", "chatBot", "M2", "(LRo/l;)V", "O2", "(JLjava/lang/String;)V", "S2", "(J)V", "u2", "LNo/b;", "C", "LNo/b;", "chatBotRepository", "Landroidx/lifecycle/M;", "LRo/f;", "D", "Landroidx/lifecycle/M;", "_chatBotListModels", "Landroidx/lifecycle/H;", "E", "Landroidx/lifecycle/H;", "x2", "()Landroidx/lifecycle/H;", "chatBotListModels", "F", "Ljava/util/List;", "chatBotListResponse", "G", "addedChatBotList", "H", "Lty0/g;", "_chatBotDeleteCandidate", "Luy0/g;", "I", "Luy0/g;", "w2", "()Luy0/g;", "chatBotDeleteCandidate", "J", "_nowLoading", "K", "H2", "nowLoading", "L", "_goToChatBotGuide", "M", "F2", "goToChatBotGuide", "N", "_announceA11yDescAndGoToChatRoom", "O", "v2", "announceA11yDescAndGoToChatRoom", "P", "_errorMsg", "Q", "E2", "errorMsg", "R", "_invalidReason", "S", "G2", "invalidReason", "T", "_simpleErrorMsg", "U", "K2", "simpleErrorMsg", "LRo/g;", "V", "_chatBotNetworkState", "W", "A2", "chatBotNetworkState", "X", "_showServiceInfo", "Y", "I2", "showServiceInfo", "Z", "D2", "()J", "V2", "chatRoomId", "Lhp/t;", "V0", "Lkotlin/Lazy;", "C2", "()Lhp/t;", "chatRoom", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "i1", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "apiErrorHandler", "x1", "addOrDeleteErrorHandler", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0889j extends i0 {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final b chatBotRepository = b.a;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final androidx.lifecycle.M<ChatBotListUiModel> _chatBotListModels;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final H<ChatBotListUiModel> chatBotListModels;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public List<ChatBotModel> chatBotListResponse;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public List<Long> addedChatBotList;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final ty0.g<l> _chatBotDeleteCandidate;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final uy0.g<l> chatBotDeleteCandidate;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final ty0.g<Boolean> _nowLoading;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final uy0.g<Boolean> nowLoading;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final ty0.g<ChatBotModel> _goToChatBotGuide;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final uy0.g<ChatBotModel> goToChatBotGuide;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final ty0.g<String> _announceA11yDescAndGoToChatRoom;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final uy0.g<String> announceA11yDescAndGoToChatRoom;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final ty0.g<String> _errorMsg;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final uy0.g<String> errorMsg;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final ty0.g<String> _invalidReason;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final uy0.g<String> invalidReason;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final ty0.g<String> _simpleErrorMsg;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public final uy0.g<String> simpleErrorMsg;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public final ty0.g<Ro.g> _chatBotNetworkState;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public final Lazy chatRoom;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public final uy0.g<Ro.g> chatBotNetworkState;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public final ty0.g<Unit> _showServiceInfo;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public final uy0.g<Unit> showServiceInfo;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public long chatRoomId;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public final CoroutineExceptionHandler apiErrorHandler;

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public final CoroutineExceptionHandler addOrDeleteErrorHandler;

    /* JADX INFO: renamed from: Po.j$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ChatBotManagingViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatbot.manage.ChatBotManagingViewModel$addOrDeleteErrorHandler$1$1", f = "ChatBotManagingViewModel.kt", l = {89, 90}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Throwable E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(Throwable th, Continuation<? super M> continuation) {
            super(2, continuation);
            this.E = th;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0889j.this.new M(this.E, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
        
            if (r6.w(r1, r5) == r0) goto L15;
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
                goto L46
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.b(r6)
                goto L32
            L1e:
                kotlin.ResultKt.b(r6)
                Po.j r6 = ry0.C0889j.this
                java.lang.Throwable r1 = r5.E
                ty0.g r4 = ry0.C0889j.n2(r6)
                r5.C = r3
                java.lang.Object r6 = ry0.C0889j.p2(r6, r1, r4, r5)
                if (r6 != r0) goto L32
                goto L45
            L32:
                Po.j r6 = ry0.C0889j.this
                ty0.g r6 = ry0.C0889j.l2(r6)
                r1 = 0
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.a(r1)
                r5.C = r2
                java.lang.Object r5 = r6.w(r1, r5)
                if (r5 != r0) goto L46
            L45:
                return r0
            L46:
                kotlin.Unit r5 = kotlin.Unit.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0889j.M.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Po.j$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatBotManagingViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatbot.manage.ChatBotManagingViewModel$apiErrorHandler$1$1", f = "ChatBotManagingViewModel.kt", l = {81, 82, 83}, m = "invokeSuspend")
    public static final class C0890b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Throwable E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0890b(Throwable th, Continuation<? super C0890b> continuation) {
            super(2, continuation);
            this.E = th;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0889j.this.new C0890b(this.E, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
        
            if (r7.w(r1, r6) != r0) goto L21;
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
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.b(r7)
                goto L5e
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1d:
                kotlin.ResultKt.b(r7)
                goto L4a
            L21:
                kotlin.ResultKt.b(r7)
                goto L39
            L25:
                kotlin.ResultKt.b(r7)
                Po.j r7 = ry0.C0889j.this
                java.lang.Throwable r1 = r6.E
                ty0.g r5 = ry0.C0889j.j2(r7)
                r6.C = r4
                java.lang.Object r7 = ry0.C0889j.p2(r7, r1, r5, r6)
                if (r7 != r0) goto L39
                goto L5d
            L39:
                Po.j r7 = ry0.C0889j.this
                ty0.g r7 = ry0.C0889j.i2(r7)
                Ro.g r1 = Ro.g.ERROR
                r6.C = r3
                java.lang.Object r7 = r7.w(r1, r6)
                if (r7 != r0) goto L4a
                goto L5d
            L4a:
                Po.j r7 = ry0.C0889j.this
                ty0.g r7 = ry0.C0889j.l2(r7)
                r1 = 0
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.a(r1)
                r6.C = r2
                java.lang.Object r6 = r7.w(r1, r6)
                if (r6 != r0) goto L5e
            L5d:
                return r0
            L5e:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0889j.C0890b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Po.j$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatBotManagingViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatbot.manage.ChatBotManagingViewModel$checkDeleteChatBot$1", f = "ChatBotManagingViewModel.kt", l = {259}, m = "invokeSuspend")
    public static final class C0891c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ l E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0891c(l lVar, Continuation<? super C0891c> continuation) {
            super(2, continuation);
            this.E = lVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0889j.this.new C0891c(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                ty0.g gVar = C0889j.this._chatBotDeleteCandidate;
                l lVar = this.E;
                this.C = 1;
                if (gVar.w(lVar, this) == objF) {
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

    /* JADX INFO: renamed from: Po.j$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatBotManagingViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatbot.manage.ChatBotManagingViewModel$inviteChatBot$1", f = "ChatBotManagingViewModel.kt", l = {209, 210, 211, 212}, m = "invokeSuspend")
    public static final class C0892d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ l E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0892d(l lVar, Continuation<? super C0892d> continuation) {
            super(2, continuation);
            this.E = lVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0889j.this.new C0892d(this.E, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0094, code lost:
        
            if (r14.w(r15, r11) != r0) goto L26;
         */
        /* JADX WARN: Removed duplicated region for block: B:23:0x007c A[PHI: r11
          0x007c: PHI (r11v2 Po.j$d) = (r11v1 Po.j$d), (r11v4 Po.j$d) binds: [B:21:0x0079, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r14.C
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2f
                if (r1 == r5) goto L2b
                if (r1 == r4) goto L26
                if (r1 == r3) goto L21
                if (r1 != r2) goto L19
                kotlin.ResultKt.b(r15)
                goto L97
            L19:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L21:
                kotlin.ResultKt.b(r15)
                r11 = r14
                goto L7c
            L26:
                kotlin.ResultKt.b(r15)
                r11 = r14
                goto L68
            L2b:
                kotlin.ResultKt.b(r15)
                goto L45
            L2f:
                kotlin.ResultKt.b(r15)
                Po.j r15 = ry0.C0889j.this
                ty0.g r15 = ry0.C0889j.l2(r15)
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
                r14.C = r5
                java.lang.Object r15 = r15.w(r1, r14)
                if (r15 != r0) goto L45
                goto L96
            L45:
                Po.j r15 = ry0.C0889j.this
                No.b r6 = ry0.C0889j.d2(r15)
                Ro.l r15 = r14.E
                long r7 = r15.getProfileId()
                java.lang.String r7 = java.lang.String.valueOf(r7)
                Po.j r15 = ry0.C0889j.this
                long r8 = r15.getChatRoomId()
                r14.C = r4
                r10 = 0
                r12 = 4
                r13 = 0
                r11 = r14
                java.lang.Object r14 = No.b.g(r6, r7, r8, r10, r11, r12, r13)
                if (r14 != r0) goto L68
                goto L96
            L68:
                Po.j r14 = ry0.C0889j.this
                ty0.g r14 = ry0.C0889j.l2(r14)
                r15 = 0
                java.lang.Boolean r15 = kotlin.coroutines.jvm.internal.Boxing.a(r15)
                r11.C = r3
                java.lang.Object r14 = r14.w(r15, r11)
                if (r14 != r0) goto L7c
                goto L96
            L7c:
                Po.j r14 = ry0.C0889j.this
                ty0.g r14 = ry0.C0889j.f2(r14)
                Po.j r15 = ry0.C0889j.this
                Ro.l r1 = r11.E
                java.lang.String r1 = r1.getName()
                java.lang.String r15 = ry0.C0889j.b2(r15, r1, r5)
                r11.C = r2
                java.lang.Object r14 = r14.w(r15, r11)
                if (r14 != r0) goto L97
            L96:
                return r0
            L97:
                kotlin.Unit r14 = kotlin.Unit.a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0889j.C0892d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Po.j$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatBotManagingViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatbot.manage.ChatBotManagingViewModel$leaveChatBot$1", f = "ChatBotManagingViewModel.kt", l = {237, 238, 239, 240}, m = "invokeSuspend")
    public static final class C0893e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ long E;
        public final /* synthetic */ String F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0893e(long j, String str, Continuation<? super C0893e> continuation) {
            super(2, continuation);
            this.E = j;
            this.F = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0889j.this.new C0893e(this.E, this.F, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0085, code lost:
        
            if (r12.w(r13, r11) != r0) goto L26;
         */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0071 A[PHI: r11
          0x0071: PHI (r11v2 Po.j$e) = (r11v1 Po.j$e), (r11v4 Po.j$e) binds: [B:21:0x006e, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r12.C
                r2 = 0
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L30
                if (r1 == r6) goto L2c
                if (r1 == r5) goto L27
                if (r1 == r4) goto L22
                if (r1 != r3) goto L1a
                kotlin.ResultKt.b(r13)
                goto L88
            L1a:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L22:
                kotlin.ResultKt.b(r13)
                r11 = r12
                goto L71
            L27:
                kotlin.ResultKt.b(r13)
                r11 = r12
                goto L5e
            L2c:
                kotlin.ResultKt.b(r13)
                goto L46
            L30:
                kotlin.ResultKt.b(r13)
                Po.j r13 = ry0.C0889j.this
                ty0.g r13 = ry0.C0889j.l2(r13)
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.a(r6)
                r12.C = r6
                java.lang.Object r13 = r13.w(r1, r12)
                if (r13 != r0) goto L46
                goto L87
            L46:
                Po.j r13 = ry0.C0889j.this
                No.b r6 = ry0.C0889j.d2(r13)
                long r7 = r12.E
                Po.j r13 = ry0.C0889j.this
                long r9 = r13.getChatRoomId()
                r12.C = r5
                r11 = r12
                java.lang.Object r12 = r6.h(r7, r9, r11)
                if (r12 != r0) goto L5e
                goto L87
            L5e:
                Po.j r12 = ry0.C0889j.this
                ty0.g r12 = ry0.C0889j.l2(r12)
                java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.Boxing.a(r2)
                r11.C = r4
                java.lang.Object r12 = r12.w(r13, r11)
                if (r12 != r0) goto L71
                goto L87
            L71:
                Po.j r12 = ry0.C0889j.this
                ty0.g r12 = ry0.C0889j.f2(r12)
                Po.j r13 = ry0.C0889j.this
                java.lang.String r1 = r11.F
                java.lang.String r13 = ry0.C0889j.b2(r13, r1, r2)
                r11.C = r3
                java.lang.Object r12 = r12.w(r13, r11)
                if (r12 != r0) goto L88
            L87:
                return r0
            L88:
                kotlin.Unit r12 = kotlin.Unit.a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0889j.C0893e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Po.j$f, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatBotManagingViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatbot.manage.ChatBotManagingViewModel$loadChatBots$1", f = "ChatBotManagingViewModel.kt", l = {110, 111, 114, 130, 131}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C0894f extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public Object C;
        public int D;

        public C0894f(Continuation<? super C0894f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0889j.this.new C0894f(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:40:0x00fc, code lost:
        
            if (r11.w(r1, r10) != r0) goto L42;
         */
        /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0089 A[PHI: r1 r11
          0x0089: PHI (r1v4 Po.j) = (r1v3 Po.j), (r1v11 Po.j) binds: [B:27:0x0085, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE]
          0x0089: PHI (r11v13 java.lang.Object) = (r11v11 java.lang.Object), (r11v0 java.lang.Object) binds: [B:27:0x0085, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00ac  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00ec  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 258
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C0889j.C0894f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Po.j$g */
    /* JADX INFO: compiled from: ChatBotManagingViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class g extends FunctionReferenceImpl implements Function0<Unit> {
        public g(Object obj) {
            super(0, obj, C0889j.class, "sendServiceInfo", "sendServiceInfo()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m9invoke();
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m9invoke() {
            ((C0889j) ((CallableReference) this).receiver).U2();
        }
    }

    /* JADX INFO: renamed from: Po.j$h, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatBotManagingViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatbot.manage.ChatBotManagingViewModel$onClickProfile$1", f = "ChatBotManagingViewModel.kt", l = {250}, m = "invokeSuspend")
    public static final class C0895h extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ ChatBotModel E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0895h(ChatBotModel chatBotModel, Continuation<? super C0895h> continuation) {
            super(2, continuation);
            this.E = chatBotModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0889j.this.new C0895h(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                ty0.g gVar = C0889j.this._goToChatBotGuide;
                ChatBotModel chatBotModel = this.E;
                this.C = 1;
                if (gVar.w(chatBotModel, this) == objF) {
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

    /* JADX INFO: renamed from: Po.j$i, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatBotManagingViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatbot.manage.ChatBotManagingViewModel$sendServiceInfo$1", f = "ChatBotManagingViewModel.kt", l = {203}, m = "invokeSuspend")
    public static final class C0896i extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public C0896i(Continuation<? super C0896i> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0889j.this.new C0896i(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                ty0.g gVar = C0889j.this._showServiceInfo;
                Unit unit = Unit.a;
                this.C = 1;
                if (gVar.w(unit, this) == objF) {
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

    /* JADX INFO: renamed from: Po.j$j, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Po/j$j", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C0116j extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public final /* synthetic */ C0889j C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0116j(CoroutineExceptionHandler.a aVar, C0889j c0889j) {
            super(aVar);
            this.C = c0889j;
        }

        public void handleException(CoroutineContext context, Throwable exception) {
            i.d(j0.a(this.C), (CoroutineContext) null, (O) null, this.C.new C0890b(exception, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: Po.j$k */
    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Po/j$k", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class k extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public final /* synthetic */ C0889j C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(CoroutineExceptionHandler.a aVar, C0889j c0889j) {
            super(aVar);
            this.C = c0889j;
        }

        public void handleException(CoroutineContext context, Throwable exception) {
            i.d(j0.a(this.C), (CoroutineContext) null, (O) null, this.C.new M(exception, null), 3, (Object) null);
        }
    }

    public C0889j() {
        androidx.lifecycle.M<ChatBotListUiModel> m = new androidx.lifecycle.M<>();
        this._chatBotListModels = m;
        this.chatBotListModels = m;
        this.chatBotListResponse = CollectionsKt.emptyList();
        this.addedChatBotList = CollectionsKt.emptyList();
        ty0.g<l> gVarB = j.b(0, (ty0.a) null, (Function1) null, 7, (Object) null);
        this._chatBotDeleteCandidate = gVarB;
        this.chatBotDeleteCandidate = uy0.i.i0(gVarB);
        ty0.g<Boolean> gVarB2 = j.b(0, (ty0.a) null, (Function1) null, 7, (Object) null);
        this._nowLoading = gVarB2;
        this.nowLoading = uy0.i.i0(gVarB2);
        ty0.g<ChatBotModel> gVarB3 = j.b(0, (ty0.a) null, (Function1) null, 7, (Object) null);
        this._goToChatBotGuide = gVarB3;
        this.goToChatBotGuide = uy0.i.i0(gVarB3);
        ty0.g<String> gVarB4 = j.b(0, (ty0.a) null, (Function1) null, 7, (Object) null);
        this._announceA11yDescAndGoToChatRoom = gVarB4;
        this.announceA11yDescAndGoToChatRoom = uy0.i.i0(gVarB4);
        ty0.g<String> gVarB5 = j.b(0, (ty0.a) null, (Function1) null, 7, (Object) null);
        this._errorMsg = gVarB5;
        this.errorMsg = uy0.i.i0(gVarB5);
        ty0.g<String> gVarB6 = j.b(0, (ty0.a) null, (Function1) null, 7, (Object) null);
        this._invalidReason = gVarB6;
        this.invalidReason = uy0.i.i0(gVarB6);
        ty0.g<String> gVarB7 = j.b(0, (ty0.a) null, (Function1) null, 7, (Object) null);
        this._simpleErrorMsg = gVarB7;
        this.simpleErrorMsg = uy0.i.i0(gVarB7);
        ty0.g<Ro.g> gVarB8 = j.b(0, (ty0.a) null, (Function1) null, 7, (Object) null);
        this._chatBotNetworkState = gVarB8;
        this.chatBotNetworkState = uy0.i.i0(gVarB8);
        ty0.g<Unit> gVarB9 = j.b(0, (ty0.a) null, (Function1) null, 7, (Object) null);
        this._showServiceInfo = gVarB9;
        this.showServiceInfo = uy0.i.i0(gVarB9);
        this.chatRoomId = -1L;
        this.chatRoom = LazyKt__LazyJVMKt.b(new Function0() { // from class: Po.i
            public final Object invoke() {
                return C0889j.t2(this.C);
            }
        });
        CoroutineExceptionHandler.a aVar = CoroutineExceptionHandler.M0;
        this.apiErrorHandler = new C0116j(aVar, this);
        this.addOrDeleteErrorHandler = new k(aVar, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C2730t C2() {
        return (C2730t) this.chatRoom.getValue();
    }

    public static final C2730t t2(C0889j c0889j) {
        return C2603J0.INSTANCE.j().d0(c0889j.chatRoomId);
    }

    public final uy0.g<Ro.g> A2() {
        return this.chatBotNetworkState;
    }

    /* JADX INFO: renamed from: D2, reason: from getter */
    public final long getChatRoomId() {
        return this.chatRoomId;
    }

    public final uy0.g<String> E2() {
        return this.errorMsg;
    }

    public final uy0.g<ChatBotModel> F2() {
        return this.goToChatBotGuide;
    }

    public final uy0.g<String> G2() {
        return this.invalidReason;
    }

    public final uy0.g<Boolean> H2() {
        return this.nowLoading;
    }

    public final uy0.g<Unit> I2() {
        return this.showServiceInfo;
    }

    public final uy0.g<String> K2() {
        return this.simpleErrorMsg;
    }

    public final void L2() {
        List<Long> listEmptyList;
        C2730t c2730tC2 = C2();
        if (c2730tC2 == null || (listEmptyList = c2730tC2.V()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        this.addedChatBotList = listEmptyList;
    }

    public final void M2(l chatBot) {
        Intrinsics.j(chatBot, "chatBot");
        i.d(j0.a(this), this.addOrDeleteErrorHandler, (O) null, new C0892d(chatBot, null), 2, (Object) null);
    }

    public final boolean N2(long chatBotProfileId) {
        return this.addedChatBotList.contains(Long.valueOf(chatBotProfileId));
    }

    public final void O2(long chatBotProfileId, String chatBotName) {
        Intrinsics.j(chatBotName, "chatBotName");
        i.d(j0.a(this), this.addOrDeleteErrorHandler, (O) null, new C0893e(chatBotProfileId, chatBotName, null), 2, (Object) null);
    }

    public final void P2() {
        i.d(j0.a(this), this.apiErrorHandler, (O) null, new C0894f(null), 2, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<Ro.e> Q2(java.util.List<com.kakao.talk.chatbot.model.ChatBotModel> r11, java.util.List<com.kakao.talk.chatbot.model.ChatBotModel> r12) {
        /*
            Method dump skipped, instruction units count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C0889j.Q2(java.util.List, java.util.List):java.util.List");
    }

    public final Ro.j R2(String title, boolean useDivider) {
        return new Ro.j(title, useDivider);
    }

    public final void S2(long chatBotProfileId) {
        Object next;
        Iterator<T> it = this.chatBotListResponse.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((ChatBotModel) next).getProfileId() == chatBotProfileId) {
                    break;
                }
            }
        }
        ChatBotModel chatBotModel = (ChatBotModel) next;
        if (chatBotModel == null) {
            return;
        }
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0895h(chatBotModel, null), 3, (Object) null);
    }

    public final Object T2(Throwable th, ty0.g<String> gVar, Continuation<? super Unit> continuation) {
        if (!(th instanceof TalkStatusError)) {
            String string = App.I.a().getString(2132017773);
            Intrinsics.i(string, "getString(...)");
            Object objW = gVar.w(string, continuation);
            return objW == a.f() ? objW : Unit.a;
        }
        String strE = ((TalkStatusError) th).e();
        String string2 = App.I.a().getString(2132017784);
        Intrinsics.i(string2, "getString(...)");
        if (strE == null || strE.length() == 0) {
            strE = string2;
        }
        Object objW2 = gVar.w(strE, continuation);
        return objW2 == a.f() ? objW2 : Unit.a;
    }

    public final void U2() {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0896i(null), 3, (Object) null);
    }

    public final void V2(long j) {
        this.chatRoomId = j;
    }

    public final String s2(String chatBotName, boolean isAdded) {
        if (!P40.a.a.j()) {
            return "";
        }
        String strB = com.kakao.talk.myprofile.data.a.a.g().b();
        String strA = U1.a(chatBotName);
        String str = chatBotName + " " + (strA != null ? strA : "");
        String string = isAdded ? App.I.a().getString(2132017767, strB, str) : App.I.a().getString(2132017771, strB, str);
        Intrinsics.g(string);
        return string;
    }

    public final void u2(l chatBot) {
        Intrinsics.j(chatBot, "chatBot");
        EnumC1925a.A071.action(4).e("pfid", String.valueOf(chatBot.getProfileId())).h();
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new C0891c(chatBot, null), 3, (Object) null);
    }

    public final uy0.g<String> v2() {
        return this.announceA11yDescAndGoToChatRoom;
    }

    public final uy0.g<l> w2() {
        return this.chatBotDeleteCandidate;
    }

    public final H<ChatBotListUiModel> x2() {
        return this.chatBotListModels;
    }
}
