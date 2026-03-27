package p90;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PayPolicyTransactionEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lp90/p;", "", "<init>", "(Ljava/lang/String;I)V", "AUTH_TRANSACTION", "TERMS", "KYC", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ p[] $VALUES;
    public static final p AUTH_TRANSACTION = new p("AUTH_TRANSACTION", 0);
    public static final p TERMS = new p("TERMS", 1);
    public static final p KYC = new p("KYC", 2);

    private static final /* synthetic */ p[] $values() {
        return new p[]{AUTH_TRANSACTION, TERMS, KYC};
    }

    static {
        p[] pVarArr$values = $values();
        $VALUES = pVarArr$values;
        $ENTRIES = EnumEntriesKt.a(pVarArr$values);
    }

    private p(String str, int i) {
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
}
