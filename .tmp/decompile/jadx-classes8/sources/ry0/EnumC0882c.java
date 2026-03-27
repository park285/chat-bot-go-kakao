package ry0;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Po.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatBotListType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"LPo/c;", "", "<init>", "(Ljava/lang/String;I)V", "WelcomeMessage", "Section", "RecommendedChatBot", "ChatBot", "ServiceInfo", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC0882c {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC0882c[] $VALUES;
    public static final EnumC0882c WelcomeMessage = new EnumC0882c("WelcomeMessage", 0);
    public static final EnumC0882c Section = new EnumC0882c("Section", 1);
    public static final EnumC0882c RecommendedChatBot = new EnumC0882c("RecommendedChatBot", 2);
    public static final EnumC0882c ChatBot = new EnumC0882c("ChatBot", 3);
    public static final EnumC0882c ServiceInfo = new EnumC0882c("ServiceInfo", 4);

    private static final /* synthetic */ EnumC0882c[] $values() {
        return new EnumC0882c[]{WelcomeMessage, Section, RecommendedChatBot, ChatBot, ServiceInfo};
    }

    static {
        EnumC0882c[] enumC0882cArr$values = $values();
        $VALUES = enumC0882cArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC0882cArr$values);
    }

    private EnumC0882c(String str, int i) {
    }

    public static EnumEntries<EnumC0882c> getEntries() {
        return $ENTRIES;
    }

    public static EnumC0882c valueOf(String str) {
        return (EnumC0882c) Enum.valueOf(EnumC0882c.class, str);
    }

    public static EnumC0882c[] values() {
        return (EnumC0882c[]) $VALUES.clone();
    }
}
