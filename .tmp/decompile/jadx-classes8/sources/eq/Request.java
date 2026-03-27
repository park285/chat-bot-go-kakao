package eq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: eq.z, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: CheckIn.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001d\u0010\u0010R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001a\u0010\u0010¨\u0006#"}, d2 = {"Leq/z;", "", "", "userId", "", "os", "", "networkType", "mccmnc", "appVersion", "", "useSubDevice", "language", "<init>", "(JLjava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "g", "()J", "b", "Ljava/lang/String;", "e", "c", "I", "d", "f", "Z", "()Z", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Request {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long userId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String os;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int networkType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String mccmnc;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String appVersion;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean useSubDevice;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final String language;

    public Request(long j, String str, int i, String str2, String str3, boolean z, String str4) {
        Intrinsics.j(str, "os");
        Intrinsics.j(str2, "mccmnc");
        Intrinsics.j(str3, "appVersion");
        Intrinsics.j(str4, "language");
        this.userId = j;
        this.os = str;
        this.networkType = i;
        this.mccmnc = str2;
        this.appVersion = str3;
        this.useSubDevice = z;
        this.language = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMccmnc() {
        return this.mccmnc;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getNetworkType() {
        return this.networkType;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getOs() {
        return this.os;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Request)) {
            return false;
        }
        Request request = (Request) other;
        return this.userId == request.userId && Intrinsics.e(this.os, request.os) && this.networkType == request.networkType && Intrinsics.e(this.mccmnc, request.mccmnc) && Intrinsics.e(this.appVersion, request.appVersion) && this.useSubDevice == request.useSubDevice && Intrinsics.e(this.language, request.language);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getUseSubDevice() {
        return this.useSubDevice;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return (((((((((((Long.hashCode(this.userId) * 31) + this.os.hashCode()) * 31) + Integer.hashCode(this.networkType)) * 31) + this.mccmnc.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + Boolean.hashCode(this.useSubDevice)) * 31) + this.language.hashCode();
    }

    public String toString() {
        return "Request(userId=" + this.userId + ", os=" + this.os + ", networkType=" + this.networkType + ", mccmnc=" + this.mccmnc + ", appVersion=" + this.appVersion + ", useSubDevice=" + this.useSubDevice + ", language=" + this.language + ")";
    }
}
