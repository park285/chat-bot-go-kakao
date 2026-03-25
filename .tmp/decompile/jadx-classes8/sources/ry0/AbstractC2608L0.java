package ry0;

import com.kakao.talk.core.exception.NonCrashLogException;
import cs.ChatRoomEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.v;
import kotlin.collections.w;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import mf.O3;
import rx0.a;
import ry0.C1560c;
import ry0.C2603J0;
import ry0.InterfaceC1569i;
import ry0.M;
import uy0.B;
import uy0.C;
import uy0.I;
import uy0.T;
import uy0.i;

/* JADX INFO: renamed from: hp.L0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomListRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0003\b'\u0018\u0000 \u00172\u00020\u0001:\u0001.B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0017\u001a\u00020\u00162\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0010H\u0086@¢\u0006\u0004\b\u001a\u0010\nJu\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00010\u001d\"\u0004\b\u0000\u0010\u001b\"\u0004\b\u0001\u0010\u001c*\b\u0012\u0004\u0012\u00028\u00000\u001d2H\u0010$\u001aD\b\u0001\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\"\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010#\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001eH\u0002¢\u0006\u0004\b%\u0010&J+\u0010,\u001a\u00020+2\u0006\u0010'\u001a\u00020\u00162\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00190(H\u0002¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\"\u00109\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010=\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00104\u001a\u0004\b;\u00106\"\u0004\b<\u00108R\"\u0010A\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u00104\u001a\u0004\b?\u00106\"\u0004\b@\u00108R\"\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001c\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00140B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010DR \u0010L\u001a\b\u0012\u0004\u0012\u00020\u00160\u001d8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bH\u0010I\u0012\u0004\bJ\u0010KR(\u0010P\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00190(0M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR \u0010T\u001a\b\u0012\u0004\u0012\u00020+0\u001d8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bQ\u0010I\u001a\u0004\bR\u0010SR \u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190U0\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\bV\u0010S¨\u0006X"}, d2 = {"Lhp/L0;", "", "Lhp/n0;", "chatRoomDataSource", "Lhp/g;", "ref", "<init>", "(Lhp/n0;Lhp/g;)V", "", "l", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "message", "", "s", "(Ljava/lang/String;)V", "", "Lcs/g;", "old", "new", "Lhp/J0$b;", "status", "Lhp/f;", "k", "(Ljava/util/List;Ljava/util/List;Lhp/J0$b;)Lhp/f;", "Lhp/t;", "m", "T", "R", "Luy0/g;", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "accumulator", "value", "Lkotlin/coroutines/Continuation;", "operation", "t", "(Luy0/g;Lkotlin/jvm/functions/Function3;)Luy0/g;", "diffResult", "", "", "cache", "Lhp/o;", "u", "(Lhp/f;Ljava/util/Map;)Lhp/o;", "a", "Lhp/n0;", "b", "Lhp/g;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "c", "Ljava/util/concurrent/atomic/AtomicBoolean;", "p", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setPagingEnable", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "isPagingEnable", "d", "q", "setReadyForPaging", "isReadyForPaging", "e", "r", "setStop", "isStop", "Luy0/C;", "f", "Luy0/C;", "oldChatRoomEntityList", "g", "oldStatus", "h", "Luy0/g;", "getChatRoomEntityList$annotations", "()V", "chatRoomEntityList", "Luy0/B;", "i", "Luy0/B;", "oldChatMapCache", "j", "n", "()Luy0/g;", "chatRoomMap", "", "o", "chatRooms", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class AbstractC2608L0 {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int l = 8;
    public static final C<C2603J0.b> m = T.a(C2603J0.b.NOT_FETCHED);
    public static final C<Long> n = T.a(Long.valueOf(System.currentTimeMillis()));
    public static final C<Long> o = T.a(Long.valueOf(System.currentTimeMillis()));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC2711n0 chatRoomDataSource;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final EnumC2683g ref;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public AtomicBoolean isPagingEnable;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public AtomicBoolean isReadyForPaging;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public AtomicBoolean isStop;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public C<List<ChatRoomEntity>> oldChatRoomEntityList;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public C<C2603J0.b> oldStatus;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final uy0.g<ChatListDiffResult> chatRoomEntityList;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public B<Map<Long, C2730t>> oldChatMapCache;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final uy0.g<ChatMapDiffResult> chatRoomMap;

    /* JADX INFO: renamed from: hp.L0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatRoomListRepository.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u00168\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00168\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, d2 = {"Lhp/L0$a;", "", "<init>", "()V", "Lhp/R0;", "sortType", "Lry0/M;", "coroutineScope", "", "a", "(Lhp/R0;Lry0/M;)V", "Luy0/C;", "Lhp/J0$b;", "status", "Luy0/C;", "e", "()Luy0/C;", "", "chatRoomListUpdate", "c", "openChatRoomListUpdate", "d", "", "PAGE_SIZE", "I", "HAS_PAGING_SIZE", "MUST_HAVE_PAGING_SIZE", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: hp.L0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ChatRoomListRepository.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0375a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[EnumC2619R0.values().length];
                try {
                    iArr[EnumC2619R0.SORT_ALL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2619R0.SORT_CHATROOM.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC2619R0.SORT_OPENLINK.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static /* synthetic */ void b(Companion companion, EnumC2619R0 enumC2619R0, M m, int i, Object obj) throws NoWhenBranchMatchedException {
            if ((i & 2) != 0) {
                m = null;
            }
            companion.a(enumC2619R0, m);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(EnumC2619R0 sortType, M coroutineScope) throws NoWhenBranchMatchedException {
            Intrinsics.j(sortType, "sortType");
            int i = C0375a.a[sortType.ordinal()];
            if (i == 1) {
                c().setValue(Long.valueOf(System.currentTimeMillis()));
                d().setValue(Long.valueOf(System.currentTimeMillis()));
            } else if (i == 2) {
                c().setValue(Long.valueOf(System.currentTimeMillis()));
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                d().setValue(Long.valueOf(System.currentTimeMillis()));
            }
        }

        public final C<Long> c() {
            return AbstractC2608L0.n;
        }

        public final C<Long> d() {
            return AbstractC2608L0.o;
        }

        public final C<C2603J0.b> e() {
            return AbstractC2608L0.m;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: hp.L0$b */
    /* JADX INFO: compiled from: ChatRoomListRepository.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0000\u0012\u0004\u0012\u00020\u00030\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Lcs/g;", "chatRoomEntities", "Lhp/J0$b;", "status", "Lkotlin/Pair;", "<anonymous>", "(Ljava/util/List;Lhp/J0$b;)Lkotlin/Pair;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListRepository$chatRoomEntityList$1", f = "ChatRoomListRepository.kt", l = {}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function3<List<? extends ChatRoomEntity>, C2603J0.b, Continuation<? super Pair<? extends List<? extends ChatRoomEntity>, ? extends C2603J0.b>>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public /* synthetic */ Object E;

        public b(Continuation<? super b> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List<ChatRoomEntity> list, C2603J0.b bVar, Continuation<? super Pair<? extends List<ChatRoomEntity>, ? extends C2603J0.b>> continuation) {
            b bVar2 = AbstractC2608L0.this.new b(continuation);
            bVar2.D = list;
            bVar2.E = bVar;
            return bVar2.invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            List list = (List) this.D;
            C2603J0.b bVar = (C2603J0.b) this.E;
            AbstractC2608L0 abstractC2608L0 = AbstractC2608L0.this;
            abstractC2608L0.s("1.1 chatRoomListDbScanFlow combine start " + abstractC2608L0.ref.name() + ", status " + bVar);
            return new Pair(list, bVar);
        }
    }

    /* JADX INFO: renamed from: hp.L0$c */
    /* JADX INFO: compiled from: ChatRoomListRepository.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lhp/f;", "acc", "Lkotlin/Pair;", "", "Lcs/g;", "Lhp/J0$b;", "value", "<anonymous>", "(Lhp/f;Lkotlin/Pair;)Lhp/f;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListRepository$chatRoomEntityList$4", f = "ChatRoomListRepository.kt", l = {}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements Function3<ChatListDiffResult, Pair<? extends List<? extends ChatRoomEntity>, ? extends C2603J0.b>, Continuation<? super ChatListDiffResult>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public /* synthetic */ Object E;

        public c(Continuation<? super c> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ChatListDiffResult c2680f, Pair<? extends List<ChatRoomEntity>, ? extends C2603J0.b> pair, Continuation<? super ChatListDiffResult> continuation) {
            c cVar = AbstractC2608L0.this.new c(continuation);
            cVar.D = c2680f;
            cVar.E = pair;
            return cVar.invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            List<ChatRoomEntity> listB;
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            ChatListDiffResult c2680f = (ChatListDiffResult) this.D;
            Pair pair = (Pair) this.E;
            AbstractC2608L0 abstractC2608L0 = AbstractC2608L0.this;
            if (c2680f == null || (listB = c2680f.b()) == null) {
                listB = (List) AbstractC2608L0.this.oldChatRoomEntityList.getValue();
            }
            ChatListDiffResult c2680fK = abstractC2608L0.k(listB, (List) pair.g(), (C2603J0.b) pair.h());
            AbstractC2608L0 abstractC2608L02 = AbstractC2608L0.this;
            abstractC2608L02.oldChatRoomEntityList.setValue(c2680fK.b());
            abstractC2608L02.oldStatus.setValue(c2680fK.getStatus());
            return c2680fK;
        }
    }

    /* JADX INFO: renamed from: hp.L0$d */
    /* JADX INFO: compiled from: ChatRoomListRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lhp/o;", "accumulator", "Lhp/f;", "value", "<anonymous>", "(Lhp/o;Lhp/f;)Lhp/o;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListRepository$chatRoomMap$1", f = "ChatRoomListRepository.kt", l = {101}, m = "invokeSuspend")
    public static final class d extends SuspendLambda implements Function3<ChatMapDiffResult, ChatListDiffResult, Continuation<? super ChatMapDiffResult>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public /* synthetic */ Object E;

        public d(Continuation<? super d> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ChatMapDiffResult c2713o, ChatListDiffResult c2680f, Continuation<? super ChatMapDiffResult> continuation) {
            d dVar = AbstractC2608L0.this.new d(continuation);
            dVar.D = c2713o;
            dVar.E = c2680f;
            return dVar.invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            Map<Long, C2730t> linkedHashMap;
            Object objF = a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ChatMapDiffResult c2713o = (ChatMapDiffResult) this.D;
                ResultKt.b(obj);
                return c2713o;
            }
            ResultKt.b(obj);
            ChatMapDiffResult c2713o2 = (ChatMapDiffResult) this.D;
            ChatListDiffResult c2680f = (ChatListDiffResult) this.E;
            AbstractC2608L0 abstractC2608L0 = AbstractC2608L0.this;
            if ((c2713o2 == null || (linkedHashMap = c2713o2.a()) == null) && (linkedHashMap = (Map) CollectionsKt.firstOrNull(AbstractC2608L0.this.oldChatMapCache.a())) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            ChatMapDiffResult c2713oU = abstractC2608L0.u(c2680f, linkedHashMap);
            AbstractC2608L0 abstractC2608L02 = AbstractC2608L0.this;
            Map<Long, C2730t> mapA = c2713oU.a();
            B b = abstractC2608L02.oldChatMapCache;
            this.D = c2713oU;
            this.C = 1;
            return b.emit(mapA, this) == objF ? objF : c2713oU;
        }
    }

    /* JADX INFO: renamed from: hp.L0$e */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class e implements uy0.g<List<C2730t>> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: hp.L0$e$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: hp.L0$e$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListRepository$getChatRoomList$$inlined$map$1$2", f = "ChatRoomListRepository.kt", l = {50}, m = "emit")
            public static final class C0376a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0376a(Continuation continuation) {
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
                    boolean r0 = r6 instanceof ry0.AbstractC2608L0.e.a.C0376a
                    if (r0 == 0) goto L13
                    r0 = r6
                    hp.L0$e$a$a r0 = (ry0.AbstractC2608L0.e.a.C0376a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    hp.L0$e$a$a r0 = new hp.L0$e$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L4d
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    hp.o r5 = (ry0.ChatMapDiffResult) r5
                    java.util.Map r5 = r5.a()
                    java.util.Collection r5 = r5.values()
                    java.util.List r5 = kotlin.collections.CollectionsKt.toMutableList(r5)
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L4d
                    return r1
                L4d:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.AbstractC2608L0.e.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public e(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: hp.L0$f */
    /* JADX INFO: compiled from: ChatRoomListRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Luy0/h;", "", "<anonymous>", "(Luy0/h;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListRepository$scanDoNotEmitInit$1", f = "ChatRoomListRepository.kt", l = {108}, m = "invokeSuspend")
    public static final class f<R> extends SuspendLambda implements Function2<uy0.h<? super R>, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ uy0.g<T> E;
        public final /* synthetic */ Function3<R, T, Continuation<? super R>, Object> F;

        /* JADX INFO: renamed from: hp.L0$f$a */
        /* JADX INFO: compiled from: ChatRoomListRepository.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ Ref.ObjectRef<R> C;
            public final /* synthetic */ Function3<R, T, Continuation<? super R>, Object> D;
            public final /* synthetic */ uy0.h<R> E;

            /* JADX INFO: renamed from: hp.L0$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ChatRoomListRepository.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListRepository$scanDoNotEmitInit$1$1", f = "ChatRoomListRepository.kt", l = {109, 111}, m = "emit")
            public static final class C0377a extends ContinuationImpl {
                public Object C;
                public Object D;
                public /* synthetic */ Object E;
                public final /* synthetic */ a<T> F;
                public int G;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0377a(a<? super T> aVar, Continuation<? super C0377a> continuation) {
                    super(continuation);
                    this.F = aVar;
                }

                public final Object invokeSuspend(Object obj) {
                    this.E = obj;
                    this.G |= Integer.MIN_VALUE;
                    return this.F.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(Ref.ObjectRef<R> objectRef, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, uy0.h<? super R> hVar) {
                this.C = objectRef;
                this.D = function3;
                this.E = hVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
            
                if (r8.emit(r7, r0) == r1) goto L24;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(T r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof ry0.AbstractC2608L0.f.a.C0377a
                    if (r0 == 0) goto L13
                    r0 = r9
                    hp.L0$f$a$a r0 = (ry0.AbstractC2608L0.f.a.C0377a) r0
                    int r1 = r0.G
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.G = r1
                    goto L18
                L13:
                    hp.L0$f$a$a r0 = new hp.L0$f$a$a
                    r0.<init>(r7, r9)
                L18:
                    java.lang.Object r9 = r0.E
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.G
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L40
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.b(r9)
                    goto L72
                L2c:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L34:
                    java.lang.Object r7 = r0.D
                    kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref.ObjectRef) r7
                    java.lang.Object r8 = r0.C
                    hp.L0$f$a r8 = (ry0.AbstractC2608L0.f.a) r8
                    kotlin.ResultKt.b(r9)
                    goto L5a
                L40:
                    kotlin.ResultKt.b(r9)
                    kotlin.jvm.internal.Ref$ObjectRef<R> r9 = r7.C
                    kotlin.jvm.functions.Function3<R, T, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r2 = r7.D
                    java.lang.Object r5 = r9.C
                    r0.C = r7
                    r0.D = r9
                    r0.G = r4
                    java.lang.Object r8 = r2.invoke(r5, r8, r0)
                    if (r8 != r1) goto L56
                    goto L71
                L56:
                    r6 = r8
                    r8 = r7
                    r7 = r9
                    r9 = r6
                L5a:
                    r7.C = r9
                    kotlin.jvm.internal.Ref$ObjectRef<R> r7 = r8.C
                    java.lang.Object r7 = r7.C
                    if (r7 == 0) goto L72
                    uy0.h<R> r8 = r8.E
                    r9 = 0
                    r0.C = r9
                    r0.D = r9
                    r0.G = r3
                    java.lang.Object r7 = r8.emit(r7, r0)
                    if (r7 != r1) goto L72
                L71:
                    return r1
                L72:
                    kotlin.Unit r7 = kotlin.Unit.a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.AbstractC2608L0.f.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(uy0.g<? extends T> gVar, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, Continuation<? super f> continuation) {
            super(2, continuation);
            this.E = gVar;
            this.F = function3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.E, this.F, continuation);
            fVar.D = obj;
            return fVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                uy0.h hVar = (uy0.h) this.D;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                uy0.g<T> gVar = this.E;
                a aVar = new a(objectRef, this.F, hVar);
                this.C = 1;
                if (gVar.collect(aVar, this) == objF) {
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

        public final Object invoke(uy0.h<? super R> hVar, Continuation<? super Unit> continuation) {
            return create(hVar, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: hp.L0$g */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class g implements uy0.g<Pair<? extends List<? extends ChatRoomEntity>, ? extends C2603J0.b>> {
        public final /* synthetic */ uy0.g C;
        public final /* synthetic */ AbstractC2608L0 D;

        /* JADX INFO: renamed from: hp.L0$g$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;
            public final /* synthetic */ AbstractC2608L0 D;

            /* JADX INFO: renamed from: hp.L0$g$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListRepository$special$$inlined$filter$1$2", f = "ChatRoomListRepository.kt", l = {50}, m = "emit")
            public static final class C0378a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0378a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(uy0.h hVar, AbstractC2608L0 abstractC2608L0) {
                this.C = hVar;
                this.D = abstractC2608L0;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
                /*
                    r9 = this;
                    boolean r0 = r11 instanceof ry0.AbstractC2608L0.g.a.C0378a
                    if (r0 == 0) goto L13
                    r0 = r11
                    hp.L0$g$a$a r0 = (ry0.AbstractC2608L0.g.a.C0378a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    hp.L0$g$a$a r0 = new hp.L0$g$a$a
                    r0.<init>(r11)
                L18:
                    java.lang.Object r11 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L32
                    if (r2 != r3) goto L2a
                    kotlin.ResultKt.b(r11)
                    goto La5
                L2a:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r10)
                    throw r9
                L32:
                    kotlin.ResultKt.b(r11)
                    uy0.h r11 = r9.C
                    r2 = r10
                    kotlin.Pair r2 = (kotlin.Pair) r2
                    java.lang.Object r4 = r2.h()
                    hp.J0$b r5 = ry0.C2603J0.b.ALL_FETCHED
                    if (r4 != r5) goto L44
                L42:
                    r4 = r3
                    goto L66
                L44:
                    java.lang.Object r4 = r2.h()
                    hp.J0$b r5 = ry0.C2603J0.b.PARTIALLY_FETCHED
                    if (r4 != r5) goto L65
                    hp.L0 r4 = r9.D
                    uy0.B r4 = ry0.AbstractC2608L0.c(r4)
                    java.util.List r4 = r4.a()
                    java.lang.Object r4 = kotlin.collections.CollectionsKt.firstOrNull(r4)
                    java.util.Map r4 = (java.util.Map) r4
                    if (r4 == 0) goto L42
                    boolean r4 = r4.isEmpty()
                    if (r4 == 0) goto L65
                    goto L42
                L65:
                    r4 = 0
                L66:
                    hp.L0 r5 = r9.D
                    hp.g r6 = ry0.AbstractC2608L0.g(r5)
                    java.lang.String r6 = r6.name()
                    hp.L0 r9 = r9.D
                    java.lang.Object r2 = r2.h()
                    java.lang.StringBuilder r7 = new java.lang.StringBuilder
                    r7.<init>()
                    java.lang.String r8 = "1.2 chatRoomListDbScanFlow filter "
                    r7.append(r8)
                    r7.append(r6)
                    java.lang.String r6 = ", "
                    r7.append(r6)
                    r7.append(r9)
                    java.lang.String r9 = ", status : "
                    r7.append(r9)
                    r7.append(r2)
                    java.lang.String r9 = r7.toString()
                    r5.s(r9)
                    if (r4 == 0) goto La5
                    r0.D = r3
                    java.lang.Object r9 = r11.emit(r10, r0)
                    if (r9 != r1) goto La5
                    return r1
                La5:
                    kotlin.Unit r9 = kotlin.Unit.a
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.AbstractC2608L0.g.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public g(uy0.g gVar, AbstractC2608L0 abstractC2608L0) {
            this.C = gVar;
            this.D = abstractC2608L0;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar, this.D), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: hp.L0$h */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class h implements uy0.g<ChatMapDiffResult> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: hp.L0$h$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: hp.L0$h$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListRepository$special$$inlined$mapNotNull$1$2", f = "ChatRoomListRepository.kt", l = {52}, m = "emit")
            public static final class C0379a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0379a(Continuation continuation) {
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
                    boolean r0 = r6 instanceof ry0.AbstractC2608L0.h.a.C0379a
                    if (r0 == 0) goto L13
                    r0 = r6
                    hp.L0$h$a$a r0 = (ry0.AbstractC2608L0.h.a.C0379a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    hp.L0$h$a$a r0 = new hp.L0$h$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L43
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    hp.o r5 = (ry0.ChatMapDiffResult) r5
                    if (r5 == 0) goto L43
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L43
                    return r1
                L43:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.AbstractC2608L0.h.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public h(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    public AbstractC2608L0(InterfaceC2711n0 interfaceC2711n0, EnumC2683g enumC2683g) {
        Intrinsics.j(interfaceC2711n0, "chatRoomDataSource");
        Intrinsics.j(enumC2683g, "ref");
        this.chatRoomDataSource = interfaceC2711n0;
        this.ref = enumC2683g;
        this.isPagingEnable = new AtomicBoolean(true);
        this.isReadyForPaging = new AtomicBoolean(true);
        this.isStop = new AtomicBoolean(false);
        this.oldChatRoomEntityList = T.a(CollectionsKt.emptyList());
        this.oldStatus = T.a(C2603J0.b.NOT_FETCHED);
        uy0.g<ChatListDiffResult> gVarT = t(new g(i.u(i.m(i.v(interfaceC2711n0.a()), m, new b(null)), new Function1() { // from class: hp.K0
            public final Object invoke(Object obj) {
                return Long.valueOf(AbstractC2608L0.j(this.C, (Pair) obj));
            }
        }), this), new c(null));
        this.chatRoomEntityList = gVarT;
        this.oldChatMapCache = I.b(1, 0, ty0.a.DROP_OLDEST, 2, (Object) null);
        this.chatRoomMap = new h(t(gVarT, new d(null)));
    }

    public static final long j(AbstractC2608L0 abstractC2608L0, Pair pair) {
        Intrinsics.j(pair, "it");
        if (!((List) abstractC2608L0.oldChatRoomEntityList.getValue()).isEmpty() && !abstractC2608L0.isStop.get()) {
            return 300L;
        }
        abstractC2608L0.isStop.set(false);
        return 0L;
    }

    public final ChatListDiffResult k(List<ChatRoomEntity> old, List<ChatRoomEntity> list, C2603J0.b status) {
        ChatRoomEntity chatRoomEntity;
        ChatRoomEntity chatRoomEntity2;
        Intrinsics.j(old, "old");
        Intrinsics.j(list, "new");
        Intrinsics.j(status, "status");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.oldStatus.getValue() == C2603J0.b.PARTIALLY_FETCHED && status == C2603J0.b.ALL_FETCHED) {
            old = CollectionsKt.emptyList();
        }
        List<ChatRoomEntity> list2 = old;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.b.h(v.e(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Object obj : list2) {
            linkedHashMap.put(Long.valueOf(((ChatRoomEntity) obj).getChatId()), obj);
        }
        List<ChatRoomEntity> list3 = list;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kotlin.ranges.b.h(v.e(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10)), 16));
        for (Object obj2 : list3) {
            linkedHashMap2.put(Long.valueOf(((ChatRoomEntity) obj2).getChatId()), obj2);
        }
        s("1.5 oldMap " + linkedHashMap.size() + ", newMap " + linkedHashMap2.size());
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (!linkedHashMap2.containsKey(Long.valueOf(jLongValue)) && (chatRoomEntity2 = (ChatRoomEntity) linkedHashMap.get(Long.valueOf(jLongValue))) != null) {
                arrayList2.add(chatRoomEntity2);
            }
        }
        Iterator it2 = linkedHashMap2.keySet().iterator();
        while (it2.hasNext()) {
            long jLongValue2 = ((Number) it2.next()).longValue();
            if (!linkedHashMap.containsKey(Long.valueOf(jLongValue2))) {
                ChatRoomEntity chatRoomEntity3 = (ChatRoomEntity) linkedHashMap2.get(Long.valueOf(jLongValue2));
                if (chatRoomEntity3 != null) {
                    arrayList.add(chatRoomEntity3);
                }
            } else if (!Intrinsics.e(linkedHashMap.get(Long.valueOf(jLongValue2)), linkedHashMap2.get(Long.valueOf(jLongValue2))) && (chatRoomEntity = (ChatRoomEntity) linkedHashMap2.get(Long.valueOf(jLongValue2))) != null) {
                arrayList3.add(chatRoomEntity);
            }
        }
        s("2 db diff check time " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", " + this.ref.name() + ", removeList " + arrayList2.size() + " addList " + arrayList.size() + " updateList " + arrayList3.size());
        return new ChatListDiffResult(arrayList, arrayList2, arrayList3, list, status);
    }

    public final Object l(Continuation<? super Integer> continuation) {
        return this.chatRoomDataSource.b(continuation);
    }

    public final Object m(Continuation<? super List<C2730t>> continuation) {
        return i.G(new e(this.chatRoomMap), continuation);
    }

    public final uy0.g<ChatMapDiffResult> n() {
        return this.chatRoomMap;
    }

    public abstract uy0.g<List<C2730t>> o();

    /* JADX INFO: renamed from: p, reason: from getter */
    public final AtomicBoolean getIsPagingEnable() {
        return this.isPagingEnable;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final AtomicBoolean getIsReadyForPaging() {
        return this.isReadyForPaging;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final AtomicBoolean getIsStop() {
        return this.isStop;
    }

    public abstract void s(String message);

    public final <T, R> uy0.g<R> t(uy0.g<? extends T> gVar, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        return i.R(new f(gVar, function3, null));
    }

    public final ChatMapDiffResult u(ChatListDiffResult diffResult, Map<Long, C2730t> cache) {
        EnumC2714o0 enumC2714o0A;
        Object objB;
        Object objB2;
        Object obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map mapE = w.E(cache);
        EnumC2714o0 enumC2714o0A2 = EnumC2714o0.NONE;
        s("3.1 start setChatRoomMap diffResult " + this.ref.name() + ", addList size : " + diffResult.a().size() + ", status " + diffResult.getStatus());
        for (ChatRoomEntity chatRoomEntity : diffResult.c()) {
            mapE.remove(Long.valueOf(chatRoomEntity.getChatId()));
            enumC2714o0A2 = EnumC2714o0.INSTANCE.a(Intrinsics.e(chatRoomEntity.getType(), EnumC2843a.OpenDirect.getValue()) || Intrinsics.e(chatRoomEntity.getType(), EnumC2843a.OpenMulti.getValue()), enumC2714o0A2);
        }
        loop1: while (true) {
            enumC2714o0A = enumC2714o0A2;
            for (ChatRoomEntity chatRoomEntity2 : diffResult.a()) {
                try {
                    Result.Companion companion = Result.D;
                    objB2 = Result.b(C2603J0.INSTANCE.j().g0(chatRoomEntity2.getChatId()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.D;
                    objB2 = Result.b(ResultKt.a(th));
                }
                Throwable thE = Result.e(objB2);
                if (thE != null) {
                    InterfaceC1569i interfaceC1569iJ = C1560c.a.j();
                    long chatId = chatRoomEntity2.getChatId();
                    String activeMemberIds = chatRoomEntity2.getActiveMemberIds();
                    StringBuilder sb = new StringBuilder();
                    obj = objB2;
                    sb.append("chatRoomOf fail chatId : ");
                    sb.append(chatId);
                    sb.append(" activeMemberIds : ");
                    sb.append(activeMemberIds);
                    InterfaceC1569i.a.a(interfaceC1569iJ, new NonCrashLogException(sb.toString(), thE), null, 2, null);
                } else {
                    obj = objB2;
                }
                if (Result.h(obj)) {
                    C2730t c2730t = (C2730t) obj;
                    if (c2730t != null) {
                        mapE.putIfAbsent(Long.valueOf(chatRoomEntity2.getChatId()), c2730t);
                    }
                    enumC2714o0A2 = EnumC2714o0.INSTANCE.a(O3.q(c2730t), enumC2714o0A);
                }
            }
            break loop1;
        }
        for (ChatRoomEntity chatRoomEntity3 : diffResult.e()) {
            try {
                Result.Companion companion3 = Result.D;
                objB = Result.b(C2603J0.INSTANCE.j().g0(chatRoomEntity3.getChatId()));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.D;
                objB = Result.b(ResultKt.a(th2));
            }
            Throwable thE2 = Result.e(objB);
            if (thE2 != null) {
                InterfaceC1569i.a.a(C1560c.a.j(), thE2, null, 2, null);
            }
            if (Result.h(objB)) {
                C2730t c2730t2 = (C2730t) objB;
                if (c2730t2 != null) {
                    mapE.put(Long.valueOf(chatRoomEntity3.getChatId()), c2730t2);
                }
                enumC2714o0A = EnumC2714o0.INSTANCE.a(O3.q(c2730t2), enumC2714o0A);
            }
        }
        s("3.end emitCache " + this.ref.name() + ", status " + m.getValue() + ", chatRoom old size " + cache.size() + ", newChatList " + mapE.size() + ", db diff " + enumC2714o0A + " emit time " + (System.currentTimeMillis() - jCurrentTimeMillis));
        return new ChatMapDiffResult(mapE, enumC2714o0A);
    }
}
