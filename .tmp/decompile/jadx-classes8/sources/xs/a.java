package xs;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import ry0.A0;
import ry0.C2730t;

/* JADX INFO: compiled from: IWarehouseChatLogLoadManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u000fJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H&¢\u0006\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lxs/a;", "", "Lhp/t;", "chatRoom", "", "from", "", "c", "(Lhp/t;J)V", "chatLogId", "Lxs/a$a;", "e", "(J)Lxs/a$a;", "destroy", "()V", "a", "Lry0/A0;", "b", "()Lry0/A0;", "restoreAllChatLogsJob", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: xs.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IWarehouseChatLogLoadManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lxs/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "DOWNLOADING", "FAILED", "CANTRY", "AUTH_FAILED", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class EnumC0510a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnumC0510a[] $VALUES;
        public static final EnumC0510a DOWNLOADING = new EnumC0510a("DOWNLOADING", 0);
        public static final EnumC0510a FAILED = new EnumC0510a("FAILED", 1);
        public static final EnumC0510a CANTRY = new EnumC0510a("CANTRY", 2);
        public static final EnumC0510a AUTH_FAILED = new EnumC0510a("AUTH_FAILED", 3);

        private static final /* synthetic */ EnumC0510a[] $values() {
            return new EnumC0510a[]{DOWNLOADING, FAILED, CANTRY, AUTH_FAILED};
        }

        static {
            EnumC0510a[] enumC0510aArr$values = $values();
            $VALUES = enumC0510aArr$values;
            $ENTRIES = EnumEntriesKt.a(enumC0510aArr$values);
        }

        private EnumC0510a(String str, int i) {
        }

        public static EnumEntries<EnumC0510a> getEntries() {
            return $ENTRIES;
        }

        public static EnumC0510a valueOf(String str) {
            return (EnumC0510a) Enum.valueOf(EnumC0510a.class, str);
        }

        public static EnumC0510a[] values() {
            return (EnumC0510a[]) $VALUES.clone();
        }
    }

    void a();

    A0 b();

    void c(C2730t chatRoom, long from);

    void destroy();

    EnumC0510a e(long chatLogId);
}
