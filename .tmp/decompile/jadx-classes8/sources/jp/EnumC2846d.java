package jp;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: jp.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OriginType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Ljp/d;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "Companion", "a", "CHATDATA", "CHATINFO", "WELCOME", "CHATROOM", "CHATONROOM", "CREATE", "WRITERES", "LEGACY", "SHOP", "JOIN_OPENLINK", "CREATE_OPENLINK", "SYNC_JOIN_OPENLINK", "CREATE_FROM_OPENLINK", "SYNC_CREATE", "WAREHOUSE_CREATE_RESPONSE", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC2846d {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC2846d[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String value;
    public static final EnumC2846d CHATDATA = new EnumC2846d("CHATDATA", 0, "chatdata");
    public static final EnumC2846d CHATINFO = new EnumC2846d("CHATINFO", 1, "chatinfo");
    public static final EnumC2846d WELCOME = new EnumC2846d("WELCOME", 2, "welcome");
    public static final EnumC2846d CHATROOM = new EnumC2846d("CHATROOM", 3, "chatroom");
    public static final EnumC2846d CHATONROOM = new EnumC2846d("CHATONROOM", 4, "chatonroom");
    public static final EnumC2846d CREATE = new EnumC2846d("CREATE", 5, "create");
    public static final EnumC2846d WRITERES = new EnumC2846d("WRITERES", 6, "writeresponse");
    public static final EnumC2846d LEGACY = new EnumC2846d("LEGACY", 7, "legacy");
    public static final EnumC2846d SHOP = new EnumC2846d("SHOP", 8, "shop");
    public static final EnumC2846d JOIN_OPENLINK = new EnumC2846d("JOIN_OPENLINK", 9, "newjoinopenlink");
    public static final EnumC2846d CREATE_OPENLINK = new EnumC2846d("CREATE_OPENLINK", 10, "createopenlink");
    public static final EnumC2846d SYNC_JOIN_OPENLINK = new EnumC2846d("SYNC_JOIN_OPENLINK", 11, "syncjoinopenlink");
    public static final EnumC2846d CREATE_FROM_OPENLINK = new EnumC2846d("CREATE_FROM_OPENLINK", 12, "createfromopenlink");
    public static final EnumC2846d SYNC_CREATE = new EnumC2846d("SYNC_CREATE", 13, "synccreate");
    public static final EnumC2846d WAREHOUSE_CREATE_RESPONSE = new EnumC2846d("WAREHOUSE_CREATE_RESPONSE", 14, "warehousecreateresponse");

    /* JADX INFO: renamed from: jp.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OriginType.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/d$a;", "", "<init>", "()V", "", "rawSymbol", "Ljp/d;", "a", "(Ljava/lang/String;)Ljp/d;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final EnumC2846d a(String rawSymbol) {
            for (EnumC2846d enumC2846d : EnumC2846d.values()) {
                if (Intrinsics.e(enumC2846d.getValue(), rawSymbol)) {
                    return enumC2846d;
                }
            }
            return null;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ EnumC2846d[] $values() {
        return new EnumC2846d[]{CHATDATA, CHATINFO, WELCOME, CHATROOM, CHATONROOM, CREATE, WRITERES, LEGACY, SHOP, JOIN_OPENLINK, CREATE_OPENLINK, SYNC_JOIN_OPENLINK, CREATE_FROM_OPENLINK, SYNC_CREATE, WAREHOUSE_CREATE_RESPONSE};
    }

    static {
        EnumC2846d[] enumC2846dArr$values = $values();
        $VALUES = enumC2846dArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC2846dArr$values);
        INSTANCE = new Companion(null);
    }

    private EnumC2846d(String str, int i, String str2) {
        this.value = str2;
    }

    @JvmStatic
    public static final EnumC2846d convert(String str) {
        return INSTANCE.a(str);
    }

    public static EnumEntries<EnumC2846d> getEntries() {
        return $ENTRIES;
    }

    public static EnumC2846d valueOf(String str) {
        return (EnumC2846d) Enum.valueOf(EnumC2846d.class, str);
    }

    public static EnumC2846d[] values() {
        return (EnumC2846d[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
