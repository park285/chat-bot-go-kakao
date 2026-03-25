package fr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: fr.d, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: S2EventEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0015\u0010\u001eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001c\u0010\u000eR\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006\""}, d2 = {"Lfr/d;", "", "", "id", "", "date", "pageId", "", "actionId", "metadata", "timestamp", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Long;", "c", "()Ljava/lang/Long;", "b", "Ljava/lang/String;", "e", "d", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "f", "J", "()J", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class S2EventEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String date;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String pageId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final Integer actionId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String metadata;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final long timestamp;

    public S2EventEntity(Long l, String str, String str2, Integer num, String str3, long j) {
        this.id = l;
        this.date = str;
        this.pageId = str2;
        this.actionId = num;
        this.metadata = str3;
        this.timestamp = j;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getActionId() {
        return this.actionId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPageId() {
        return this.pageId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof S2EventEntity)) {
            return false;
        }
        S2EventEntity s2EventEntity = (S2EventEntity) other;
        return Intrinsics.e(this.id, s2EventEntity.id) && Intrinsics.e(this.date, s2EventEntity.date) && Intrinsics.e(this.pageId, s2EventEntity.pageId) && Intrinsics.e(this.actionId, s2EventEntity.actionId) && Intrinsics.e(this.metadata, s2EventEntity.metadata) && this.timestamp == s2EventEntity.timestamp;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.date;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pageId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.actionId;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.metadata;
        return ((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "S2EventEntity(id=" + this.id + ", date=" + this.date + ", pageId=" + this.pageId + ", actionId=" + this.actionId + ", metadata=" + this.metadata + ", timestamp=" + this.timestamp + ")";
    }
}
