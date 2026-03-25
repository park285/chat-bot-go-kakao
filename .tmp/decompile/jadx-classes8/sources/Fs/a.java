package Fs;

import XK.i;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.db.model.chatlog.m;
import java.util.List;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import uy0.g;

/* JADX INFO: compiled from: IDrawerStorageManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0001\u001fJ'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\tJ'\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\tJ+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0014H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u001eH&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b!\u0010\"J'\u0010#\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b#\u0010\tJ'\u0010$\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b$\u0010\tJ\u000f\u0010%\u001a\u00020\u0014H&¢\u0006\u0004\b%\u0010\u001dJ \u0010&\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b&\u0010'J\u001c\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0)0(H¦@¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0014H¦@¢\u0006\u0004\b,\u0010+J\u0010\u0010-\u001a\u00020\u0014H¦@¢\u0006\u0004\b-\u0010+J\u000f\u0010.\u001a\u00020\u0014H&¢\u0006\u0004\b.\u0010\u001dJ\u000f\u0010/\u001a\u00020\u0014H&¢\u0006\u0004\b/\u0010\u001d¨\u00060"}, d2 = {"LFs/a;", "", "", "filePath", "", "chatLogId", "token", "", "i", "(Ljava/lang/String;JLjava/lang/String;)Z", "sessionId", "e", "(Ljava/lang/String;Ljava/lang/String;)Z", "m", "c", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "LXK/i;", "type", "tokenStr", "", "g", "(Lcom/kakao/talk/db/model/chatlog/c;LXK/i;Ljava/lang/String;)V", "Lcom/kakao/talk/db/model/chatlog/m;", "", "position", "r", "(Lcom/kakao/talk/db/model/chatlog/m;LXK/i;I)V", "j", "()V", "Ljp/a;", "a", "(Ljp/a;)Z", "l", "(Lcom/kakao/talk/db/model/chatlog/c;)V", "d", "f", "h", "o", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "", "p", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "q", "n", "k", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Fs.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IDrawerStorageManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"LFs/a$a;", "", "", "metaPath", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getMetaPath", "()Ljava/lang/String;", "CONTENT", "THUMBNAIL", "M4A", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class EnumC0036a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnumC0036a[] $VALUES;
        private final String metaPath;
        public static final EnumC0036a CONTENT = new EnumC0036a("CONTENT", 0, "drawer");
        public static final EnumC0036a THUMBNAIL = new EnumC0036a("THUMBNAIL", 1, "drawer_thumbnail");
        public static final EnumC0036a M4A = new EnumC0036a("M4A", 2, "drawer_m4a");

        private static final /* synthetic */ EnumC0036a[] $values() {
            return new EnumC0036a[]{CONTENT, THUMBNAIL, M4A};
        }

        static {
            EnumC0036a[] enumC0036aArr$values = $values();
            $VALUES = enumC0036aArr$values;
            $ENTRIES = EnumEntriesKt.a(enumC0036aArr$values);
        }

        private EnumC0036a(String str, int i, String str2) {
            this.metaPath = str2;
        }

        public static EnumEntries<EnumC0036a> getEntries() {
            return $ENTRIES;
        }

        public static EnumC0036a valueOf(String str) {
            return (EnumC0036a) Enum.valueOf(EnumC0036a.class, str);
        }

        public static EnumC0036a[] values() {
            return (EnumC0036a[]) $VALUES.clone();
        }

        public final String getMetaPath() {
            return this.metaPath;
        }
    }

    boolean a(EnumC2843a type);

    Object b(Continuation<? super Unit> continuation);

    boolean c(String filePath, long chatLogId, String token);

    boolean d(String filePath, long chatLogId, String token);

    boolean e(String filePath, String sessionId);

    boolean f(String filePath, long chatLogId, String token);

    void g(c chatLog, i type, String tokenStr);

    void h();

    boolean i(String filePath, long chatLogId, String token);

    void j();

    void k();

    void l(c chatLog);

    boolean m(String filePath, long chatLogId, String token);

    void n();

    Object o(String str, String str2, Continuation<? super Unit> continuation);

    Object p(Continuation<? super g<? extends List<? extends c>>> continuation);

    Object q(Continuation<? super Unit> continuation);

    void r(m chatLog, i type, int position);
}
