package ry0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: X80.F1, reason: from toString */
/* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ8\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u0010¨\u0006\u001c"}, d2 = {"LX80/F1;", "", "", "loading", "", "loadingTitleRes", "completedTitleRes", "completedDescriptionRes", "<init>", "(ZIII)V", "a", "(ZIII)LX80/F1;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "e", "()Z", "b", "I", "f", "c", "d", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SwitchingLoadingUiState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean loading;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int loadingTitleRes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int completedTitleRes;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int completedDescriptionRes;

    public SwitchingLoadingUiState() {
        this(false, 0, 0, 0, 15, null);
    }

    public static /* synthetic */ SwitchingLoadingUiState b(SwitchingLoadingUiState switchingLoadingUiState, boolean z, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z = switchingLoadingUiState.loading;
        }
        if ((i4 & 2) != 0) {
            i = switchingLoadingUiState.loadingTitleRes;
        }
        if ((i4 & 4) != 0) {
            i2 = switchingLoadingUiState.completedTitleRes;
        }
        if ((i4 & 8) != 0) {
            i3 = switchingLoadingUiState.completedDescriptionRes;
        }
        return switchingLoadingUiState.a(z, i, i2, i3);
    }

    public final SwitchingLoadingUiState a(boolean loading, int loadingTitleRes, int completedTitleRes, int completedDescriptionRes) {
        return new SwitchingLoadingUiState(loading, loadingTitleRes, completedTitleRes, completedDescriptionRes);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getCompletedDescriptionRes() {
        return this.completedDescriptionRes;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getCompletedTitleRes() {
        return this.completedTitleRes;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getLoading() {
        return this.loading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SwitchingLoadingUiState)) {
            return false;
        }
        SwitchingLoadingUiState switchingLoadingUiState = (SwitchingLoadingUiState) other;
        return this.loading == switchingLoadingUiState.loading && this.loadingTitleRes == switchingLoadingUiState.loadingTitleRes && this.completedTitleRes == switchingLoadingUiState.completedTitleRes && this.completedDescriptionRes == switchingLoadingUiState.completedDescriptionRes;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getLoadingTitleRes() {
        return this.loadingTitleRes;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.loading) * 31) + Integer.hashCode(this.loadingTitleRes)) * 31) + Integer.hashCode(this.completedTitleRes)) * 31) + Integer.hashCode(this.completedDescriptionRes);
    }

    public String toString() {
        return "SwitchingLoadingUiState(loading=" + this.loading + ", loadingTitleRes=" + this.loadingTitleRes + ", completedTitleRes=" + this.completedTitleRes + ", completedDescriptionRes=" + this.completedDescriptionRes + ")";
    }

    public SwitchingLoadingUiState(boolean z, int i, int i2, int i3) {
        this.loading = z;
        this.loadingTitleRes = i;
        this.completedTitleRes = i2;
        this.completedDescriptionRes = i3;
    }

    public /* synthetic */ SwitchingLoadingUiState(boolean z, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? false : z, (i4 & 2) != 0 ? 0 : i, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }
}
