package Qr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Qr.p, reason: from toString */
/* JADX INFO: compiled from: UserAddOrUpdateModelFromChatData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\n¨\u0006\u0018"}, d2 = {"LQr/p;", "", "", "id", "", "nickName", "involvedChatIds", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "Ljava/lang/String;", "c", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserAddOrUpdateModelFromChatData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String nickName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String involvedChatIds;

    public UserAddOrUpdateModelFromChatData(long j, String str, String str2) {
        Intrinsics.j(str, "nickName");
        this.id = j;
        this.nickName = str;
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

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAddOrUpdateModelFromChatData)) {
            return false;
        }
        UserAddOrUpdateModelFromChatData userAddOrUpdateModelFromChatData = (UserAddOrUpdateModelFromChatData) other;
        return this.id == userAddOrUpdateModelFromChatData.id && Intrinsics.e(this.nickName, userAddOrUpdateModelFromChatData.nickName) && Intrinsics.e(this.involvedChatIds, userAddOrUpdateModelFromChatData.involvedChatIds);
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.id) * 31) + this.nickName.hashCode()) * 31;
        String str = this.involvedChatIds;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "UserAddOrUpdateModelFromChatData(id=" + this.id + ", nickName=" + this.nickName + ", involvedChatIds=" + this.involvedChatIds + ")";
    }
}
