package Xv;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: WarehouseType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"LXv/i;", "", "", "titleRes", "<init>", "(Ljava/lang/String;II)V", "emptyRes", "()I", "I", "getTitleRes", "MEDIA", "FILE", "LINK", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class i {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ i[] $VALUES;
    private final int titleRes;
    public static final i MEDIA = new i("MEDIA", 0) { // from class: Xv.i.c
        {
            int i = 2132026139;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Xv.i
        public int emptyRes() {
            return 2132019299;
        }
    };
    public static final i FILE = new i("FILE", 1) { // from class: Xv.i.a
        {
            int i = 2132019233;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Xv.i
        public int emptyRes() {
            return 2132019292;
        }
    };
    public static final i LINK = new i("LINK", 2) { // from class: Xv.i.b
        {
            int i = 2132019234;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Xv.i
        public int emptyRes() {
            return 2132019297;
        }
    };

    private static final /* synthetic */ i[] $values() {
        return new i[]{MEDIA, FILE, LINK};
    }

    static {
        i[] iVarArr$values = $values();
        $VALUES = iVarArr$values;
        $ENTRIES = EnumEntriesKt.a(iVarArr$values);
    }

    public /* synthetic */ i(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2);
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

    public abstract int emptyRes();

    public final int getTitleRes() {
        return this.titleRes;
    }

    private i(String str, int i, int i2) {
        this.titleRes = i2;
    }
}
