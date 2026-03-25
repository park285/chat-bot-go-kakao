package ry0;

import jp.C2844b;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: hp.R0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomListUpdate.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lhp/R0;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "a", "SORT_ALL", "SORT_CHATROOM", "SORT_OPENLINK", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC2619R0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC2619R0[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final EnumC2619R0 SORT_ALL = new EnumC2619R0("SORT_ALL", 0, 17);
    public static final EnumC2619R0 SORT_CHATROOM = new EnumC2619R0("SORT_CHATROOM", 1, 1);
    public static final EnumC2619R0 SORT_OPENLINK = new EnumC2619R0("SORT_OPENLINK", 2, 16);
    private final int value;

    /* JADX INFO: renamed from: hp.R0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatRoomListUpdate.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lhp/R0$a;", "", "<init>", "()V", "Ljp/a;", "chatRoomType", "Lhp/R0;", "a", "(Ljp/a;)Lhp/R0;", "other", "b", "(Lhp/R0;Lhp/R0;)Lhp/R0;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumC2619R0 a(EnumC2843a chatRoomType) {
            return chatRoomType == null ? EnumC2619R0.SORT_ALL : C2844b.p(chatRoomType) ? EnumC2619R0.SORT_OPENLINK : EnumC2619R0.SORT_CHATROOM;
        }

        public final EnumC2619R0 b(EnumC2619R0 enumC2619R0, EnumC2619R0 enumC2619R02) {
            EnumC2619R0 enumC2619R03;
            Intrinsics.j(enumC2619R0, "<this>");
            Intrinsics.j(enumC2619R02, "other");
            int value = enumC2619R0.getValue() & enumC2619R02.getValue();
            EnumC2619R0[] enumC2619R0ArrValues = EnumC2619R0.values();
            int length = enumC2619R0ArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    enumC2619R03 = null;
                    break;
                }
                enumC2619R03 = enumC2619R0ArrValues[i];
                if (enumC2619R03.getValue() == value) {
                    break;
                }
                i++;
            }
            return enumC2619R03 == null ? EnumC2619R0.SORT_ALL : enumC2619R03;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ EnumC2619R0[] $values() {
        return new EnumC2619R0[]{SORT_ALL, SORT_CHATROOM, SORT_OPENLINK};
    }

    static {
        EnumC2619R0[] enumC2619R0Arr$values = $values();
        $VALUES = enumC2619R0Arr$values;
        $ENTRIES = EnumEntriesKt.a(enumC2619R0Arr$values);
        INSTANCE = new Companion(null);
    }

    private EnumC2619R0(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<EnumC2619R0> getEntries() {
        return $ENTRIES;
    }

    public static EnumC2619R0 valueOf(String str) {
        return (EnumC2619R0) Enum.valueOf(EnumC2619R0.class, str);
    }

    public static EnumC2619R0[] values() {
        return (EnumC2619R0[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
