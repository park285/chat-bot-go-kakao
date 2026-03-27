package Ym;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CarouselCardCategory.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"LYm/a;", "", "", "category", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getCategory", "()Ljava/lang/String;", "Companion", "a", "CAROUSEL_CARD_CATEGORY_HEAD", "CAROUSEL_CARD_CATEGORY_TAIL", "CAROUSEL_CARD_CATEGORY_ITEM", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    private final String category;
    public static final a CAROUSEL_CARD_CATEGORY_HEAD = new a("CAROUSEL_CARD_CATEGORY_HEAD", 0, "head");
    public static final a CAROUSEL_CARD_CATEGORY_TAIL = new a("CAROUSEL_CARD_CATEGORY_TAIL", 1, "tail");
    public static final a CAROUSEL_CARD_CATEGORY_ITEM = new a("CAROUSEL_CARD_CATEGORY_ITEM", 2, "item");

    private static final /* synthetic */ a[] $values() {
        return new a[]{CAROUSEL_CARD_CATEGORY_HEAD, CAROUSEL_CARD_CATEGORY_TAIL, CAROUSEL_CARD_CATEGORY_ITEM};
    }

    static {
        a[] aVarArr$values = $values();
        $VALUES = aVarArr$values;
        $ENTRIES = EnumEntriesKt.a(aVarArr$values);
        INSTANCE = new Companion(null);
    }

    private a(String str, int i, String str2) {
        this.category = str2;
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

    public final String getCategory() {
        return this.category;
    }
}
