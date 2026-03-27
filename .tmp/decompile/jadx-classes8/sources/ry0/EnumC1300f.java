package ry0;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Xp.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LocoArgumentErrorType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"LXp/f;", "", "<init>", "(Ljava/lang/String;I)V", "InvalidChatRoomId", "OverSizePayload", "InvalidOauthToken", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC1300f {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC1300f[] $VALUES;
    public static final EnumC1300f InvalidChatRoomId = new EnumC1300f("InvalidChatRoomId", 0);
    public static final EnumC1300f OverSizePayload = new EnumC1300f("OverSizePayload", 1);
    public static final EnumC1300f InvalidOauthToken = new EnumC1300f("InvalidOauthToken", 2);

    private static final /* synthetic */ EnumC1300f[] $values() {
        return new EnumC1300f[]{InvalidChatRoomId, OverSizePayload, InvalidOauthToken};
    }

    static {
        EnumC1300f[] enumC1300fArr$values = $values();
        $VALUES = enumC1300fArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC1300fArr$values);
    }

    private EnumC1300f(String str, int i) {
    }

    public static EnumEntries<EnumC1300f> getEntries() {
        return $ENTRIES;
    }

    public static EnumC1300f valueOf(String str) {
        return (EnumC1300f) Enum.valueOf(EnumC1300f.class, str);
    }

    public static EnumC1300f[] values() {
        return (EnumC1300f[]) $VALUES.clone();
    }
}
