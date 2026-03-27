package js;

import cs.C1918e;
import iy0.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jp.EnumC2843a;
import js.h;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatLogMetas.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u000b\b\u0007\u0018\u0000 02\u00020\u0001:\u0002,)B3\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nB9\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b&\u0010'R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010-\u001a\u0004\b)\u0010.R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010-\u001a\u0004\b/\u0010.R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010-\u001a\u0004\b0\u0010.\"\u0004\b1\u00102¨\u00063"}, d2 = {"Ljs/e;", "", "", "chatRoomId", "chatLogId", "linkId", "", "Ljs/h;", "metas", "<init>", "(JJJLjava/util/List;)V", "revision", "(JJJLjava/util/List;J)V", "Ljs/f;", "e", "()Ljs/f;", "Ljs/a;", "c", "()Ljs/a;", "Ljs/e$b;", "type", "d", "(Ljs/e$b;)Ljs/h;", "newMeta", "", "i", "(Ljs/h;)V", "Lcs/e;", "g", "()Ljava/util/List;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "storedMeta", "h", "(Ljs/h;Ljs/h;)V", "", "a", "Ljava/util/Map;", "metaMap", "b", "J", "()J", "getLinkId", "f", "setRevision", "(J)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class e {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Map<b, h> metaMap;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long chatRoomId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long chatLogId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long linkId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long revision;

    /* JADX INFO: renamed from: js.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatLogMetas.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u0004\u0018\u00010\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljs/e$a;", "", "<init>", "()V", "Ljp/a;", "type", "", "a", "(Ljp/a;)Z", "", "Lcs/e;", "entities", "Ljs/e;", "b", "(Ljava/util/List;)Ljs/e;", "d", "entity", "c", "(Lcs/e;)Ljs/e;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(EnumC2843a type) {
            return type == EnumC2843a.NormalDirect || type == EnumC2843a.NormalMulti;
        }

        public final e b(List<C1918e> entities) {
            Object next;
            Intrinsics.j(entities, "entities");
            if (entities.isEmpty()) {
                return null;
            }
            List<C1918e> list = entities;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C1918e) obj).getType() > b.Legacy.getValue()) {
                    arrayList.add(obj);
                }
            }
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((C1918e) next).getType() == b.Legacy.getValue()) {
                    break;
                }
            }
            C1918e c1918e = (C1918e) next;
            if (!arrayList.isEmpty()) {
                return d(arrayList);
            }
            if (c1918e != null) {
                return c(c1918e);
            }
            return null;
        }

        public final e c(C1918e entity) {
            Object objB;
            int iIntValue;
            b bVarA;
            JSONObject jSONObjectOptJSONObject;
            try {
                Result.Companion companion = Result.D;
                objB = Result.b(new JSONObject(entity.getContent()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            if (Result.g(objB)) {
                objB = null;
            }
            JSONObject jSONObject = (JSONObject) objB;
            if (jSONObject == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.i(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.g(next);
                Integer numU = r.u(next);
                if (numU != null && (bVarA = b.INSTANCE.a((iIntValue = numU.intValue()))) != b.Unknown && (jSONObjectOptJSONObject = jSONObject.optJSONObject(next)) != null) {
                    arrayList.add(h.Companion.c(h.INSTANCE, bVarA, jSONObjectOptJSONObject, entity.getChatId(), entity.getLogId(), Long.valueOf(entity.getLinkId()), null, entity.getRevision(), 0L, iIntValue, 160, null));
                }
            }
            return new e(entity.getChatId(), entity.getLogId(), entity.getLinkId(), arrayList, entity.getRevision());
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final js.e d(java.util.List<cs.C1918e> r27) {
            /*
                Method dump skipped, instruction units count: 250
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: js.e.Companion.d(java.util.List):js.e");
        }

        public Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: ChatLogMetas.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Ljs/e$b;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "a", "Legacy", "Reaction", "Emoticon", "Unknown", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private final int value;
        public static final b Legacy = new b("Legacy", 0, 0);
        public static final b Reaction = new b("Reaction", 1, 1);
        public static final b Emoticon = new b("Emoticon", 2, 2);
        public static final b Unknown = new b("Unknown", 3, -1);

        /* JADX INFO: renamed from: js.e$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: ChatLogMetas.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljs/e$b$a;", "", "<init>", "()V", "", "value", "Ljs/e$b;", "a", "(I)Ljs/e$b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final b a(int value) {
                Object next;
                Iterator it = b.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (value == ((b) next).getValue()) {
                        break;
                    }
                }
                b bVar = (b) next;
                return bVar == null ? b.Unknown : bVar;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ b[] $values() {
            return new b[]{Legacy, Reaction, Emoticon, Unknown};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
            INSTANCE = new Companion(null);
        }

        private b(String str, int i, int i2) {
            this.value = i2;
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    public /* synthetic */ e(long j, long j2, long j3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, (i & 4) != 0 ? 0L : j3, (i & 8) != 0 ? CollectionsKt.emptyList() : list);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getChatLogId() {
        return this.chatLogId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getChatRoomId() {
        return this.chatRoomId;
    }

    public final a c() {
        h hVarD = d(b.Emoticon);
        if (hVarD instanceof a) {
            return (a) hVarD;
        }
        return null;
    }

    public final h d(b type) {
        Intrinsics.j(type, "type");
        return this.metaMap.get(type);
    }

    public final f e() {
        h hVarD = d(b.Reaction);
        if (hVarD instanceof f) {
            return (f) hVarD;
        }
        return null;
    }

    public boolean equals(Object other) {
        if (!(other instanceof e)) {
            return false;
        }
        e eVar = (e) other;
        return this.chatRoomId == eVar.chatRoomId && this.chatLogId == eVar.chatLogId && this.linkId == eVar.linkId && this.revision == eVar.revision;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getRevision() {
        return this.revision;
    }

    public final List<C1918e> g() {
        Map<b, h> map = this.metaMap;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<b, h>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            h value = it.next().getValue();
            long j = this.chatLogId;
            int typeValue = value.getTypeValue();
            long j2 = this.chatRoomId;
            long j3 = this.linkId;
            String string = value.c().toString();
            Intrinsics.i(string, "toString(...)");
            JSONObject jSONObjectE = value.e();
            arrayList.add(new C1918e(j2, j, typeValue, j3, string, jSONObjectE != null ? jSONObjectE.toString() : null, value.getRevision(), value.getExtraRevision()));
        }
        return arrayList;
    }

    public final void h(h newMeta, h storedMeta) {
        long revision = newMeta.getTypeValue() == b.Reaction.getValue() ? newMeta.getRevision() : 0L;
        h.Companion companion = h.INSTANCE;
        b type = newMeta.getType();
        JSONObject content = newMeta.getContent();
        long chatRoomId = newMeta.getChatRoomId();
        long chatLogId = newMeta.getChatLogId();
        Long lValueOf = Long.valueOf(newMeta.getLinkId());
        JSONObject extra = newMeta.getExtra();
        if (extra == null) {
            extra = storedMeta != null ? storedMeta.getExtra() : null;
        }
        this.metaMap.put(newMeta.getType(), companion.b(type, content, chatRoomId, chatLogId, lValueOf, extra, newMeta.getRevision(), revision, newMeta.getTypeValue()));
        if (this.revision < newMeta.getRevision()) {
            this.revision = newMeta.getRevision();
        }
    }

    public int hashCode() {
        return (((((((this.metaMap.hashCode() * 31) + Long.hashCode(this.chatRoomId)) * 31) + Long.hashCode(this.chatLogId)) * 31) + Long.hashCode(this.linkId)) * 31) + Long.hashCode(this.revision);
    }

    public final void i(h newMeta) {
        Intrinsics.j(newMeta, "newMeta");
        h hVar = this.metaMap.get(newMeta.getType());
        if (newMeta.getRevision() > (hVar != null ? hVar.getRevision() : 0L)) {
            h(newMeta, hVar);
        }
    }

    public e(long j, long j2, long j3, List<? extends h> list) {
        Intrinsics.j(list, "metas");
        this.metaMap = new LinkedHashMap();
        this.chatRoomId = j;
        this.chatLogId = j2;
        this.linkId = j3;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            i((h) it.next());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(long j, long j2, long j3, List<? extends h> list, long j4) {
        this(j, j2, j3, list);
        Intrinsics.j(list, "metas");
        if (this.revision < j4) {
            this.revision = j4;
        }
    }
}
