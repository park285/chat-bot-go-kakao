package Qr;

import kotlin.Metadata;

/* JADX INFO: renamed from: Qr.e, reason: from toString */
/* JADX INFO: compiled from: FeedHiddenUserUpdateModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"LQr/e;", "", "", "userId", "", "isFeedHidden", "<init>", "(JZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "Z", "()Z", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FeedHiddenUserUpdateModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long userId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isFeedHidden;

    public FeedHiddenUserUpdateModel(long j, boolean z) {
        this.userId = j;
        this.isFeedHidden = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsFeedHidden() {
        return this.isFeedHidden;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedHiddenUserUpdateModel)) {
            return false;
        }
        FeedHiddenUserUpdateModel feedHiddenUserUpdateModel = (FeedHiddenUserUpdateModel) other;
        return this.userId == feedHiddenUserUpdateModel.userId && this.isFeedHidden == feedHiddenUserUpdateModel.isFeedHidden;
    }

    public int hashCode() {
        return (Long.hashCode(this.userId) * 31) + Boolean.hashCode(this.isFeedHidden);
    }

    public String toString() {
        return "FeedHiddenUserUpdateModel(userId=" + this.userId + ", isFeedHidden=" + this.isFeedHidden + ")";
    }
}
