package hq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: hq.a, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: LocoSocketAddress.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\tJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000bJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b¨\u0006\u0016"}, d2 = {"Lhq/a;", "", "", "hostname", "", "port", "<init>", "(Ljava/lang/String;I)V", "a", "()Ljava/lang/String;", "b", "()I", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "I", "d", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LocoSocketAddress {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String hostname;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int port;

    public LocoSocketAddress(String str, int i) {
        Intrinsics.j(str, "hostname");
        this.hostname = str;
        this.port = i;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getHostname() {
        return this.hostname;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getPort() {
        return this.port;
    }

    public final String c() {
        return this.hostname;
    }

    public final int d() {
        return this.port;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocoSocketAddress)) {
            return false;
        }
        LocoSocketAddress locoSocketAddress = (LocoSocketAddress) other;
        return Intrinsics.e(this.hostname, locoSocketAddress.hostname) && this.port == locoSocketAddress.port;
    }

    public int hashCode() {
        return (this.hostname.hashCode() * 31) + Integer.hashCode(this.port);
    }

    public String toString() {
        return "LocoSocketAddress(hostname=" + this.hostname + ", port=" + this.port + ")";
    }
}
