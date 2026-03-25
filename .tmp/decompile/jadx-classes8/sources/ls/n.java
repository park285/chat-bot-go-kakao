package ls;

import cq.MoimMeta;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatMoimMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b'\u0018\u0000 \u001e2\u00020\u0001:\u0002\u0016\u001cB)\b\u0014\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0014\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rB\u0011\b\u0014\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\t\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH$¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b\u001c\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b \u0010\u0018¨\u0006\""}, d2 = {"Lls/n;", "", "Lls/n$a;", "metaType", "", "updateRevision", "badgeRevision", "", "content", "<init>", "(Lls/n$a;JJLjava/lang/String;)V", "Lorg/json/JSONObject;", "commonObj", "(Lorg/json/JSONObject;)V", "Lcq/k;", "meta", "(Lcq/k;)V", "f", "()Lorg/json/JSONObject;", "object", "g", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "a", "toString", "()Ljava/lang/String;", "Lls/n$a;", "d", "()Lls/n$a;", "b", "J", "e", "()J", "c", "Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class n {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final a metaType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long updateRevision;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long badgeRevision;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String content;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: ChatMoimMeta.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lls/n$a;", "", "", "type", "<init>", "(Ljava/lang/String;II)V", "I", "getType", "()I", "Companion", "a", "None", "FloatingNotice", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private final int type;
        public static final a None = new a("None", 0, 0);
        public static final a FloatingNotice = new a("FloatingNotice", 1, 1);

        /* JADX INFO: renamed from: ls.n$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: ChatMoimMeta.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lls/n$a$a;", "", "<init>", "()V", "", "index", "Lls/n$a;", "a", "(I)Lls/n$a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(int index) {
                for (a aVar : a.values()) {
                    if (aVar.getType() == index) {
                        return aVar;
                    }
                }
                return a.None;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ a[] $values() {
            return new a[]{None, FloatingNotice};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = EnumEntriesKt.a(aVarArr$values);
            INSTANCE = new Companion(null);
        }

        private a(String str, int i, int i2) {
            this.type = i2;
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public final int getType() {
            return this.type;
        }
    }

    /* JADX INFO: renamed from: ls.n$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatMoimMeta.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lls/n$b;", "", "<init>", "()V", "Lorg/json/JSONObject;", "commonObj", "Lls/n;", "b", "(Lorg/json/JSONObject;)Lls/n;", "Lcq/k;", "meta", "a", "(Lcq/k;)Lls/n;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: ls.n$b$a */
        /* JADX INFO: compiled from: ChatMoimMeta.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.FloatingNotice.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final n a(MoimMeta meta) {
            Intrinsics.j(meta, "meta");
            if (a.a[a.INSTANCE.a(meta.getType()).ordinal()] == 1) {
                return new m(meta);
            }
            return null;
        }

        public final n b(JSONObject commonObj) {
            Intrinsics.j(commonObj, "commonObj");
            try {
                if (a.a[a.INSTANCE.a(commonObj.getInt("t")).ordinal()] == 1) {
                    return new m(commonObj);
                }
            } catch (Exception unused) {
            }
            return null;
        }

        public Companion() {
        }
    }

    public n(a aVar, long j, long j2, String str) {
        Intrinsics.j(aVar, "metaType");
        Intrinsics.j(str, "content");
        this.metaType = aVar;
        this.updateRevision = j;
        this.badgeRevision = j2;
        this.content = str;
    }

    public final JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("t", this.metaType.getType());
            jSONObject.put("ur", this.updateRevision);
            jSONObject.put("br", this.badgeRevision);
            jSONObject.put("ct", this.content);
            return jSONObject;
        } catch (JSONException unused) {
            throw new IllegalStateException("Default properties are wrong.");
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getBadgeRevision() {
        return this.badgeRevision;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final a getMetaType() {
        return this.metaType;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getUpdateRevision() {
        return this.updateRevision;
    }

    public final JSONObject f() {
        return g(a());
    }

    public abstract JSONObject g(JSONObject object);

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[metaType: " + this.metaType + "], ");
        sb.append("[updateRevision: " + this.updateRevision + "], ");
        sb.append("[badgeRevision: " + this.badgeRevision + "], ");
        sb.append("[content: " + this.content + "], ");
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public n(JSONObject jSONObject) {
        Intrinsics.j(jSONObject, "commonObj");
        this.metaType = a.INSTANCE.a(jSONObject.getInt("t"));
        this.updateRevision = jSONObject.getLong("ur");
        this.badgeRevision = jSONObject.getLong("br");
        this.content = jSONObject.optString("ct");
    }

    public n(MoimMeta moimMeta) {
        Intrinsics.j(moimMeta, "meta");
        this.metaType = a.INSTANCE.a(moimMeta.getType());
        this.updateRevision = moimMeta.getUpdateRevision();
        this.badgeRevision = moimMeta.getBadgeRevision();
        this.content = moimMeta.getContent();
    }
}
