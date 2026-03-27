package Zv;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: WarehouseError.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"LZv/p;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "UNDEFINED", "NETWORK", "FORBIDDEN", "INSUFFICIENT_STORAGE", "FAILED_TO_ADD_CONTENTS", "CONFLICT", "UNAUTHORIZED", "NOT_FOUND", "TOO_MANY_REQUESTS", "CHAT_NOT_FOUND", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ p[] $VALUES;
    private final int code;
    public static final p UNDEFINED = new p("UNDEFINED", 0, -9999);
    public static final p NETWORK = new p("NETWORK", 1, -1000);
    public static final p FORBIDDEN = new p("FORBIDDEN", 2, -1002);
    public static final p INSUFFICIENT_STORAGE = new p("INSUFFICIENT_STORAGE", 3, -1003);
    public static final p FAILED_TO_ADD_CONTENTS = new p("FAILED_TO_ADD_CONTENTS", 4, -1004);
    public static final p CONFLICT = new p("CONFLICT", 5, -1005);
    public static final p UNAUTHORIZED = new p("UNAUTHORIZED", 6, -1006);
    public static final p NOT_FOUND = new p("NOT_FOUND", 7, -1007);
    public static final p TOO_MANY_REQUESTS = new p("TOO_MANY_REQUESTS", 8, -1008);
    public static final p CHAT_NOT_FOUND = new p("CHAT_NOT_FOUND", 9, -1009);

    private static final /* synthetic */ p[] $values() {
        return new p[]{UNDEFINED, NETWORK, FORBIDDEN, INSUFFICIENT_STORAGE, FAILED_TO_ADD_CONTENTS, CONFLICT, UNAUTHORIZED, NOT_FOUND, TOO_MANY_REQUESTS, CHAT_NOT_FOUND};
    }

    static {
        p[] pVarArr$values = $values();
        $VALUES = pVarArr$values;
        $ENTRIES = EnumEntriesKt.a(pVarArr$values);
    }

    private p(String str, int i, int i2) {
        this.code = i2;
    }

    public static EnumEntries<p> getEntries() {
        return $ENTRIES;
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }
}
