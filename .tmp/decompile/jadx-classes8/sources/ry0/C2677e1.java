package ry0;

import Cj.c;
import Cj.f;
import Xq.y2;
import Yt.ExpiringChatRoomListItemInfo;
import com.kakao.talk.kanana.model.KananaLastMessageResponse;
import com.kakao.talk.notificationcenter.domain.model.SocialNotiLastMessage;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.A0;
import ry0.C1155g;
import ry0.C1577b;
import ry0.N;
import ry0.V0;
import ry0.d0;
import uy0.B;
import uy0.G;
import uy0.I;
import uy0.M;
import uy0.Q;

/* JADX INFO: renamed from: hp.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LocalChatRepositoryImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR!\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00188VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010 \u001a\u0004\b!\u0010\u001dR\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R#\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0\u00188VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b)\u0010 \u001a\u0004\b*\u0010\u001dR#\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0\u00188VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\u001dR#\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000#8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b1\u0010 \u001a\u0004\b2\u00103R \u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050#0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R#\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010 \u001a\u0004\b<\u0010=R\"\u0010@\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010:0#0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00107R\"\u0010B\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010:0#0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00107R&\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050\u0004098\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010=R&\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0\u0004098\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010D\u001a\u0004\b\u000e\u0010=R&\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0\u0004098\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010D\u001a\u0004\b\t\u0010=R \u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050#0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00107R&\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050\u0004098\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u0010D\u001a\u0004\b\u001a\u0010=¨\u0006K"}, d2 = {"Lhp/e1;", "Lhp/Y0;", "<init>", "()V", "", "Lcom/kakao/talk/activity/main/chatroom/c;", "t", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lry0/M;", "b", "Lry0/M;", "scope", "Luy0/B;", "", "c", "Luy0/B;", "d", "()Luy0/B;", "silentChatRoomChangeFlow", "Lw00/h;", "Lw00/h;", "f", "()Lw00/h;", "getChatRoomListChatThreadUseCase", "Luy0/Q;", "Lu00/a;", "e", "Luy0/Q;", "q", "()Luy0/Q;", "chatThreadUpdatedFlow", "LpN/a;", "Lkotlin/Lazy;", "p", "cecallFlow", "Luy0/g;", "", "g", "Luy0/g;", "expiringMediaEnabled", "LYt/c;", "h", "r", "expiringMediaChatRoom", "Lcom/kakao/talk/notificationcenter/domain/model/SocialNotiLastMessage;", "i", "v", "socialNotificationFlow", "Lcom/kakao/talk/kanana/model/KananaLastMessageResponse;", "j", "s", "()Luy0/g;", "kananaChatFlow", "LCj/c;", "k", "Ljava/util/List;", "localChatRoomUpdaterFlows", "Luy0/G;", "Lhp/t;", "l", "u", "()Luy0/G;", "silentChatRoom", "m", "localChatRoomFlows", "n", "localChatRoomWithSilentFlows", "o", "Luy0/G;", "a", "localChatRoomUpdatersFlow", "localChatRoomListFlow", "localChatRoomListWithSilentFlow", "localChatRoomUpdaterFlowsWithNotInFolder", "localChatRoomUpdatersFlowWithNotInFolder", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2677e1 implements InterfaceC2634Y0 {
    public static final C2677e1 a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final ry0.M scope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final B<Unit> silentChatRoomChangeFlow;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final w00.h getChatRoomListChatThreadUseCase;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Q<u00.a> chatThreadUpdatedFlow;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Lazy cecallFlow;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final uy0.g<Boolean> expiringMediaEnabled;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Lazy expiringMediaChatRoom;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Lazy socialNotificationFlow;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Lazy kananaChatFlow;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final List<uy0.g<c>> localChatRoomUpdaterFlows;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Lazy silentChatRoom;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final List<uy0.g<C2730t>> localChatRoomFlows;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public static final List<uy0.g<C2730t>> localChatRoomWithSilentFlows;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final G<List<c>> localChatRoomUpdatersFlow;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public static final G<List<C2730t>> localChatRoomListFlow;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public static final G<List<C2730t>> localChatRoomListWithSilentFlow;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public static final List<uy0.g<c>> localChatRoomUpdaterFlowsWithNotInFolder;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public static final G<List<c>> localChatRoomUpdatersFlowWithNotInFolder;
    public static final int t;

    /* JADX INFO: renamed from: hp.e1$a */
    /* JADX INFO: compiled from: LocalChatRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a extends AdaptedFunctionReference implements Function3<Integer, Boolean, Continuation<? super Pair<? extends Integer, ? extends Boolean>>, Object>, SuspendFunction {
        public static final a C = new a();

        public a() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        public final Object a(int i, Boolean bool, Continuation<? super Pair<Integer, Boolean>> continuation) {
            return C2677e1.o(i, bool, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a(((Number) obj).intValue(), (Boolean) obj2, (Continuation) obj3);
        }
    }

    /* JADX INFO: renamed from: hp.e1$b */
    /* JADX INFO: compiled from: LocalChatRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"", "noti", "", "expiringMediaEnabled", "debugEnable", "Lkotlin/Pair;", "", "<destruct>", "LYt/c;", "<anonymous>", "(JZZLkotlin/Pair;)LYt/c;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$expiringMediaChatRoom$2$4", f = "LocalChatRepositoryImpl.kt", l = {108, 112, 250, 118}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class b extends SuspendLambda implements Function5<Long, Boolean, Boolean, Pair<? extends Integer, ? extends Boolean>, Continuation<? super ExpiringChatRoomListItemInfo>, Object> {
        public int C;
        public int D;
        public int E;
        public int F;
        public /* synthetic */ Object G;
        public /* synthetic */ boolean H;
        public /* synthetic */ Object I;
        public /* synthetic */ Object J;

        public b(Continuation<? super b> continuation) {
            super(5, continuation);
        }

        public final Object a(Long l, boolean z, Boolean bool, Pair<Integer, Boolean> pair, Continuation<? super ExpiringChatRoomListItemInfo> continuation) {
            b bVar = new b(continuation);
            bVar.G = l;
            bVar.H = z;
            bVar.I = bool;
            bVar.J = pair;
            return bVar.invokeSuspend(Unit.a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return a((Long) obj, ((Boolean) obj2).booleanValue(), (Boolean) obj3, (Pair) obj4, (Continuation) obj5);
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x00ec A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:9:0x002c, B:55:0x013a, B:58:0x0144, B:63:0x0151, B:67:0x0158, B:16:0x0054, B:51:0x011d, B:19:0x0067, B:41:0x00ec, B:45:0x00fd, B:68:0x0160, B:69:0x0167, B:22:0x0077, B:34:0x00ca, B:36:0x00d2, B:70:0x0168, B:71:0x016d, B:25:0x00a2, B:28:0x00a8, B:30:0x00b2, B:72:0x016e, B:73:0x0173, B:74:0x0174, B:75:0x0179), top: B:82:0x0010 }] */
        /* JADX WARN: Removed duplicated region for block: B:50:0x011c  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0136  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0142  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x014f  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0155  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0157  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0160 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:9:0x002c, B:55:0x013a, B:58:0x0144, B:63:0x0151, B:67:0x0158, B:16:0x0054, B:51:0x011d, B:19:0x0067, B:41:0x00ec, B:45:0x00fd, B:68:0x0160, B:69:0x0167, B:22:0x0077, B:34:0x00ca, B:36:0x00d2, B:70:0x0168, B:71:0x016d, B:25:0x00a2, B:28:0x00a8, B:30:0x00b2, B:72:0x016e, B:73:0x0173, B:74:0x0174, B:75:0x0179), top: B:82:0x0010 }] */
        /* JADX WARN: Removed duplicated region for block: B:80:0x018b  */
        /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 397
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2677e1.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: hp.e1$c, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: LocalChatRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Luy0/h;", "LYt/c;", "", "it", "", "<anonymous>", "(Luy0/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$expiringMediaChatRoom$2$5", f = "LocalChatRepositoryImpl.kt", l = {123}, m = "invokeSuspend")
    public static final class h extends SuspendLambda implements Function3<uy0.h<? super ExpiringChatRoomListItemInfo>, Throwable, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;

        public h(Continuation<? super h> continuation) {
            super(3, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                uy0.h hVar = (uy0.h) this.D;
                this.C = 1;
                if (hVar.emit((Object) null, this) == objF) {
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

        public final Object invoke(uy0.h<? super ExpiringChatRoomListItemInfo> hVar, Throwable th, Continuation<? super Unit> continuation) {
            h hVar2 = new h(continuation);
            hVar2.D = hVar;
            return hVar2.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: hp.e1$d */
    /* JADX INFO: compiled from: LocalChatRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "laboratoryEnable", "expiringMediaEnabled", "Lsk/b;", "labItem", "<anonymous>", "(ZZLsk/b;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$expiringMediaEnabled$1", f = "LocalChatRepositoryImpl.kt", l = {}, m = "invokeSuspend")
    public static final class d extends SuspendLambda implements Function4<Boolean, Boolean, sk.b, Continuation<? super Boolean>, Object> {
        public int C;
        public /* synthetic */ boolean D;
        public /* synthetic */ Object E;
        public /* synthetic */ Object F;

        public d(Continuation<? super d> continuation) {
            super(4, continuation);
        }

        public final Object a(boolean z, Boolean bool, sk.b bVar, Continuation<? super Boolean> continuation) {
            d dVar = new d(continuation);
            dVar.D = z;
            dVar.E = bool;
            dVar.F = bVar;
            return dVar.invokeSuspend(Unit.a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return a(((Boolean) obj).booleanValue(), (Boolean) obj2, (sk.b) obj3, (Continuation) obj4);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            boolean z = this.D;
            Boolean bool = (Boolean) this.E;
            sk.b bVar = (sk.b) this.F;
            boolean z2 = false;
            boolean z3 = bool != null && bool.booleanValue();
            if (bVar != null) {
                if (bVar.d() == sk.c.LAB) {
                    z2 = z3 && z;
                } else {
                    z2 = z3;
                }
            }
            return Boxing.a(z2);
        }
    }

    /* JADX INFO: renamed from: hp.e1$e */
    /* JADX INFO: compiled from: LocalChatRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl", f = "LocalChatRepositoryImpl.kt", l = {232, 243, 245}, m = "getLocalChatRoomList")
    public static final class e extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C2677e1.this.t(this);
        }
    }

    /* JADX INFO: renamed from: hp.e1$f, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: LocalChatRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lry0/M;", "", "LCj/c;", "<anonymous>", "(Lry0/M;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$getLocalChatRoomList$localChatRoomListUpdater$1", f = "LocalChatRepositoryImpl.kt", l = {242}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super List<? extends c>>, Object> {
        public int C;

        /* JADX INFO: renamed from: hp.e1$f$a */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements uy0.g<List<? extends c>> {
            public final /* synthetic */ uy0.g C;

            /* JADX INFO: renamed from: hp.e1$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class C0390a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;

                /* JADX INFO: renamed from: hp.e1$f$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$getLocalChatRoomList$localChatRoomListUpdater$1$invokeSuspend$$inlined$filter$1$2", f = "LocalChatRepositoryImpl.kt", l = {50}, m = "emit")
                public static final class C0391a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0391a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return C0390a.this.emit(null, this);
                    }
                }

                public C0390a(uy0.h hVar) {
                    this.C = hVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:31:0x0075  */
                /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
                /* JADX WARN: Removed duplicated region for block: B:43:0x00a2 A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:46:0x0096 A[EDGE_INSN: B:46:0x0096->B:39:0x0096 BREAK  A[LOOP:0: B:32:0x0079->B:49:0x0079], SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
                    /*
                        r8 = this;
                        boolean r0 = r10 instanceof ry0.C2677e1.M.a.C0390a.C0391a
                        if (r0 == 0) goto L13
                        r0 = r10
                        hp.e1$f$a$a$a r0 = (ry0.C2677e1.M.a.C0390a.C0391a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        hp.e1$f$a$a$a r0 = new hp.e1$f$a$a$a
                        r0.<init>(r10)
                    L18:
                        java.lang.Object r10 = r0.C
                        java.lang.Object r1 = rx0.a.f()
                        int r2 = r0.D
                        r3 = 1
                        if (r2 == 0) goto L32
                        if (r2 != r3) goto L2a
                        kotlin.ResultKt.b(r10)
                        goto La3
                    L2a:
                        java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                        java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                        r8.<init>(r9)
                        throw r8
                    L32:
                        kotlin.ResultKt.b(r10)
                        uy0.h r8 = r8.C
                        r10 = r9
                        java.util.List r10 = (java.util.List) r10
                        java.lang.Iterable r10 = (java.lang.Iterable) r10
                        boolean r2 = r10 instanceof java.util.Collection
                        r4 = 0
                        if (r2 == 0) goto L4c
                        r5 = r10
                        java.util.Collection r5 = (java.util.Collection) r5
                        boolean r5 = r5.isEmpty()
                        if (r5 == 0) goto L4c
                    L4a:
                        r5 = r4
                        goto L69
                    L4c:
                        java.util.Iterator r5 = r10.iterator()
                    L50:
                        boolean r6 = r5.hasNext()
                        if (r6 == 0) goto L4a
                        java.lang.Object r6 = r5.next()
                        Cj.c r6 = (Cj.c) r6
                        boolean r7 = r6 instanceof Cj.j
                        if (r7 == 0) goto L50
                        Cj.j r6 = (Cj.j) r6
                        u00.a r6 = r6.d()
                        if (r6 == 0) goto L50
                        r5 = r3
                    L69:
                        if (r2 == 0) goto L75
                        r2 = r10
                        java.util.Collection r2 = (java.util.Collection) r2
                        boolean r2 = r2.isEmpty()
                        if (r2 == 0) goto L75
                        goto L96
                    L75:
                        java.util.Iterator r10 = r10.iterator()
                    L79:
                        boolean r2 = r10.hasNext()
                        if (r2 == 0) goto L96
                        java.lang.Object r2 = r10.next()
                        Cj.c r2 = (Cj.c) r2
                        boolean r6 = r2 instanceof Cj.a
                        if (r6 == 0) goto L79
                        Cj.a r2 = (Cj.a) r2
                        pN.a r2 = r2.d()
                        boolean r2 = r2.d()
                        if (r2 == 0) goto L79
                        r4 = r3
                    L96:
                        if (r5 == 0) goto La3
                        if (r4 == 0) goto La3
                        r0.D = r3
                        java.lang.Object r8 = r8.emit(r9, r0)
                        if (r8 != r1) goto La3
                        return r1
                    La3:
                        kotlin.Unit r8 = kotlin.Unit.a
                        return r8
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ry0.C2677e1.M.a.C0390a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public a(uy0.g gVar) {
                this.C = gVar;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new C0390a(hVar), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            a aVar = new a(C2677e1.a.e());
            this.C = 1;
            Object objG = uy0.i.G(aVar, this);
            return objG == objF ? objF : objG;
        }

        public final Object invoke(ry0.M m, Continuation<? super List<? extends c>> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: hp.e1$g */
    /* JADX INFO: compiled from: LocalChatRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/kakao/talk/kanana/model/KananaLastMessageResponse;", "response", "isSubDevice", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$kananaChatFlow$2$1", f = "LocalChatRepositoryImpl.kt", l = {}, m = "invokeSuspend")
    public static final class g extends SuspendLambda implements Function3<KananaLastMessageResponse, Boolean, Continuation<? super KananaLastMessageResponse>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public /* synthetic */ boolean E;

        public g(Continuation<? super g> continuation) {
            super(3, continuation);
        }

        public final Object a(KananaLastMessageResponse kananaLastMessageResponse, boolean z, Continuation<? super KananaLastMessageResponse> continuation) {
            g gVar = new g(continuation);
            gVar.D = kananaLastMessageResponse;
            gVar.E = z;
            return gVar.invokeSuspend(Unit.a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((KananaLastMessageResponse) obj, ((Boolean) obj2).booleanValue(), (Continuation) obj3);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            KananaLastMessageResponse kananaLastMessageResponse = (KananaLastMessageResponse) this.D;
            if (this.E) {
                return null;
            }
            return kananaLastMessageResponse;
        }
    }

    /* JADX INFO: renamed from: hp.e1$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C2678h implements uy0.g<C2730t> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: hp.e1$h$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: hp.e1$h$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$silentChatRoom_delegate$lambda$12$$inlined$map$1$2", f = "LocalChatRepositoryImpl.kt", l = {50}, m = "emit")
            public static final class C0392a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0392a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof ry0.C2677e1.C2678h.a.C0392a
                    if (r0 == 0) goto L13
                    r0 = r6
                    hp.e1$h$a$a r0 = (ry0.C2677e1.C2678h.a.C0392a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    hp.e1$h$a$a r0 = new hp.e1$h$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L4f
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    boolean r5 = r5.booleanValue()
                    if (r5 == 0) goto L40
                    r5 = 0
                    goto L46
                L40:
                    hp.t$a r5 = ry0.C2730t.INSTANCE
                    hp.t r5 = r5.j()
                L46:
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L4f
                    return r1
                L4f:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2677e1.C2678h.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C2678h(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: hp.e1$i */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class i implements uy0.g<List<? extends c>> {
        public final /* synthetic */ uy0.g[] C;

        /* JADX INFO: renamed from: hp.e1$i$a */
        /* JADX INFO: compiled from: Zip.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Function0<c[]> {
            public final /* synthetic */ uy0.g[] C;

            public a(uy0.g[] gVarArr) {
                this.C = gVarArr;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final c[] invoke() {
                return new c[this.C.length];
            }
        }

        /* JADX INFO: renamed from: hp.e1$i$b */
        /* JADX INFO: compiled from: Zip.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"R", "T", "Luy0/h;", "", "it", "", "<anonymous>", "(Luy0/h;Lkotlin/Array;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$special$$inlined$combine$1$3", f = "LocalChatRepositoryImpl.kt", l = {234}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class b extends SuspendLambda implements Function3<uy0.h<? super List<? extends c>>, c[], Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public /* synthetic */ Object E;

            public b(Continuation continuation) {
                super(3, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(uy0.h<? super List<? extends c>> hVar, c[] cVarArr, Continuation<? super Unit> continuation) {
                b bVar = new b(continuation);
                bVar.D = hVar;
                bVar.E = cVarArr;
                return bVar.invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    uy0.h hVar = (uy0.h) this.D;
                    List listT1 = ArraysKt___ArraysKt.T1((c[]) ((Object[]) this.E));
                    this.C = 1;
                    if (hVar.emit(listT1, this) == objF) {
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
        }

        public i(uy0.g[] gVarArr) {
            this.C = gVarArr;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            uy0.g[] gVarArr = this.C;
            Object objA = vy0.k.a(hVar, gVarArr, new a(gVarArr), new b(null), continuation);
            return objA == rx0.a.f() ? objA : Unit.a;
        }
    }

    /* JADX INFO: renamed from: hp.e1$j */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class j implements uy0.g<List<? extends C2730t>> {
        public final /* synthetic */ uy0.g[] C;

        /* JADX INFO: renamed from: hp.e1$j$a */
        /* JADX INFO: compiled from: Zip.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Function0<C2730t[]> {
            public final /* synthetic */ uy0.g[] C;

            public a(uy0.g[] gVarArr) {
                this.C = gVarArr;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C2730t[] invoke() {
                return new C2730t[this.C.length];
            }
        }

        /* JADX INFO: renamed from: hp.e1$j$b */
        /* JADX INFO: compiled from: Zip.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"R", "T", "Luy0/h;", "", "it", "", "<anonymous>", "(Luy0/h;Lkotlin/Array;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$special$$inlined$combine$2$3", f = "LocalChatRepositoryImpl.kt", l = {288}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class b extends SuspendLambda implements Function3<uy0.h<? super List<? extends C2730t>>, C2730t[], Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public /* synthetic */ Object E;

            public b(Continuation continuation) {
                super(3, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(uy0.h<? super List<? extends C2730t>> hVar, C2730t[] c2730tArr, Continuation<? super Unit> continuation) {
                b bVar = new b(continuation);
                bVar.D = hVar;
                bVar.E = c2730tArr;
                return bVar.invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    uy0.h hVar = (uy0.h) this.D;
                    List listS0 = ArraysKt___ArraysKt.s0((C2730t[]) ((Object[]) this.E));
                    this.C = 1;
                    if (hVar.emit(listS0, this) == objF) {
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
        }

        public j(uy0.g[] gVarArr) {
            this.C = gVarArr;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            uy0.g[] gVarArr = this.C;
            Object objA = vy0.k.a(hVar, gVarArr, new a(gVarArr), new b(null), continuation);
            return objA == rx0.a.f() ? objA : Unit.a;
        }
    }

    /* JADX INFO: renamed from: hp.e1$k */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class k implements uy0.g<List<? extends C2730t>> {
        public final /* synthetic */ uy0.g[] C;

        /* JADX INFO: renamed from: hp.e1$k$a */
        /* JADX INFO: compiled from: Zip.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Function0<C2730t[]> {
            public final /* synthetic */ uy0.g[] C;

            public a(uy0.g[] gVarArr) {
                this.C = gVarArr;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C2730t[] invoke() {
                return new C2730t[this.C.length];
            }
        }

        /* JADX INFO: renamed from: hp.e1$k$b */
        /* JADX INFO: compiled from: Zip.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"R", "T", "Luy0/h;", "", "it", "", "<anonymous>", "(Luy0/h;Lkotlin/Array;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$special$$inlined$combine$3$3", f = "LocalChatRepositoryImpl.kt", l = {288}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class b extends SuspendLambda implements Function3<uy0.h<? super List<? extends C2730t>>, C2730t[], Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public /* synthetic */ Object E;

            public b(Continuation continuation) {
                super(3, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(uy0.h<? super List<? extends C2730t>> hVar, C2730t[] c2730tArr, Continuation<? super Unit> continuation) {
                b bVar = new b(continuation);
                bVar.D = hVar;
                bVar.E = c2730tArr;
                return bVar.invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    uy0.h hVar = (uy0.h) this.D;
                    List listS0 = ArraysKt___ArraysKt.s0((C2730t[]) ((Object[]) this.E));
                    this.C = 1;
                    if (hVar.emit(listS0, this) == objF) {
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
        }

        public k(uy0.g[] gVarArr) {
            this.C = gVarArr;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            uy0.g[] gVarArr = this.C;
            Object objA = vy0.k.a(hVar, gVarArr, new a(gVarArr), new b(null), continuation);
            return objA == rx0.a.f() ? objA : Unit.a;
        }
    }

    /* JADX INFO: renamed from: hp.e1$l */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class l implements uy0.g<List<? extends c>> {
        public final /* synthetic */ uy0.g[] C;

        /* JADX INFO: renamed from: hp.e1$l$a */
        /* JADX INFO: compiled from: Zip.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Function0<c[]> {
            public final /* synthetic */ uy0.g[] C;

            public a(uy0.g[] gVarArr) {
                this.C = gVarArr;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final c[] invoke() {
                return new c[this.C.length];
            }
        }

        /* JADX INFO: renamed from: hp.e1$l$b */
        /* JADX INFO: compiled from: Zip.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"R", "T", "Luy0/h;", "", "it", "", "<anonymous>", "(Luy0/h;Lkotlin/Array;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$special$$inlined$combine$4$3", f = "LocalChatRepositoryImpl.kt", l = {234}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class b extends SuspendLambda implements Function3<uy0.h<? super List<? extends c>>, c[], Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public /* synthetic */ Object E;

            public b(Continuation continuation) {
                super(3, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(uy0.h<? super List<? extends c>> hVar, c[] cVarArr, Continuation<? super Unit> continuation) {
                b bVar = new b(continuation);
                bVar.D = hVar;
                bVar.E = cVarArr;
                return bVar.invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    uy0.h hVar = (uy0.h) this.D;
                    List listT1 = ArraysKt___ArraysKt.T1((c[]) ((Object[]) this.E));
                    this.C = 1;
                    if (hVar.emit(listT1, this) == objF) {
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
        }

        public l(uy0.g[] gVarArr) {
            this.C = gVarArr;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            uy0.g[] gVarArr = this.C;
            Object objA = vy0.k.a(hVar, gVarArr, new a(gVarArr), new b(null), continuation);
            return objA == rx0.a.f() ? objA : Unit.a;
        }
    }

    /* JADX INFO: renamed from: hp.e1$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C2679m implements uy0.g<Boolean> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: hp.e1$m$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: hp.e1$m$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$special$$inlined$map$1$2", f = "LocalChatRepositoryImpl.kt", l = {50}, m = "emit")
            public static final class C0393a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0393a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof ry0.C2677e1.C2679m.a.C0393a
                    if (r0 == 0) goto L13
                    r0 = r6
                    hp.e1$m$a$a r0 = (ry0.C2677e1.C2679m.a.C0393a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    hp.e1$m$a$a r0 = new hp.e1$m$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L61
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    boolean r5 = r5.booleanValue()
                    com.kakao.talk.activity.main.d r6 = com.kakao.talk.activity.main.d.a
                    boolean r6 = r6.B()
                    r2 = 0
                    if (r6 == 0) goto L51
                    if (r5 != 0) goto L4f
                    Nl.E1 r5 = Nl.E1.a
                    boolean r5 = r5.c()
                    if (r5 == 0) goto L54
                L4f:
                    r2 = r3
                    goto L54
                L51:
                    if (r5 == 0) goto L54
                    goto L4f
                L54:
                    java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r2)
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L61
                    return r1
                L61:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2677e1.C2679m.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C2679m(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: hp.e1$n */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class n implements uy0.g<C2730t> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: hp.e1$n$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: hp.e1$n$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$special$$inlined$map$10$2", f = "LocalChatRepositoryImpl.kt", l = {50}, m = "emit")
            public static final class C0394a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0394a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof ry0.C2677e1.n.a.C0394a
                    if (r0 == 0) goto L13
                    r0 = r6
                    hp.e1$n$a$a r0 = (ry0.C2677e1.n.a.C0394a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    hp.e1$n$a$a r0 = new hp.e1$n$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L4b
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    com.kakao.talk.notificationcenter.domain.model.SocialNotiLastMessage r5 = (com.kakao.talk.notificationcenter.domain.model.SocialNotiLastMessage) r5
                    if (r5 == 0) goto L41
                    hp.t$a r5 = ry0.C2730t.INSTANCE
                    hp.t r5 = r5.k()
                    goto L42
                L41:
                    r5 = 0
                L42:
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L4b
                    return r1
                L4b:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2677e1.n.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public n(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: hp.e1$o */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class o implements uy0.g<C2730t> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: hp.e1$o$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: hp.e1$o$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$special$$inlined$map$11$2", f = "LocalChatRepositoryImpl.kt", l = {50}, m = "emit")
            public static final class C0395a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0395a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof ry0.C2677e1.o.a.C0395a
                    if (r0 == 0) goto L13
                    r0 = r6
                    hp.e1$o$a$a r0 = (ry0.C2677e1.o.a.C0395a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    hp.e1$o$a$a r0 = new hp.e1$o$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L4b
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    com.kakao.talk.kanana.model.KananaLastMessageResponse r5 = (com.kakao.talk.kanana.model.KananaLastMessageResponse) r5
                    if (r5 == 0) goto L41
                    hp.t$a r5 = ry0.C2730t.INSTANCE
                    hp.t r5 = r5.g()
                    goto L42
                L41:
                    r5 = 0
                L42:
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L4b
                    return r1
                L4b:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2677e1.o.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public o(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: hp.e1$p */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class p implements uy0.g<Cj.h> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: hp.e1$p$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: hp.e1$p$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$special$$inlined$map$12$2", f = "LocalChatRepositoryImpl.kt", l = {50}, m = "emit")
            public static final class C0396a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0396a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof ry0.C2677e1.p.a.C0396a
                    if (r0 == 0) goto L13
                    r0 = r6
                    hp.e1$p$a$a r0 = (ry0.C2677e1.p.a.C0396a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    hp.e1$p$a$a r0 = new hp.e1$p$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L46
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    hp.t r5 = (ry0.C2730t) r5
                    Cj.h r6 = new Cj.h
                    r6.<init>(r5)
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r6, r0)
                    if (r4 != r1) goto L46
                    return r1
                L46:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2677e1.p.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public p(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: hp.e1$q */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class q implements uy0.g<Cj.e> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: hp.e1$q$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: hp.e1$q$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$special$$inlined$map$2$2", f = "LocalChatRepositoryImpl.kt", l = {50}, m = "emit")
            public static final class C0397a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0397a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof ry0.C2677e1.q.a.C0397a
                    if (r0 == 0) goto L13
                    r0 = r6
                    hp.e1$q$a$a r0 = (ry0.C2677e1.q.a.C0397a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    hp.e1$q$a$a r0 = new hp.e1$q$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L46
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    Yt.c r5 = (Yt.ExpiringChatRoomListItemInfo) r5
                    Cj.e r6 = new Cj.e
                    r6.<init>(r5)
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r6, r0)
                    if (r4 != r1) goto L46
                    return r1
                L46:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2677e1.q.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public q(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: hp.e1$r */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class r implements uy0.g<Cj.a> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: hp.e1$r$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: hp.e1$r$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$special$$inlined$map$3$2", f = "LocalChatRepositoryImpl.kt", l = {50}, m = "emit")
            public static final class C0398a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0398a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof ry0.C2677e1.r.a.C0398a
                    if (r0 == 0) goto L13
                    r0 = r6
                    hp.e1$r$a$a r0 = (ry0.C2677e1.r.a.C0398a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    hp.e1$r$a$a r0 = new hp.e1$r$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L46
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    pN.a r5 = (pN.a) r5
                    Cj.a r6 = new Cj.a
                    r6.<init>(r5)
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r6, r0)
                    if (r4 != r1) goto L46
                    return r1
                L46:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2677e1.r.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public r(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: hp.e1$s */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class s implements uy0.g<Cj.j> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: hp.e1$s$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: hp.e1$s$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$special$$inlined$map$4$2", f = "LocalChatRepositoryImpl.kt", l = {50}, m = "emit")
            public static final class C0399a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0399a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
                /*
                    r11 = this;
                    boolean r0 = r13 instanceof ry0.C2677e1.s.a.C0399a
                    if (r0 == 0) goto L13
                    r0 = r13
                    hp.e1$s$a$a r0 = (ry0.C2677e1.s.a.C0399a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    hp.e1$s$a$a r0 = new hp.e1$s$a$a
                    r0.<init>(r13)
                L18:
                    java.lang.Object r13 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r13)
                    goto L5a
                L29:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r12)
                    throw r11
                L31:
                    kotlin.ResultKt.b(r13)
                    uy0.h r11 = r11.C
                    r7 = r12
                    u00.a r7 = (u00.a) r7
                    Cj.j r4 = new Cj.j
                    com.kakao.talk.activity.main.d r12 = com.kakao.talk.activity.main.d.a
                    boolean r12 = r12.B()
                    if (r12 == 0) goto L47
                    u00.i r12 = u00.i.NORMAL
                L45:
                    r8 = r12
                    goto L4a
                L47:
                    u00.i r12 = u00.i.ALL
                    goto L45
                L4a:
                    r9 = 1
                    r10 = 0
                    r5 = 0
                    r4.<init>(r5, r7, r8, r9, r10)
                    r0.D = r3
                    java.lang.Object r11 = r11.emit(r4, r0)
                    if (r11 != r1) goto L5a
                    return r1
                L5a:
                    kotlin.Unit r11 = kotlin.Unit.a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2677e1.s.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public s(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: hp.e1$t */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class t implements uy0.g<Cj.i> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: hp.e1$t$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: hp.e1$t$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$special$$inlined$map$5$2", f = "LocalChatRepositoryImpl.kt", l = {50}, m = "emit")
            public static final class C0400a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0400a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof ry0.C2677e1.t.a.C0400a
                    if (r0 == 0) goto L13
                    r0 = r6
                    hp.e1$t$a$a r0 = (ry0.C2677e1.t.a.C0400a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    hp.e1$t$a$a r0 = new hp.e1$t$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L46
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    com.kakao.talk.notificationcenter.domain.model.SocialNotiLastMessage r5 = (com.kakao.talk.notificationcenter.domain.model.SocialNotiLastMessage) r5
                    Cj.i r6 = new Cj.i
                    r6.<init>(r5)
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r6, r0)
                    if (r4 != r1) goto L46
                    return r1
                L46:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2677e1.t.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public t(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: hp.e1$u */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class u implements uy0.g<f> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: hp.e1$u$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: hp.e1$u$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$special$$inlined$map$6$2", f = "LocalChatRepositoryImpl.kt", l = {50}, m = "emit")
            public static final class C0401a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0401a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof ry0.C2677e1.u.a.C0401a
                    if (r0 == 0) goto L13
                    r0 = r6
                    hp.e1$u$a$a r0 = (ry0.C2677e1.u.a.C0401a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    hp.e1$u$a$a r0 = new hp.e1$u$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L46
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    com.kakao.talk.kanana.model.KananaLastMessageResponse r5 = (com.kakao.talk.kanana.model.KananaLastMessageResponse) r5
                    Cj.f r6 = new Cj.f
                    r6.<init>(r5)
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r6, r0)
                    if (r4 != r1) goto L46
                    return r1
                L46:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2677e1.u.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public u(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: hp.e1$v */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class v implements uy0.g<C2730t> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: hp.e1$v$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: hp.e1$v$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$special$$inlined$map$7$2", f = "LocalChatRepositoryImpl.kt", l = {50}, m = "emit")
            public static final class C0402a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0402a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof ry0.C2677e1.v.a.C0402a
                    if (r0 == 0) goto L13
                    r0 = r6
                    hp.e1$v$a$a r0 = (ry0.C2677e1.v.a.C0402a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    hp.e1$v$a$a r0 = new hp.e1$v$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L4b
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    Yt.c r5 = (Yt.ExpiringChatRoomListItemInfo) r5
                    if (r5 == 0) goto L41
                    hp.t$a r5 = ry0.C2730t.INSTANCE
                    hp.t r5 = r5.d()
                    goto L42
                L41:
                    r5 = 0
                L42:
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L4b
                    return r1
                L4b:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2677e1.v.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public v(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: hp.e1$w */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class w implements uy0.g<C2730t> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: hp.e1$w$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: hp.e1$w$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$special$$inlined$map$8$2", f = "LocalChatRepositoryImpl.kt", l = {50}, m = "emit")
            public static final class C0403a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0403a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof ry0.C2677e1.w.a.C0403a
                    if (r0 == 0) goto L13
                    r0 = r6
                    hp.e1$w$a$a r0 = (ry0.C2677e1.w.a.C0403a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    hp.e1$w$a$a r0 = new hp.e1$w$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L4f
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    pN.a r5 = (pN.a) r5
                    boolean r5 = r5.d()
                    if (r5 == 0) goto L45
                    hp.t$a r5 = ry0.C2730t.INSTANCE
                    hp.t r5 = r5.a()
                    goto L46
                L45:
                    r5 = 0
                L46:
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L4f
                    return r1
                L4f:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2677e1.w.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public w(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: hp.e1$x */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class x implements uy0.g<C2730t> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: hp.e1$x$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: hp.e1$x$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.LocalChatRepositoryImpl$special$$inlined$map$9$2", f = "LocalChatRepositoryImpl.kt", l = {50}, m = "emit")
            public static final class C0404a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0404a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof ry0.C2677e1.x.a.C0404a
                    if (r0 == 0) goto L13
                    r0 = r8
                    hp.e1$x$a$a r0 = (ry0.C2677e1.x.a.C0404a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    hp.e1$x$a$a r0 = new hp.e1$x$a$a
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r8)
                    goto L4c
                L29:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L31:
                    kotlin.ResultKt.b(r8)
                    uy0.h r6 = r6.C
                    u00.a r7 = (u00.a) r7
                    r8 = 0
                    if (r7 == 0) goto L43
                    hp.t$a r7 = ry0.C2730t.INSTANCE
                    r4 = 0
                    hp.t r8 = ry0.C2730t.Companion.m(r7, r4, r3, r8)
                L43:
                    r0.D = r3
                    java.lang.Object r6 = r6.emit(r8, r0)
                    if (r6 != r1) goto L4c
                    return r1
                L4c:
                    kotlin.Unit r6 = kotlin.Unit.a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2677e1.x.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public x(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    static {
        C2677e1 c2677e1 = new C2677e1();
        a = c2677e1;
        ry0.M mA = N.a(V0.b((A0) null, 1, (Object) null).plus(d0.b()));
        scope = mA;
        silentChatRoomChangeFlow = I.b(1, 0, (ty0.a) null, 6, (Object) null);
        getChatRoomListChatThreadUseCase = new w00.h((v00.a) null, (InterfaceC2634Y0) null, com.kakao.talk.activity.main.d.a.B() ? u00.i.NORMAL : u00.i.ALL, new C2679m(Ol.d.C.i().invoke()), 3, (DefaultConstructorMarker) null);
        chatThreadUpdatedFlow = c2677e1.f().j();
        cecallFlow = LazyKt__LazyJVMKt.b(new Function0() { // from class: hp.Z0
            public final Object invoke() {
                return C2677e1.m();
            }
        });
        expiringMediaEnabled = uy0.i.n(y2.C.L().J().invoke(), C1155g.C.h(), ok.a.a.b(sk.a.ExpiringMedia.getItem().c(), new sk.c[]{sk.c.LAB, sk.c.LIVE}), new d(null));
        expiringMediaChatRoom = LazyKt__LazyJVMKt.b(new Function0() { // from class: hp.a1
            public final Object invoke() {
                return C2677e1.n();
            }
        });
        socialNotificationFlow = LazyKt__LazyJVMKt.b(new Function0() { // from class: hp.b1
            public final Object invoke() {
                return C2677e1.y();
            }
        });
        kananaChatFlow = LazyKt__LazyJVMKt.b(new Function0() { // from class: hp.c1
            public final Object invoke() {
                return C2677e1.w();
            }
        });
        List<uy0.g<c>> listListOf = CollectionsKt.listOf(new uy0.g[]{new q(c2677e1.r()), new r(c2677e1.p()), new s(c2677e1.q()), new t(c2677e1.v()), new u(c2677e1.s())});
        localChatRoomUpdaterFlows = listListOf;
        silentChatRoom = LazyKt__LazyJVMKt.b(new Function0() { // from class: hp.d1
            public final Object invoke() {
                return C2677e1.x();
            }
        });
        List<uy0.g<C2730t>> listListOf2 = CollectionsKt.listOf(new uy0.g[]{new v(c2677e1.r()), new w(c2677e1.p()), new x(c2677e1.q()), new n(c2677e1.v()), new o(c2677e1.s())});
        localChatRoomFlows = listListOf2;
        List<uy0.g<C2730t>> listPlus = CollectionsKt.plus(listListOf2, kotlin.collections.i.listOf(c2677e1.u()));
        localChatRoomWithSilentFlows = listPlus;
        uy0.g[] gVarArr = (uy0.g[]) listListOf.toArray(new uy0.g[0]);
        i iVar = new i((uy0.g[]) Arrays.copyOf(gVarArr, gVarArr.length));
        M.a aVar = uy0.M.a;
        localChatRoomUpdatersFlow = uy0.i.o0(iVar, mA, M.a.b(aVar, 0L, 0L, 2, (Object) null), 1);
        localChatRoomListFlow = uy0.i.o0(new j((uy0.g[]) CollectionsKt.toList(listListOf2).toArray(new uy0.g[0])), mA, M.a.b(aVar, 0L, 0L, 2, (Object) null), 1);
        localChatRoomListWithSilentFlow = uy0.i.o0(new k((uy0.g[]) CollectionsKt.toList(listPlus).toArray(new uy0.g[0])), mA, M.a.b(aVar, 0L, 0L, 2, (Object) null), 1);
        List<uy0.g<c>> listPlus2 = CollectionsKt.plus(listListOf, kotlin.collections.i.listOf(new p(c2677e1.u())));
        localChatRoomUpdaterFlowsWithNotInFolder = listPlus2;
        uy0.g[] gVarArr2 = (uy0.g[]) listPlus2.toArray(new uy0.g[0]);
        localChatRoomUpdatersFlowWithNotInFolder = uy0.i.o0(new l((uy0.g[]) Arrays.copyOf(gVarArr2, gVarArr2.length)), mA, M.a.b(aVar, 0L, 0L, 2, (Object) null), 1);
        t = 8;
    }

    public static final Q m() {
        return uy0.i.r0(yM.t.O().getCecallHistoryFacade().D(), scope, M.a.b(uy0.M.a, 0L, 0L, 2, (Object) null), new pN.a((Integer) null, (String) null, (Integer) null, false, false, 31, (DefaultConstructorMarker) null));
    }

    public static final Q n() {
        C1155g c1155g = C1155g.C;
        return uy0.i.r0(uy0.i.h(uy0.i.o(c1155g.p(), expiringMediaEnabled, c1155g.f(), uy0.i.m(new C1577b(null, null, 3, null).o(), c1155g.u(), a.C), new b(null)), new h(null)), scope, M.a.b(uy0.M.a, 0L, 0L, 2, (Object) null), (Object) null);
    }

    public static final /* synthetic */ Object o(int i2, Boolean bool, Continuation continuation) {
        return new Pair(Boxing.d(i2), bool);
    }

    public static final uy0.g w() {
        return uy0.i.m(bK.l.a().c(), y2.C.z().q1().invoke(), new g(null));
    }

    public static final G x() {
        return uy0.i.o0(new C2678h(y2.C.y().z2().invoke()), scope, M.a.b(uy0.M.a, 0L, 0L, 2, (Object) null), 1);
    }

    public static final Q y() {
        return uy0.i.r0(WP.h.C.g(), scope, M.a.b(uy0.M.a, 0L, 0L, 2, (Object) null), (Object) null);
    }

    @Override // ry0.InterfaceC2634Y0
    public G<List<c>> a() {
        return localChatRoomUpdatersFlow;
    }

    @Override // ry0.InterfaceC2634Y0
    public G<List<C2730t>> b() {
        return localChatRoomListWithSilentFlow;
    }

    @Override // ry0.InterfaceC2634Y0
    public G<List<C2730t>> c() {
        return localChatRoomListFlow;
    }

    @Override // ry0.InterfaceC2634Y0
    public B<Unit> d() {
        return silentChatRoomChangeFlow;
    }

    @Override // ry0.InterfaceC2634Y0
    public G<List<c>> e() {
        return localChatRoomUpdatersFlowWithNotInFolder;
    }

    @Override // ry0.InterfaceC2634Y0
    public w00.h f() {
        return getChatRoomListChatThreadUseCase;
    }

    public Q<pN.a> p() {
        return (Q) cecallFlow.getValue();
    }

    public Q<u00.a> q() {
        return chatThreadUpdatedFlow;
    }

    public Q<ExpiringChatRoomListItemInfo> r() {
        return (Q) expiringMediaChatRoom.getValue();
    }

    public uy0.g<KananaLastMessageResponse> s() {
        return (uy0.g) kananaChatFlow.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if (r11 == r0) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(kotlin.coroutines.Continuation<? super java.util.List<? extends com.kakao.talk.activity.main.chatroom.c>> r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof ry0.C2677e1.e
            if (r0 == 0) goto L14
            r0 = r11
            hp.e1$e r0 = (ry0.C2677e1.e) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.F = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            hp.e1$e r0 = new hp.e1$e
            r0.<init>(r11)
            goto L12
        L1a:
            java.lang.Object r11 = r7.D
            java.lang.Object r0 = rx0.a.f()
            int r1 = r7.F
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L4a
            if (r1 == r5) goto L42
            if (r1 == r4) goto L3e
            if (r1 != r3) goto L36
            java.lang.Object r10 = r7.C
            java.util.List r10 = (java.util.List) r10
            kotlin.ResultKt.b(r11)
            return r10
        L36:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3e:
            kotlin.ResultKt.b(r11)
            goto L72
        L42:
            java.lang.Object r10 = r7.C
            hp.e1 r10 = (ry0.C2677e1) r10
            kotlin.ResultKt.b(r11)
            goto L5f
        L4a:
            kotlin.ResultKt.b(r11)
            hp.e1$f r11 = new hp.e1$f
            r11.<init>(r2)
            r7.C = r10
            r7.F = r5
            r5 = 300(0x12c, double:1.48E-321)
            java.lang.Object r11 = ry0.f1.e(r5, r11, r7)
            if (r11 != r0) goto L5f
            goto L8b
        L5f:
            java.util.List r11 = (java.util.List) r11
            if (r11 != 0) goto L74
            uy0.G r10 = r10.e()
            r7.C = r2
            r7.F = r4
            java.lang.Object r11 = uy0.i.G(r10, r7)
            if (r11 != r0) goto L72
            goto L8b
        L72:
            java.util.List r11 = (java.util.List) r11
        L74:
            r2 = r11
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r7.C = r1
            r7.F = r3
            r3 = 0
            r4 = 0
            java.lang.String r5 = ""
            r6 = 0
            r8 = 6
            r9 = 0
            java.lang.Object r10 = ry0.C2728s0.d(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            if (r10 != r0) goto L8c
        L8b:
            return r0
        L8c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2677e1.t(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final G<C2730t> u() {
        return (G) silentChatRoom.getValue();
    }

    public Q<SocialNotiLastMessage> v() {
        return (Q) socialNotificationFlow.getValue();
    }
}
