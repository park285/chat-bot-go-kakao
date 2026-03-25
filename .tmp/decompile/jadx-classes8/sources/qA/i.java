package qA;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FcmProcessFailure.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"LqA/i;", "", "", "code", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getCode", "()Ljava/lang/String;", "SERVICE_DELAYED", "PUSH_PROCESS_FAILURE_IMMEDIATELY", "PUSH_PROCESS_FAILURE", "PUSH_PROCESS_DELAYED", "CONNECTION_FAILURE_IMMEDIATELY", "CONNECTION_FAILURE", "CONNECTION_DELAYED", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ i[] $VALUES;
    private final String code;
    public static final i SERVICE_DELAYED = new i("SERVICE_DELAYED", 0, "sd");
    public static final i PUSH_PROCESS_FAILURE_IMMEDIATELY = new i("PUSH_PROCESS_FAILURE_IMMEDIATELY", 1, "p0");
    public static final i PUSH_PROCESS_FAILURE = new i("PUSH_PROCESS_FAILURE", 2, "p1");
    public static final i PUSH_PROCESS_DELAYED = new i("PUSH_PROCESS_DELAYED", 3, "pd");
    public static final i CONNECTION_FAILURE_IMMEDIATELY = new i("CONNECTION_FAILURE_IMMEDIATELY", 4, "c0");
    public static final i CONNECTION_FAILURE = new i("CONNECTION_FAILURE", 5, "c1");
    public static final i CONNECTION_DELAYED = new i("CONNECTION_DELAYED", 6, "cd");

    private static final /* synthetic */ i[] $values() {
        return new i[]{SERVICE_DELAYED, PUSH_PROCESS_FAILURE_IMMEDIATELY, PUSH_PROCESS_FAILURE, PUSH_PROCESS_DELAYED, CONNECTION_FAILURE_IMMEDIATELY, CONNECTION_FAILURE, CONNECTION_DELAYED};
    }

    static {
        i[] iVarArr$values = $values();
        $VALUES = iVarArr$values;
        $ENTRIES = EnumEntriesKt.a(iVarArr$values);
    }

    private i(String str, int i, String str2) {
        this.code = str2;
    }

    public static EnumEntries<i> getEntries() {
        return $ENTRIES;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }

    public final String getCode() {
        return this.code;
    }
}
