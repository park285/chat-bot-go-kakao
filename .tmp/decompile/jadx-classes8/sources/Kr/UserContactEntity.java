package Kr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Kr.c, reason: from toString */
/* JADX INFO: compiled from: UserContactEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0012B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0018"}, d2 = {"LKr/c;", "", "", "phoneNumber", "rawPhoneNumber", "name", "phoneticName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "d", "c", "e", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserContactEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String phoneNumber;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String rawPhoneNumber;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String phoneticName;

    public UserContactEntity(String str, String str2, String str3, String str4) {
        Intrinsics.j(str, "phoneNumber");
        Intrinsics.j(str2, "rawPhoneNumber");
        this.phoneNumber = str;
        this.rawPhoneNumber = str2;
        this.name = str3;
        this.phoneticName = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPhoneticName() {
        return this.phoneticName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getRawPhoneNumber() {
        return this.rawPhoneNumber;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserContactEntity)) {
            return false;
        }
        UserContactEntity userContactEntity = (UserContactEntity) other;
        return Intrinsics.e(this.phoneNumber, userContactEntity.phoneNumber) && Intrinsics.e(this.rawPhoneNumber, userContactEntity.rawPhoneNumber) && Intrinsics.e(this.name, userContactEntity.name) && Intrinsics.e(this.phoneticName, userContactEntity.phoneticName);
    }

    public int hashCode() {
        int iHashCode = ((this.phoneNumber.hashCode() * 31) + this.rawPhoneNumber.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.phoneticName;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "UserContactEntity(phoneNumber=" + this.phoneNumber + ", rawPhoneNumber=" + this.rawPhoneNumber + ", name=" + this.name + ", phoneticName=" + this.phoneticName + ")";
    }
}
