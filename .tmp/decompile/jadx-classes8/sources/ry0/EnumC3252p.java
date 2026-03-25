package ry0;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: sr.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SelectionType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lsr/p;", "", "<init>", "(Ljava/lang/String;I)V", "None", "Check", "Radio", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC3252p {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC3252p[] $VALUES;
    public static final EnumC3252p None = new EnumC3252p("None", 0);
    public static final EnumC3252p Check = new EnumC3252p("Check", 1);
    public static final EnumC3252p Radio = new EnumC3252p("Radio", 2);

    private static final /* synthetic */ EnumC3252p[] $values() {
        return new EnumC3252p[]{None, Check, Radio};
    }

    static {
        EnumC3252p[] enumC3252pArr$values = $values();
        $VALUES = enumC3252pArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC3252pArr$values);
    }

    private EnumC3252p(String str, int i) {
    }

    public static EnumEntries<EnumC3252p> getEntries() {
        return $ENTRIES;
    }

    public static EnumC3252p valueOf(String str) {
        return (EnumC3252p) Enum.valueOf(EnumC3252p.class, str);
    }

    public static EnumC3252p[] values() {
        return (EnumC3252p[]) $VALUES.clone();
    }
}
