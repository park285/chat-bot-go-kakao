package au;

import androidx.paging.p0;
import androidx.paging.q0;
import com.kakao.talk.drawer.expiring.model.ExpiringMediaItemKey;
import com.kakao.talk.drawer.model.DrawerKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.InterfaceC1576a;

/* JADX INFO: compiled from: ExpiringMediaViewPagingSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00030\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\r\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00030\nH\u0002¢\u0006\u0004\b\r\u0010\fJ*\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0096@¢\u0006\u0004\b\u0013\u0010\u0012J%\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lau/P;", "Landroidx/paging/p0;", "Lcom/kakao/talk/drawer/model/DrawerKey;", "LRj/l;", "Lcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;", "initialKey", "LZt/a;", "repository", "<init>", "(Lcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;LZt/a;)V", "", "m", "(Ljava/util/List;)Lcom/kakao/talk/drawer/model/DrawerKey;", "l", "Landroidx/paging/p0$a;", "params", "Landroidx/paging/p0$b;", "o", "(Landroidx/paging/p0$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "Landroidx/paging/q0;", "state", "n", "(Landroidx/paging/q0;)Lcom/kakao/talk/drawer/model/DrawerKey;", "key", "k", "(Lcom/kakao/talk/drawer/model/DrawerKey;Landroidx/paging/p0$a;)Ljava/util/List;", "p", "(Landroidx/paging/p0$a;)Landroidx/paging/p0$b;", "b", "Lcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;", "c", "LZt/a;", "", "d", "Ljava/util/List;", "items", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class P extends p0<DrawerKey, Rj.l> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ExpiringMediaItemKey initialKey;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC1576a repository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List<Rj.l> items;

    /* JADX INFO: compiled from: ExpiringMediaViewPagingSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaViewPagingSource", f = "ExpiringMediaViewPagingSource.kt", l = {23}, m = "load")
    public static final class a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return P.this.g(null, this);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaViewPagingSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaViewPagingSource", f = "ExpiringMediaViewPagingSource.kt", l = {45}, m = "loadInitial")
    public static final class b extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return P.this.o(null, this);
        }
    }

    public P(ExpiringMediaItemKey expiringMediaItemKey, InterfaceC1576a interfaceC1576a) {
        Intrinsics.j(expiringMediaItemKey, "initialKey");
        Intrinsics.j(interfaceC1576a, "repository");
        this.initialKey = expiringMediaItemKey;
        this.repository = interfaceC1576a;
        this.items = new ArrayList();
    }

    private final DrawerKey l(List<? extends Rj.l> list) {
        Rj.l lVar = (Rj.l) CollectionsKt.lastOrNull(list);
        if (lVar != null) {
            return lVar.i();
        }
        return null;
    }

    private final DrawerKey m(List<? extends Rj.l> list) {
        Rj.l lVar = (Rj.l) CollectionsKt.firstOrNull(list);
        if (lVar != null) {
            return lVar.i();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(androidx.paging.p0.a<com.kakao.talk.drawer.model.DrawerKey> r7, kotlin.coroutines.Continuation<? super androidx.paging.p0.b<com.kakao.talk.drawer.model.DrawerKey, Rj.l>> r8) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: au.P.o(androidx.paging.p0$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g(androidx.paging.p0.a<com.kakao.talk.drawer.model.DrawerKey> r5, kotlin.coroutines.Continuation<? super androidx.paging.p0.b<com.kakao.talk.drawer.model.DrawerKey, Rj.l>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof au.P.a
            if (r0 == 0) goto L13
            r0 = r6
            au.P$a r0 = (au.P.a) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            au.P$a r0 = new au.P$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L4f
            goto L43
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            kotlin.Result$Companion r6 = kotlin.Result.D     // Catch: java.lang.Throwable -> L4f
            boolean r6 = r5 instanceof androidx.paging.p0.a.d     // Catch: java.lang.Throwable -> L4f
            if (r6 == 0) goto L46
            r0.E = r3     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r6 = r4.o(r5, r0)     // Catch: java.lang.Throwable -> L4f
            if (r6 != r1) goto L43
            return r1
        L43:
            androidx.paging.p0$b r6 = (androidx.paging.p0.b) r6     // Catch: java.lang.Throwable -> L4f
            goto L4a
        L46:
            androidx.paging.p0$b r6 = r4.p(r5)     // Catch: java.lang.Throwable -> L4f
        L4a:
            java.lang.Object r4 = kotlin.Result.b(r6)     // Catch: java.lang.Throwable -> L4f
            goto L5a
        L4f:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
        L5a:
            java.lang.Throwable r5 = kotlin.Result.e(r4)
            if (r5 != 0) goto L61
            goto L66
        L61:
            androidx.paging.p0$b$a r4 = new androidx.paging.p0$b$a
            r4.<init>(r5)
        L66:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: au.P.g(androidx.paging.p0$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final List<Rj.l> k(DrawerKey key, p0.a<DrawerKey> params) throws NoWhenBranchMatchedException {
        if (key == null) {
            return CollectionsKt.emptyList();
        }
        int i = -1;
        if (params instanceof p0.a.d) {
            Iterator<Rj.l> it = this.items.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (Intrinsics.e(it.next().i(), key)) {
                    i = i2;
                    break;
                }
                i2++;
            }
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
            return this.items.subList(iIntValue, kotlin.ranges.b.m(((p0.a.d) params).b() + iIntValue, this.items.size()));
        }
        if (params instanceof p0.a.a) {
            Iterator<Rj.l> it2 = this.items.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    iIntValue = -1;
                    break;
                }
                if (Intrinsics.e(it2.next().i(), key)) {
                    break;
                }
                iIntValue++;
            }
            if (iIntValue == -1) {
                return CollectionsKt.emptyList();
            }
            int i3 = iIntValue + 1;
            return i3 >= this.items.size() ? CollectionsKt.emptyList() : this.items.subList(i3, kotlin.ranges.b.m(((p0.a.a) params).b() + i3, this.items.size()));
        }
        if (!(params instanceof p0.a.c)) {
            throw new NoWhenBranchMatchedException();
        }
        Iterator<Rj.l> it3 = this.items.iterator();
        int i4 = 0;
        while (true) {
            if (!it3.hasNext()) {
                i4 = -1;
                break;
            }
            if (Intrinsics.e(it3.next().i(), key)) {
                break;
            }
            i4++;
        }
        if (i4 == -1) {
            return CollectionsKt.emptyList();
        }
        return i4 <= 0 ? CollectionsKt.emptyList() : this.items.subList(kotlin.ranges.b.h(i4 - ((p0.a.c) params).b(), 0), i4);
    }

    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public DrawerKey e(q0<DrawerKey, Rj.l> state) {
        Rj.l lVar;
        Intrinsics.j(state, "state");
        Integer numD = state.d();
        if (numD == null || (lVar = (Rj.l) state.b(numD.intValue())) == null) {
            return null;
        }
        return lVar.i();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final p0.b<DrawerKey, Rj.l> p(p0.a<DrawerKey> params) throws NoWhenBranchMatchedException {
        List<Rj.l> listK = k((DrawerKey) params.a(), params);
        return new p0.b.c(listK, m(listK), l(listK));
    }
}
