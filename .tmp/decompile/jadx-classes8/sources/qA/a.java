package qA;

import com.kakao.talk.application.App;
import iy0.s;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DrawerPush.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0003\u0016\u000b\bB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0011R\u0011\u0010\u0015\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0014¨\u0006\u0017"}, d2 = {"LqA/a;", "", "", "collapseKey", "", "remoteMessageData", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "a", "Ljava/lang/String;", "LqA/a$c;", "b", "LqA/a$c;", "getReferer", "()LqA/a$c;", "referer", "", "()I", "notificationId", "LqA/a$b;", "()LqA/a$b;", "notificationData", "c", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String collapseKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final c referer;

    /* JADX INFO: renamed from: qA.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: DrawerPush.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"LqA/a$a;", "", "<init>", "()V", "", "", "data", "", "a", "(Ljava/util/Map;)Z", "PUSH_TYPE_PREFIX", "Ljava/lang/String;", "KEY_PUSH_TYPE", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(Map<String, String> data) {
            Intrinsics.j(data, "data");
            String str = data.get("pushType");
            if (str == null) {
                return false;
            }
            return s.Y(str, "talkcloud", false, 2, (Object) null);
        }

        public Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: DrawerPush.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0013\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"LqA/a$c;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Companion", "a", "FACE_GROUP", "UNKNOWN", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final c FACE_GROUP = new c("FACE_GROUP", 0, "talkcloud_face_classification_completed");
        public static final c UNKNOWN = new c("UNKNOWN", 1, null);
        private final String type;

        /* JADX INFO: renamed from: qA.a$c$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: DrawerPush.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LqA/a$c$a;", "", "<init>", "()V", "", "type", "LqA/a$c;", "a", "(Ljava/lang/String;)LqA/a$c;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final c a(String type) {
                c cVar;
                c[] cVarArrValues = c.values();
                int length = cVarArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        cVar = null;
                        break;
                    }
                    cVar = cVarArrValues[i];
                    if (Intrinsics.e(cVar.getType(), type)) {
                        break;
                    }
                    i++;
                }
                return cVar == null ? c.UNKNOWN : cVar;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ c[] $values() {
            return new c[]{FACE_GROUP, UNKNOWN};
        }

        static {
            c[] cVarArr$values = $values();
            $VALUES = cVarArr$values;
            $ENTRIES = EnumEntriesKt.a(cVarArr$values);
            INSTANCE = new Companion(null);
        }

        private c(String str, int i, String str2) {
            this.type = str2;
        }

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        public final String getType() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: DrawerPush.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.FACE_GROUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.UNKNOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public a(String str, Map<String, String> map) {
        Intrinsics.j(str, "collapseKey");
        Intrinsics.j(map, "remoteMessageData");
        this.collapseKey = str;
        this.referer = c.INSTANCE.a(map.get("pushType"));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final NotificationData a() throws NoWhenBranchMatchedException {
        int i = d.a[this.referer.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return new NotificationData("", "", null, 4, null);
        }
        App.a aVar = App.I;
        String string = aVar.a().getString(2132019526);
        Intrinsics.i(string, "getString(...)");
        String string2 = aVar.a().getString(2132019525);
        Intrinsics.i(string2, "getString(...)");
        return new NotificationData(string, string2, "kakaotalk://talkdrive/faceGroups?referer=notification");
    }

    public final int b() {
        return this.collapseKey.hashCode();
    }

    /* JADX INFO: renamed from: qA.a$b, reason: from toString */
    /* JADX INFO: compiled from: DrawerPush.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"LqA/a$b;", "", "", "title", "message", "schemeString", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NotificationData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String message;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String schemeString;

        public NotificationData(String str, String str2, String str3) {
            Intrinsics.j(str, "title");
            Intrinsics.j(str2, "message");
            this.title = str;
            this.message = str2;
            this.schemeString = str3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getSchemeString() {
            return this.schemeString;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotificationData)) {
                return false;
            }
            NotificationData notificationData = (NotificationData) other;
            return Intrinsics.e(this.title, notificationData.title) && Intrinsics.e(this.message, notificationData.message) && Intrinsics.e(this.schemeString, notificationData.schemeString);
        }

        public int hashCode() {
            int iHashCode = ((this.title.hashCode() * 31) + this.message.hashCode()) * 31;
            String str = this.schemeString;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "NotificationData(title=" + this.title + ", message=" + this.message + ", schemeString=" + this.schemeString + ")";
        }

        public /* synthetic */ NotificationData(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : str3);
        }
    }
}
