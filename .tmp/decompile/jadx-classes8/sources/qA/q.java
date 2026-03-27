package qA;

import SP.t;
import android.content.Context;
import iy0.r;
import iy0.s;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C2603J0;
import ry0.C2730t;

/* JADX INFO: compiled from: YessageAlarm.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 32\u00020\u0001:\u0003\u0015\u000f\u0011B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0013R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0018\u0010\u0013R\u0017\u0010\u001d\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u000f\u0010\u001cR\u0017\u0010!\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b\u0015\u0010 R\u0017\u0010&\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b\u0012\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010)\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b\u0018\u0010'\u001a\u0004\b\u0011\u0010(R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010+R\u0016\u0010.\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0010R\u0014\u00100\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010#R\u0017\u00102\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b1\u0010#\u001a\u0004\b-\u0010%¨\u00064"}, d2 = {"LqA/q;", "", "", "collapseKey", "", "remoteMessageData", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "Landroid/content/Context;", "context", "e", "(Landroid/content/Context;)Ljava/lang/String;", "", "f", "()I", "a", "Ljava/lang/String;", "b", "g", "()Ljava/lang/String;", "title", "c", "d", "description", "h", "yessageId", "LqA/q$a;", "LqA/q$a;", "()LqA/q$a;", "alarmType", "", "J", "()J", "chatId", "", "Z", "i", "()Z", "isChatIdInvalid", "Ljava/lang/Long;", "()Ljava/lang/Long;", "authorId", "LqA/q$c;", "LqA/q$c;", "diplayType", "j", "message", "k", "isDoNotDisturb", "l", "isQuiet", "m", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class q {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String collapseKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String title;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String description;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String yessageId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final a alarmType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean isChatIdInvalid;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Long authorId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final c diplayType;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String message;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final boolean isDoNotDisturb;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final boolean isQuiet;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: YessageAlarm.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0013\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"LqA/q$a;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Ld30/c;", "getYessageDetailReferer", "()Ld30/c;", "yessageDetailReferer", "Ld30/m;", "getYessageListSelectedTab", "()Ld30/m;", "yessageListSelectedTab", "Companion", "a", "FAIL", "ALARM", "SUCCESS", "UNKNOWN", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private final String type;
        public static final a FAIL = new a("FAIL", 0, "yessage.fail");
        public static final a ALARM = new a("ALARM", 1, "yessage.alarm");
        public static final a SUCCESS = new a("SUCCESS", 2, "yessage.success");
        public static final a UNKNOWN = new a("UNKNOWN", 3, null);

        /* JADX INFO: renamed from: qA.q$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: YessageAlarm.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LqA/q$a$a;", "", "<init>", "()V", "", "type", "LqA/q$a;", "a", "(Ljava/lang/String;)LqA/q$a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(String type) {
                Object next;
                Iterator it = a.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.e(((a) next).getType(), type)) {
                        break;
                    }
                }
                a aVar = (a) next;
                return aVar == null ? a.UNKNOWN : aVar;
            }

            public Companion() {
            }
        }

        /* JADX INFO: compiled from: YessageAlarm.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class b {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.FAIL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.ALARM.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        private static final /* synthetic */ a[] $values() {
            return new a[]{FAIL, ALARM, SUCCESS, UNKNOWN};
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

        public final d30.c getYessageDetailReferer() {
            int i = b.a[ordinal()];
            return i != 1 ? i != 2 ? d30.c.UNKNOWN : d30.c.ALARM_NOTIFICATION : d30.c.FAIL_NOTIFICATION;
        }

        public final d30.m getYessageListSelectedTab() {
            return this == FAIL ? d30.m.SENT : d30.m.READY;
        }
    }

    /* JADX INFO: renamed from: qA.q$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: YessageAlarm.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, d2 = {"LqA/q$b;", "", "<init>", "()V", "", "", "data", "", "a", "(Ljava/util/Map;)Z", "PUSH_TYPE_PREFIX", "Ljava/lang/String;", "KEY_PUSH_TYPE", "KEY_ID", "KEY_TITLE", "KEY_BODY", "KEY_CHAT_ID", "KEY_AUTHOR_ID", "KEY_DISPLAY_TYPE", "KEY_MESSAGE", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            return s.Y(str, "yessage", false, 2, (Object) null);
        }

        public Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: YessageAlarm.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u001d\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"LqA/q$c;", "", "", "type", "", "defaultMessageId", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "I", "getDefaultMessageId", "()I", "Companion", "a", "TEXT", "EMOTICON", "IMAGE", "VIDEO", "FILE", "AUDIO", "DEFAULT", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private final int defaultMessageId;
        private final String type;
        public static final c TEXT = new c("TEXT", 0, "TEXT", 2132021171);
        public static final c EMOTICON = new c("EMOTICON", 1, "EMOTICON", 2132021160);
        public static final c IMAGE = new c("IMAGE", 2, "IMAGE", 2132021165);
        public static final c VIDEO = new c("VIDEO", 3, "VIDEO", 2132021170);
        public static final c FILE = new c("FILE", 4, "FILE", 2132021161);
        public static final c AUDIO = new c("AUDIO", 5, "AUDIO", 2132021158);
        public static final c DEFAULT = new c("DEFAULT", 6, null, 2132021171);

        /* JADX INFO: renamed from: qA.q$c$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: YessageAlarm.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LqA/q$c$a;", "", "<init>", "()V", "", "type", "LqA/q$c;", "a", "(Ljava/lang/String;)LqA/q$c;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final c a(String type) {
                Object next;
                Iterator it = c.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.e(((c) next).getType(), type)) {
                        break;
                    }
                }
                c cVar = (c) next;
                return cVar == null ? c.DEFAULT : cVar;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ c[] $values() {
            return new c[]{TEXT, EMOTICON, IMAGE, VIDEO, FILE, AUDIO, DEFAULT};
        }

        static {
            c[] cVarArr$values = $values();
            $VALUES = cVarArr$values;
            $ENTRIES = EnumEntriesKt.a(cVarArr$values);
            INSTANCE = new Companion(null);
        }

        private c(String str, int i, String str2, int i2) {
            this.type = str2;
            this.defaultMessageId = i2;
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

        public final int getDefaultMessageId() {
            return this.defaultMessageId;
        }

        public final String getType() {
            return this.type;
        }
    }

    public q(String str, Map<String, String> map) {
        Long lW;
        Intrinsics.j(str, "collapseKey");
        Intrinsics.j(map, "remoteMessageData");
        this.collapseKey = str;
        this.title = map.get("title");
        this.description = map.get("body");
        this.yessageId = map.get("yessageId");
        this.alarmType = a.INSTANCE.a(map.get("pushType"));
        String str2 = map.get("cid");
        long jLongValue = (str2 == null || (lW = r.w(str2)) == null) ? -1L : lW.longValue();
        this.chatId = jLongValue;
        boolean z = false;
        this.isChatIdInvalid = jLongValue < 0;
        String str3 = map.get("authorId");
        this.authorId = str3 != null ? r.w(str3) : null;
        this.diplayType = c.INSTANCE.a(map.get("displayType"));
        this.message = map.get("message");
        boolean zI = t.a.i();
        this.isDoNotDisturb = zI;
        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(jLongValue);
        if (zI || (c2730tD0 != null && !c2730tD0.w2())) {
            z = true;
        }
        this.isQuiet = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getAlarmType() {
        return this.alarmType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getAuthorId() {
        return this.authorId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final String e(Context context) {
        Intrinsics.j(context, "context");
        if (t.a.a() != SP.g.ALL) {
            String string = context.getString(2132021299);
            Intrinsics.i(string, "getString(...)");
            return string;
        }
        String str = this.message;
        if (str != null) {
            if (this.diplayType != c.TEXT) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        String string2 = context.getString(this.diplayType.getDefaultMessageId());
        Intrinsics.i(string2, "getString(...)");
        return string2;
    }

    public final int f() {
        return this.collapseKey.hashCode();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getYessageId() {
        return this.yessageId;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsChatIdInvalid() {
        return this.isChatIdInvalid;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsQuiet() {
        return this.isQuiet;
    }
}
