package Lp;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: UserType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"LLp/d;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "a", "NORMAL", "PLUS_FRIEND", "NOT_ADDIBLE_PLUS_FRIEND", "EXPERT", "UNDEFINED", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int value;
    public static final d NORMAL = new d("NORMAL", 0, 0);
    public static final d PLUS_FRIEND = new d("PLUS_FRIEND", 1, 1);
    public static final d NOT_ADDIBLE_PLUS_FRIEND = new d("NOT_ADDIBLE_PLUS_FRIEND", 2, 2);
    public static final d EXPERT = new d("EXPERT", 3, 5);
    public static final d UNDEFINED = new d("UNDEFINED", 4, -99999);

    /* JADX INFO: renamed from: Lp.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UserType.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LLp/d$a;", "", "<init>", "()V", "", "value", "LLp/d;", "a", "(I)LLp/d;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a(int value) {
            Object next;
            Iterator it = d.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((d) next).getValue() == value) {
                    break;
                }
            }
            d dVar = (d) next;
            return dVar == null ? d.NORMAL : dVar;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ d[] $values() {
        return new d[]{NORMAL, PLUS_FRIEND, NOT_ADDIBLE_PLUS_FRIEND, EXPERT, UNDEFINED};
    }

    static {
        d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = EnumEntriesKt.a(dVarArr$values);
        INSTANCE = new Companion(null);
    }

    private d(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<d> getEntries() {
        return $ENTRIES;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
