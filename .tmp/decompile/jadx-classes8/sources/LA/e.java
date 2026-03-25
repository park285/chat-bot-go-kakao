package LA;

import IZ.V;
import android.content.Context;
import android.content.res.Resources;
import android.view.DisplayCutout;
import android.view.WindowManager;
import com.kakao.talk.application.App;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: compiled from: FloatingMetricsPositionAligner.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ5\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00112\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H\u0002¢\u0006\u0004\b\u001f\u0010 Ji\u0010&\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010$j\u0004\u0018\u0001`%2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00112\u001e\u0010#\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00130\"H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0011H\u0002¢\u0006\u0004\b)\u0010*J%\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\u00132\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0011H\u0002¢\u0006\u0004\b+\u0010,J%\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\u00132\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0011H\u0002¢\u0006\u0004\b-\u0010,JA\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00130\u00132\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0006\u0010\u001d\u001a\u00020\u0011H\u0002¢\u0006\u0004\b/\u00100JI\u00101\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010$j\u0004\u0018\u0001`%2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0011H\u0002¢\u0006\u0004\b3\u0010*J%\u00104\u001a\b\u0012\u0004\u0012\u00020\n0\u00132\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0011H\u0002¢\u0006\u0004\b4\u0010,J'\u00105\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0$j\u0002`%2\u0006\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b5\u00106J7\u00107\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0$j\u0002`%2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b7\u00108J7\u00109\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0$j\u0002`%2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b9\u00108J7\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0$j\u0002`%2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b:\u00108J\u000f\u0010;\u001a\u00020\u0006H\u0016¢\u0006\u0004\b;\u0010\bJ7\u0010>\u001a\u0012\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020<0$j\u0002`=2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b>\u00108J\u0017\u0010?\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010AR\u0016\u0010C\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010BR\u0016\u0010D\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010BR\u0016\u0010E\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010BR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006I"}, d2 = {"LLA/e;", "LLA/s;", "LLA/r;", "floatingMetricsOwnerProvider", "<init>", "(LLA/r;)V", "", "H", "()V", "G", "", "statusBarHeight", "n", "(I)I", "", "C", "()Z", "LLA/q;", "exceptOwner", "", "v", "(LLA/q;)Ljava/util/List;", "x", "metricsOwner", "F", "(ILLA/q;)Z", "y", "D", "(I)Z", "targetOwner", "comparisonOwners", "E", "(IILLA/q;Ljava/util/List;)Z", "filteredOwners", "Lkotlin/Function2;", "getAlignedYByAnchorBlock", "Lkotlin/Pair;", "Lcom/kakao/talk/floatingmetrics/FloatingMetricsPosition;", "o", "(Ljava/util/List;IILLA/q;Lkotlin/jvm/functions/Function2;)Lkotlin/Pair;", "anchorOwner", "s", "(ILLA/q;)I", "t", "(ILLA/q;)Ljava/util/List;", "u", "sourceOwners", "A", "(IILjava/util/List;LLA/q;)Ljava/util/List;", "p", "(Ljava/util/List;IILLA/q;)Lkotlin/Pair;", "q", "r", "e", "(LLA/q;)Lkotlin/Pair;", "a", "(IILLA/q;)Lkotlin/Pair;", "g", "c", "b", "", "Lcom/kakao/talk/floatingmetrics/FloatingMetricsScalePosition;", "d", "f", "(LLA/q;)V", "LLA/r;", "I", "orientation", "screenHeight", "screenWidth", "B", "()Ljava/util/List;", "owners", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class e implements s {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final r floatingMetricsOwnerProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int orientation;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int screenHeight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int screenWidth;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a<T> implements Comparator {
        public final /* synthetic */ int C;

        public a(int i) {
            this.C = i;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return px0.c.e(Integer.valueOf(Math.abs(((q) t).h().getCoordinate().getActual().y - this.C)), Integer.valueOf(Math.abs(((q) t2).h().getCoordinate().getActual().y - this.C)));
        }
    }

    /* JADX INFO: compiled from: FloatingMetricsPositionAligner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function2<Integer, q, List<? extends Integer>> {
        public b(Object obj) {
            super(2, obj, e.class, "getAlignedYByAnchor", "getAlignedYByAnchor(ILcom/kakao/talk/floatingmetrics/FloatingMetricsOwner;)Ljava/util/List;", 0);
        }

        public final List<Integer> a(int i, q qVar) {
            Intrinsics.j(qVar, "p1");
            return ((e) ((CallableReference) this).receiver).t(i, qVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), (q) obj2);
        }
    }

    /* JADX INFO: compiled from: FloatingMetricsPositionAligner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function2<Integer, q, List<? extends Integer>> {
        public c(Object obj) {
            super(2, obj, e.class, "getAnyExtraAlignedYByAnchor", "getAnyExtraAlignedYByAnchor(ILcom/kakao/talk/floatingmetrics/FloatingMetricsOwner;)Ljava/util/List;", 0);
        }

        public final List<Integer> a(int i, q qVar) {
            Intrinsics.j(qVar, "p1");
            return ((e) ((CallableReference) this).receiver).u(i, qVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), (q) obj2);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return px0.c.e(Integer.valueOf(((q) t).h().getCoordinate().getActual().y), Integer.valueOf(((q) t2).h().getCoordinate().getActual().y));
        }
    }

    /* JADX INFO: renamed from: LA.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C0074e<T> implements Comparator {
        public final /* synthetic */ int C;

        public C0074e(int i) {
            this.C = i;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return px0.c.e(Integer.valueOf(Math.abs(((q) t).h().getCoordinate().getActual().y - this.C)), Integer.valueOf(Math.abs(((q) t2).h().getCoordinate().getActual().y - this.C)));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class f<T> implements Comparator {
        public final /* synthetic */ int C;

        public f(int i) {
            this.C = i;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            T next;
            FloatingMetrics floatingMetricsH;
            FloatingCoordinate coordinate;
            WindowManager.LayoutParams actual;
            FloatingMetrics floatingMetricsH2;
            FloatingCoordinate coordinate2;
            WindowManager.LayoutParams actual2;
            Iterator<T> it = ((List) t).iterator();
            T next2 = null;
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iAbs = Math.abs(((q) next).h().getCoordinate().getActual().y - this.C);
                    do {
                        T next3 = it.next();
                        int iAbs2 = Math.abs(((q) next3).h().getCoordinate().getActual().y - this.C);
                        if (iAbs > iAbs2) {
                            next = next3;
                            iAbs = iAbs2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            q qVar = (q) next;
            int i = Integer.MAX_VALUE;
            Integer numValueOf = Integer.valueOf(Math.abs(((qVar == null || (floatingMetricsH2 = qVar.h()) == null || (coordinate2 = floatingMetricsH2.getCoordinate()) == null || (actual2 = coordinate2.getActual()) == null) ? Integer.MAX_VALUE : actual2.y) - this.C));
            Iterator<T> it2 = ((List) t2).iterator();
            if (it2.hasNext()) {
                next2 = it2.next();
                if (it2.hasNext()) {
                    int iAbs3 = Math.abs(((q) next2).h().getCoordinate().getActual().y - this.C);
                    do {
                        T next4 = it2.next();
                        int iAbs4 = Math.abs(((q) next4).h().getCoordinate().getActual().y - this.C);
                        if (iAbs3 > iAbs4) {
                            next2 = next4;
                            iAbs3 = iAbs4;
                        }
                    } while (it2.hasNext());
                }
            }
            q qVar2 = (q) next2;
            if (qVar2 != null && (floatingMetricsH = qVar2.h()) != null && (coordinate = floatingMetricsH.getCoordinate()) != null && (actual = coordinate.getActual()) != null) {
                i = actual.y;
            }
            return px0.c.e(numValueOf, Integer.valueOf(Math.abs(i - this.C)));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class g<T> implements Comparator {
        public final /* synthetic */ Comparator C;

        public g(Comparator comparator) {
            this.C = comparator;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.C.compare(t, t2);
            return iCompare != 0 ? iCompare : px0.c.e(Integer.valueOf(((q) t2).h().getCoordinate().getActual().y), Integer.valueOf(((q) t).h().getCoordinate().getActual().y));
        }
    }

    public e(r rVar) {
        Intrinsics.j(rVar, "floatingMetricsOwnerProvider");
        this.floatingMetricsOwnerProvider = rVar;
        H();
    }

    public static final boolean w(q qVar) {
        Intrinsics.j(qVar, "it");
        return qVar.h().getIsVisible();
    }

    public static final boolean x(q qVar, q qVar2) {
        Intrinsics.j(qVar2, "it");
        return qVar2.h().getCoordinate().getOrientation() == qVar.h().getCoordinate().getOrientation();
    }

    public static final boolean y(e eVar, q qVar) {
        Intrinsics.j(qVar, "it");
        return qVar.h().getCoordinate().getScreen().x == eVar.screenWidth && qVar.h().getCoordinate().getScreen().y == eVar.screenHeight;
    }

    public static final boolean z(q qVar, q qVar2) {
        Intrinsics.j(qVar2, "it");
        return Intrinsics.e(qVar2, qVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<List<q>> A(int x, int y, List<? extends q> sourceOwners, q targetOwner) {
        if (sourceOwners.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        if (sourceOwners.size() == 1) {
            return kotlin.collections.i.listOf(sourceOwners);
        }
        int intersectionSize = targetOwner.c().getIntersectionSize() + targetOwner.c().getIntersectionGapSize();
        List<? extends q> list = sourceOwners;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (q qVar : list) {
            arrayList.add(new Pair(Integer.valueOf(qVar.h().getCoordinate().getActual().y), Integer.valueOf(qVar.h().getCoordinate().getActual().y + qVar.c().getIntersectionSize() + qVar.c().getIntersectionGapSize())));
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(CollectionsKt.mutableListOf(new q[]{CollectionsKt.first(sourceOwners)}));
        int size = sourceOwners.size();
        for (int i = 1; i < size; i++) {
            int i2 = i - 1;
            if (Math.min(Math.abs(((Number) ((Pair) arrayList.get(i)).g()).intValue() - ((Number) ((Pair) arrayList.get(i2)).h()).intValue()), Math.abs(((Number) ((Pair) arrayList.get(i)).h()).intValue() - ((Number) ((Pair) arrayList.get(i2)).g()).intValue())) <= intersectionSize) {
                ((List) CollectionsKt.last(arrayList2)).add(sourceOwners.get(i));
            } else {
                arrayList2.add(CollectionsKt.mutableListOf(new q[]{sourceOwners.get(i)}));
            }
        }
        if (arrayList2.size() > 1) {
            kotlin.collections.k.sortWith(arrayList2, new f(y));
        }
        int size2 = arrayList2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            arrayList2.set(i3, CollectionsKt.toMutableList(CollectionsKt.sortedWith((Iterable) arrayList2.get(i3), new g(new C0074e(y)))));
        }
        return arrayList2;
    }

    public final List<q> B() {
        return this.floatingMetricsOwnerProvider.a();
    }

    public final boolean C() {
        DisplayCutout cutout = V.w(V.a, (Context) null, 1, (Object) null).getCutout();
        return (cutout != null ? cutout.getSafeInsetTop() : 0) > 0;
    }

    public final boolean D(int y) {
        return y >= 0 && y <= this.screenHeight;
    }

    public final boolean E(int x, int y, q targetOwner, List<? extends q> comparisonOwners) {
        boolean zF = F(x, targetOwner);
        ArrayList<q> arrayList = new ArrayList();
        for (Object obj : comparisonOwners) {
            q qVar = (q) obj;
            if (zF == F(qVar.h().getCoordinate().getActual().x, qVar)) {
                arrayList.add(obj);
            }
        }
        int intersectionSize = targetOwner.c().getIntersectionSize() + y;
        if (arrayList.isEmpty()) {
            return false;
        }
        for (q qVar2 : arrayList) {
            int intersectionGapSize = qVar2.c().getIntersectionGapSize() - 1;
            int i = qVar2.h().getCoordinate().getActual().y - intersectionGapSize;
            int intersectionSize2 = qVar2.h().getCoordinate().getActual().y + qVar2.c().getIntersectionSize() + intersectionGapSize;
            if ((i <= y && y <= intersectionSize2) || (i <= intersectionSize && intersectionSize <= intersectionSize2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean F(int x, q metricsOwner) {
        return x <= (this.screenWidth - metricsOwner.c().getFloatingSize()) / 2;
    }

    public final void G() {
        H();
    }

    public final void H() {
        this.orientation = Resources.getSystem().getConfiguration().orientation;
        r50.i iVar = r50.i.a;
        this.screenWidth = iVar.k(App.I.a());
        Resources system = Resources.getSystem();
        Intrinsics.i(system, "getSystem(...)");
        this.screenHeight = n(iVar.p(system));
    }

    @Override // LA.s
    public Pair<Integer, Integer> a(int x, int y, q metricsOwner) {
        Intrinsics.j(metricsOwner, "metricsOwner");
        G();
        return new Pair<>(Integer.valueOf(F(x, metricsOwner) ? -metricsOwner.c().getEdgeMarginSize() : (this.screenWidth - metricsOwner.h().getCoordinate().getActual().width) + metricsOwner.c().getEdgeMarginSize()), Integer.valueOf(Math.max(Math.min(y, this.screenHeight - metricsOwner.c().getFloatingSize()), 0)));
    }

    @Override // LA.s
    public void b() {
        G();
    }

    @Override // LA.s
    public Pair<Integer, Integer> c(int x, int y, q metricsOwner) {
        Intrinsics.j(metricsOwner, "metricsOwner");
        G();
        List<q> listV = v(metricsOwner);
        boolean zF = F(x, metricsOwner);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listV) {
            q qVar = (q) obj;
            if (zF == F(qVar.h().getCoordinate().getActual().x, qVar)) {
                arrayList.add(obj);
            }
        }
        if (D(y) && !E(x, y, metricsOwner, arrayList)) {
            return new Pair<>(Integer.valueOf(x), Integer.valueOf(y));
        }
        Iterator<T> it = A(x, y, arrayList, metricsOwner).iterator();
        while (it.hasNext()) {
            Pair<Integer, Integer> pairP = p((List) it.next(), x, y, metricsOwner);
            if (pairP != null) {
                return pairP;
            }
        }
        return new Pair<>(Integer.valueOf(x), Integer.valueOf(y));
    }

    @Override // LA.s
    public Pair<Float, Float> d(int x, int y, q metricsOwner) {
        Intrinsics.j(metricsOwner, "metricsOwner");
        int floatingSize = this.screenHeight - metricsOwner.c().getFloatingSize();
        Float fValueOf = Float.valueOf(x == 0 ? x : x / this.screenWidth);
        float f2 = y;
        if (y != 0) {
            f2 /= floatingSize;
        }
        return new Pair<>(fValueOf, Float.valueOf(f2));
    }

    @Override // LA.s
    public Pair<Integer, Integer> e(q metricsOwner) {
        Intrinsics.j(metricsOwner, "metricsOwner");
        G();
        if (metricsOwner.h().getCoordinate().getLatest().equals(0, 0)) {
            return new Pair<>(Integer.valueOf((this.screenWidth - metricsOwner.c().getFloatingSize()) + metricsOwner.c().getEdgeMarginSize()), Integer.valueOf((this.screenHeight - metricsOwner.c().getFloatingSize()) / 2));
        }
        return new Pair<>(Integer.valueOf(metricsOwner.h().getCoordinate().getScaled().x < 0.5f ? -metricsOwner.c().getEdgeMarginSize() : (this.screenWidth - metricsOwner.c().getFloatingSize()) + metricsOwner.c().getEdgeMarginSize()), Integer.valueOf((int) ((this.screenHeight - metricsOwner.c().getFloatingSize()) * metricsOwner.h().getCoordinate().getScaled().y)));
    }

    @Override // LA.s
    public void f(q metricsOwner) {
        Intrinsics.j(metricsOwner, "metricsOwner");
        metricsOwner.h().getCoordinate().getScreen().set(this.screenWidth, this.screenHeight);
    }

    @Override // LA.s
    public Pair<Integer, Integer> g(int x, int y, q metricsOwner) {
        Intrinsics.j(metricsOwner, "metricsOwner");
        G();
        List listSortedWith = CollectionsKt.sortedWith(v(metricsOwner), new a(y));
        boolean zF = F(x, metricsOwner);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSortedWith) {
            q qVar = (q) obj;
            if (zF == F(qVar.h().getCoordinate().getActual().x, qVar)) {
                arrayList.add(obj);
            }
        }
        if (D(y) && !E(x, y, metricsOwner, arrayList)) {
            return new Pair<>(Integer.valueOf(x), Integer.valueOf(y));
        }
        Pair<Integer, Integer> pairO = o(arrayList, x, y, metricsOwner, new b(this));
        if (pairO != null) {
            return pairO;
        }
        Pair<Integer, Integer> pairO2 = o(arrayList, x, y, metricsOwner, new c(this));
        return pairO2 != null ? pairO2 : new Pair<>(Integer.valueOf(x), Integer.valueOf(y));
    }

    public final int n(int statusBarHeight) {
        int i = r50.i.a.i(App.I.a());
        return !C() ? i - statusBarHeight : i;
    }

    public final Pair<Integer, Integer> o(List<? extends q> filteredOwners, int x, int y, q metricsOwner, Function2<? super Integer, ? super q, ? extends List<Integer>> getAlignedYByAnchorBlock) {
        for (q qVar : filteredOwners) {
            int iS = s(x, qVar);
            Iterator it = ((List) getAlignedYByAnchorBlock.invoke(Integer.valueOf(y), qVar)).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (D(iIntValue) && !E(iS, iIntValue, metricsOwner, filteredOwners)) {
                    return new Pair<>(Integer.valueOf(iS), Integer.valueOf(iIntValue));
                }
            }
        }
        return null;
    }

    public final Pair<Integer, Integer> p(List<? extends q> filteredOwners, int x, int y, q metricsOwner) {
        for (q qVar : filteredOwners) {
            int iQ = q(x, qVar);
            Iterator<T> it = r(y, qVar).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (D(iIntValue) && !E(iQ, iIntValue, metricsOwner, filteredOwners)) {
                    return new Pair<>(Integer.valueOf(iQ), Integer.valueOf(iIntValue));
                }
            }
        }
        return null;
    }

    public final List<Integer> r(int y, q anchorOwner) {
        FloatingConstants floatingConstantsC = anchorOwner.c();
        WindowManager.LayoutParams actual = anchorOwner.h().getCoordinate().getActual();
        int intersectionSize = floatingConstantsC.getIntersectionSize() + floatingConstantsC.getIntersectionGapSize();
        int floatingSize = (this.screenHeight - floatingConstantsC.getFloatingSize()) - floatingConstantsC.getIntersectionSize();
        int i = actual.y;
        int i2 = i < 0 ? i + intersectionSize : i - intersectionSize;
        int i3 = floatingSize < i ? i - intersectionSize : i + intersectionSize;
        return anchorOwner.h().getCoordinate().getActual().y - y > 0 ? CollectionsKt.listOf(new Integer[]{Integer.valueOf(i2), Integer.valueOf(i3)}) : CollectionsKt.listOf(new Integer[]{Integer.valueOf(i3), Integer.valueOf(i2)});
    }

    public final List<Integer> t(int y, q anchorOwner) {
        int i = anchorOwner.h().getCoordinate().getActual().y;
        int shadowMarginSize = anchorOwner.c().getShadowMarginSize();
        FloatingConstants floatingConstantsC = anchorOwner.c();
        int intersectionSize = floatingConstantsC.getIntersectionSize() + floatingConstantsC.getIntersectionGapSize();
        int intersectionSize2 = anchorOwner.c().getIntersectionSize();
        int i2 = -shadowMarginSize;
        int i3 = i2 + intersectionSize2;
        int i4 = this.screenHeight - (((int) (50 * Resources.getSystem().getDisplayMetrics().density)) + shadowMarginSize);
        int i5 = i4 - intersectionSize2;
        if ((i3 > i && y <= i2) || (y + 1 <= i && i < i3)) {
            y = i + intersectionSize;
        } else if ((i5 >= i || y < i4) && (i5 >= i || y <= i - intersectionSize)) {
            int i6 = y + intersectionSize;
            int i7 = y - (i6 - i);
            int i8 = intersectionSize + i;
            int i9 = (i8 - y) + y;
            if (i < y && i8 > y) {
                return CollectionsKt.listOf(new Integer[]{Integer.valueOf(i9), Integer.valueOf(i7)});
            }
            if (i8 > i6 && i < i6) {
                return CollectionsKt.listOf(new Integer[]{Integer.valueOf(i7), Integer.valueOf(i9)});
            }
        } else {
            y = i - intersectionSize;
        }
        return kotlin.collections.i.listOf(Integer.valueOf(y));
    }

    public final List<Integer> u(int y, q anchorOwner) {
        int i = anchorOwner.h().getCoordinate().getActual().y;
        FloatingConstants floatingConstantsC = anchorOwner.c();
        int intersectionSize = floatingConstantsC.getIntersectionSize() + floatingConstantsC.getIntersectionGapSize();
        ArrayList arrayList = new ArrayList();
        int i2 = y - ((y + intersectionSize) - i);
        int i3 = y + ((i + intersectionSize) - y);
        if (i2 >= 0) {
            arrayList.add(Integer.valueOf(i2));
        }
        if (i3 < this.screenHeight - intersectionSize) {
            arrayList.add(Integer.valueOf(i3));
        }
        return arrayList;
    }

    public final List<q> v(final q exceptOwner) {
        return SequencesKt___SequencesKt.s0(SequencesKt___SequencesKt.n0(SequencesKt___SequencesKt.S(SequencesKt___SequencesKt.R(SequencesKt___SequencesKt.R(SequencesKt___SequencesKt.R(CollectionsKt.asSequence(B()), new Function1() { // from class: LA.a
            public final Object invoke(Object obj) {
                return Boolean.valueOf(e.w((q) obj));
            }
        }), new Function1() { // from class: LA.b
            public final Object invoke(Object obj) {
                return Boolean.valueOf(e.x(exceptOwner, (q) obj));
            }
        }), new Function1() { // from class: LA.c
            public final Object invoke(Object obj) {
                return Boolean.valueOf(e.y(this.C, (q) obj));
            }
        }), new Function1() { // from class: LA.d
            public final Object invoke(Object obj) {
                return Boolean.valueOf(e.z(exceptOwner, (q) obj));
            }
        }), new d()));
    }

    public final int q(int x, q anchorOwner) {
        return x;
    }

    public final int s(int x, q anchorOwner) {
        return x;
    }
}
