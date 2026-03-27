package Au;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ContentType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"LAu/c;", "", "<init>", "(Ljava/lang/String;I)V", "", "isFile", "()Z", "isMediaFile", "MEMO", "LINK", "IMAGE", "VIDEO", "FILE", "VOICE", "TEXT", "UNDEFINED", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c MEMO = new c("MEMO", 0);
    public static final c LINK = new c("LINK", 1);
    public static final c IMAGE = new c("IMAGE", 2);
    public static final c VIDEO = new c("VIDEO", 3);
    public static final c FILE = new c("FILE", 4);
    public static final c VOICE = new c("VOICE", 5);
    public static final c TEXT = new c("TEXT", 6);
    public static final c UNDEFINED = new c("UNDEFINED", 7);

    private static final /* synthetic */ c[] $values() {
        return new c[]{MEMO, LINK, IMAGE, VIDEO, FILE, VOICE, TEXT, UNDEFINED};
    }

    static {
        c[] cVarArr$values = $values();
        $VALUES = cVarArr$values;
        $ENTRIES = EnumEntriesKt.a(cVarArr$values);
    }

    private c(String str, int i) {
    }

    public static EnumEntries<c> getEntries() {
        return $ENTRIES;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    public final boolean isFile() {
        return this == IMAGE || this == VIDEO || this == FILE || this == VOICE;
    }

    public final boolean isMediaFile() {
        return this == IMAGE || this == VIDEO;
    }
}
