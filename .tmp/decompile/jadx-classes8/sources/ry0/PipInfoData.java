package ry0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: vp.k, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: CommerceLiveViewEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Lvp/k;", "", "", "eventName", "Lorg/json/JSONObject;", "jsonPayload", "<init>", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lorg/json/JSONObject;", "()Lorg/json/JSONObject;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PipInfoData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String eventName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final JSONObject jsonPayload;

    public PipInfoData(String str, JSONObject jSONObject) {
        Intrinsics.j(str, "eventName");
        Intrinsics.j(jSONObject, "jsonPayload");
        this.eventName = str;
        this.jsonPayload = jSONObject;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final JSONObject getJsonPayload() {
        return this.jsonPayload;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PipInfoData)) {
            return false;
        }
        PipInfoData pipInfoData = (PipInfoData) other;
        return Intrinsics.e(this.eventName, pipInfoData.eventName) && Intrinsics.e(this.jsonPayload, pipInfoData.jsonPayload);
    }

    public int hashCode() {
        return (this.eventName.hashCode() * 31) + this.jsonPayload.hashCode();
    }

    public String toString() {
        return "PipInfoData(eventName=" + this.eventName + ", jsonPayload=" + this.jsonPayload + ")";
    }

    public /* synthetic */ PipInfoData(String str, JSONObject jSONObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "sendPipInfo" : str, jSONObject);
    }
}
