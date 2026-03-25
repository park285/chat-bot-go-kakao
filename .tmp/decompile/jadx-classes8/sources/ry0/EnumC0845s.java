package ry0;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Oo.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatBotGuideState.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"LOo/s;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "ERROR_RETRY", "EMPTY_GUIDE", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC0845s {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC0845s[] $VALUES;
    public static final EnumC0845s SUCCESS = new EnumC0845s("SUCCESS", 0);
    public static final EnumC0845s ERROR_RETRY = new EnumC0845s("ERROR_RETRY", 1);
    public static final EnumC0845s EMPTY_GUIDE = new EnumC0845s("EMPTY_GUIDE", 2);

    private static final /* synthetic */ EnumC0845s[] $values() {
        return new EnumC0845s[]{SUCCESS, ERROR_RETRY, EMPTY_GUIDE};
    }

    static {
        EnumC0845s[] enumC0845sArr$values = $values();
        $VALUES = enumC0845sArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC0845sArr$values);
    }

    private EnumC0845s(String str, int i) {
    }

    public static EnumEntries<EnumC0845s> getEntries() {
        return $ENTRIES;
    }

    public static EnumC0845s valueOf(String str) {
        return (EnumC0845s) Enum.valueOf(EnumC0845s.class, str);
    }

    public static EnumC0845s[] values() {
        return (EnumC0845s[]) $VALUES.clone();
    }
}
