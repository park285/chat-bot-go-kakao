package ry0;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bu.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lbu/u0;", "", "", "titleResId", "<init>", "(Ljava/lang/String;II)V", "I", "getTitleResId", "()I", "THUMBNAIL", "FILE", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC1809u0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC1809u0[] $VALUES;
    private final int titleResId;
    public static final EnumC1809u0 THUMBNAIL = new EnumC1809u0("THUMBNAIL", 0, 2132019235);
    public static final EnumC1809u0 FILE = new EnumC1809u0("FILE", 1, 2132019233);

    private static final /* synthetic */ EnumC1809u0[] $values() {
        return new EnumC1809u0[]{THUMBNAIL, FILE};
    }

    static {
        EnumC1809u0[] enumC1809u0Arr$values = $values();
        $VALUES = enumC1809u0Arr$values;
        $ENTRIES = EnumEntriesKt.a(enumC1809u0Arr$values);
    }

    private EnumC1809u0(String str, int i, int i2) {
        this.titleResId = i2;
    }

    public static EnumEntries<EnumC1809u0> getEntries() {
        return $ENTRIES;
    }

    public static EnumC1809u0 valueOf(String str) {
        return (EnumC1809u0) Enum.valueOf(EnumC1809u0.class, str);
    }

    public static EnumC1809u0[] values() {
        return (EnumC1809u0[]) $VALUES.clone();
    }

    public final int getTitleResId() {
        return this.titleResId;
    }
}
