package Op;

import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ChatLogRefererType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"LOp/a;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "a", "UNDEFINED", "KAKAOI", "BOT", "ALIMTALK", "BIZTALK", "AI_CHAT_BOT", "KOMI", "KAKAO_TALK_TO_ME", "JORDY_RESERVE", "SCHEDULED_MESSAGE", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int value;
    public static final a UNDEFINED = new a("UNDEFINED", 0, 0);
    public static final a KAKAOI = new a("KAKAOI", 1, 1);
    public static final a BOT = new a("BOT", 2, 2);
    public static final a ALIMTALK = new a("ALIMTALK", 3, 3);
    public static final a BIZTALK = new a("BIZTALK", 4, 4);
    public static final a AI_CHAT_BOT = new a("AI_CHAT_BOT", 5, 5);
    public static final a KOMI = new a("KOMI", 6, 8);
    public static final a KAKAO_TALK_TO_ME = new a("KAKAO_TALK_TO_ME", 7, 100);

    @Deprecated
    public static final a JORDY_RESERVE = new a("JORDY_RESERVE", 8, 101);
    public static final a SCHEDULED_MESSAGE = new a("SCHEDULED_MESSAGE", 9, 102);

    /* JADX INFO: renamed from: Op.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: ChatLogRefererType.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LOp/a$a;", "", "<init>", "()V", "", "value", "LOp/a;", "a", "(I)LOp/a;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(int value) {
            Object next;
            Iterator it = a.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((a) next).getValue() == value) {
                    break;
                }
            }
            a aVar = (a) next;
            return aVar == null ? a.UNDEFINED : aVar;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ a[] $values() {
        return new a[]{UNDEFINED, KAKAOI, BOT, ALIMTALK, BIZTALK, AI_CHAT_BOT, KOMI, KAKAO_TALK_TO_ME, JORDY_RESERVE, SCHEDULED_MESSAGE};
    }

    static {
        a[] aVarArr$values = $values();
        $VALUES = aVarArr$values;
        $ENTRIES = EnumEntriesKt.a(aVarArr$values);
        INSTANCE = new Companion(null);
    }

    private a(String str, int i, int i2) {
        this.value = i2;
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

    public final int getValue() {
        return this.value;
    }
}
