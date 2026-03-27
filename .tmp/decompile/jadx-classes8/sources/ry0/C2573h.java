package ry0;

import Pj.J;
import Pj.N;
import Rj.k;
import Rj.l;
import androidx.compose.runtime.j1;
import androidx.lifecycle.X;
import androidx.lifecycle.j0;
import androidx.paging.f0;
import androidx.paging.g0;
import androidx.paging.h0;
import androidx.paging.p0;
import au.P;
import com.kakao.talk.drawer.expiring.model.ExpiringMediaItemKey;
import com.kakao.talk.drawer.model.Media;
import f50.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C2730t;
import ry0.InterfaceC1576a;
import uy0.M;
import uy0.Q;
import uy0.g;
import uy0.h;
import uy0.i;

/* JADX INFO: renamed from: gu.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaViewDetailViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u00013B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001f\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001e8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R#\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0&0%8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R$\u00102\u001a\u00020,2\u0006\u0010-\u001a\u00020,8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00064"}, d2 = {"Lgu/h;", "LPj/J;", "Landroidx/lifecycle/X;", "savedStateHandle", "LZt/a;", "repository", "<init>", "(Landroidx/lifecycle/X;LZt/a;)V", "", "e2", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LRj/l;", "currentItem", "", "m2", "(LRj/l;)V", "onCleared", "()V", "K", "Landroidx/lifecycle/X;", "L", "LZt/a;", "LPj/N;", "M", "LPj/N;", "E2", "()LPj/N;", "G2", "(LPj/N;)V", "initialSelection", "Luy0/Q;", "Lhp/t;", "N", "Luy0/Q;", "A2", "()Luy0/Q;", "currentChatRoom", "Luy0/g;", "Landroidx/paging/h0;", "O", "Luy0/g;", "C2", "()Luy0/g;", "drawerLivePagingData", "Lcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;", "value", "D2", "()Lcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;", "F2", "(Lcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;)V", "initialKey", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2573h extends J {

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final X savedStateHandle;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final InterfaceC1576a repository;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public N initialSelection;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final Q<C2730t> currentChatRoom;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final g<h0<l>> drawerLivePagingData;

    /* JADX INFO: renamed from: gu.h$a */
    /* JADX INFO: compiled from: ExpiringMediaViewDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lgu/h$a;", "Lf50/c;", "Lgu/h;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a extends c<C2573h> {
    }

    /* JADX INFO: renamed from: gu.h$b */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements g<C2730t> {
        public final /* synthetic */ g C;

        /* JADX INFO: renamed from: gu.h$b$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements h {
            public final /* synthetic */ h C;

            /* JADX INFO: renamed from: gu.h$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.drawer.expiring.viewmodel.ExpiringMediaViewDetailViewModel$special$$inlined$map$1$2", f = "ExpiringMediaViewDetailViewModel.kt", l = {50}, m = "emit")
            public static final class C0369a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0369a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(h hVar) {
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
                    boolean r0 = r6 instanceof ry0.C2573h.b.a.C0369a
                    if (r0 == 0) goto L13
                    r0 = r6
                    gu.h$b$a$a r0 = (ry0.C2573h.b.a.C0369a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    gu.h$b$a$a r0 = new gu.h$b$a$a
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
                    java.lang.Number r5 = (java.lang.Number) r5
                    long r5 = r5.longValue()
                    hp.J0$a r2 = ry0.C2603J0.INSTANCE
                    hp.J0 r2 = r2.j()
                    hp.t r5 = r2.d0(r5)
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L4f
                    return r1
                L4f:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2573h.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public b(g gVar) {
            this.C = gVar;
        }

        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2573h(X x, InterfaceC1576a interfaceC1576a) {
        super(x);
        Intrinsics.j(x, "savedStateHandle");
        Intrinsics.j(interfaceC1576a, "repository");
        this.savedStateHandle = x;
        this.repository = interfaceC1576a;
        String strL2 = l2();
        this.initialSelection = new N(strL2 == null ? D2().getStrId() : strL2, D2().getSortKey(), i2());
        this.currentChatRoom = i.r0(new b(i.v(i.F(j1.s(new Function0() { // from class: gu.f
            public final Object invoke() {
                return C2573h.w2(this.C);
            }
        })))), j0.a(this), M.a.d(), (Object) null);
        this.drawerLivePagingData = androidx.paging.h.a(new f0(new g0(20, 5, false, 1, 0, 0, 52, (DefaultConstructorMarker) null), D2(), new Function0() { // from class: gu.g
            public final Object invoke() {
                return C2573h.x2(this.C);
            }
        }).a(), j0.a(this));
    }

    public static final Long w2(C2573h c2573h) {
        long chatId;
        l lVarJ2 = c2573h.j2();
        k kVarH = lVarJ2 != null ? lVarJ2.h() : null;
        if (kVarH instanceof com.kakao.talk.db.model.chatlog.c) {
            chatId = ((com.kakao.talk.db.model.chatlog.c) kVarH).getChatRoomId();
        } else {
            if (!(kVarH instanceof Media)) {
                return null;
            }
            chatId = ((Media) kVarH).getChatId();
        }
        return Long.valueOf(chatId);
    }

    public static final p0 x2(C2573h c2573h) {
        return new P(c2573h.D2(), c2573h.repository);
    }

    public final Q<C2730t> A2() {
        return this.currentChatRoom;
    }

    public final g<h0<l>> C2() {
        return this.drawerLivePagingData;
    }

    public final ExpiringMediaItemKey D2() {
        Object objF = this.savedStateHandle.f("key");
        if (objF != null) {
            return (ExpiringMediaItemKey) objF;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: E2, reason: from getter */
    public final N getInitialSelection() {
        return this.initialSelection;
    }

    public final void F2(ExpiringMediaItemKey expiringMediaItemKey) {
        Intrinsics.j(expiringMediaItemKey, "value");
        this.savedStateHandle.n("key", expiringMediaItemKey);
    }

    public final void G2(N n) {
        this.initialSelection = n;
    }

    public Object e2(Continuation<? super Boolean> continuation) {
        return Boxing.a(false);
    }

    public void m2(l currentItem) {
        Intrinsics.j(currentItem, "currentItem");
        F2(ExpiringMediaItemKey.j(D2(), 0L, currentItem.i(), 1, null));
        Pj.X xG2 = g2();
        Pj.X x = xG2 instanceof Pj.X ? xG2 : null;
        if (x != null) {
            x.C();
        }
    }

    public void onCleared() {
        super.onCleared();
        t2((l) null);
    }
}
