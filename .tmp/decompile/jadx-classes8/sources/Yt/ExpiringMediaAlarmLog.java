package Yt;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Yt.d, reason: from toString */
/* JADX INFO: compiled from: ExpiringMediaAlarmLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\u001a\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b!\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b\"\u0010\u0016R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b#\u0010\u001dR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u000f\u0010)¨\u0006*"}, d2 = {"LYt/d;", "", "", "id", "", "controlPolicy_n", "controlPolicy_d", "controlPolicy_e", "controlPolicy_h", "controlPolicy_m", "createdAt", "", "LYt/f;", "items", "", "isRead", "<init>", "(JIIIIIJLjava/util/List;Z)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "g", "()J", "b", "I", "e", "c", "d", "f", "h", "Ljava/util/List;", "()Ljava/util/List;", "i", "Z", "()Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExpiringMediaAlarmLog {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int controlPolicy_n;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int controlPolicy_d;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int controlPolicy_e;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final int controlPolicy_h;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final int controlPolicy_m;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final long createdAt;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final List<f> items;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean isRead;

    /* JADX WARN: Multi-variable type inference failed */
    public ExpiringMediaAlarmLog(long j, int i, int i2, int i3, int i4, int i5, long j2, List<? extends f> list, boolean z) {
        Intrinsics.j(list, "items");
        this.id = j;
        this.controlPolicy_n = i;
        this.controlPolicy_d = i2;
        this.controlPolicy_e = i3;
        this.controlPolicy_h = i4;
        this.controlPolicy_m = i5;
        this.createdAt = j2;
        this.items = list;
        this.isRead = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getControlPolicy_d() {
        return this.controlPolicy_d;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getControlPolicy_e() {
        return this.controlPolicy_e;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getControlPolicy_h() {
        return this.controlPolicy_h;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getControlPolicy_m() {
        return this.controlPolicy_m;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getControlPolicy_n() {
        return this.controlPolicy_n;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpiringMediaAlarmLog)) {
            return false;
        }
        ExpiringMediaAlarmLog expiringMediaAlarmLog = (ExpiringMediaAlarmLog) other;
        return this.id == expiringMediaAlarmLog.id && this.controlPolicy_n == expiringMediaAlarmLog.controlPolicy_n && this.controlPolicy_d == expiringMediaAlarmLog.controlPolicy_d && this.controlPolicy_e == expiringMediaAlarmLog.controlPolicy_e && this.controlPolicy_h == expiringMediaAlarmLog.controlPolicy_h && this.controlPolicy_m == expiringMediaAlarmLog.controlPolicy_m && this.createdAt == expiringMediaAlarmLog.createdAt && Intrinsics.e(this.items, expiringMediaAlarmLog.items) && this.isRead == expiringMediaAlarmLog.isRead;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getId() {
        return this.id;
    }

    public final List<f> h() {
        return this.items;
    }

    public int hashCode() {
        return (((((((((((((((Long.hashCode(this.id) * 31) + Integer.hashCode(this.controlPolicy_n)) * 31) + Integer.hashCode(this.controlPolicy_d)) * 31) + Integer.hashCode(this.controlPolicy_e)) * 31) + Integer.hashCode(this.controlPolicy_h)) * 31) + Integer.hashCode(this.controlPolicy_m)) * 31) + Long.hashCode(this.createdAt)) * 31) + this.items.hashCode()) * 31) + Boolean.hashCode(this.isRead);
    }

    public String toString() {
        return "ExpiringMediaAlarmLog(id=" + this.id + ", controlPolicy_n=" + this.controlPolicy_n + ", controlPolicy_d=" + this.controlPolicy_d + ", controlPolicy_e=" + this.controlPolicy_e + ", controlPolicy_h=" + this.controlPolicy_h + ", controlPolicy_m=" + this.controlPolicy_m + ", createdAt=" + this.createdAt + ", items=" + this.items + ", isRead=" + this.isRead + ")";
    }
}
