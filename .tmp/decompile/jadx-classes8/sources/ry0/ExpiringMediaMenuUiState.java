package ry0;

import Xf.P;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import uy0.g;

/* JADX INFO: renamed from: gu.c, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: ExpiringMediaMenuViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, d2 = {"Lgu/c;", "", "", "expiringTitle", "LXf/P;", "myProfile", "Luy0/g;", "", "enableAlert", "<init>", "(Ljava/lang/String;LXf/P;Luy0/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "LXf/P;", "c", "()LXf/P;", "Luy0/g;", "()Luy0/g;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExpiringMediaMenuUiState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String expiringTitle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final P myProfile;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final g<Boolean> enableAlert;

    public ExpiringMediaMenuUiState(String str, P p, g<Boolean> gVar) {
        Intrinsics.j(p, "myProfile");
        Intrinsics.j(gVar, "enableAlert");
        this.expiringTitle = str;
        this.myProfile = p;
        this.enableAlert = gVar;
    }

    public final g<Boolean> a() {
        return this.enableAlert;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getExpiringTitle() {
        return this.expiringTitle;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final P getMyProfile() {
        return this.myProfile;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpiringMediaMenuUiState)) {
            return false;
        }
        ExpiringMediaMenuUiState expiringMediaMenuUiState = (ExpiringMediaMenuUiState) other;
        return Intrinsics.e(this.expiringTitle, expiringMediaMenuUiState.expiringTitle) && Intrinsics.e(this.myProfile, expiringMediaMenuUiState.myProfile) && Intrinsics.e(this.enableAlert, expiringMediaMenuUiState.enableAlert);
    }

    public int hashCode() {
        String str = this.expiringTitle;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.myProfile.hashCode()) * 31) + this.enableAlert.hashCode();
    }

    public String toString() {
        return "ExpiringMediaMenuUiState(expiringTitle=" + this.expiringTitle + ", myProfile=" + this.myProfile + ", enableAlert=" + this.enableAlert + ")";
    }
}
