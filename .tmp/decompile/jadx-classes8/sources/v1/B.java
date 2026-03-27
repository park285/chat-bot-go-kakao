package v1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TdButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lmr/B;", "", "<init>", "(Ljava/lang/String;I)V", "Left", "Right", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class B {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ B[] $VALUES;
    public static final B Left = new B("Left", 0);
    public static final B Right = new B("Right", 1);

    private static final /* synthetic */ B[] $values() {
        return new B[]{Left, Right};
    }

    static {
        B[] bArr$values = $values();
        $VALUES = bArr$values;
        $ENTRIES = EnumEntriesKt.a(bArr$values);
    }

    private B(String str, int i) {
    }

    public static EnumEntries<B> getEntries() {
        return $ENTRIES;
    }

    public static B valueOf(String str) {
        return (B) Enum.valueOf(B.class, str);
    }

    public static B[] values() {
        return (B[]) $VALUES.clone();
    }
}
