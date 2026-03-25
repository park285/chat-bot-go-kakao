package eq;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FcmPush.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Leq/W;", "Leq/A1;", "b", "a", "Leq/W$a;", "Leq/W$b;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface W extends A1 {

    /* JADX INFO: renamed from: eq.W$a, reason: from toString */
    /* JADX INFO: compiled from: FcmPush.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u000bR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, d2 = {"Leq/W$a;", "Leq/W;", "", "messageId", "collapseKey", "content", "", "data", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "b", "c", "Ljava/util/Map;", "()Ljava/util/Map;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NewMessage implements W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String messageId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String collapseKey;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String content;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final Map<String, String> data;

        public NewMessage(String str, String str2, String str3, Map<String, String> map) {
            Intrinsics.j(map, "data");
            this.messageId = str;
            this.collapseKey = str2;
            this.content = str3;
            this.data = map;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCollapseKey() {
            return this.collapseKey;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        public final Map<String, String> c() {
            return this.data;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewMessage)) {
                return false;
            }
            NewMessage newMessage = (NewMessage) other;
            return Intrinsics.e(this.messageId, newMessage.messageId) && Intrinsics.e(this.collapseKey, newMessage.collapseKey) && Intrinsics.e(this.content, newMessage.content) && Intrinsics.e(this.data, newMessage.data);
        }

        public int hashCode() {
            String str = this.messageId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.collapseKey;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.content;
            return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.data.hashCode();
        }

        public String toString() {
            return "NewMessage(messageId=" + this.messageId + ", collapseKey=" + this.collapseKey + ", content=" + this.content + ", data=" + this.data + ")";
        }
    }

    /* JADX INFO: renamed from: eq.W$b, reason: from toString */
    /* JADX INFO: compiled from: FcmPush.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Leq/W$b;", "Leq/W;", "", "token", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NewToken implements W {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String token;

        public NewToken(String str) {
            Intrinsics.j(str, "token");
            this.token = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NewToken) && Intrinsics.e(this.token, ((NewToken) other).token);
        }

        public int hashCode() {
            return this.token.hashCode();
        }

        public String toString() {
            return "NewToken(token=" + this.token + ")";
        }
    }
}
