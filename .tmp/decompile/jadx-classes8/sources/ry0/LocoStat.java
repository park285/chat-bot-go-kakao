package ry0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.Duration;

/* JADX INFO: renamed from: Xp.D, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: LocoStat.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJL\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001aR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001a¨\u0006#"}, d2 = {"LXp/D;", "", "Lkotlin/time/Duration;", "connectAt", "disconnectAt", "lastRequestAt", "lastReceiveAt", "", "totalRequest", "totalReceive", "<init>", "(JJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(JJJJJJ)LXp/D;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getConnectAt-UwyO8pc", "()J", "b", "c", "getLastRequestAt-UwyO8pc", "d", "e", "getTotalRequest", "f", "getTotalReceive", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LocoStat {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long connectAt;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long disconnectAt;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long lastRequestAt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long lastReceiveAt;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final long totalRequest;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final long totalReceive;

    public /* synthetic */ LocoStat(long j, long j2, long j3, long j4, long j5, long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6);
    }

    public static /* synthetic */ LocoStat b(LocoStat locoStat, long j, long j2, long j3, long j4, long j5, long j6, int i, Object obj) {
        if ((i & 1) != 0) {
            j = locoStat.connectAt;
        }
        return locoStat.a(j, (i & 2) != 0 ? locoStat.disconnectAt : j2, (i & 4) != 0 ? locoStat.lastRequestAt : j3, (i & 8) != 0 ? locoStat.lastReceiveAt : j4, (i & 16) != 0 ? locoStat.totalRequest : j5, (i & 32) != 0 ? locoStat.totalReceive : j6);
    }

    public final LocoStat a(long connectAt, long disconnectAt, long lastRequestAt, long lastReceiveAt, long totalRequest, long totalReceive) {
        return new LocoStat(connectAt, disconnectAt, lastRequestAt, lastReceiveAt, totalRequest, totalReceive, null);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getDisconnectAt() {
        return this.disconnectAt;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getLastReceiveAt() {
        return this.lastReceiveAt;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocoStat)) {
            return false;
        }
        LocoStat locoStat = (LocoStat) other;
        return Duration.l(this.connectAt, locoStat.connectAt) && Duration.l(this.disconnectAt, locoStat.disconnectAt) && Duration.l(this.lastRequestAt, locoStat.lastRequestAt) && Duration.l(this.lastReceiveAt, locoStat.lastReceiveAt) && this.totalRequest == locoStat.totalRequest && this.totalReceive == locoStat.totalReceive;
    }

    public int hashCode() {
        return (((((((((Duration.A(this.connectAt) * 31) + Duration.A(this.disconnectAt)) * 31) + Duration.A(this.lastRequestAt)) * 31) + Duration.A(this.lastReceiveAt)) * 31) + Long.hashCode(this.totalRequest)) * 31) + Long.hashCode(this.totalReceive);
    }

    public String toString() {
        return "LocoStat(connectAt=" + Duration.U(this.connectAt) + ", disconnectAt=" + Duration.U(this.disconnectAt) + ", lastRequestAt=" + Duration.U(this.lastRequestAt) + ", lastReceiveAt=" + Duration.U(this.lastReceiveAt) + ", totalRequest=" + this.totalRequest + ", totalReceive=" + this.totalReceive + ")";
    }

    public LocoStat(long j, long j2, long j3, long j4, long j5, long j6) {
        this.connectAt = j;
        this.disconnectAt = j2;
        this.lastRequestAt = j3;
        this.lastReceiveAt = j4;
        this.totalRequest = j5;
        this.totalReceive = j6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LocoStat(long j, long j2, long j3, long j4, long j5, long j6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long jC = (i & 1) != 0 ? Duration.D.c() : j;
        long jC2 = (i & 2) != 0 ? Duration.D.c() : j2;
        long jC3 = (i & 4) != 0 ? Duration.D.c() : j3;
        long jC4 = (i & 8) != 0 ? Duration.D.c() : j4;
        this(jC, jC2, jC3, jC4, (i & 16) != 0 ? 0L : j5, (i & 32) == 0 ? j6 : 0L, null);
    }
}
