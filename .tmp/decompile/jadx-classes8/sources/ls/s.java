package ls;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatPrivateMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0013\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0006R\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010 ¨\u0006\""}, d2 = {"Lls/s;", "", "<init>", "()V", "", "jsonString", "(Ljava/lang/String;)V", "Lls/s$a;", "metaType", "value", "", "d", "(Lls/s$a;Ljava/lang/String;)V", "chatPrivateMeta", "c", "(Lls/s;)V", "b", "(Lls/s$a;)Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "that", "a", "(Lls/s;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "e", "Lorg/json/JSONObject;", "Lorg/json/JSONObject;", "privateMetaJson", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class s {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JSONObject privateMetaJson = new JSONObject();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: ChatPrivateMeta.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lls/s$a;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Companion", "a", "None", "NAME", "IMAGEPATH", "FAVORITE", "PUSHSOUND", "CHATHIDE", "FULL_IMAGE_URL", "IMAGE_URL", "CHAT_CATEGORY", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private final String type;
        public static final a None = new a("None", 0, "");
        public static final a NAME = new a("NAME", 1, "name");
        public static final a IMAGEPATH = new a("IMAGEPATH", 2, "imagePath");
        public static final a FAVORITE = new a("FAVORITE", 3, "favorite");
        public static final a PUSHSOUND = new a("PUSHSOUND", 4, "push_sound");
        public static final a CHATHIDE = new a("CHATHIDE", 5, "chat_hide");
        public static final a FULL_IMAGE_URL = new a("FULL_IMAGE_URL", 6, "fullImageUrl");
        public static final a IMAGE_URL = new a("IMAGE_URL", 7, "imageUrl");
        public static final a CHAT_CATEGORY = new a("CHAT_CATEGORY", 8, "chat_category");

        /* JADX INFO: renamed from: ls.s$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: ChatPrivateMeta.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lls/s$a$a;", "", "<init>", "()V", "", "type", "Lls/s$a;", "a", "(Ljava/lang/String;)Lls/s$a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(String type) {
                Intrinsics.j(type, "type");
                for (a aVar : a.values()) {
                    if (Intrinsics.e(aVar.getType(), type)) {
                        return aVar;
                    }
                }
                return a.None;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ a[] $values() {
            return new a[]{None, NAME, IMAGEPATH, FAVORITE, PUSHSOUND, CHATHIDE, FULL_IMAGE_URL, IMAGE_URL, CHAT_CATEGORY};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = EnumEntriesKt.a(aVarArr$values);
            INSTANCE = new Companion(null);
        }

        private a(String str, int i, String str2) {
            this.type = str2;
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

        public final String getType() {
            return this.type;
        }
    }

    public s() {
    }

    public final boolean a(s that) {
        Intrinsics.j(that, "that");
        try {
            Iterator<String> itKeys = that.privateMetaJson.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!Intrinsics.e(that.privateMetaJson.optString(next), this.privateMetaJson.optString(next))) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final String b(a metaType) {
        Intrinsics.j(metaType, "metaType");
        return this.privateMetaJson.optString(metaType.getType(), null);
    }

    public final void c(s chatPrivateMeta) {
        Intrinsics.j(chatPrivateMeta, "chatPrivateMeta");
        for (a aVar : a.values()) {
            String strB = chatPrivateMeta.b(aVar);
            if (strB != null) {
                d(aVar, strB);
            }
        }
    }

    public final void d(a metaType, String value) {
        Intrinsics.j(metaType, "metaType");
        try {
            this.privateMetaJson.put(metaType.getType(), value);
        } catch (JSONException unused) {
        }
    }

    public final void e(String jsonString) {
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.privateMetaJson.put(next, jSONObject.getString(next));
            }
        } catch (Exception unused) {
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !Intrinsics.e(s.class, other.getClass())) {
            return false;
        }
        s sVar = (s) other;
        if (sVar.privateMetaJson.length() != this.privateMetaJson.length()) {
            return false;
        }
        Iterator<String> itKeys = this.privateMetaJson.keys();
        while (itKeys.hasNext()) {
            if (!sVar.privateMetaJson.has(itKeys.next())) {
                return false;
            }
        }
        return Intrinsics.e(this.privateMetaJson.toString(), sVar.toString());
    }

    public int hashCode() {
        return this.privateMetaJson.toString().hashCode();
    }

    public String toString() {
        String string = this.privateMetaJson.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public s(String str) {
        if (str != null) {
            e(str);
        }
    }
}
