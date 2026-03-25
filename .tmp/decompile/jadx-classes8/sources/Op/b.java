package Op;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ChatLogScope.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087@\u0018\u0000 \u00172\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0018"}, d2 = {"LOp/b;", "", "", "rawValue", "e", "(I)I", "", "k", "(I)Ljava/lang/String;", "h", "other", "", "f", "(ILjava/lang/Object;)Z", "a", "I", "getRawValue", "()I", "i", "(I)Z", "isVisibleInChatRoom", "j", "isVisibleInThreadDetail", "b", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = e(1);
    public static final int d = e(2);
    public static final int e = e(3);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int rawValue;

    /* JADX INFO: renamed from: Op.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatLogScope.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"LOp/b$a;", "", "<init>", "()V", "LOp/b;", "ONLY_CHAT_ROOM", "I", "b", "()I", "ONLY_THREAD_DETAIL", "c", "CHAT_ROOM_AND_THREAD_DETAIL", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return b.e;
        }

        public final int b() {
            return b.c;
        }

        public final int c() {
            return b.d;
        }

        public Companion() {
        }
    }

    public /* synthetic */ b(int i) {
        this.rawValue = i;
    }

    public static final /* synthetic */ b d(int i) {
        return new b(i);
    }

    public static boolean f(int i, Object obj) {
        return (obj instanceof b) && i == ((b) obj).getRawValue();
    }

    public static final boolean g(int i, int i2) {
        return i == i2;
    }

    public static int h(int i) {
        return Integer.hashCode(i);
    }

    public static final boolean i(int i) {
        return (i & 1) != 0;
    }

    public static final boolean j(int i) {
        return (i & 2) != 0;
    }

    public static String k(int i) {
        return "ChatLogScope(rawValue=" + i + ")";
    }

    public boolean equals(Object obj) {
        return f(this.rawValue, obj);
    }

    public int hashCode() {
        return h(this.rawValue);
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final /* synthetic */ int getRawValue() {
        return this.rawValue;
    }

    public String toString() {
        return k(this.rawValue);
    }

    public static int e(int i) {
        return i;
    }
}
