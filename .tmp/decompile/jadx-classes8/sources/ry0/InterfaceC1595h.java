package ry0;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import uy0.g;

/* JADX INFO: renamed from: aq.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LocoInspection.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0002\u0003\u0007J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Laq/h;", "", "", "b", "()V", "Luy0/g;", "Laq/h$a;", "a", "()Luy0/g;", "logs", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC1595h {

    /* JADX INFO: renamed from: aq.h$a */
    /* JADX INFO: compiled from: LocoInspection.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0006\tR\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0002\u0012\u0013¨\u0006\u0014"}, d2 = {"Laq/h$a;", "", "", "d", "()Ljava/lang/String;", "endpoint", "b", "hostname", "", "a", "()I", "port", "c", "networkType", "", "getTimestamp", "()J", "timestamp", "Laq/h$a$a;", "Laq/h$a$b;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {

        /* JADX INFO: renamed from: aq.h$a$a, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: LocoInspection.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Laq/h$a$a;", "Laq/h$a;", "", "endpoint", "hostname", "", "port", "networkType", "", "timestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;J)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "b", "c", "I", "e", "J", "getTimestamp", "()J", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed implements a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String endpoint;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final String hostname;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            public final int port;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            public final String networkType;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            public final long timestamp;

            public Failed(String str, String str2, int i, String str3, long j) {
                Intrinsics.j(str, "endpoint");
                Intrinsics.j(str2, "hostname");
                Intrinsics.j(str3, "networkType");
                this.endpoint = str;
                this.hostname = str2;
                this.port = i;
                this.networkType = str3;
                this.timestamp = j;
            }

            @Override // ry0.InterfaceC1595h.a
            /* JADX INFO: renamed from: a, reason: from getter */
            public int getPort() {
                return this.port;
            }

            @Override // ry0.InterfaceC1595h.a
            /* JADX INFO: renamed from: b, reason: from getter */
            public String getHostname() {
                return this.hostname;
            }

            @Override // ry0.InterfaceC1595h.a
            /* JADX INFO: renamed from: c, reason: from getter */
            public String getNetworkType() {
                return this.networkType;
            }

            @Override // ry0.InterfaceC1595h.a
            /* JADX INFO: renamed from: d, reason: from getter */
            public String getEndpoint() {
                return this.endpoint;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failed)) {
                    return false;
                }
                Failed failed = (Failed) other;
                return Intrinsics.e(this.endpoint, failed.endpoint) && Intrinsics.e(this.hostname, failed.hostname) && this.port == failed.port && Intrinsics.e(this.networkType, failed.networkType) && this.timestamp == failed.timestamp;
            }

            @Override // ry0.InterfaceC1595h.a
            public long getTimestamp() {
                return this.timestamp;
            }

            public int hashCode() {
                return (((((((this.endpoint.hashCode() * 31) + this.hostname.hashCode()) * 31) + Integer.hashCode(this.port)) * 31) + this.networkType.hashCode()) * 31) + Long.hashCode(this.timestamp);
            }

            public String toString() {
                return "Failed(endpoint=" + this.endpoint + ", hostname=" + this.hostname + ", port=" + this.port + ", networkType=" + this.networkType + ", timestamp=" + this.timestamp + ")";
            }
        }

        /* JADX INFO: renamed from: aq.h$a$b, reason: from toString */
        /* JADX INFO: compiled from: LocoInspection.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Laq/h$a$b;", "Laq/h$a;", "", "endpoint", "hostname", "", "port", "networkType", "", "timestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;J)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "b", "c", "I", "e", "J", "getTimestamp", "()J", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Succeed implements a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String endpoint;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final String hostname;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            public final int port;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            public final String networkType;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            public final long timestamp;

            public Succeed(String str, String str2, int i, String str3, long j) {
                Intrinsics.j(str, "endpoint");
                Intrinsics.j(str2, "hostname");
                Intrinsics.j(str3, "networkType");
                this.endpoint = str;
                this.hostname = str2;
                this.port = i;
                this.networkType = str3;
                this.timestamp = j;
            }

            @Override // ry0.InterfaceC1595h.a
            /* JADX INFO: renamed from: a, reason: from getter */
            public int getPort() {
                return this.port;
            }

            @Override // ry0.InterfaceC1595h.a
            /* JADX INFO: renamed from: b, reason: from getter */
            public String getHostname() {
                return this.hostname;
            }

            @Override // ry0.InterfaceC1595h.a
            /* JADX INFO: renamed from: c, reason: from getter */
            public String getNetworkType() {
                return this.networkType;
            }

            @Override // ry0.InterfaceC1595h.a
            /* JADX INFO: renamed from: d, reason: from getter */
            public String getEndpoint() {
                return this.endpoint;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Succeed)) {
                    return false;
                }
                Succeed succeed = (Succeed) other;
                return Intrinsics.e(this.endpoint, succeed.endpoint) && Intrinsics.e(this.hostname, succeed.hostname) && this.port == succeed.port && Intrinsics.e(this.networkType, succeed.networkType) && this.timestamp == succeed.timestamp;
            }

            @Override // ry0.InterfaceC1595h.a
            public long getTimestamp() {
                return this.timestamp;
            }

            public int hashCode() {
                return (((((((this.endpoint.hashCode() * 31) + this.hostname.hashCode()) * 31) + Integer.hashCode(this.port)) * 31) + this.networkType.hashCode()) * 31) + Long.hashCode(this.timestamp);
            }

            public String toString() {
                return "Succeed(endpoint=" + this.endpoint + ", hostname=" + this.hostname + ", port=" + this.port + ", networkType=" + this.networkType + ", timestamp=" + this.timestamp + ")";
            }
        }

        /* JADX INFO: renamed from: a */
        int getPort();

        /* JADX INFO: renamed from: b */
        String getHostname();

        /* JADX INFO: renamed from: c */
        String getNetworkType();

        /* JADX INFO: renamed from: d */
        String getEndpoint();

        long getTimestamp();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: aq.h$b */
    /* JADX INFO: compiled from: LocoInspection.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Laq/h$b;", "", "<init>", "(Ljava/lang/String;I)V", "ALL", "BOARDING", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b ALL = new b("ALL", 0);
        public static final b BOARDING = new b("BOARDING", 1);

        private static final /* synthetic */ b[] $values() {
            return new b[]{ALL, BOARDING};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    g<a> a();

    void b();
}
