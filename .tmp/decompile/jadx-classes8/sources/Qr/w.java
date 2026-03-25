package Qr;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: UserStatus.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u0005\u0010\fj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, d2 = {"LQr/w;", "", "", "value", "", "isCompleted", "<init>", "(Ljava/lang/String;IIZ)V", "I", "getValue", "()I", "Z", "()Z", "Companion", "a", "UNDEFINED", "FriendMutual", "FriendInContact", "FriendNotInContact", "OnlyInContact", "OnlyInOther", "Recommanded", "Blocked", "Unknown", "Deactivated", "Me", "NotComplete", "Hint", "OpenProfile", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ w[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final boolean isCompleted;
    private final int value;
    public static final w UNDEFINED = new w("UNDEFINED", 0, -999999, true);
    public static final w FriendMutual = new w("FriendMutual", 1, 3, true);
    public static final w FriendInContact = new w("FriendInContact", 2, 2, true);
    public static final w FriendNotInContact = new w("FriendNotInContact", 3, 1, true);
    public static final w OnlyInContact = new w("OnlyInContact", 4, 0, true);
    public static final w OnlyInOther = new w("OnlyInOther", 5, -1, true);
    public static final w Recommanded = new w("Recommanded", 6, -2, true);
    public static final w Blocked = new w("Blocked", 7, -3, true);
    public static final w Unknown = new w("Unknown", 8, -4, true);
    public static final w Deactivated = new w("Deactivated", 9, 9, true);
    public static final w Me = new w("Me", 10, -10, true);
    public static final w NotComplete = new w("NotComplete", 11, -1888, false);
    public static final w Hint = new w("Hint", 12, -1889, false);
    public static final w OpenProfile = new w("OpenProfile", 13, 1000, true);

    /* JADX INFO: renamed from: Qr.w$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UserStatus.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n*\u00060\u0006j\u0002`\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LQr/w$a;", "", "<init>", "()V", "", "i", "LQr/w;", "a", "(I)LQr/w;", "Lcom/kakao/talk/core/user/domain/local/model/Relation;", "", "b", "(LQr/w;)Z", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final w a(int i) {
            for (w wVar : w.values()) {
                if (wVar.getValue() == i) {
                    return wVar;
                }
            }
            return w.UNDEFINED;
        }

        public final boolean b(w wVar) {
            Intrinsics.j(wVar, "<this>");
            return wVar == w.FriendMutual || wVar == w.FriendInContact || wVar == w.FriendNotInContact;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ w[] $values() {
        return new w[]{UNDEFINED, FriendMutual, FriendInContact, FriendNotInContact, OnlyInContact, OnlyInOther, Recommanded, Blocked, Unknown, Deactivated, Me, NotComplete, Hint, OpenProfile};
    }

    static {
        w[] wVarArr$values = $values();
        $VALUES = wVarArr$values;
        $ENTRIES = EnumEntriesKt.a(wVarArr$values);
        INSTANCE = new Companion(null);
    }

    private w(String str, int i, int i2, boolean z) {
        this.value = i2;
        this.isCompleted = z;
    }

    @JvmStatic
    public static final w convert(int i) {
        return INSTANCE.a(i);
    }

    public static EnumEntries<w> getEntries() {
        return $ENTRIES;
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: isCompleted, reason: from getter */
    public final boolean getIsCompleted() {
        return this.isCompleted;
    }
}
