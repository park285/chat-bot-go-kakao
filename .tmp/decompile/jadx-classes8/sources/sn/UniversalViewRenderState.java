package sn;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import wn.UniversalExtraData;

/* JADX INFO: renamed from: sn.p, reason: from toString */
/* JADX INFO: compiled from: UniversalViewLayout.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lsn/p;", "", "LAn/m;", "clickDelegate", "Lwn/e;", "extra", "<init>", "(LAn/m;Lwn/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LAn/m;", "()LAn/m;", "b", "Lwn/e;", "()Lwn/e;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UniversalViewRenderState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final An.m clickDelegate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final UniversalExtraData extra;

    public UniversalViewRenderState(An.m mVar, UniversalExtraData universalExtraData) {
        Intrinsics.j(mVar, "clickDelegate");
        this.clickDelegate = mVar;
        this.extra = universalExtraData;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final An.m getClickDelegate() {
        return this.clickDelegate;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final UniversalExtraData getExtra() {
        return this.extra;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalViewRenderState)) {
            return false;
        }
        UniversalViewRenderState universalViewRenderState = (UniversalViewRenderState) other;
        return Intrinsics.e(this.clickDelegate, universalViewRenderState.clickDelegate) && Intrinsics.e(this.extra, universalViewRenderState.extra);
    }

    public int hashCode() {
        int iHashCode = this.clickDelegate.hashCode() * 31;
        UniversalExtraData universalExtraData = this.extra;
        return iHashCode + (universalExtraData == null ? 0 : universalExtraData.hashCode());
    }

    public String toString() {
        return "UniversalViewRenderState(clickDelegate=" + this.clickDelegate + ", extra=" + this.extra + ")";
    }
}
