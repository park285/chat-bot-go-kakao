package ip;

import com.kakao.talk.activity.main.chatroom.G;
import com.kakao.talk.openlink.db.model.OpenLink;
import hN.q;
import java.util.Comparator;
import java.util.List;
import jp.C2844b;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2603J0;

/* JADX INFO: compiled from: ChatRoomItemComparators.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lip/k;", "", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Comparator<com.kakao.talk.activity.main.chatroom.c> b = new Companion.b(new Companion.C0417a(new Comparator() { // from class: ip.g
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return k.k((com.kakao.talk.activity.main.chatroom.c) obj, (com.kakao.talk.activity.main.chatroom.c) obj2);
        }
    }));
    public static final Comparator<com.kakao.talk.activity.main.chatroom.c> c = new Companion.b(new Companion.C0417a(new Comparator() { // from class: ip.h
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return k.f((com.kakao.talk.activity.main.chatroom.c) obj, (com.kakao.talk.activity.main.chatroom.c) obj2);
        }
    }));
    public static final Comparator<com.kakao.talk.activity.main.chatroom.c> d = new Companion.b(new Companion.C0417a(new Comparator() { // from class: ip.i
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return k.e((com.kakao.talk.activity.main.chatroom.c) obj, (com.kakao.talk.activity.main.chatroom.c) obj2);
        }
    }));
    public static final Comparator<com.kakao.talk.activity.main.chatroom.c> e = new Companion.b(new Companion.C0417a(new Comparator() { // from class: ip.j
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return k.g((com.kakao.talk.activity.main.chatroom.c) obj, (com.kakao.talk.activity.main.chatroom.c) obj2);
        }
    }));

    /* JADX INFO: renamed from: ip.k$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatRoomItemComparators.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R$\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R$\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012¨\u0006\u0018"}, d2 = {"Lip/k$a;", "", "<init>", "()V", "", "sortOrder", "Ljava/util/Comparator;", "Lcom/kakao/talk/activity/main/chatroom/c;", "Lkotlin/Comparator;", "d", "(I)Ljava/util/Comparator;", "chatRoomItem", "c", "(Lcom/kakao/talk/activity/main/chatroom/c;)I", "", "e", "(Lcom/kakao/talk/activity/main/chatroom/c;)Z", "defaultComparator", "Ljava/util/Comparator;", "SMART_SORT_COMPARATOR", "FAVORITE_COMPARATOR", "TEAMCHAT_SORT_COMPARATOR", "b", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: ip.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ChatRoomItemComparators.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u001f\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lip/k$a$a;", "Ljava/util/Comparator;", "Lcom/kakao/talk/activity/main/chatroom/c;", "Lkotlin/Comparator;", "comparator", "<init>", "(Ljava/util/Comparator;)V", "lhs", "rhs", "", "a", "(Lcom/kakao/talk/activity/main/chatroom/c;Lcom/kakao/talk/activity/main/chatroom/c;)I", "C", "Ljava/util/Comparator;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0417a implements Comparator<com.kakao.talk.activity.main.chatroom.c> {

            /* JADX INFO: renamed from: C, reason: from kotlin metadata */
            public final Comparator<com.kakao.talk.activity.main.chatroom.c> comparator;

            public C0417a(Comparator<com.kakao.talk.activity.main.chatroom.c> comparator) {
                Intrinsics.j(comparator, "comparator");
                this.comparator = comparator;
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(com.kakao.talk.activity.main.chatroom.c lhs, com.kakao.talk.activity.main.chatroom.c rhs) {
                Intrinsics.j(lhs, "lhs");
                Intrinsics.j(rhs, "rhs");
                List list = (List) ph.a.a.c().getValue();
                boolean zContains = list.contains(Long.valueOf(lhs.g()));
                boolean zContains2 = list.contains(Long.valueOf(rhs.g()));
                if (zContains && zContains2) {
                    return ((float) list.indexOf(Long.valueOf(lhs.g()))) > ((float) list.indexOf(Long.valueOf(rhs.g()))) ? -1 : 1;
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

        /* JADX INFO: renamed from: ip.k$a$b */
        /* JADX INFO: compiled from: ChatRoomItemComparators.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u001f\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lip/k$a$b;", "Ljava/util/Comparator;", "Lcom/kakao/talk/activity/main/chatroom/c;", "Lkotlin/Comparator;", "comparator", "<init>", "(Ljava/util/Comparator;)V", "lhs", "rhs", "", "a", "(Lcom/kakao/talk/activity/main/chatroom/c;Lcom/kakao/talk/activity/main/chatroom/c;)I", "C", "Ljava/util/Comparator;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class b implements Comparator<com.kakao.talk.activity.main.chatroom.c> {

            /* JADX INFO: renamed from: C, reason: from kotlin metadata */
            public final Comparator<com.kakao.talk.activity.main.chatroom.c> comparator;

            public b(Comparator<com.kakao.talk.activity.main.chatroom.c> comparator) {
                Intrinsics.j(comparator, "comparator");
                this.comparator = comparator;
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(com.kakao.talk.activity.main.chatroom.c lhs, com.kakao.talk.activity.main.chatroom.c rhs) {
                EnumC2843a enumC2843aF;
                EnumC2843a enumC2843aF2;
                if (lhs != null && (enumC2843aF2 = lhs.F()) != null && C2844b.v(enumC2843aF2)) {
                    return -1;
                }
                if (rhs == null || (enumC2843aF = rhs.F()) == null || !C2844b.v(enumC2843aF)) {
                    return this.comparator.compare(lhs, rhs);
                }
                return 1;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int c(com.kakao.talk.activity.main.chatroom.c chatRoomItem) {
            if (chatRoomItem instanceof G) {
                G g = (G) chatRoomItem;
                OpenLink openLinkC = q.y().c(g.l0());
                if (openLinkC != null) {
                    return Math.max(C2603J0.INSTANCE.j().I0(openLinkC), g.y());
                }
            }
            return chatRoomItem.y();
        }

        public final Comparator<com.kakao.talk.activity.main.chatroom.c> d(int sortOrder) {
            return (sortOrder == 0 || sortOrder == 1) ? k.b : sortOrder != 2 ? sortOrder != 3 ? sortOrder != 4 ? k.b : k.b : k.d : k.c;
        }

        public final boolean e(com.kakao.talk.activity.main.chatroom.c cVar) {
            return cVar instanceof com.kakao.talk.activity.main.chatroom.e ? ((com.kakao.talk.activity.main.chatroom.e) cVar).n0() : cVar instanceof G ? ((G) cVar).G() > 0 : cVar.G() > 0;
        }

        public Companion() {
        }
    }

    public static final int e(com.kakao.talk.activity.main.chatroom.c cVar, com.kakao.talk.activity.main.chatroom.c cVar2) {
        Intrinsics.j(cVar, "lhs");
        Intrinsics.j(cVar2, "rhs");
        boolean zL = cVar.l();
        boolean zL2 = cVar2.l();
        if (zL && !zL2) {
            return -1;
        }
        if (!zL2 || zL) {
            return b.compare(cVar, cVar2);
        }
        return 1;
    }

    public static final int f(com.kakao.talk.activity.main.chatroom.c cVar, com.kakao.talk.activity.main.chatroom.c cVar2) {
        Companion companion = INSTANCE;
        Intrinsics.g(cVar);
        boolean zE = companion.e(cVar);
        Intrinsics.g(cVar2);
        boolean zE2 = companion.e(cVar2);
        if (zE && !zE2) {
            return -1;
        }
        if (zE || !zE2) {
            return b.compare(cVar, cVar2);
        }
        return 1;
    }

    public static final int g(com.kakao.talk.activity.main.chatroom.c cVar, com.kakao.talk.activity.main.chatroom.c cVar2) {
        Intrinsics.j(cVar, "lhs");
        Intrinsics.j(cVar2, "rhs");
        if (!cVar.c0() && cVar2.c0()) {
            return 1;
        }
        if (!cVar.c0() || cVar2.c0()) {
            return b.compare(cVar, cVar2);
        }
        return -1;
    }

    public static final int k(com.kakao.talk.activity.main.chatroom.c cVar, com.kakao.talk.activity.main.chatroom.c cVar2) {
        Intrinsics.j(cVar, "lhs");
        Intrinsics.j(cVar2, "rhs");
        Companion companion = INSTANCE;
        int iC = companion.c(cVar);
        int iC2 = companion.c(cVar2);
        if (iC < iC2) {
            return 1;
        }
        if (iC > iC2) {
            return -1;
        }
        boolean z = cVar2 instanceof G;
        if (z != (cVar instanceof G)) {
            return z ? 1 : -1;
        }
        if (cVar.g() < cVar2.g()) {
            return 1;
        }
        return cVar.g() > cVar2.g() ? -1 : 0;
    }
}
