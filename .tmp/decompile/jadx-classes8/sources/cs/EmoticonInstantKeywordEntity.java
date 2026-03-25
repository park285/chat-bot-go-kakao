package cs;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cs.i, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: EmoticonInstantKeywordEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0014B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001c\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\r¨\u0006 "}, d2 = {"Lcs/i;", "", "", "id", "", "kid", "lastUsedAt", "useCount", "", "v", "<init>", "(Ljava/lang/Long;IJILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Long;", "()Ljava/lang/Long;", "b", "I", "c", "J", "()J", "d", "e", "Ljava/lang/String;", "f", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EmoticonInstantKeywordEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int kid;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long lastUsedAt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int useCount;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String v;

    public EmoticonInstantKeywordEntity(Long l, int i, long j, int i2, String str) {
        this.id = l;
        this.kid = i;
        this.lastUsedAt = j;
        this.useCount = i2;
        this.v = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getKid() {
        return this.kid;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getLastUsedAt() {
        return this.lastUsedAt;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getUseCount() {
        return this.useCount;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getV() {
        return this.v;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmoticonInstantKeywordEntity)) {
            return false;
        }
        EmoticonInstantKeywordEntity emoticonInstantKeywordEntity = (EmoticonInstantKeywordEntity) other;
        return Intrinsics.e(this.id, emoticonInstantKeywordEntity.id) && this.kid == emoticonInstantKeywordEntity.kid && this.lastUsedAt == emoticonInstantKeywordEntity.lastUsedAt && this.useCount == emoticonInstantKeywordEntity.useCount && Intrinsics.e(this.v, emoticonInstantKeywordEntity.v);
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (((((((l == null ? 0 : l.hashCode()) * 31) + Integer.hashCode(this.kid)) * 31) + Long.hashCode(this.lastUsedAt)) * 31) + Integer.hashCode(this.useCount)) * 31;
        String str = this.v;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "EmoticonInstantKeywordEntity(id=" + this.id + ", kid=" + this.kid + ", lastUsedAt=" + this.lastUsedAt + ", useCount=" + this.useCount + ", v=" + this.v + ")";
    }
}
