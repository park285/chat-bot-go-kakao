package ry0;

import HU.f;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteBlobTooBigException;
import as.AbstractC1628c;
import com.kakao.talk.core.exception.NonCrashLogException;
import com.kakao.talk.database.MasterDatabase;
import com.kakao.talk.util.DataBaseResourceCrypto;
import cs.ChatRoomEntity;
import iy0.s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jp.C2844b;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import mf.O3;
import ry0.A0;
import ry0.C0989d;
import ry0.C1148a;
import ry0.C1560c;
import ry0.InterfaceC1569i;
import ry0.K;
import ry0.L;
import ry0.V0;
import ry0.d0;
import ty0.r;
import ty0.v;
import z5.g;
import z5.k;
import z5.l;

/* JADX INFO: renamed from: hp.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomDaoHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\n\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0004H\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0087@¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00040\u001e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J$\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086@¢\u0006\u0004\b!\u0010\u0010J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u0004H\u0086@¢\u0006\u0004\b\"\u0010\u0007J\u0017\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0018H\u0001¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u0004\u0018\u00010\f2\u0006\u0010#\u001a\u00020\u0018H\u0007¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u0004\u0018\u00010\f2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b*\u0010+J-\u00101\u001a\u0002002\u0006\u0010,\u001a\u00020\f2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0006\u0012\u0004\u0018\u00010\u00010-H\u0007¢\u0006\u0004\b1\u00102J\u001d\u00103\u001a\u0002002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0004H\u0007¢\u0006\u0004\b3\u00104J\u0015\u00107\u001a\u00020\u000e2\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u0004\u0018\u00010\f2\u0006\u00109\u001a\u00020\u00182\u0006\u0010:\u001a\u00020\u0018¢\u0006\u0004\b;\u0010<J\u001f\u0010>\u001a\u0004\u0018\u00010\f2\u0006\u0010:\u001a\u00020\u00182\u0006\u0010=\u001a\u00020(¢\u0006\u0004\b>\u0010?R\u001a\u0010D\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bA\u0010B\u0012\u0004\bC\u0010\u0003R\u0014\u0010H\u001a\u00020E8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006I"}, d2 = {"Lhp/m0;", "", "<init>", "()V", "", "Lcs/g;", "r", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chatRoomEntities", "Lkotlin/Pair;", "y", "(Ljava/util/List;)Lkotlin/Pair;", "Lhp/t;", "chatRooms", "", "v", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lz5/l;", "stmt", "", "index", "value", "k", "(Lz5/l;ILjava/lang/Object;)V", "", "chatId", "t", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lry0/M;", "coroutineScope", "Lty0/v;", "q", "(Lry0/M;)Lty0/v;", "l", "p", "chatRoomId", "m", "(J)I", "o", "(J)Lhp/t;", "Ljp/a;", "type", "s", "(Ljp/a;)Lhp/t;", "chatRoom", "Ljava/util/LinkedHashMap;", "", "values", "", "B", "(Lhp/t;Ljava/util/LinkedHashMap;)Z", "G", "(Ljava/util/List;)Z", "Lz5/g;", "db", "n", "(Lz5/g;)V", "openLinkId", "userId", "w", "(JJ)Lhp/t;", "chatRoomType", "x", "(JLjp/a;)Lhp/t;", "Lkotlin/coroutines/CoroutineContext;", "b", "Lkotlin/coroutines/CoroutineContext;", "getChatRoomCoroutineContext$annotations", "chatRoomCoroutineContext", "Las/c;", "u", "()Las/c;", "roomDao", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2706m0 {
    public static final C2706m0 a = new C2706m0();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final CoroutineContext chatRoomCoroutineContext = K.j0(d0.b(), 1, (String) null, 2, (Object) null).plus(new L(C2706m0.class.getSimpleName() + "::CoroutineContext")).plus(V0.b((A0) null, 1, (Object) null));
    public static final int c = 8;

    /* JADX INFO: renamed from: hp.m0$a */
    /* JADX INFO: compiled from: ChatRoomDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomDaoHelper", f = "ChatRoomDaoHelper.kt", l = {203}, m = "convertChatRoomEntityToChatRoom")
    public static final class a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return C2706m0.this.l(null, this);
        }
    }

    /* JADX INFO: renamed from: hp.m0$b */
    /* JADX INFO: compiled from: ChatRoomDaoHelper.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcs/g;", "entity", "Lhp/t;", "<anonymous>", "(Lcs/g;)Lhp/t;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomDaoHelper$convertChatRoomEntityToChatRoom$2", f = "ChatRoomDaoHelper.kt", l = {}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<ChatRoomEntity, Continuation<? super C2730t>, Object> {
        public int C;
        public /* synthetic */ Object D;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ChatRoomEntity chatRoomEntity, Continuation<? super C2730t> continuation) {
            return create(chatRoomEntity, continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(continuation);
            bVar.D = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            ChatRoomEntity chatRoomEntity = (ChatRoomEntity) this.D;
            try {
                return C2730t.INSTANCE.c(chatRoomEntity);
            } catch (Exception e) {
                InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException("chatRoomOf fail chatId : " + chatRoomEntity.getChatId() + " activeMemberIds : " + chatRoomEntity.getActiveMemberIds(), e), null, 2, null);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: hp.m0$c */
    /* JADX INFO: compiled from: ChatRoomDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomDaoHelper", f = "ChatRoomDaoHelper.kt", l = {243, 258}, m = "getAllChatRoom")
    public static final class c extends ContinuationImpl {
        public long C;
        public Object D;
        public Object E;
        public Object F;
        public /* synthetic */ Object G;
        public int I;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return C2706m0.this.p(this);
        }
    }

    /* JADX INFO: renamed from: hp.m0$d, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ChatRoomDaoHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomDaoHelper$getAllChatRoom$2", f = "ChatRoomDaoHelper.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ List<ChatRoomEntity> D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(List<ChatRoomEntity> list, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            List<ChatRoomEntity> list = this.D;
            List<ChatRoomEntity> listD = C2706m0.a.u().d();
            list.clear();
            list.addAll(listD);
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: hp.m0$e */
    /* JADX INFO: compiled from: ChatRoomDaoHelper.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcs/g;", "entity", "", "<anonymous>", "(Lcs/g;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomDaoHelper$getAllChatRoom$3", f = "ChatRoomDaoHelper.kt", l = {}, m = "invokeSuspend")
    public static final class e extends SuspendLambda implements Function2<ChatRoomEntity, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ List<Pair<List<Long>, Long>> E;
        public final /* synthetic */ List<Long> F;
        public final /* synthetic */ List<C2730t> G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<Pair<List<Long>, Long>> list, List<Long> list2, List<C2730t> list3, Continuation<? super e> continuation) {
            super(2, continuation);
            this.E = list;
            this.F = list2;
            this.G = list3;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ChatRoomEntity chatRoomEntity, Continuation<? super Unit> continuation) {
            return create(chatRoomEntity, continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.E, this.F, this.G, continuation);
            eVar.D = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            try {
                C2730t c2730tC = C2730t.INSTANCE.c((ChatRoomEntity) this.D);
                List<Pair<List<Long>, Long>> list = this.E;
                List<Long> list2 = this.F;
                List<C2730t> list3 = this.G;
                if (c2730tC.get_type() != null) {
                    String strG0 = c2730tC.g0();
                    List listL = O3.L(strG0 != null ? StringsKt___StringsKt.f2(strG0, 5) : null);
                    if (O3.q(c2730tC)) {
                        list.add(TuplesKt.a(listL, Boxing.e(c2730tC.getLinkId())));
                    } else {
                        list2.addAll(listL);
                    }
                    list3.add(c2730tC);
                }
            } catch (Exception e) {
                InterfaceC1569i.a.a(C1560c.a.j(), e, null, 2, null);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: hp.m0$f, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ChatRoomDaoHelper.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lty0/t;", "", "Lhp/t;", "", "<anonymous>", "(Lty0/t;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomDaoHelper$getAllChatRoomChannels$1", f = "ChatRoomDaoHelper.kt", l = {99, 102, 110, 114, 119, 122, 125, 127}, m = "invokeSuspend")
    public static final class t extends SuspendLambda implements Function2<ty0.t<? super List<? extends C2730t>>, Continuation<? super Unit>, Object> {
        public Object C;
        public Object D;
        public long E;
        public int F;
        public /* synthetic */ Object G;

        public t(Continuation<? super t> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            t tVar = new t(continuation);
            tVar.G = obj;
            return tVar;
        }

        /* JADX WARN: Not initialized variable reg: 7, insn: 0x0031: MOVE (r12 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:50), block:B:15:0x0031 */
        /* JADX WARN: Not initialized variable reg: 8, insn: 0x005b: MOVE (r12 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:92), block:B:23:0x005b */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00d6 A[Catch: all -> 0x00f6, TRY_LEAVE, TryCatch #1 {all -> 0x00f6, blocks: (B:74:0x0195, B:70:0x0178, B:67:0x0164, B:59:0x0143, B:61:0x0149, B:64:0x0152, B:55:0x0126, B:41:0x00cb, B:43:0x00d6, B:52:0x00fc, B:37:0x00b1), top: B:88:0x00b1 }] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00fc A[Catch: all -> 0x00f6, TRY_ENTER, TryCatch #1 {all -> 0x00f6, blocks: (B:74:0x0195, B:70:0x0178, B:67:0x0164, B:59:0x0143, B:61:0x0149, B:64:0x0152, B:55:0x0126, B:41:0x00cb, B:43:0x00d6, B:52:0x00fc, B:37:0x00b1), top: B:88:0x00b1 }] */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0141  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x0142  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0149 A[Catch: all -> 0x00f6, TRY_LEAVE, TryCatch #1 {all -> 0x00f6, blocks: (B:74:0x0195, B:70:0x0178, B:67:0x0164, B:59:0x0143, B:61:0x0149, B:64:0x0152, B:55:0x0126, B:41:0x00cb, B:43:0x00d6, B:52:0x00fc, B:37:0x00b1), top: B:88:0x00b1 }] */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0152 A[Catch: all -> 0x00f6, TRY_ENTER, TryCatch #1 {all -> 0x00f6, blocks: (B:74:0x0195, B:70:0x0178, B:67:0x0164, B:59:0x0143, B:61:0x0149, B:64:0x0152, B:55:0x0126, B:41:0x00cb, B:43:0x00d6, B:52:0x00fc, B:37:0x00b1), top: B:88:0x00b1 }] */
        /* JADX WARN: Removed duplicated region for block: B:69:0x0177  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0178 A[Catch: all -> 0x00f6, PHI: r1 r5 r7 r13
          0x0178: PHI (r1v22 java.util.List) = (r1v19 java.util.List), (r1v26 java.util.List) binds: [B:68:0x0175, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE]
          0x0178: PHI (r5v9 long) = (r5v7 long), (r5v10 long) binds: [B:68:0x0175, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE]
          0x0178: PHI (r7v21 java.lang.Object) = (r7v18 java.lang.Object), (r7v25 java.lang.Object) binds: [B:68:0x0175, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE]
          0x0178: PHI (r13v16 hp.m0$f) = (r13v14 hp.m0$f), (r13v17 hp.m0$f) binds: [B:68:0x0175, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x00f6, blocks: (B:74:0x0195, B:70:0x0178, B:67:0x0164, B:59:0x0143, B:61:0x0149, B:64:0x0152, B:55:0x0126, B:41:0x00cb, B:43:0x00d6, B:52:0x00fc, B:37:0x00b1), top: B:88:0x00b1 }] */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0193  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0194  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x01a6  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 474
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2706m0.t.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ty0.t<? super List<C2730t>> tVar, Continuation<? super Unit> continuation) {
            return create(tVar, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: hp.m0$g, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRoomDaoHelper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lry0/M;", "", "Lcs/g;", "<anonymous>", "(Lry0/M;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomDaoHelper$getAllChatRoomEntities$2", f = "ChatRoomDaoHelper.kt", l = {144}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C2707g extends SuspendLambda implements Function2<ry0.M, Continuation<? super List<? extends ChatRoomEntity>>, Object> {
        public Object C;
        public int D;

        public C2707g(Continuation<? super C2707g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2707g(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            List list;
            Object objF = rx0.a.f();
            int i = this.D;
            if (i == 0) {
                ResultKt.b(obj);
                try {
                    List<ChatRoomEntity> listD = C2706m0.a.u().d();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listD) {
                        if (((ChatRoomEntity) obj2).getType() != null) {
                            arrayList.add(obj2);
                        }
                    }
                    return arrayList;
                } catch (SQLiteBlobTooBigException unused) {
                    ArrayList arrayList2 = new ArrayList();
                    AbstractC1628c abstractC1628cU = C2706m0.a.u();
                    this.C = arrayList2;
                    this.D = 1;
                    Object objF2 = abstractC1628cU.f(this);
                    if (objF2 == objF) {
                        return objF;
                    }
                    obj = objF2;
                    list = arrayList2;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.C;
                ResultKt.b(obj);
            }
            int iIntValue = ((Number) obj).intValue();
            int iMax = Math.max(iIntValue / 2, 1);
            int i2 = 0;
            while (i2 < iIntValue) {
                try {
                    List<ChatRoomEntity> listE = C2706m0.a.u().e(iMax, i2);
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : listE) {
                        if (((ChatRoomEntity) obj3).getType() != null) {
                            arrayList3.add(obj3);
                        }
                    }
                    list.addAll(arrayList3);
                } catch (SQLiteBlobTooBigException unused2) {
                    int iMax2 = Math.max(iMax / 2, 1);
                    if (iMax > 1) {
                        iMax = iMax2;
                    } else {
                        iMax = iMax2;
                    }
                }
                i2 += iMax;
                if (iMax == 1) {
                    iMax = Math.max(iIntValue - i2, 1);
                }
            }
            return list;
        }

        public final Object invoke(ry0.M m, Continuation<? super List<ChatRoomEntity>> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: hp.m0$h, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRoomDaoHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)J"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomDaoHelper$getLastUpdateSeenLogId$2", f = "ChatRoomDaoHelper.kt", l = {}, m = "invokeSuspend")
    public static final class C2708h extends SuspendLambda implements Function2<ry0.M, Continuation<? super Long>, Object> {
        public int C;
        public final /* synthetic */ long D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2708h(long j, Continuation<? super C2708h> continuation) {
            super(2, continuation);
            this.D = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2708h(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            Long lO = C2706m0.a.u().o(this.D);
            return Boxing.e(lO != null ? lO.longValue() : 0L);
        }

        public final Object invoke(ry0.M m, Continuation<? super Long> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: hp.m0$i */
    /* JADX INFO: compiled from: ChatRoomDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomDaoHelper", f = "ChatRoomDaoHelper.kt", l = {232, 234}, m = "lookupFriendsForChatRoomTitle")
    public static final class i extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public i(Continuation<? super i> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C2706m0.this.v(null, this);
        }
    }

    public static final boolean A(Function1 function1, ChatRoomEntity chatRoomEntity) {
        Intrinsics.j(chatRoomEntity, "it");
        return ((Boolean) function1.invoke(chatRoomEntity)).booleanValue();
    }

    public static final CharSequence C(Map.Entry entry) {
        Intrinsics.j(entry, "it");
        return entry.getKey() + " = ?";
    }

    public static final void D(String str, LinkedHashMap linkedHashMap, C2730t c2730t, Ref.BooleanRef booleanRef) {
        boolean z = true;
        l lVarJ = MasterDatabase.INSTANCE.c().j(str);
        try {
            Iterator it = linkedHashMap.entrySet().iterator();
            int i2 = 1;
            while (it.hasNext()) {
                a.k(lVarJ, i2, ((Map.Entry) it.next()).getValue());
                i2++;
            }
            lVarJ.i1(i2, c2730t.getDbId());
            if (lVarJ.X() != 1) {
                z = false;
            }
            booleanRef.C = z;
            Unit unit = Unit.a;
            CloseableKt.a(lVarJ, (Throwable) null);
        } finally {
        }
    }

    public static final CharSequence E(String str) {
        Intrinsics.j(str, "it");
        return "?";
    }

    public static final void F(String str, LinkedHashMap linkedHashMap, Ref.LongRef longRef, C2730t c2730t, Ref.BooleanRef booleanRef) {
        l lVarJ = MasterDatabase.INSTANCE.c().j(str);
        try {
            Iterator it = linkedHashMap.entrySet().iterator();
            int i2 = 1;
            while (it.hasNext()) {
                a.k(lVarJ, i2, ((Map.Entry) it.next()).getValue());
                i2++;
            }
            long jM3 = lVarJ.m3();
            longRef.C = jM3;
            if (jM3 < 0) {
                CloseableKt.a(lVarJ, (Throwable) null);
                return;
            }
            c2730t.u4(jM3);
            booleanRef.C = true;
            Unit unit = Unit.a;
            CloseableKt.a(lVarJ, (Throwable) null);
        } finally {
        }
    }

    public static final boolean z(ChatRoomEntity chatRoomEntity) {
        Intrinsics.j(chatRoomEntity, "entity");
        return C2844b.p(EnumC2843a.INSTANCE.a(chatRoomEntity.getType()));
    }

    public final boolean B(final C2730t chatRoom, final LinkedHashMap<String, Object> values) {
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(values, "values");
        if (values.isEmpty()) {
            return false;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (chatRoom.getDbId() > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("UPDATE chat_rooms SET ");
            Set<Map.Entry<String, Object>> setEntrySet = values.entrySet();
            Intrinsics.i(setEntrySet, "<get-entries>(...)");
            sb.append(CollectionsKt.joinToString$default(setEntrySet, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: hp.g0
                public final Object invoke(Object obj) {
                    return C2706m0.C((Map.Entry) obj);
                }
            }, 30, (Object) null));
            sb.append(" WHERE _id = ?");
            final String string = sb.toString();
            MasterDatabase.INSTANCE.c().J(new Runnable() { // from class: hp.h0
                @Override // java.lang.Runnable
                public final void run() {
                    C2706m0.D(string, values, chatRoom, booleanRef);
                }
            });
            return booleanRef.C;
        }
        final Ref.LongRef longRef = new Ref.LongRef();
        Set<String> setKeySet = values.keySet();
        Intrinsics.i(setKeySet, "<get-keys>(...)");
        String strJoinToString$default = CollectionsKt.joinToString$default(setKeySet, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        Set<String> setKeySet2 = values.keySet();
        Intrinsics.i(setKeySet2, "<get-keys>(...)");
        final String str = "INSERT INTO chat_rooms (" + strJoinToString$default + ") VALUES (" + CollectionsKt.joinToString$default(setKeySet2, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: hp.i0
            public final Object invoke(Object obj) {
                return C2706m0.E((String) obj);
            }
        }, 30, (Object) null) + ")";
        MasterDatabase.INSTANCE.c().J(new Runnable() { // from class: hp.j0
            @Override // java.lang.Runnable
            public final void run() {
                C2706m0.F(str, values, longRef, chatRoom, booleanRef);
            }
        });
        return booleanRef.C;
    }

    public final boolean G(List<C2730t> chatRooms) {
        Intrinsics.j(chatRooms, "chatRooms");
        try {
            for (C2730t c2730t : chatRooms) {
                AbstractC1628c abstractC1628cU = a.u();
                long dbId = c2730t.getDbId();
                String string = c2730t.getChatSharedMetaSet().g().toString();
                Intrinsics.i(string, "toString(...)");
                abstractC1628cU.v(dbId, string);
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void k(l stmt, int index, Object value) {
        if (value == null) {
            stmt.N1(index);
            return;
        }
        if (value instanceof String) {
            stmt.S0(index, (String) value);
            return;
        }
        if (value instanceof Integer) {
            stmt.i1(index, ((Number) value).intValue());
            return;
        }
        if (value instanceof Long) {
            stmt.i1(index, ((Number) value).longValue());
            return;
        }
        if (value instanceof Float) {
            stmt.p2(index, ((Number) value).floatValue());
            return;
        }
        if (value instanceof Double) {
            stmt.p2(index, ((Number) value).doubleValue());
            return;
        }
        if (value instanceof Boolean) {
            stmt.i1(index, ((Boolean) value).booleanValue() ? 1L : 0L);
        } else if (value instanceof byte[]) {
            stmt.n1(index, (byte[]) value);
        } else {
            stmt.S0(index, value.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(java.util.List<cs.ChatRoomEntity> r5, kotlin.coroutines.Continuation<? super java.util.List<ry0.C2730t>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ry0.C2706m0.a
            if (r0 == 0) goto L13
            r0 = r6
            hp.m0$a r0 = (ry0.C2706m0.a) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            hp.m0$a r0 = new hp.m0$a
            r0.<init>(r6)
        L18:
            java.lang.Object r4 = r0.C
            java.lang.Object r6 = rx0.a.f()
            int r1 = r0.E
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.ResultKt.b(r4)
            goto L45
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r4)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            hp.m0$b r4 = new hp.m0$b
            r1 = 0
            r4.<init>(r1)
            r0.E = r2
            java.lang.Object r4 = Y40.a.a(r5, r4, r0)
            if (r4 != r6) goto L45
            return r6
        L45:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.List r4 = kotlin.collections.CollectionsKt.filterNotNull(r4)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.List r4 = kotlin.collections.CollectionsKt.toList(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2706m0.l(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final int m(long chatRoomId) {
        return u().a(chatRoomId);
    }

    public final void n(g db) throws Exception {
        Intrinsics.j(db, "db");
        Kp.b bVar = Kp.b.a;
        if (C0989d.a(bVar).getUserId() == 0) {
            return;
        }
        DataBaseResourceCrypto dataBaseResourceCryptoB = DataBaseResourceCrypto.a.b(C0989d.a(bVar).getUserId(), 31);
        u().c();
        Cursor cursorW = db.W(k.j.a("chat_rooms").c());
        db.M();
        while (cursorW.moveToNext()) {
            try {
                long j = cursorW.getLong(cursorW.getColumnIndexOrThrow("id"));
                String string = cursorW.getString(cursorW.getColumnIndexOrThrow("last_message"));
                if (string != null && !StringsKt__StringsKt.z0(string)) {
                    try {
                        String strC = dataBaseResourceCryptoB.c(string);
                        fs.c cVar = new fs.c("v");
                        cVar.i(cursorW.getString(cursorW.getColumnIndexOrThrow("v")));
                        cVar.j("enc", 31);
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("last_message", strC);
                        contentValues.put("v", cVar.b());
                        db.R3("chat_rooms", 0, contentValues, "id=" + j, (Object[]) null);
                    } catch (Exception unused) {
                    }
                }
            } finally {
                cursorW.close();
                db.P2();
            }
        }
        db.D2();
    }

    public final C2730t o(long chatRoomId) {
        ChatRoomEntity chatRoomEntityH = u().h(chatRoomId);
        if (chatRoomEntityH == null) {
            return null;
        }
        try {
            return C2730t.INSTANCE.c(chatRoomEntityH);
        } catch (Exception e2) {
            InterfaceC1569i.a.a(C1560c.a.j(), e2, null, 2, null);
            return null;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a7 A[Catch: all -> 0x00da, TryCatch #0 {all -> 0x00da, blocks: (B:13:0x0035, B:31:0x00a1, B:33:0x00a7, B:34:0x00b4, B:36:0x00ba, B:27:0x0086), top: B:43:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(kotlin.coroutines.Continuation<? super java.util.List<ry0.C2730t>> r10) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2706m0.p(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final v<List<C2730t>> q(ry0.M coroutineScope) throws Exception {
        Intrinsics.j(coroutineScope, "coroutineScope");
        return r.g(coroutineScope, coroutineScope.getCoroutineContext(), 0, new t(null), 2, (Object) null);
    }

    public final Object r(Continuation<? super List<ChatRoomEntity>> continuation) {
        return ry0.i.g(chatRoomCoroutineContext, new C2707g(null), continuation);
    }

    public final C2730t s(EnumC2843a type) {
        Intrinsics.j(type, "type");
        ChatRoomEntity chatRoomEntityI = u().i(type.getValue());
        if (chatRoomEntityI != null) {
            return C2730t.INSTANCE.c(chatRoomEntityI);
        }
        return null;
    }

    public final Object t(long j, Continuation<? super Long> continuation) throws Exception {
        return ry0.i.g(C1148a.a(), new C2708h(j, null), continuation);
    }

    public final AbstractC1628c u() {
        return MasterDatabase.INSTANCE.c().O();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(java.util.List<ry0.C2730t> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2706m0.v(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final C2730t w(long openLinkId, long userId) {
        ChatRoomEntity chatRoomEntityP = u().p(openLinkId, "[" + userId + "]");
        if (chatRoomEntityP == null) {
            return null;
        }
        try {
            return C2730t.INSTANCE.c(chatRoomEntityP);
        } catch (Exception unused) {
            return null;
        }
    }

    public final C2730t x(long userId, EnumC2843a chatRoomType) {
        Intrinsics.j(chatRoomType, "chatRoomType");
        ChatRoomEntity chatRoomEntityQ = u().q(chatRoomType.getValue(), EnumC2843a.PlusDirect.getValue(), "[" + userId + "]");
        if (chatRoomEntityQ == null) {
            return null;
        }
        try {
            return C2730t.INSTANCE.c(chatRoomEntityQ);
        } catch (Exception e2) {
            InterfaceC1569i.a.a(C1560c.a.j(), e2, null, 2, null);
            return null;
        }
    }

    public final Pair<List<ChatRoomEntity>, List<ChatRoomEntity>> y(List<ChatRoomEntity> chatRoomEntities) {
        HashSet hashSet = CollectionsKt.toHashSet((Iterable) ph.a.a.c().getValue());
        List listB0 = f.a.b0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB0) {
            if (s.Y((String) obj, "c_", false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String strSubstring = ((String) it.next()).substring(2);
            Intrinsics.i(strSubstring, "substring(...)");
            arrayList2.add(Long.valueOf(Long.parseLong(strSubstring)));
        }
        HashSet hashSet2 = CollectionsKt.toHashSet(arrayList2);
        final Function1 function1 = new Function1() { // from class: hp.k0
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(C2706m0.z((ChatRoomEntity) obj2));
            }
        };
        List<ChatRoomEntity> list = chatRoomEntities;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : list) {
            ChatRoomEntity chatRoomEntity = (ChatRoomEntity) obj2;
            if (hashSet.contains(Long.valueOf(chatRoomEntity.getChatId())) || hashSet2.contains(Long.valueOf(chatRoomEntity.getChatId()))) {
                arrayList3.add(obj2);
            } else {
                arrayList4.add(obj2);
            }
        }
        Pair pair = new Pair(arrayList3, arrayList4);
        List listPlus = CollectionsKt.plus(CollectionsKt.plus((Collection) pair.g(), SequencesKt___SequencesKt.o0(SequencesKt___SequencesKt.R(CollectionsKt.asSequence((Iterable) pair.h()), new Function1() { // from class: hp.l0
            public final Object invoke(Object obj3) {
                return Boolean.valueOf(C2706m0.A(function1, (ChatRoomEntity) obj3));
            }
        }), 20)), CollectionsKt.take((Iterable) pair.h(), 20));
        return TuplesKt.a(listPlus, CollectionsKt.minus(list, CollectionsKt.toHashSet(listPlus)));
    }
}
