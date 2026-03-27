package Au;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DrawerType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B+\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u0010\u0010\fj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"LAu/F;", "", "", "title", "", "LOp/c;", "messageTypes", "buttonText", "<init>", "(Ljava/lang/String;IILjava/util/List;I)V", "I", "getTitle", "()I", "Ljava/util/List;", "getMessageTypes", "()Ljava/util/List;", "getButtonText", "MEDIA", "FILE", "LINK", "MEMO", "RECORDING", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class F {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ F[] $VALUES;
    private final int buttonText;
    private final List<Op.c> messageTypes;
    private final int title;
    public static final F MEDIA = new F("MEDIA", 0, 2132019235, CollectionsKt.arrayListOf(new Op.c[]{Op.c.Photo, Op.c.MultiPhoto, Op.c.Video}), 2132019231);
    public static final F FILE = new F("FILE", 1, 2132019233, CollectionsKt.arrayListOf(new Op.c[]{Op.c.File, Op.c.Audio}), 2132019229);
    public static final F LINK = new F("LINK", 2, 2132019234, CollectionsKt.arrayListOf(new Op.c[]{Op.c.Text}), 2132019230);
    public static final F MEMO = new F("MEMO", 3, 2132019236, new ArrayList(), 2132019236);
    public static final F RECORDING = new F("RECORDING", 4, 2132019232, CollectionsKt.arrayListOf(new Op.c[]{Op.c.Mvoip}), 2132019232);

    private static final /* synthetic */ F[] $values() {
        return new F[]{MEDIA, FILE, LINK, MEMO, RECORDING};
    }

    static {
        F[] fArr$values = $values();
        $VALUES = fArr$values;
        $ENTRIES = EnumEntriesKt.a(fArr$values);
    }

    private F(String str, int i, int i2, List list, int i3) {
        this.title = i2;
        this.messageTypes = list;
        this.buttonText = i3;
    }

    public static EnumEntries<F> getEntries() {
        return $ENTRIES;
    }

    public static F valueOf(String str) {
        return (F) Enum.valueOf(F.class, str);
    }

    public static F[] values() {
        return (F[]) $VALUES.clone();
    }

    public final int getButtonText() {
        return this.buttonText;
    }

    public final List<Op.c> getMessageTypes() {
        return this.messageTypes;
    }

    public final int getTitle() {
        return this.title;
    }
}
