package ry0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Np.a, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: AdvertisingId.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\rJ\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"LNp/a;", "", "", "id", "", "limitAdTrackingEnabled", "<init>", "(Ljava/lang/String;Z)V", "applyLimit", "c", "(Z)Ljava/lang/String;", "", "d", "()I", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Z", "()Z", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AdvertisingId {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean limitAdTrackingEnabled;

    /* JADX WARN: Illegal instructions before constructor call */
    public AdvertisingId() {
        String str = null;
        this(str, false, 3, str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getLimitAdTrackingEnabled() {
        return this.limitAdTrackingEnabled;
    }

    public final String c(boolean applyLimit) {
        return (applyLimit && this.limitAdTrackingEnabled) ? "" : this.id;
    }

    public final int d() {
        if (this.id.length() == 0) {
            return -1;
        }
        return this.limitAdTrackingEnabled ? 0 : 1;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdvertisingId)) {
            return false;
        }
        AdvertisingId advertisingId = (AdvertisingId) other;
        return Intrinsics.e(this.id, advertisingId.id) && this.limitAdTrackingEnabled == advertisingId.limitAdTrackingEnabled;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + Boolean.hashCode(this.limitAdTrackingEnabled);
    }

    public String toString() {
        return "AdvertisingId(id=" + this.id + ", limitAdTrackingEnabled=" + this.limitAdTrackingEnabled + ")";
    }

    public AdvertisingId(String str, boolean z) {
        Intrinsics.j(str, "id");
        this.id = str;
        this.limitAdTrackingEnabled = z;
    }

    public /* synthetic */ AdvertisingId(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? true : z);
    }
}
