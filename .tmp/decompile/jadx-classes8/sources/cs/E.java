package cs;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RecentlyEmoticonEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0010BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0010\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u0018\u0010\u001bR\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcs/E;", "", "", "emoticonId", "lastUsedAt", "", "countUsed", "", "v", "itemCode", "itemCategory", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;I)V", "LHM/E;", "g", "()LHM/E;", "a", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "e", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "d", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "I", "()I", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class E {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Long emoticonId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Long lastUsedAt;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Integer countUsed;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String v;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String itemCode;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int itemCategory;

    /* JADX INFO: renamed from: cs.E$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RecentlyEmoticonEntity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcs/E$a;", "", "<init>", "()V", "", "Lcs/E;", "LHM/E;", "a", "(Ljava/util/List;)Ljava/util/List;", "", "TABLE_NAME", "Ljava/lang/String;", "COL_JS_ORDER", "COL_JS_ITEM_RESOURCE", "COL_JS_EXPIRED_AT", "COL_JS_IS_PLUS", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {

        /* JADX INFO: renamed from: cs.E$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0349a<T> implements Comparator {
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return px0.c.e(Integer.valueOf(((HM.E) t2).e()), Integer.valueOf(((HM.E) t).e()));
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<HM.E> a(List<E> list) {
            Intrinsics.j(list, "<this>");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                HM.E eG = ((E) it.next()).g();
                if (eG != null) {
                    arrayList.add(eG);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((HM.E) obj).a() > 0) {
                    arrayList2.add(obj);
                }
            }
            return CollectionsKt.sortedWith(arrayList2, new C0349a());
        }

        public Companion() {
        }
    }

    public E(Long l, Long l2, Integer num, String str, String str2, int i) {
        this.emoticonId = l;
        this.lastUsedAt = l2;
        this.countUsed = num;
        this.v = str;
        this.itemCode = str2;
        this.itemCategory = i;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getCountUsed() {
        return this.countUsed;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getEmoticonId() {
        return this.emoticonId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getItemCategory() {
        return this.itemCategory;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getItemCode() {
        return this.itemCode;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Long getLastUsedAt() {
        return this.lastUsedAt;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getV() {
        return this.v;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final HM.E g() {
        /*
            r18 = this;
            r0 = r18
            java.lang.String r1 = "is_plus"
            java.lang.String r2 = "item_order"
            java.lang.String r3 = "item_expired_at"
            r4 = 0
            kotlin.Result$Companion r5 = kotlin.Result.D     // Catch: java.lang.Throwable -> L2c
            java.lang.String r5 = r0.v     // Catch: java.lang.Throwable -> L2c
            if (r5 == 0) goto L9c
            boolean r5 = kotlin.text.StringsKt__StringsKt.z0(r5)     // Catch: java.lang.Throwable -> L2c
            r6 = 1
            r5 = r5 ^ r6
            if (r5 != r6) goto L9c
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L2c
            java.lang.String r6 = r0.v     // Catch: java.lang.Throwable -> L2c
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L2c
            boolean r6 = r5.has(r3)     // Catch: java.lang.Throwable -> L2c
            r7 = 0
            if (r6 == 0) goto L2f
            long r9 = r5.getLong(r3)     // Catch: java.lang.Throwable -> L2c
            r13 = r9
            goto L30
        L2c:
            r0 = move-exception
            goto La2
        L2f:
            r13 = r7
        L30:
            boolean r3 = r5.has(r2)     // Catch: java.lang.Throwable -> L2c
            r6 = 0
            if (r3 == 0) goto L3e
            int r2 = r5.getInt(r2)     // Catch: java.lang.Throwable -> L2c
            r16 = r2
            goto L40
        L3e:
            r16 = r6
        L40:
            boolean r2 = r5.has(r1)     // Catch: java.lang.Throwable -> L2c
            if (r2 == 0) goto L51
            boolean r1 = r5.getBoolean(r1)     // Catch: java.lang.Throwable -> L2c
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L2c
            r17 = r1
            goto L53
        L51:
            r17 = r4
        L53:
            cs.v$a r1 = cs.ItemResourceEntity.INSTANCE     // Catch: java.lang.Throwable -> L2c
            java.lang.String r2 = "item_resource"
            org.json.JSONObject r2 = r5.getJSONObject(r2)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r3 = "getJSONObject(...)"
            kotlin.jvm.internal.Intrinsics.i(r2, r3)     // Catch: java.lang.Throwable -> L2c
            cs.v r1 = r1.a(r2)     // Catch: java.lang.Throwable -> L2c
            if (r1 == 0) goto L6d
            HM.w r1 = r1.h()     // Catch: java.lang.Throwable -> L2c
            r15 = r1
        L6b:
            r1 = r6
            goto L6f
        L6d:
            r15 = r4
            goto L6b
        L6f:
            java.lang.String r6 = r0.itemCode     // Catch: java.lang.Throwable -> L2c
            java.lang.Long r2 = r0.emoticonId     // Catch: java.lang.Throwable -> L2c
            if (r6 == 0) goto L9c
            if (r2 == 0) goto L9c
            if (r15 == 0) goto L9c
            long r2 = r2.longValue()     // Catch: java.lang.Throwable -> L2c
            HM.s r9 = r15.i()     // Catch: java.lang.Throwable -> L2c
            java.lang.Long r5 = r0.lastUsedAt     // Catch: java.lang.Throwable -> L2c
            if (r5 == 0) goto L89
            long r7 = r5.longValue()     // Catch: java.lang.Throwable -> L2c
        L89:
            r10 = r7
            java.lang.Integer r0 = r0.countUsed     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto L94
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L2c
            r12 = r0
            goto L95
        L94:
            r12 = r1
        L95:
            HM.E r5 = new HM.E     // Catch: java.lang.Throwable -> L2c
            r7 = r2
            r5.<init>(r6, r7, r9, r10, r12, r13, r15, r16, r17)     // Catch: java.lang.Throwable -> L2c
            goto L9d
        L9c:
            r5 = r4
        L9d:
            java.lang.Object r0 = kotlin.Result.b(r5)     // Catch: java.lang.Throwable -> L2c
            goto Lac
        La2:
            kotlin.Result$Companion r1 = kotlin.Result.D
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.b(r0)
        Lac:
            boolean r1 = kotlin.Result.g(r0)
            if (r1 == 0) goto Lb3
            goto Lb4
        Lb3:
            r4 = r0
        Lb4:
            HM.E r4 = (HM.E) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: cs.E.g():HM.E");
    }
}
