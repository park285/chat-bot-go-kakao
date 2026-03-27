package jp;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: jp.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeactivationType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u001b\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, d2 = {"Ljp/c;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "a", "None", "DirectChatNoPeer", "InsecureSecretChatError", "ChatNotFound", "ChatOnTooLong", "ByOpenLink_Receiver_Not_Found", "Chat_Kicked", "ByOpenLink_Unauthorized", "ByOpenLink_ReportChat", "ByOpenLink_Not_Found", "ByOpenLink_Ex", "ByOpenLink_Mute", "ByOpenLink_Freeze", "ByOpenLink_Need_Rejoin", "Disabled_OpenLink_By_Rule", "Disabled_OpenLink_Join", "OpenLink_Join_Throttle_Strongly_Down", "OpenLink_Create_Throttle_Strongly_Down", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC2845c {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC2845c[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int value;
    public static final EnumC2845c None = new EnumC2845c("None", 0, -1);
    public static final EnumC2845c DirectChatNoPeer = new EnumC2845c("DirectChatNoPeer", 1, 0);
    public static final EnumC2845c InsecureSecretChatError = new EnumC2845c("InsecureSecretChatError", 2, 1);
    public static final EnumC2845c ChatNotFound = new EnumC2845c("ChatNotFound", 3, 2);
    public static final EnumC2845c ChatOnTooLong = new EnumC2845c("ChatOnTooLong", 4, 3);
    public static final EnumC2845c ByOpenLink_Receiver_Not_Found = new EnumC2845c("ByOpenLink_Receiver_Not_Found", 5, 4);
    public static final EnumC2845c Chat_Kicked = new EnumC2845c("Chat_Kicked", 6, 5);
    public static final EnumC2845c ByOpenLink_Unauthorized = new EnumC2845c("ByOpenLink_Unauthorized", 7, 6);
    public static final EnumC2845c ByOpenLink_ReportChat = new EnumC2845c("ByOpenLink_ReportChat", 8, 7);
    public static final EnumC2845c ByOpenLink_Not_Found = new EnumC2845c("ByOpenLink_Not_Found", 9, 8);
    public static final EnumC2845c ByOpenLink_Ex = new EnumC2845c("ByOpenLink_Ex", 10, 9);
    public static final EnumC2845c ByOpenLink_Mute = new EnumC2845c("ByOpenLink_Mute", 11, 10);
    public static final EnumC2845c ByOpenLink_Freeze = new EnumC2845c("ByOpenLink_Freeze", 12, 11);
    public static final EnumC2845c ByOpenLink_Need_Rejoin = new EnumC2845c("ByOpenLink_Need_Rejoin", 13, 12);
    public static final EnumC2845c Disabled_OpenLink_By_Rule = new EnumC2845c("Disabled_OpenLink_By_Rule", 14, 13);
    public static final EnumC2845c Disabled_OpenLink_Join = new EnumC2845c("Disabled_OpenLink_Join", 15, 14);
    public static final EnumC2845c OpenLink_Join_Throttle_Strongly_Down = new EnumC2845c("OpenLink_Join_Throttle_Strongly_Down", 16, 15);
    public static final EnumC2845c OpenLink_Create_Throttle_Strongly_Down = new EnumC2845c("OpenLink_Create_Throttle_Strongly_Down", 17, 16);

    /* JADX INFO: renamed from: jp.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DeactivationType.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/c$a;", "", "<init>", "()V", "", "value", "Ljp/c;", "a", "(I)Ljp/c;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumC2845c a(int value) {
            EnumC2845c enumC2845c;
            EnumC2845c[] enumC2845cArrValues = EnumC2845c.values();
            int length = enumC2845cArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    enumC2845c = null;
                    break;
                }
                enumC2845c = enumC2845cArrValues[i];
                if (enumC2845c.getValue() == value) {
                    break;
                }
                i++;
            }
            return enumC2845c == null ? EnumC2845c.None : enumC2845c;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ EnumC2845c[] $values() {
        return new EnumC2845c[]{None, DirectChatNoPeer, InsecureSecretChatError, ChatNotFound, ChatOnTooLong, ByOpenLink_Receiver_Not_Found, Chat_Kicked, ByOpenLink_Unauthorized, ByOpenLink_ReportChat, ByOpenLink_Not_Found, ByOpenLink_Ex, ByOpenLink_Mute, ByOpenLink_Freeze, ByOpenLink_Need_Rejoin, Disabled_OpenLink_By_Rule, Disabled_OpenLink_Join, OpenLink_Join_Throttle_Strongly_Down, OpenLink_Create_Throttle_Strongly_Down};
    }

    static {
        EnumC2845c[] enumC2845cArr$values = $values();
        $VALUES = enumC2845cArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC2845cArr$values);
        INSTANCE = new Companion(null);
    }

    private EnumC2845c(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<EnumC2845c> getEntries() {
        return $ENTRIES;
    }

    public static EnumC2845c valueOf(String str) {
        return (EnumC2845c) Enum.valueOf(EnumC2845c.class, str);
    }

    public static EnumC2845c[] values() {
        return (EnumC2845c[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
