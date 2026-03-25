package ry0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X80.i, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, d2 = {"LX80/i;", "", "", "displayId", "lastAccessAt", "", "titleRes", "buttonRes", "", "isTalk", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIZ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "I", "d", "e", "Z", "()Z", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExistAccountUiState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String displayId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String lastAccessAt;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int titleRes;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int buttonRes;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isTalk;

    public ExistAccountUiState() {
        this(null, null, 0, 0, false, 31, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getButtonRes() {
        return this.buttonRes;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDisplayId() {
        return this.displayId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLastAccessAt() {
        return this.lastAccessAt;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getTitleRes() {
        return this.titleRes;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsTalk() {
        return this.isTalk;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExistAccountUiState)) {
            return false;
        }
        ExistAccountUiState existAccountUiState = (ExistAccountUiState) other;
        return Intrinsics.e(this.displayId, existAccountUiState.displayId) && Intrinsics.e(this.lastAccessAt, existAccountUiState.lastAccessAt) && this.titleRes == existAccountUiState.titleRes && this.buttonRes == existAccountUiState.buttonRes && this.isTalk == existAccountUiState.isTalk;
    }

    public int hashCode() {
        return (((((((this.displayId.hashCode() * 31) + this.lastAccessAt.hashCode()) * 31) + Integer.hashCode(this.titleRes)) * 31) + Integer.hashCode(this.buttonRes)) * 31) + Boolean.hashCode(this.isTalk);
    }

    public String toString() {
        return "ExistAccountUiState(displayId=" + this.displayId + ", lastAccessAt=" + this.lastAccessAt + ", titleRes=" + this.titleRes + ", buttonRes=" + this.buttonRes + ", isTalk=" + this.isTalk + ")";
    }

    public ExistAccountUiState(String str, String str2, int i, int i2, boolean z) {
        Intrinsics.j(str, "displayId");
        Intrinsics.j(str2, "lastAccessAt");
        this.displayId = str;
        this.lastAccessAt = str2;
        this.titleRes = i;
        this.buttonRes = i2;
        this.isTalk = z;
    }

    public /* synthetic */ ExistAccountUiState(String str, String str2, int i, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? false : z);
    }
}
