package Qr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Qr.q, reason: from toString */
/* JADX INFO: compiled from: UserAddOrUpdateModelFromChatInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u0017\u0010\f¨\u0006\u001d"}, d2 = {"LQr/q;", "", "", "id", "", "nickName", "LQr/f;", "profileImageUrl", "involvedChatIds", "<init>", "(JLjava/lang/String;LQr/f;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "Ljava/lang/String;", "c", "LQr/f;", "d", "()LQr/f;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserAddOrUpdateModelFromChatInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String nickName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final f<String> profileImageUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String involvedChatIds;

    public UserAddOrUpdateModelFromChatInfo(long j, String str, f<String> fVar, String str2) {
        Intrinsics.j(str, "nickName");
        Intrinsics.j(fVar, "profileImageUrl");
        this.id = j;
        this.nickName = str;
        this.profileImageUrl = fVar;
        this.involvedChatIds = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getInvolvedChatIds() {
        return this.involvedChatIds;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    public final f<String> d() {
        return this.profileImageUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAddOrUpdateModelFromChatInfo)) {
            return false;
        }
        UserAddOrUpdateModelFromChatInfo userAddOrUpdateModelFromChatInfo = (UserAddOrUpdateModelFromChatInfo) other;
        return this.id == userAddOrUpdateModelFromChatInfo.id && Intrinsics.e(this.nickName, userAddOrUpdateModelFromChatInfo.nickName) && Intrinsics.e(this.profileImageUrl, userAddOrUpdateModelFromChatInfo.profileImageUrl) && Intrinsics.e(this.involvedChatIds, userAddOrUpdateModelFromChatInfo.involvedChatIds);
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.id) * 31) + this.nickName.hashCode()) * 31) + this.profileImageUrl.hashCode()) * 31;
        String str = this.involvedChatIds;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "UserAddOrUpdateModelFromChatInfo(id=" + this.id + ", nickName=" + this.nickName + ", profileImageUrl=" + this.profileImageUrl + ", involvedChatIds=" + this.involvedChatIds + ")";
    }
}
