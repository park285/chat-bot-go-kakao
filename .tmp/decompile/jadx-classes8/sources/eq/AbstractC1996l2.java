package eq;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: eq.l2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Status.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\n\u0006B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Leq/l2;", "", "", "status", "<init>", "(I)V", "a", "I", "getStatus", "()I", "b", "Leq/l2$a;", "Leq/l2$b;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC1996l2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int status;

    /* JADX INFO: renamed from: eq.l2$a, reason: from toString */
    /* JADX INFO: compiled from: Status.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001c\u0010\f¨\u0006\u001e"}, d2 = {"Leq/l2$a;", "Leq/l2;", "", "status", "qt", "", "message", "url", "urlLabel", "<init>", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "I", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "d", "Ljava/lang/String;", "a", "e", "f", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Error extends AbstractC1996l2 {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int status;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final Integer qt;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String message;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String url;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final String urlLabel;

        public Error(int i, Integer num, String str, String str2, String str3) {
            super(i, null);
            this.status = i;
            this.qt = num;
            this.message = str;
            this.url = str2;
            this.urlLabel = str3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Integer getQt() {
            return this.qt;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public int getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getUrlLabel() {
            return this.urlLabel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return this.status == error.status && Intrinsics.e(this.qt, error.qt) && Intrinsics.e(this.message, error.message) && Intrinsics.e(this.url, error.url) && Intrinsics.e(this.urlLabel, error.urlLabel);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.status) * 31;
            Integer num = this.qt;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.message;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.url;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.urlLabel;
            return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "Error(status=" + this.status + ", qt=" + this.qt + ", message=" + this.message + ", url=" + this.url + ", urlLabel=" + this.urlLabel + ")";
        }
    }

    /* JADX INFO: renamed from: eq.l2$b */
    /* JADX INFO: compiled from: Status.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Leq/l2$b;", "Leq/l2;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class b extends AbstractC1996l2 {
        public static final b b = new b();

        public b() {
            super(0, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return -1462719970;
        }

        public String toString() {
            return "Success";
        }
    }

    public /* synthetic */ AbstractC1996l2(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    public AbstractC1996l2(int i) {
        this.status = i;
    }
}
