package Ip;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PlusFriendsStatus.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"LIp/b;", "", "", "id", "<init>", "(Ljava/lang/String;II)V", "I", "getId", "()I", "Companion", "a", "UNKNOWN", "ADDFRIEND", "BLOCKFRIEND", "UNBLOCKFRIEND", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int id;
    public static final b UNKNOWN = new b("UNKNOWN", 0, -1);
    public static final b ADDFRIEND = new b("ADDFRIEND", 1, 0);
    public static final b BLOCKFRIEND = new b("BLOCKFRIEND", 2, 1);
    public static final b UNBLOCKFRIEND = new b("UNBLOCKFRIEND", 3, 2);

    /* JADX INFO: renamed from: Ip.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PlusFriendsStatus.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LIp/b$a;", "", "<init>", "()V", "", "id", "LIp/b;", "a", "(I)LIp/b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final b a(int id) {
            for (b bVar : b.values()) {
                if (bVar.getId() == id) {
                    return bVar;
                }
            }
            return b.UNKNOWN;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ b[] $values() {
        return new b[]{UNKNOWN, ADDFRIEND, BLOCKFRIEND, UNBLOCKFRIEND};
    }

    static {
        b[] bVarArr$values = $values();
        $VALUES = bVarArr$values;
        $ENTRIES = EnumEntriesKt.a(bVarArr$values);
        INSTANCE = new Companion(null);
    }

    private b(String str, int i, int i2) {
        this.id = i2;
    }

    public static EnumEntries<b> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final b valueOf(int i) {
        return INSTANCE.a(i);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public final int getId() {
        return this.id;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }
}
