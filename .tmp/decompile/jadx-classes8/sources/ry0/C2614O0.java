package ry0;

import com.kakao.talk.db.model.Friend;
import java.util.List;
import java.util.Set;
import jp.C2844b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import uy0.g;
import uy0.i;

/* JADX INFO: renamed from: hp.O0, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomListRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001ac\u0010\u000b\u001a&\u0012\"\u0012 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\n0\t0\u0000* \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00020\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Luy0/g;", "Lkotlin/Pair;", "", "Lhp/t;", "", "", "pageSize", "Lhp/L0;", "repository", "Lkotlin/Triple;", "", "a", "(Luy0/g;ILhp/L0;)Luy0/g;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C2614O0 {

    /* JADX INFO: renamed from: hp.O0$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ChatRoomListRepository.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*&\u0012\"\u0012 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u00010\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Luy0/h;", "Lkotlin/Triple;", "", "Lhp/t;", "", "", "", "<anonymous>", "(Luy0/h;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListRepositoryKt$paginate$1", f = "ChatRoomListRepository.kt", l = {322}, m = "invokeSuspend")
    public static final class h extends SuspendLambda implements Function2<uy0.h<? super Triple<? extends List<? extends C2730t>, ? extends List<? extends Long>, ? extends Boolean>>, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ g<Pair<List<C2730t>, List<Long>>> E;
        public final /* synthetic */ AbstractC2608L0 F;
        public final /* synthetic */ int G;

        /* JADX INFO: renamed from: hp.O0$a$a */
        /* JADX INFO: compiled from: ChatRoomListRepository.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ AbstractC2608L0 C;
            public final /* synthetic */ int D;
            public final /* synthetic */ uy0.h<Triple<? extends List<C2730t>, ? extends List<Long>, Boolean>> E;

            /* JADX INFO: renamed from: hp.O0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ChatRoomListRepository.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListRepositoryKt$paginate$1$1", f = "ChatRoomListRepository.kt", l = {338, 358, 359, 362}, m = "emit")
            public static final class C0380a extends ContinuationImpl {
                public Object C;
                public Object D;
                public Object E;
                public Object F;
                public Object G;
                public /* synthetic */ Object H;
                public final /* synthetic */ a<T> I;
                public int J;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0380a(a<? super T> aVar, Continuation<? super C0380a> continuation) {
                    super(continuation);
                    this.I = aVar;
                }

                public final Object invokeSuspend(Object obj) {
                    this.H = obj;
                    this.J |= Integer.MIN_VALUE;
                    return this.I.emit(null, this);
                }
            }

            public a(AbstractC2608L0 abstractC2608L0, int i, uy0.h<? super Triple<? extends List<C2730t>, ? extends List<Long>, Boolean>> hVar) {
                this.C = abstractC2608L0;
                this.D = i;
                this.E = hVar;
            }

            public static final boolean f(C2730t c2730t) {
                Intrinsics.j(c2730t, "it");
                return c2730t.f2();
            }

            public static final boolean g(Function1 function1, Object obj) {
                return ((Boolean) function1.invoke(obj)).booleanValue();
            }

            /* JADX WARN: Code restructure failed: missing block: B:77:0x0223, code lost:
            
                if (ry0.l1.a(r2) != r3) goto L79;
             */
            /* JADX WARN: Code restructure failed: missing block: B:81:0x025b, code lost:
            
                if (r0.emit(r1, r2) != r3) goto L83;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(kotlin.Pair<? extends java.util.List<ry0.C2730t>, ? extends java.util.List<java.lang.Long>> r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
                /*
                    Method dump skipped, instruction units count: 609
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2614O0.h.a.emit(kotlin.Pair, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(g<? extends Pair<? extends List<C2730t>, ? extends List<Long>>> gVar, AbstractC2608L0 abstractC2608L0, int i, Continuation<? super h> continuation) {
            super(2, continuation);
            this.E = gVar;
            this.F = abstractC2608L0;
            this.G = i;
        }

        public static final boolean b(C2730t c2730t, boolean z, Set<Long> set) {
            if (z) {
                if (c2730t.d2()) {
                    return true;
                }
                if (!C2844b.l(c2730t.y1())) {
                    Friend friendM = (set.isEmpty() || (!c2730t.U0().h().isEmpty() ? set.contains(CollectionsKt.first(c2730t.U0().h())) : false)) ? c2730t.U0().m() : null;
                    if (friendM != null && friendM.getIsFavorite() && !C2844b.u(c2730t.y1())) {
                        return true;
                    }
                }
            }
            return false;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.E, this.F, this.G, continuation);
            hVar.D = obj;
            return hVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                uy0.h hVar = (uy0.h) this.D;
                g<Pair<List<C2730t>, List<Long>>> gVar = this.E;
                a aVar = new a(this.F, this.G, hVar);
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

        public final Object invoke(uy0.h<? super Triple<? extends List<C2730t>, ? extends List<Long>, Boolean>> hVar, Continuation<? super Unit> continuation) {
            return create(hVar, continuation).invokeSuspend(Unit.a);
        }
    }

    public static final g<Triple<List<C2730t>, List<Long>, Boolean>> a(g<? extends Pair<? extends List<C2730t>, ? extends List<Long>>> gVar, int i, AbstractC2608L0 abstractC2608L0) {
        Intrinsics.j(gVar, "<this>");
        Intrinsics.j(abstractC2608L0, "repository");
        return i.R(new h(gVar, abstractC2608L0, i, null));
    }
}
