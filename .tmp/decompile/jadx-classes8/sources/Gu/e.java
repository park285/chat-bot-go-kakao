package Gu;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DrawerWarehouseSettingReferrer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"LGu/e;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "CHAT_ROOM_SIDE", "CHAT_ROOM_INFORMATION", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    private final int code;
    public static final e CHAT_ROOM_SIDE = new e("CHAT_ROOM_SIDE", 0, 1);
    public static final e CHAT_ROOM_INFORMATION = new e("CHAT_ROOM_INFORMATION", 1, 2);

    private static final /* synthetic */ e[] $values() {
        return new e[]{CHAT_ROOM_SIDE, CHAT_ROOM_INFORMATION};
    }

    static {
        e[] eVarArr$values = $values();
        $VALUES = eVarArr$values;
        $ENTRIES = EnumEntriesKt.a(eVarArr$values);
    }

    private e(String str, int i, int i2) {
        this.code = i2;
    }

    public static EnumEntries<e> getEntries() {
        return $ENTRIES;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }
}
