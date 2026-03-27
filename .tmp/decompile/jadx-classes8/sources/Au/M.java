package Au;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DrawerType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"LAu/M;", "", "<init>", "(Ljava/lang/String;I)V", "AUTO", "USER", "UNDEFINED", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class M {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ M[] $VALUES;
    public static final M AUTO = new M("AUTO", 0);
    public static final M USER = new M("USER", 1);
    public static final M UNDEFINED = new M("UNDEFINED", 2);

    private static final /* synthetic */ M[] $values() {
        return new M[]{AUTO, USER, UNDEFINED};
    }

    static {
        M[] mArr$values = $values();
        $VALUES = mArr$values;
        $ENTRIES = EnumEntriesKt.a(mArr$values);
    }

    private M(String str, int i) {
    }

    public static EnumEntries<M> getEntries() {
        return $ENTRIES;
    }

    public static M valueOf(String str) {
        return (M) Enum.valueOf(M.class, str);
    }

    public static M[] values() {
        return (M[]) $VALUES.clone();
    }
}
