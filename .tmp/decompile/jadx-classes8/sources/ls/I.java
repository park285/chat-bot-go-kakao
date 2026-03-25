package ls;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import jp.C2844b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import ry0.C2730t;

/* JADX INFO: compiled from: WatermarksManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0016\n\u0002\b\u0004\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\b\b\u0001\u0018\u0000 72\u00020\u0001:\u0001\u001aB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B)\b\u0016\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0002\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0003R&\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00198\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010$\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010)\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(RT\u0010.\u001aB\u0012\f\u0012\n +*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n +*\u0004\u0018\u00010\u00050\u0005 +* \u0012\f\u0012\n +*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n +*\u0004\u0018\u00010\u00050\u0005\u0018\u00010,0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010-R \u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010-R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u0005018F¢\u0006\u0006\u001a\u0004\b \u00102R\u001d\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050,8F¢\u0006\u0006\u001a\u0004\b4\u00105R\u0011\u00108\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b7\u0010#¨\u00069"}, d2 = {"Lls/I;", "", "<init>", "()V", "", "", "activeMemberIdArray", "waterMarks", "(Ljava/util/List;Ljava/util/List;)V", "memberId", "watermark", "", "j", "(JJ)Z", "userId", "f", "(J)J", "Lhp/t;", "chatRoom", "chatLogId", "", "e", "(Lhp/t;JJ)I", "", "i", "", "a", "Ljava/util/List;", "()Ljava/util/List;", "getActiveMemberIdList$annotations", "activeMemberIdList", "Lorg/json/JSONArray;", "b", "Lorg/json/JSONArray;", "d", "()Lorg/json/JSONArray;", "activeMemberIdsJson", "", "c", "[J", "()[J", "activeMemberIds", "", "kotlin.jvm.PlatformType", "", "Ljava/util/Map;", "watermarkMap", "unreadCountsCache", "sortedWatermarkList", "", "()Ljava/util/Set;", "activeMemberIdSet", "h", "()Ljava/util/Map;", "watermarkSnapShot", "g", "watermarkArray", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class I {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int h = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List<Long> activeMemberIdList;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JSONArray activeMemberIdsJson;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long[] activeMemberIds;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Map<Long, Long> watermarkMap;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Map<Long, Integer> unreadCountsCache;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final List<Long> sortedWatermarkList;

    /* JADX INFO: renamed from: ls.I$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WatermarksManager.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lls/I$a;", "", "<init>", "()V", "", "", "sortedWatermarks", "targetLogId", "", "b", "(Ljava/util/List;J)I", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int b(List<Long> sortedWatermarks, long targetLogId) {
            int i;
            synchronized (sortedWatermarks) {
                int iBinarySearch = Collections.binarySearch(sortedWatermarks, Long.valueOf(targetLogId));
                if (iBinarySearch >= 0) {
                    while (iBinarySearch > 0) {
                        if (!Intrinsics.e(sortedWatermarks.get(iBinarySearch), sortedWatermarks.get(iBinarySearch - 1))) {
                            return iBinarySearch;
                        }
                        iBinarySearch--;
                    }
                    i = 0;
                } else {
                    i = (-iBinarySearch) - 1;
                }
                return i;
            }
        }

        public Companion() {
        }
    }

    public I() {
        this.watermarkMap = Collections.synchronizedMap(new LinkedHashMap());
        this.unreadCountsCache = new ConcurrentHashMap(16, 0.85f, 1);
        this.sortedWatermarkList = new ArrayList();
        this.activeMemberIdList = Collections.unmodifiableList(new ArrayList());
        this.activeMemberIdsJson = new JSONArray();
        this.activeMemberIds = new long[0];
    }

    public final List<Long> a() {
        return this.activeMemberIdList;
    }

    public final Set<Long> b() {
        return this.watermarkMap.keySet();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long[] getActiveMemberIds() {
        return this.activeMemberIds;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final JSONArray getActiveMemberIdsJson() {
        return this.activeMemberIdsJson;
    }

    public final int e(C2730t chatRoom, long userId, long chatLogId) {
        Integer num;
        Intrinsics.j(chatRoom, "chatRoom");
        if (C2844b.l(chatRoom.y1()) && (num = this.unreadCountsCache.get(Long.valueOf(chatLogId))) != null) {
            return num.intValue();
        }
        int iB = 0;
        try {
            iB = INSTANCE.b(this.sortedWatermarkList, chatLogId);
            Long l = this.watermarkMap.get(Long.valueOf(userId));
            if (l != null) {
                if (l.longValue() < chatLogId) {
                    iB--;
                }
            }
        } catch (IndexOutOfBoundsException unused) {
        }
        if (iB > 99) {
            iB = 99;
        }
        if (C2844b.l(chatRoom.y1())) {
            this.unreadCountsCache.put(Long.valueOf(chatLogId), Integer.valueOf(iB));
        }
        return iB;
    }

    public final long f(long userId) {
        Long l = this.watermarkMap.get(Long.valueOf(userId));
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final JSONArray g() {
        JSONArray jSONArray;
        Map<Long, Long> map = this.watermarkMap;
        Intrinsics.i(map, "watermarkMap");
        synchronized (map) {
            jSONArray = new JSONArray((Collection) this.watermarkMap.values());
        }
        return jSONArray;
    }

    public final Map<Long, Long> h() {
        Map<Long, Long> mapUnmodifiableMap = Collections.unmodifiableMap(this.watermarkMap);
        Intrinsics.i(mapUnmodifiableMap, "unmodifiableMap(...)");
        return mapUnmodifiableMap;
    }

    public final void i() {
        synchronized (this.sortedWatermarkList) {
            Map<Long, Long> map = this.watermarkMap;
            Intrinsics.i(map, "watermarkMap");
            synchronized (map) {
                List<Long> list = this.sortedWatermarkList;
                Collection<Long> collectionValues = this.watermarkMap.values();
                list.clear();
                list.addAll(collectionValues);
                Unit unit = Unit.a;
            }
            kotlin.collections.k.sort(this.sortedWatermarkList);
        }
    }

    public final boolean j(long memberId, long watermark) {
        Map<Long, Long> map = this.watermarkMap;
        Intrinsics.i(map, "watermarkMap");
        synchronized (map) {
            Long l = this.watermarkMap.get(Long.valueOf(memberId));
            if (l != null && l.longValue() < watermark) {
                this.watermarkMap.put(Long.valueOf(memberId), Long.valueOf(watermark));
                i();
                this.unreadCountsCache.clear();
                return true;
            }
            return false;
        }
    }

    public I(List<Long> list, List<Long> list2) {
        Intrinsics.j(list, "activeMemberIdArray");
        Intrinsics.j(list2, "waterMarks");
        this.watermarkMap = Collections.synchronizedMap(new LinkedHashMap());
        this.unreadCountsCache = new ConcurrentHashMap(16, 0.85f, 1);
        this.sortedWatermarkList = new ArrayList();
        List<Long> listUnmodifiableList = Collections.unmodifiableList(list);
        this.activeMemberIdList = listUnmodifiableList;
        this.activeMemberIdsJson = new JSONArray((Collection) listUnmodifiableList);
        this.activeMemberIds = CollectionsKt.toLongArray(listUnmodifiableList);
        if (list.size() == list2.size()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Map<Long, Long> map = this.watermarkMap;
                Intrinsics.i(map, "watermarkMap");
                map.put(list.get(i), list2.get(i));
            }
            i();
            this.unreadCountsCache.clear();
            return;
        }
        throw new IllegalArgumentException("activeMemberIdsArray length not equals watermarks length");
    }
}
