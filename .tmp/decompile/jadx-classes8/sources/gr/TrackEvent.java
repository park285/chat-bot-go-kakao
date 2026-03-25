package gr;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gr.e, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: TrackEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u000fR%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0017\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, d2 = {"Lgr/e;", "", "", "pageId", "", "actionId", "", "metaData", "", "timeStamp", "<init>", "(Ljava/lang/String;ILjava/util/Map;J)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "I", "Ljava/util/Map;", "()Ljava/util/Map;", "d", "J", "()J", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TrackEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String pageId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int actionId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Map<String, String> metaData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long timeStamp;

    public TrackEvent(String str, int i, Map<String, String> map, long j) {
        Intrinsics.j(str, "pageId");
        Intrinsics.j(map, "metaData");
        this.pageId = str;
        this.actionId = i;
        this.metaData = map;
        this.timeStamp = j;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getActionId() {
        return this.actionId;
    }

    public final Map<String, String> b() {
        return this.metaData;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPageId() {
        return this.pageId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackEvent)) {
            return false;
        }
        TrackEvent trackEvent = (TrackEvent) other;
        return Intrinsics.e(this.pageId, trackEvent.pageId) && this.actionId == trackEvent.actionId && Intrinsics.e(this.metaData, trackEvent.metaData) && this.timeStamp == trackEvent.timeStamp;
    }

    public int hashCode() {
        return (((((this.pageId.hashCode() * 31) + Integer.hashCode(this.actionId)) * 31) + this.metaData.hashCode()) * 31) + Long.hashCode(this.timeStamp);
    }

    public String toString() {
        return "TrackEvent(pageId=" + this.pageId + ", actionId=" + this.actionId + ", metaData=" + this.metaData + ", timeStamp=" + this.timeStamp + ")";
    }
}
