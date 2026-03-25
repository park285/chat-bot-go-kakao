package ry0;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: hp.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatMapDiffResult.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lhp/o0;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "NORMAL", "OPEN", "ALL", "NONE", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC2714o0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC2714o0[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final EnumC2714o0 NORMAL = new EnumC2714o0("NORMAL", 0);
    public static final EnumC2714o0 OPEN = new EnumC2714o0("OPEN", 1);
    public static final EnumC2714o0 ALL = new EnumC2714o0("ALL", 2);
    public static final EnumC2714o0 NONE = new EnumC2714o0("NONE", 3);

    /* JADX INFO: renamed from: hp.o0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatMapDiffResult.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lhp/o0$a;", "", "<init>", "()V", "", "isOpenChat", "Lhp/o0;", "isDiffType", "a", "(ZLhp/o0;)Lhp/o0;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumC2714o0 a(boolean isOpenChat, EnumC2714o0 isDiffType) {
            Intrinsics.j(isDiffType, "isDiffType");
            EnumC2714o0 enumC2714o0 = EnumC2714o0.ALL;
            return isDiffType != enumC2714o0 ? isDiffType == EnumC2714o0.NONE ? isOpenChat ? EnumC2714o0.OPEN : EnumC2714o0.NORMAL : enumC2714o0 : isDiffType;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ EnumC2714o0[] $values() {
        return new EnumC2714o0[]{NORMAL, OPEN, ALL, NONE};
    }

    static {
        EnumC2714o0[] enumC2714o0Arr$values = $values();
        $VALUES = enumC2714o0Arr$values;
        $ENTRIES = EnumEntriesKt.a(enumC2714o0Arr$values);
        INSTANCE = new Companion(null);
    }

    private EnumC2714o0(String str, int i) {
    }

    public static EnumEntries<EnumC2714o0> getEntries() {
        return $ENTRIES;
    }

    public static EnumC2714o0 valueOf(String str) {
        return (EnumC2714o0) Enum.valueOf(EnumC2714o0.class, str);
    }

    public static EnumC2714o0[] values() {
        return (EnumC2714o0[]) $VALUES.clone();
    }
}
