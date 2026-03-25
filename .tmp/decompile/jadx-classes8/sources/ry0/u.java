package ry0;

import Bp.a;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import com.kakao.talk.commerce.api.response.ShopperConfigButton;
import com.kakao.talk.commerce.api.response.ShopperGnb;
import iy0.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C3013e;
import ry0.K;
import ry0.O;
import uy0.C;
import uy0.M;
import uy0.Q;
import uy0.T;
import uy0.g;
import uy0.h;
import uy0.i;

/* JADX INFO: compiled from: CommerceShopperTabViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R#\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e0\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R#\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e0\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"LAp/u;", "Landroidx/lifecycle/i0;", "Lop/e;", "getOptionsMenuUseCase", "Lry0/K;", "ioDispatcher", "<init>", "(Lop/e;Lry0/K;)V", "", "optionsMenuId", "LBp/a;", "c2", "(I)LBp/a;", "Lcom/kakao/talk/commerce/api/response/ShopperGnb;", "", "f2", "(Lcom/kakao/talk/commerce/api/response/ShopperGnb;)Ljava/util/List;", "C", "Lop/e;", "D", "Lry0/K;", "Luy0/C;", "E", "Luy0/C;", "e2", "()Luy0/C;", "_shopperOptionsMenuChange", "Luy0/Q;", "F", "Luy0/Q;", "d2", "()Luy0/Q;", "shopperOptionsMenuChange", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class u extends i0 {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final C3013e getOptionsMenuUseCase;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final K ioDispatcher;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final C<List<a>> _shopperOptionsMenuChange;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Q<List<a>> shopperOptionsMenuChange;

    /* JADX INFO: renamed from: Ap.u$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: CommerceShopperTabViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.shopper.CommerceShopperTabViewModel$1", f = "CommerceShopperTabViewModel.kt", l = {38}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: Ap.u$a$a */
        /* JADX INFO: compiled from: CommerceShopperTabViewModel.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a<T> implements h {
            public final /* synthetic */ u C;

            public a(u uVar) {
                this.C = uVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<? extends Bp.a> list, Continuation<? super Unit> continuation) {
                Object objEmit = this.C.e2().emit(list, continuation);
                return objEmit == rx0.a.f() ? objEmit : Unit.a;
            }
        }

        /* JADX INFO: renamed from: Ap.u$a$b */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class b implements g<List<? extends Bp.a>> {
            public final /* synthetic */ g C;
            public final /* synthetic */ u D;

            /* JADX INFO: renamed from: Ap.u$a$b$a */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class a<T> implements h {
                public final /* synthetic */ h C;
                public final /* synthetic */ u D;

                /* JADX INFO: renamed from: Ap.u$a$b$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.commerce.ui.shopper.CommerceShopperTabViewModel$1$invokeSuspend$$inlined$map$1$2", f = "CommerceShopperTabViewModel.kt", l = {50}, m = "emit")
                public static final class C0002a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0002a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(h hVar, u uVar) {
                    this.C = hVar;
                    this.D = uVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof ry0.u.M.b.a.C0002a
                        if (r0 == 0) goto L13
                        r0 = r6
                        Ap.u$a$b$a$a r0 = (ry0.u.M.b.a.C0002a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        Ap.u$a$b$a$a r0 = new Ap.u$a$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.C
                        java.lang.Object r1 = rx0.a.f()
                        int r2 = r0.D
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.b(r6)
                        goto L47
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.b(r6)
                        uy0.h r6 = r4.C
                        com.kakao.talk.commerce.api.response.ShopperGnb r5 = (com.kakao.talk.commerce.api.response.ShopperGnb) r5
                        Ap.u r4 = r4.D
                        java.util.List r4 = ry0.u.b2(r4, r5)
                        r0.D = r3
                        java.lang.Object r4 = r6.emit(r4, r0)
                        if (r4 != r1) goto L47
                        return r1
                    L47:
                        kotlin.Unit r4 = kotlin.Unit.a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ry0.u.M.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(g gVar, u uVar) {
                this.C = gVar;
                this.D = uVar;
            }

            public Object collect(h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new a(hVar, this.D), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return u.this.new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                b bVar = new b(i.F(i.r0(u.this.getOptionsMenuUseCase.a(), j0.a(u.this), M.a.b(uy0.M.a, 0L, 0L, 3, (Object) null), (Object) null)), u.this);
                a aVar = new a(u.this);
                this.C = 1;
                if (bVar.collect(aVar, this) == objF) {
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

    public u(C3013e c3013e, K k) {
        Intrinsics.j(c3013e, "getOptionsMenuUseCase");
        Intrinsics.j(k, "ioDispatcher");
        this.getOptionsMenuUseCase = c3013e;
        this.ioDispatcher = k;
        C<List<a>> cA = T.a(CollectionsKt.emptyList());
        this._shopperOptionsMenuChange = cA;
        this.shopperOptionsMenuChange = i.d(cA);
        i.d(j0.a(this), k, (O) null, new M(null), 2, (Object) null);
    }

    public final a c2(int optionsMenuId) {
        Object next;
        Iterator it = ((Iterable) this.shopperOptionsMenuChange.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((a) next).getOptionsMenuId() == optionsMenuId) {
                break;
            }
        }
        return (a) next;
    }

    public final Q<List<a>> d2() {
        return this.shopperOptionsMenuChange;
    }

    public final C<List<a>> e2() {
        return this._shopperOptionsMenuChange;
    }

    public final List<a> f2(ShopperGnb shopperGnb) {
        List<ShopperConfigButton> listB = shopperGnb.b();
        ArrayList arrayList = new ArrayList();
        for (ShopperConfigButton shopperConfigButton : listB) {
            Object search = s.J(shopperConfigButton.getId(), "search", false) ? new a.Search(shopperConfigButton.getUrl()) : s.J(shopperConfigButton.getId(), "my", false) ? new a.My(shopperConfigButton.getUrl()) : s.J(shopperConfigButton.getId(), "gift", false) ? new a.Gift(shopperConfigButton.getUrl()) : s.J(shopperConfigButton.getId(), "cart", false) ? new a.Cart(shopperConfigButton.getUrl()) : s.J(shopperConfigButton.getId(), "config", false) ? a.e.e : null;
            if (search != null) {
                arrayList.add(search);
            }
        }
        return arrayList;
    }
}
