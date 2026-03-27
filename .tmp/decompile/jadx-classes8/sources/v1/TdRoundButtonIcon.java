package v1;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mr.o0, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: TdRoundButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lmr/o0;", "Lmr/A;", "", "resourceId", "Lmr/B;", "direction", "", "contentDescription", "<init>", "(ILmr/B;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getResourceId", "b", "Lmr/B;", "()Lmr/B;", "c", "Ljava/lang/String;", "getContentDescription", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TdRoundButtonIcon implements A {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int resourceId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final B direction;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    public TdRoundButtonIcon(int i, B b, String str) {
        Intrinsics.j(b, "direction");
        this.resourceId = i;
        this.direction = b;
        this.contentDescription = str;
    }

    @Override // v1.A
    /* JADX INFO: renamed from: a, reason: from getter */
    public B getDirection() {
        return this.direction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TdRoundButtonIcon)) {
            return false;
        }
        TdRoundButtonIcon tdRoundButtonIcon = (TdRoundButtonIcon) other;
        return this.resourceId == tdRoundButtonIcon.resourceId && this.direction == tdRoundButtonIcon.direction && Intrinsics.e(this.contentDescription, tdRoundButtonIcon.contentDescription);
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
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "TdRoundButtonIcon(resourceId=" + this.resourceId + ", direction=" + this.direction + ", contentDescription=" + this.contentDescription + ")";
    }

    public /* synthetic */ TdRoundButtonIcon(int i, B b, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? B.Left : b, (i2 & 4) != 0 ? null : str);
    }
}
