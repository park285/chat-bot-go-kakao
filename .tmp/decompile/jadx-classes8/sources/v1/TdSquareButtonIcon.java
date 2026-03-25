package v1;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mr.t0, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: TdButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0015\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\r\u0010\u0014R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0012\u0010\u001d¨\u0006\u001e"}, d2 = {"Lmr/t0;", "Lmr/A;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getResourceId", "resourceId", "Lmr/B;", "b", "Lmr/B;", "()Lmr/B;", "direction", "c", "Ljava/lang/String;", "getContentDescription", "contentDescription", "Lmr/C;", "size", "Lmr/C;", "()Lmr/C;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TdSquareButtonIcon implements A {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int resourceId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final B direction;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    @Override // v1.A
    /* JADX INFO: renamed from: a, reason: from getter */
    public B getDirection() {
        return this.direction;
    }

    public final C b() {
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TdSquareButtonIcon)) {
            return false;
        }
        TdSquareButtonIcon tdSquareButtonIcon = (TdSquareButtonIcon) other;
        return this.resourceId == tdSquareButtonIcon.resourceId && this.direction == tdSquareButtonIcon.direction && Intrinsics.e(this.contentDescription, tdSquareButtonIcon.contentDescription) && Intrinsics.e((Object) null, (Object) null);
    }

    @Override // v1.A
    public String getContentDescription() {
        return this.contentDescription;
    }

    @Override // v1.A
    public int getResourceId() {
        return this.resourceId;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.resourceId) * 31) + this.direction.hashCode()) * 31;
        String str = this.contentDescription;
        return (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
    }

    public String toString() {
        return "TdSquareButtonIcon(resourceId=" + this.resourceId + ", direction=" + this.direction + ", contentDescription=" + this.contentDescription + ", size=" + ((Object) null) + ")";
    }
}
