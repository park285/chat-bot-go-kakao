package ip;

import com.kakao.talk.openlink.db.model.OpenLink;
import ej.A;
import hN.q;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mf.O3;
import ry0.C2603J0;
import ry0.C2730t;

/* JADX INFO: compiled from: ChatRoomComparators.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lip/f;", "", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Comparator<C2730t> b = new Companion.b(new Companion.C0416a(new Comparator() { // from class: ip.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return f.m((C2730t) obj, (C2730t) obj2);
        }
    }));
    public static final Comparator<C2730t> c = new Companion.b(new Companion.C0416a(new Comparator() { // from class: ip.b
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return f.h((C2730t) obj, (C2730t) obj2);
        }
    }));
    public static final Comparator<C2730t> d = new Companion.b(new Companion.C0416a(new Comparator() { // from class: ip.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return f.f((C2730t) obj, (C2730t) obj2);
        }
    }));
    public static final Comparator<C2730t> e = new Comparator() { // from class: ip.d
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return f.g((C2730t) obj, (C2730t) obj2);
        }
    };
    public static final Comparator<C2730t> f = new Companion.b(new Companion.C0416a(new Comparator() { // from class: ip.e
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return f.i((C2730t) obj, (C2730t) obj2);
        }
    }));

    /* JADX INFO: renamed from: ip.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatRoomComparators.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0002\f\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00040\nj\b\u0012\u0004\u0012\u00020\u0004`\u000b2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00040\nj\b\u0012\u0004\u0012\u00020\u0004`\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00040\nj\b\u0012\u0004\u0012\u00020\u0004`\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR$\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00040\nj\b\u0012\u0004\u0012\u00020\u0004`\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR$\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00040\nj\b\u0012\u0004\u0012\u00020\u0004`\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Lip/f$a;", "", "<init>", "()V", "Lhp/t;", "chatRoom", "", "a", "(Lhp/t;)I", "sortOrder", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "b", "(I)Ljava/util/Comparator;", "defaultComparator", "Ljava/util/Comparator;", "SMART_SORT_COMPARATOR", "FAVORITE_COMPARATOR", "TEAMCHAT_SORT_COMPARATOR", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: ip.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ChatRoomComparators.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u001f\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lip/f$a$a;", "Ljava/util/Comparator;", "Lhp/t;", "Lkotlin/Comparator;", "comparator", "<init>", "(Ljava/util/Comparator;)V", "lhs", "rhs", "", "a", "(Lhp/t;Lhp/t;)I", "C", "Ljava/util/Comparator;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0416a implements Comparator<C2730t> {

            /* JADX INFO: renamed from: C, reason: from kotlin metadata */
            public final Comparator<C2730t> comparator;

            public C0416a(Comparator<C2730t> comparator) {
                Intrinsics.j(comparator, "comparator");
                this.comparator = comparator;
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(C2730t lhs, C2730t rhs) {
                Intrinsics.j(lhs, "lhs");
                Intrinsics.j(rhs, "rhs");
                List list = (List) ph.a.a.c().getValue();
                boolean zContains = list.contains(Long.valueOf(lhs.getId()));
                boolean zContains2 = list.contains(Long.valueOf(rhs.getId()));
                if (zContains && zContains2) {
                    return ((float) list.indexOf(Long.valueOf(lhs.getId()))) > ((float) list.indexOf(Long.valueOf(rhs.getId()))) ? -1 : 1;
                }
                if (zContains) {
                    return -1;
                }
                if (zContains2) {
                    return 1;
                }
                return this.comparator.compare(lhs, rhs);
            }
        }

        /* JADX INFO: renamed from: ip.f$a$b */
        /* JADX INFO: compiled from: ChatRoomComparators.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u001f\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lip/f$a$b;", "Ljava/util/Comparator;", "Lhp/t;", "Lkotlin/Comparator;", "comparator", "<init>", "(Ljava/util/Comparator;)V", "lhs", "rhs", "", "a", "(Lhp/t;Lhp/t;)I", "C", "Ljava/util/Comparator;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class b implements Comparator<C2730t> {

            /* JADX INFO: renamed from: C, reason: from kotlin metadata */
            public final Comparator<C2730t> comparator;

            public b(Comparator<C2730t> comparator) {
                Intrinsics.j(comparator, "comparator");
                this.comparator = comparator;
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(C2730t lhs, C2730t rhs) {
                if (O3.G(lhs)) {
                    return -1;
                }
                if (O3.G(rhs)) {
                    return 1;
                }
                return this.comparator.compare(lhs, rhs);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(C2730t chatRoom) {
            OpenLink openLinkC;
            Intrinsics.j(chatRoom, "chatRoom");
            return (!O3.r(chatRoom) || (openLinkC = q.y().c(chatRoom.getLinkId())) == null) ? chatRoom.getLastUpdatedAt() : Math.max(C2603J0.INSTANCE.j().I0(openLinkC), chatRoom.getLastUpdatedAt());
        }

        public final Comparator<C2730t> b(int sortOrder) {
            return (sortOrder == 0 || sortOrder == 1) ? f.b : sortOrder != 2 ? sortOrder != 3 ? sortOrder != 4 ? f.b : f.b : f.d : f.c;
        }

        public Companion() {
        }
    }

    public static final int f(C2730t c2730t, C2730t c2730t2) {
        Intrinsics.j(c2730t, "lhs");
        Intrinsics.j(c2730t2, "rhs");
        boolean zE = A.e(c2730t, (Set) null, false, 3, (Object) null);
        boolean zE2 = A.e(c2730t2, (Set) null, false, 3, (Object) null);
        if (zE && !zE2) {
            return -1;
        }
        if (!zE2 || zE) {
            return b.compare(c2730t, c2730t2);
        }
        return 1;
    }

    public static final int g(C2730t c2730t, C2730t c2730t2) {
        Intrinsics.j(c2730t, "lhs");
        Intrinsics.j(c2730t2, "rhs");
        Companion companion = INSTANCE;
        int iA = companion.a(c2730t);
        int iA2 = companion.a(c2730t2);
        if (iA < iA2) {
            return -1;
        }
        if (iA <= iA2 && c2730t.getId() >= c2730t2.getId()) {
            return c2730t.getId() > c2730t2.getId() ? -1 : 0;
        }
        return 1;
    }

    public static final int h(C2730t c2730t, C2730t c2730t2) {
        Intrinsics.j(c2730t, "lhs");
        Intrinsics.j(c2730t2, "rhs");
        if (c2730t.z1() <= 0 && c2730t2.z1() > 0) {
            return 1;
        }
        if (c2730t.z1() <= 0 || c2730t2.z1() > 0) {
            return b.compare(c2730t, c2730t2);
        }
        return -1;
    }

    public static final int i(C2730t c2730t, C2730t c2730t2) {
        Intrinsics.j(c2730t, "lhs");
        Intrinsics.j(c2730t2, "rhs");
        if (!c2730t.H2() && c2730t2.H2()) {
            return 1;
        }
        if (!c2730t.H2() || c2730t2.H2()) {
            return b.compare(c2730t, c2730t2);
        }
        return -1;
    }

    public static final int m(C2730t c2730t, C2730t c2730t2) {
        Intrinsics.j(c2730t, "lhs");
        Intrinsics.j(c2730t2, "rhs");
        Companion companion = INSTANCE;
        int iA = companion.a(c2730t);
        int iA2 = companion.a(c2730t2);
        if (iA < iA2) {
            return 1;
        }
        if (iA > iA2) {
            return -1;
        }
        if (O3.r(c2730t2) != O3.r(c2730t)) {
            return O3.r(c2730t2) ? 1 : -1;
        }
        if (c2730t.getId() < c2730t2.getId()) {
            return 1;
        }
        return c2730t.getId() > c2730t2.getId() ? -1 : 0;
    }
}
