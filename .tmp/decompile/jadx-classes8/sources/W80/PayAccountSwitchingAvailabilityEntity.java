package W80;

import kotlin.Metadata;

/* JADX INFO: renamed from: W80.d, reason: from toString */
/* JADX INFO: compiled from: PayAccountSwitchingEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"LW80/d;", "", "", "availability", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayAccountSwitchingAvailabilityEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean availability;

    public PayAccountSwitchingAvailabilityEntity(boolean z) {
        this.availability = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getAvailability() {
        return this.availability;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PayAccountSwitchingAvailabilityEntity) && this.availability == ((PayAccountSwitchingAvailabilityEntity) other).availability;
    }

    public int hashCode() {
        return Boolean.hashCode(this.availability);
    }

    public String toString() {
        return "PayAccountSwitchingAvailabilityEntity(availability=" + this.availability + ")";
    }
}
