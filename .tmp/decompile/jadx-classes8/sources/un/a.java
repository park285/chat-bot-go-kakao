package un;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: UniversalThemedDrawableManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lun/a;", "", "", "key", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "GRAY_550", "GRAY_900", "RED_500", "BLUE_500", "LIGHTWHITE_000", "LIGHTGRAY_900", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    private final String key;
    public static final a GRAY_550 = new a("GRAY_550", 0, "@gray550s");
    public static final a GRAY_900 = new a("GRAY_900", 1, "@gray900s");
    public static final a RED_500 = new a("RED_500", 2, "@red500s");
    public static final a BLUE_500 = new a("BLUE_500", 3, "@blue500s");
    public static final a LIGHTWHITE_000 = new a("LIGHTWHITE_000", 4, "@lightwhite000s");
    public static final a LIGHTGRAY_900 = new a("LIGHTGRAY_900", 5, "@lightgray900s");

    private static final /* synthetic */ a[] $values() {
        return new a[]{GRAY_550, GRAY_900, RED_500, BLUE_500, LIGHTWHITE_000, LIGHTGRAY_900};
    }

    static {
        a[] aVarArr$values = $values();
        $VALUES = aVarArr$values;
        $ENTRIES = EnumEntriesKt.a(aVarArr$values);
    }

    private a(String str, int i, String str2) {
        this.key = str2;
    }

    public static EnumEntries<a> getEntries() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }
}
