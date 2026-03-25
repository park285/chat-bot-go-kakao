package js;

import com.kakao.talk.bubble.reaction.LogMeta;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import js.e;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatReactionMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001:\u0002$1BU\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eB\u001b\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0011BM\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u001c\u001a\u00020#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010,\u001a\u0004\b/\u0010.R\u001a\u0010\u0007\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010,\u001a\u0004\b0\u0010.R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010,\u001a\u0004\b1\u0010.R\u001a\u0010\n\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010,\u001a\u0004\b$\u0010.R\u001a\u0010\u0012\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u00102\u001a\u0004\b3\u0010\u0016R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00102\u001a\u0004\b+\u0010\u0016R\u0017\u00106\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b5\u0010(\u001a\u0004\b4\u0010*R\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0006¢\u0006\f\n\u0004\b\u001d\u00107\u001a\u0004\b5\u00108R\u0017\u0010<\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b:\u0010(\u001a\u0004\b;\u0010*¨\u0006="}, d2 = {"Ljs/f;", "Ljs/h;", "Lorg/json/JSONObject;", "jsonObject", "", "chatRoomId", "chatLogId", "linkId", "extraJsonObject", "revision", "extraRevision", "", "typeValue", "<init>", "(Lorg/json/JSONObject;JJLjava/lang/Long;Lorg/json/JSONObject;JJI)V", "Lcom/kakao/talk/bubble/reaction/LogMeta;", "remoteMeta", "(Lcom/kakao/talk/bubble/reaction/LogMeta;J)V", "content", "extra", "(JJJJJLorg/json/JSONObject;Lorg/json/JSONObject;I)V", "c", "()Lorg/json/JSONObject;", "e", "", "h", "()Z", "Ljs/f$b;", "type", "l", "(Ljs/f$b;)Z", "", "Ljs/f$a;", "i", "(Lorg/json/JSONObject;)Ljava/util/List;", "Ljs/e$b;", "b", "Ljs/e$b;", "getType", "()Ljs/e$b;", "I", "f", "()I", "d", "J", "getChatRoomId", "()J", "getChatLogId", "g", "a", "Lorg/json/JSONObject;", "getContent", "j", "k", "myReaction", "Ljava/util/List;", "()Ljava/util/List;", "reactionList", "m", "getTotalCount", "totalCount", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class f implements h {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final e.b type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int typeValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long chatRoomId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final long chatLogId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final long linkId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final long revision;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final long extraRevision;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final JSONObject content;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final JSONObject extra;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final int myReaction;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final List<ReactionInfo> reactionList;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final int totalCount;

    /* JADX INFO: renamed from: js.f$a, reason: from toString */
    /* JADX INFO: compiled from: ChatReactionMeta.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Ljs/f$a;", "", "Ljs/f$b;", "type", "", "count", "<init>", "(Ljs/f$b;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljs/f$b;", "b", "()Ljs/f$b;", "setType", "(Ljs/f$b;)V", "I", "setCount", "(I)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ReactionInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public b type;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public int count;

        public ReactionInfo(b bVar, int i) {
            Intrinsics.j(bVar, "type");
            this.type = bVar;
            this.count = i;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final b getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReactionInfo)) {
                return false;
            }
            ReactionInfo reactionInfo = (ReactionInfo) other;
            return this.type == reactionInfo.type && this.count == reactionInfo.count;
        }

        public int hashCode() {
            return (this.type.hashCode() * 31) + Integer.hashCode(this.count);
        }

        public String toString() {
            return "ReactionInfo(type=" + this.type + ", count=" + this.count + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: ChatReactionMeta.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Ljs/f$b;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "CANCEL", "HEART", "LIKE", "CHECK", "LAUGH", "SURPRISE", "SAD", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        private final int value;
        public static final b CANCEL = new b("CANCEL", 0, 0);
        public static final b HEART = new b("HEART", 1, 1);
        public static final b LIKE = new b("LIKE", 2, 2);
        public static final b CHECK = new b("CHECK", 3, 3);
        public static final b LAUGH = new b("LAUGH", 4, 4);
        public static final b SURPRISE = new b("SURPRISE", 5, 5);
        public static final b SAD = new b("SAD", 6, 6);

        private static final /* synthetic */ b[] $values() {
            return new b[]{CANCEL, HEART, LIKE, CHECK, LAUGH, SURPRISE, SAD};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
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

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return px0.c.e(Integer.valueOf(((ReactionInfo) t).getType().getValue()), Integer.valueOf(((ReactionInfo) t2).getType().getValue()));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f(JSONObject jSONObject, long j, long j2, Long l, JSONObject jSONObject2, long j3, long j4, int i) {
        Intrinsics.j(jSONObject, "jsonObject");
        long jLongValue = l != null ? l.longValue() : -1L;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content");
        this(j, j2, jLongValue, j3, j4, jSONObjectOptJSONObject == null ? jSONObject : jSONObjectOptJSONObject, jSONObject2 == null ? jSONObject.optJSONObject("extra") : jSONObject2, i);
    }

    @Override // js.h
    /* JADX INFO: renamed from: a, reason: from getter */
    public long getRevision() {
        return this.revision;
    }

    @Override // js.h
    /* JADX INFO: renamed from: b, reason: from getter */
    public long getExtraRevision() {
        return this.extraRevision;
    }

    @Override // js.h
    public JSONObject c() {
        return getContent();
    }

    @Override // js.h
    /* JADX INFO: renamed from: d, reason: from getter */
    public JSONObject getExtra() {
        return this.extra;
    }

    @Override // js.h
    public JSONObject e() {
        if (h()) {
            return getExtra();
        }
        return null;
    }

    @Override // js.h
    /* JADX INFO: renamed from: f, reason: from getter */
    public int getTypeValue() {
        return this.typeValue;
    }

    @Override // js.h
    /* JADX INFO: renamed from: g, reason: from getter */
    public long getLinkId() {
        return this.linkId;
    }

    @Override // js.h
    public long getChatLogId() {
        return this.chatLogId;
    }

    @Override // js.h
    public long getChatRoomId() {
        return this.chatRoomId;
    }

    @Override // js.h
    public JSONObject getContent() {
        return this.content;
    }

    @Override // js.h
    public e.b getType() {
        return this.type;
    }

    public final boolean h() {
        JSONObject extra = getExtra();
        if (extra != null) {
            return extra.has("my");
        }
        return false;
    }

    public final List<ReactionInfo> i(JSONObject content) {
        EnumEntries<b> entries = b.getEntries();
        ArrayList<b> arrayList = new ArrayList();
        for (Object obj : entries) {
            if (((b) obj) != b.CANCEL) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (b bVar : arrayList) {
            int iOptInt = content.optInt(String.valueOf(bVar.getValue()), -1);
            ReactionInfo reactionInfo = iOptInt <= 0 ? null : new ReactionInfo(bVar, iOptInt);
            if (reactionInfo != null) {
                arrayList2.add(reactionInfo);
            }
        }
        return CollectionsKt.sortedWith(arrayList2, new c());
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getMyReaction() {
        return this.myReaction;
    }

    public final List<ReactionInfo> k() {
        return this.reactionList;
    }

    public final boolean l(b type) {
        Intrinsics.j(type, "type");
        return this.myReaction == type.getValue();
    }

    public f(LogMeta logMeta, long j) {
        Intrinsics.j(logMeta, "remoteMeta");
        long chatId = logMeta.getChatId();
        long logId = logMeta.getLogId();
        long linkId = logMeta.getLinkId();
        long revision = logMeta.getRevision();
        JSONObject jSONObject = new JSONObject(logMeta.getContent());
        String extra = logMeta.getExtra();
        this(chatId, logId, linkId, revision, j, jSONObject, extra != null ? new JSONObject(extra) : null, logMeta.getType());
    }

    public f(long j, long j2, long j3, long j4, long j5, JSONObject jSONObject, JSONObject jSONObject2, int i) {
        Intrinsics.j(jSONObject, "content");
        this.type = e.b.Reaction;
        this.chatRoomId = j;
        this.chatLogId = j2;
        this.linkId = j3;
        this.revision = j4;
        this.extraRevision = j5;
        this.content = jSONObject;
        this.extra = jSONObject2;
        this.typeValue = i;
        int value = b.CANCEL.getValue();
        this.myReaction = jSONObject2 != null ? jSONObject2.optInt("my", value) : value;
        List<ReactionInfo> listI = i(jSONObject);
        this.reactionList = listI;
        Iterator<T> it = listI.iterator();
        int count = 0;
        while (it.hasNext()) {
            count += ((ReactionInfo) it.next()).getCount();
        }
        this.totalCount = count;
    }
}
