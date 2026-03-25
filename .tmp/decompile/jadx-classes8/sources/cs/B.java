package cs;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlusFriendAddInfoEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\r\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0013\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcs/B;", "", "", "uuid", "profileId", "clickId", "adServiceId", "", "timestamp", "v", "trackId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "b", "c", "d", "e", "J", "()J", "g", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class B {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String uuid;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String profileId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String clickId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String adServiceId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final long timestamp;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String v;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String trackId;

    public B(String str, String str2, String str3, String str4, long j, String str5, String str6) {
        Intrinsics.j(str, "uuid");
        this.uuid = str;
        this.profileId = str2;
        this.clickId = str3;
        this.adServiceId = str4;
        this.timestamp = j;
        this.v = str5;
        this.trackId = str6;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAdServiceId() {
        return this.adServiceId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getClickId() {
        return this.clickId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getProfileId() {
        return this.profileId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTrackId() {
        return this.trackId;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getV() {
        return this.v;
    }
}
