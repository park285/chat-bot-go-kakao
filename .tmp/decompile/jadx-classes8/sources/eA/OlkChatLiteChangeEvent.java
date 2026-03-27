package eA;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: eA.z, reason: from toString */
/* JADX INFO: compiled from: OlkChatLiteChangeEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LeA/z;", "", "", "componentId", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getComponentId", "()J", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OlkChatLiteChangeEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long componentId;

    public OlkChatLiteChangeEvent() {
        this(0L, 1, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OlkChatLiteChangeEvent) && this.componentId == ((OlkChatLiteChangeEvent) other).componentId;
    }

    public int hashCode() {
        return Long.hashCode(this.componentId);
    }

    public String toString() {
        return "OlkChatLiteChangeEvent(componentId=" + this.componentId + ")";
    }

    public OlkChatLiteChangeEvent(long j) {
        this.componentId = j;
    }

    public /* synthetic */ OlkChatLiteChangeEvent(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j);
    }
}
