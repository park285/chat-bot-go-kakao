package p90;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PayThirdPartyType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Deprecated
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lp90/u;", "", "<init>", "(Ljava/lang/String;I)V", "KAKAO", "AUTH", "REFRESH_TOKEN", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ u[] $VALUES;
    public static final u KAKAO = new u("KAKAO", 0);
    public static final u AUTH = new u("AUTH", 1);
    public static final u REFRESH_TOKEN = new u("REFRESH_TOKEN", 2);

    private static final /* synthetic */ u[] $values() {
        return new u[]{KAKAO, AUTH, REFRESH_TOKEN};
    }

    static {
        u[] uVarArr$values = $values();
        $VALUES = uVarArr$values;
        $ENTRIES = EnumEntriesKt.a(uVarArr$values);
    }

    private u(String str, int i) {
    }

    public static EnumEntries<u> getEntries() {
        return $ENTRIES;
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) $VALUES.clone();
    }
}
