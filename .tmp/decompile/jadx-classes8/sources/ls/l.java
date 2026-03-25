package ls;

import IZ.B1;
import com.kakao.talk.db.model.Friend;
import com.kakao.talk.openlink.db.model.OpenLinkProfile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.json.JSONArray;
import org.json.JSONException;
import ry0.C0989d;
import ry0.C2603J0;
import ry0.C2635Z;
import ry0.C2730t;

/* JADX INFO: compiled from: ChatMemberSet.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001ABE\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001a2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J)\u0010\"\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\"\u0010#J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u0013\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110'¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00110'2\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b*\u0010+J%\u0010/\u001a\u00020\t2\u0006\u0010-\u001a\u00020,2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u0002¢\u0006\u0004\b/\u00100J\u001d\u00103\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u0002¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u0002¢\u0006\u0004\b5\u00106J\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0002\u00107\u001a\u00020\u000e¢\u0006\u0004\b8\u00109J\u001b\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b:\u0010;J\u0013\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bA\u00103\u001a\u0004\bB\u0010CR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0016\u0010R\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010QR\u001b\u0010\u0014\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010S\u001a\u0004\bT\u0010CR\u0017\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00020U8F¢\u0006\u0006\u001a\u0004\bV\u0010=R\u0011\u0010Z\u001a\u00020H8F¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0017\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078F¢\u0006\u0006\u001a\u0004\b[\u0010OR\u0011\u0010^\u001a\u00020>8F¢\u0006\u0006\u001a\u0004\b]\u0010@R\u001d\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020_8F¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0011\u0010d\u001a\u00020>8F¢\u0006\u0006\u001a\u0004\bc\u0010@¨\u0006e"}, d2 = {"Lls/l;", "", "", "chatId", "", "activeMemberIds", "watermarks", "", "memberIds", "", "activeMembersCount", "<init>", "(JLjava/util/List;Ljava/util/List;Ljava/util/Set;I)V", "userId", "", "H", "(J)Z", "Lcom/kakao/talk/db/model/Friend;", "m", "()Lcom/kakao/talk/db/model/Friend;", "linkId", "n", "(Ljava/lang/Long;)Lcom/kakao/talk/db/model/Friend;", "", "e", "(J)V", "Lkotlin/Result;", "f", "(JJ)Ljava/lang/Object;", "LOK/a;", "feedMember", "r", "(JLOK/a;)Lcom/kakao/talk/db/model/Friend;", "openLinkId", "A", "(JJLOK/a;)Lcom/kakao/talk/db/model/Friend;", "", "j", "()[J", "", "o", "()Ljava/lang/Iterable;", "p", "(J)Ljava/lang/Iterable;", "Lhp/t;", "chatRoom", "chatLogId", "D", "(Lhp/t;JJ)I", "memberId", "watermark", "J", "(JJ)Z", "E", "(J)J", "checkAccessPermit", "x", "(Z)Ljava/util/List;", "z", "(J)Ljava/util/List;", "w", "()Ljava/util/List;", "", "toString", "()Ljava/lang/String;", "a", "l", "()J", "b", "I", "k", "()I", "Lorg/json/JSONArray;", "c", "Lorg/json/JSONArray;", "memberIdJson", "d", "Ljava/util/Set;", "u", "()Ljava/util/Set;", "Lls/I;", "Lls/I;", "watermarksManager", "Lkotlin/Lazy;", "q", "", "h", "activeMemberIdList", "g", "()Lorg/json/JSONArray;", "activeMemberIdJson", "i", "activeMemberIdSet", "v", "memberIdsString", "", "F", "()Ljava/util/Map;", "watermarkSnapshot", "G", "watermarksString", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class l {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int activeMembersCount;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final JSONArray memberIdJson;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Set<Long> memberIds;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public I watermarksManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy linkId;

    /* JADX INFO: compiled from: ChatMemberSet.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lls/l$a;", "", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: ls.l$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: ChatMemberSet.kt */
        @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f2\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012JA\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00132\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lls/l$a$a;", "", "<init>", "()V", "", "chatId", "Lorg/json/JSONArray;", "activeMemberIds", "watermarks", "memberIds", "", "activeMembersCount", "Lls/l;", "g", "(JLorg/json/JSONArray;Lorg/json/JSONArray;Lorg/json/JSONArray;I)Lls/l;", "", "activeMemberIdList", "b", "(JLjava/util/List;Ljava/util/List;I)Lls/l;", "", "watermarkSet", "", "c", "(JLjava/util/Map;Ljava/util/Set;I)Lls/l;", "me", "other", "", "forceUpdateOtherActiveMemberCount", "isOpenChat", "isFull", "d", "(Lls/l;Lls/l;ZZZ)Lls/l;", "a", "(JI)Lls/l;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ l e(Companion companion, long j, Map map, Set set, int i, int i2, Object obj) {
                if ((i2 & 4) != 0) {
                    set = new LinkedHashSet();
                }
                return companion.c(j, map, set, i);
            }

            public static /* synthetic */ l f(Companion companion, l lVar, l lVar2, boolean z, boolean z2, boolean z3, int i, Object obj) {
                if ((i & 16) != 0) {
                    z3 = true;
                }
                return companion.d(lVar, lVar2, z, z2, z3);
            }

            public final l a(long chatId, int activeMembersCount) {
                return new l(chatId, CollectionsKt.emptyList(), CollectionsKt.emptyList(), kotlin.collections.A.e(), activeMembersCount);
            }

            public final l b(long chatId, List<Long> activeMemberIdList, List<Long> watermarks, int activeMembersCount) {
                Intrinsics.j(activeMemberIdList, "activeMemberIdList");
                TreeSet treeSet = new TreeSet();
                int size = activeMemberIdList.size();
                int i = activeMembersCount - 1;
                ArrayList arrayList = new ArrayList(i);
                ArrayList arrayList2 = new ArrayList(i);
                C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(chatId);
                if (c2730tD0 != null) {
                    treeSet.addAll(c2730tD0.U0().u());
                }
                for (int i2 = 0; i2 < size; i2++) {
                    if (activeMemberIdList.get(i2).longValue() != C0989d.a(Kp.b.a).getUserId()) {
                        arrayList2.add(activeMemberIdList.get(i2));
                        List<Long> list = watermarks;
                        arrayList.add(Long.valueOf((list == null || list.isEmpty()) ? 0L : watermarks.get(i2).longValue()));
                        treeSet.add(activeMemberIdList.get(i2));
                    }
                }
                return new l(chatId, arrayList2, arrayList, treeSet, activeMembersCount);
            }

            public final l c(long chatId, Map<Long, Long> watermarkSet, Set<Long> memberIds, int activeMembersCount) {
                Intrinsics.j(watermarkSet, "watermarkSet");
                Intrinsics.j(memberIds, "memberIds");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator<Long> it = watermarkSet.keySet().iterator();
                while (it.hasNext()) {
                    long jLongValue = it.next().longValue();
                    if (jLongValue != C0989d.a(Kp.b.a).getUserId()) {
                        arrayList.add(Long.valueOf(jLongValue));
                        Long l = watermarkSet.get(Long.valueOf(jLongValue));
                        Intrinsics.g(l);
                        arrayList2.add(l);
                        if (!memberIds.contains(Long.valueOf(jLongValue))) {
                            memberIds.add(Long.valueOf(jLongValue));
                        }
                    }
                }
                return new l(chatId, arrayList, arrayList2, memberIds, activeMembersCount);
            }

            public final l d(l me, l other, boolean forceUpdateOtherActiveMemberCount, boolean isOpenChat, boolean isFull) {
                Intrinsics.j(me, "me");
                Intrinsics.j(other, "other");
                LinkedHashMap linkedHashMap = new LinkedHashMap(me.F());
                TreeSet treeSet = new TreeSet(me.u());
                for (Friend friend : isOpenChat ? other.p(other.q()) : other.o()) {
                    Long l = linkedHashMap.get(Long.valueOf(friend.getId()));
                    long jE = other.E(friend.getId());
                    if (l == null) {
                        if (isFull) {
                            linkedHashMap.put(Long.valueOf(friend.getId()), Long.valueOf(jE));
                        }
                    } else if (l.longValue() < jE) {
                        linkedHashMap.put(Long.valueOf(friend.getId()), Long.valueOf(jE));
                    }
                    if (!treeSet.contains(Long.valueOf(friend.getId())) && isFull) {
                        treeSet.add(Long.valueOf(friend.getId()));
                    }
                }
                return c(me.getChatId(), linkedHashMap, treeSet, forceUpdateOtherActiveMemberCount ? other.getActiveMembersCount() : Math.max(linkedHashMap.size() + 1, me.getActiveMembersCount()));
            }

            public final l g(long chatId, JSONArray activeMemberIds, JSONArray watermarks, JSONArray memberIds, int activeMembersCount) throws JSONException {
                Intrinsics.j(activeMemberIds, "activeMemberIds");
                if (watermarks != null && activeMemberIds.length() != watermarks.length()) {
                    throw new IllegalArgumentException(("chatId : " + chatId + " /// activeMemberIds doesn't match watermakrs : " + activeMemberIds + ", " + watermarks).toString());
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int length = activeMemberIds.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(Long.valueOf(activeMemberIds.getLong(i)));
                    arrayList2.add(Long.valueOf(watermarks != null ? watermarks.getLong(i) : 0L));
                }
                TreeSet treeSet = new TreeSet();
                if (memberIds != null) {
                    int length2 = memberIds.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        treeSet.add(Long.valueOf(memberIds.getLong(i2)));
                    }
                }
                return new l(chatId, arrayList, arrayList2, treeSet, activeMembersCount);
            }

            public Companion() {
            }
        }
    }

    /* JADX INFO: compiled from: ChatMemberSet.kt */
    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"ls/l$b", "", "Lcom/kakao/talk/db/model/Friend;", "", "iterator", "()Ljava/util/Iterator;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Iterable<Friend>, KMappedMarker {
        public b() {
        }

        @Override // java.lang.Iterable
        public Iterator<Friend> iterator() {
            return IZ.C.a.q(l.this.h()).iterator();
        }
    }

    /* JADX INFO: compiled from: ChatMemberSet.kt */
    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"ls/l$c", "", "Lcom/kakao/talk/db/model/Friend;", "", "iterator", "()Ljava/util/Iterator;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements Iterable<Friend>, KMappedMarker {
        public final /* synthetic */ long D;

        public c(long j) {
            this.D = j;
        }

        @Override // java.lang.Iterable
        public Iterator<Friend> iterator() {
            return B1.a.p(l.this.h(), this.D).iterator();
        }
    }

    public l(long j, List<Long> list, List<Long> list2, Set<Long> set, int i) {
        Intrinsics.j(list, "activeMemberIds");
        Intrinsics.j(list2, "watermarks");
        this.chatId = j;
        this.activeMembersCount = i;
        Set<Long> setUnmodifiableSet = Collections.unmodifiableSet(set);
        Intrinsics.i(setUnmodifiableSet, "unmodifiableSet(...)");
        this.memberIds = setUnmodifiableSet;
        this.linkId = LazyKt__LazyJVMKt.b(new Function0() { // from class: ls.i
            public final Object invoke() {
                return Long.valueOf(l.I(this.C));
            }
        });
        this.memberIdJson = new JSONArray((Collection) setUnmodifiableSet);
        this.watermarksManager = (list.isEmpty() && list2.isEmpty()) ? new I() : new I(list, list2);
    }

    public static /* synthetic */ Friend B(l lVar, long j, long j2, OK.a aVar, int i, Object obj) {
        if ((i & 4) != 0) {
            aVar = null;
        }
        return lVar.A(j, j2, aVar);
    }

    public static final String C(String str) {
        return "caller: C3 from " + str;
    }

    public static final long I(l lVar) {
        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(lVar.chatId);
        if (c2730tD0 != null) {
            return c2730tD0.getLinkId();
        }
        return -1L;
    }

    public static /* synthetic */ Friend s(l lVar, long j, OK.a aVar, int i, Object obj) {
        if ((i & 2) != 0) {
            aVar = null;
        }
        return lVar.r(j, aVar);
    }

    public static final String t(String str) {
        return "caller: C3 from " + str;
    }

    public static /* synthetic */ List y(l lVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return lVar.x(z);
    }

    public final Friend A(long userId, long openLinkId, OK.a feedMember) {
        if (C0989d.a(Kp.b.a).h(userId) && openLinkId > 0) {
            try {
                OpenLinkProfile openLinkProfileB = hN.q.y().b(openLinkId);
                if (openLinkProfileB == null) {
                    openLinkProfileB = OpenLinkProfile.O.k(openLinkId);
                }
                return new Friend(openLinkProfileB);
            } catch (Throwable unused) {
            }
        }
        Friend friendO = B1.a.o(userId, openLinkId);
        if (friendO == null) {
            friendO = Friend.INSTANCE.e(userId, feedMember);
        }
        if (this.chatId > 0 && !friendO.getType().getIsCompleted()) {
            final String strB = g50.a.b(this);
            C2635Z.INSTANCE.V(this.chatId, kotlin.collections.i.listOf(Long.valueOf(userId)), new Function0() { // from class: ls.j
                public final Object invoke() {
                    return l.C(strB);
                }
            });
        }
        return friendO;
    }

    public final int D(C2730t chatRoom, long userId, long chatLogId) {
        Intrinsics.j(chatRoom, "chatRoom");
        return this.watermarksManager.e(chatRoom, userId, chatLogId);
    }

    public final long E(long memberId) {
        return this.watermarksManager.f(memberId);
    }

    public final Map<Long, Long> F() {
        return this.watermarksManager.h();
    }

    public final String G() {
        String string = this.watermarksManager.g().toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public final boolean H(long userId) {
        return h().contains(Long.valueOf(userId));
    }

    public final boolean J(long memberId, long watermark) {
        return this.watermarksManager.j(memberId, watermark);
    }

    public final void e(long chatId) {
        IZ.C.a.f(chatId, this.memberIds);
    }

    public final Object f(long chatId, long linkId) {
        return B1.a.j(chatId, this.memberIds, linkId);
    }

    public final JSONArray g() {
        return this.watermarksManager.getActiveMemberIdsJson();
    }

    public final List<Long> h() {
        return this.watermarksManager.a();
    }

    public final Set<Long> i() {
        return this.watermarksManager.b();
    }

    public final long[] j() {
        return this.watermarksManager.getActiveMemberIds();
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getActiveMembersCount() {
        return this.activeMembersCount;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    public final Friend m() {
        if (h().isEmpty()) {
            return null;
        }
        return IZ.C.a.p(h().get(0).longValue());
    }

    public final Friend n(Long linkId) {
        if (h().isEmpty() || linkId == null) {
            return null;
        }
        return B1.a.o(h().get(0).longValue(), linkId.longValue());
    }

    public final Iterable<Friend> o() {
        return new b();
    }

    public final Iterable<Friend> p(long linkId) {
        return new c(linkId);
    }

    public final long q() {
        return ((Number) this.linkId.getValue()).longValue();
    }

    public final Friend r(long userId, OK.a feedMember) {
        if (C0989d.a(Kp.b.a).h(userId)) {
            return com.kakao.talk.myprofile.data.a.a.g();
        }
        Friend friendP = IZ.C.a.p(userId);
        if (friendP == null) {
            friendP = Friend.INSTANCE.e(userId, feedMember);
        }
        if (this.chatId > 0 && !friendP.getType().getIsCompleted()) {
            final String strB = g50.a.b(this);
            C2635Z.INSTANCE.V(this.chatId, kotlin.collections.i.listOf(Long.valueOf(userId)), new Function0() { // from class: ls.k
                public final Object invoke() {
                    return l.t(strB);
                }
            });
        }
        return friendP;
    }

    public String toString() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str = String.format(Locale.US, "activeMemberIds:" + g() + ", membersMap:" + o() + " openChatMembersMap" + p(q()) + ", activeMemberCount:" + this.activeMembersCount, Arrays.copyOf(new Object[0], 0));
        Intrinsics.i(str, "format(...)");
        return str;
    }

    public final Set<Long> u() {
        return this.memberIds;
    }

    public final String v() {
        String string = this.memberIdJson.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public final List<Long> w() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = h().iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            Friend friendP = IZ.C.a.p(jLongValue);
            if (friendP != null && friendP.getAccessPermit() == null) {
                arrayList.add(Long.valueOf(jLongValue));
            }
        }
        return arrayList;
    }

    public final List<Long> x(boolean checkAccessPermit) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = h().iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            Friend friendP = IZ.C.a.p(jLongValue);
            if (friendP == null || !friendP.getType().getIsCompleted() || (checkAccessPermit && friendP.getAccessPermit() == null)) {
                arrayList.add(Long.valueOf(jLongValue));
            }
        }
        return arrayList;
    }

    public final List<Long> z(long linkId) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = h().iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            Friend friendO = B1.a.o(jLongValue, linkId);
            if (friendO == null || !friendO.getType().getIsCompleted()) {
                arrayList.add(Long.valueOf(jLongValue));
            }
        }
        return arrayList;
    }
}
