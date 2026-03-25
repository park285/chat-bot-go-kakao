package Kz0;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Endpoint.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0006\u0007\u0012\u0003\u0013\u0014\u000fR\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0005\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lfq/d;", "", "", "b", "()Ljava/lang/String;", "hostname", "", "a", "()I", "port", "Lfq/i;", "c", "()Lfq/i;", "encryptType", "", "d", "()Z", "tcpNoDelay", "e", "f", "g", "Lfq/d$a;", "Lfq/d$b;", "Lfq/d$e;", "Lfq/d$f;", "Lfq/d$g;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface d {

    /* JADX INFO: compiled from: Endpoint.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0014\u0010\u0016\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lfq/d$a;", "Lfq/d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "hostname", "a", "port", "Lfq/i;", "c", "()Lfq/i;", "encryptType", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class a implements d {
        public static final a a = new a();

        @Override // Kz0.d
        /* JADX INFO: renamed from: a */
        public int getPort() {
            return 443;
        }

        @Override // Kz0.d
        /* JADX INFO: renamed from: b */
        public String getHostname() {
            if (Intrinsics.e("real", EnumC0357d.Sandbox.getFlavorName()) || Intrinsics.e("real", EnumC0357d.SandboxIap.getFlavorName())) {
                return "booking-sandbox.kakao.com";
            }
            if (Intrinsics.e("real", EnumC0357d.Alpha.getFlavorName())) {
                return "booking-alpha.kakao.com";
            }
            if (Intrinsics.e("real", EnumC0357d.Beta.getFlavorName())) {
                return "booking-beta.kakao.com";
            }
            if (Intrinsics.e("real", EnumC0357d.Cbt.getFlavorName())) {
                return "booking-cbt.kakao.com";
            }
            if (Intrinsics.e("real", EnumC0357d.Real.getFlavorName())) {
                return "booking-loco.kakao.com";
            }
            throw new IllegalStateException();
        }

        @Override // Kz0.d
        public i c() {
            return i.SSL;
        }

        @Override // Kz0.d
        public boolean d() {
            return c.a(this);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return 1714833579;
        }

        public String toString() {
            return "Booking";
        }
    }

    /* JADX INFO: renamed from: fq.d$b, reason: from toString */
    /* JADX INFO: compiled from: Endpoint.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lfq/d$b;", "Lfq/d;", "", "hostname", "", "port", "<init>", "(Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "I", "Lfq/i;", "c", "()Lfq/i;", "encryptType", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Carriage implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String hostname;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int port;

        public Carriage(String str, int i) {
            Intrinsics.j(str, "hostname");
            this.hostname = str;
            this.port = i;
        }

        @Override // Kz0.d
        /* JADX INFO: renamed from: a, reason: from getter */
        public int getPort() {
            return this.port;
        }

        @Override // Kz0.d
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getHostname() {
            return this.hostname;
        }

        @Override // Kz0.d
        public i c() {
            return i.V2SL;
        }

        @Override // Kz0.d
        public boolean d() {
            return c.a(this);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Carriage)) {
                return false;
            }
            Carriage carriage = (Carriage) other;
            return Intrinsics.e(this.hostname, carriage.hostname) && this.port == carriage.port;
        }

        public int hashCode() {
            return (this.hostname.hashCode() * 31) + Integer.hashCode(this.port);
        }

        public String toString() {
            return "Carriage(hostname=" + this.hostname + ", port=" + this.port + ")";
        }
    }

    /* JADX INFO: compiled from: Endpoint.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c {
        public static boolean a(d dVar) {
            return true;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: fq.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Endpoint.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lfq/d$d;", "", "", "flavorName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getFlavorName", "()Ljava/lang/String;", "Sandbox", "SandboxIap", "Alpha", "Beta", "Cbt", "Real", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class EnumC0357d {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnumC0357d[] $VALUES;
        private final String flavorName;
        public static final EnumC0357d Sandbox = new EnumC0357d("Sandbox", 0, "sandbox");
        public static final EnumC0357d SandboxIap = new EnumC0357d("SandboxIap", 1, "sandboxiap");
        public static final EnumC0357d Alpha = new EnumC0357d("Alpha", 2, "alpha");
        public static final EnumC0357d Beta = new EnumC0357d("Beta", 3, "beta");
        public static final EnumC0357d Cbt = new EnumC0357d("Cbt", 4, "cbt");
        public static final EnumC0357d Real = new EnumC0357d("Real", 5, "real");

        private static final /* synthetic */ EnumC0357d[] $values() {
            return new EnumC0357d[]{Sandbox, SandboxIap, Alpha, Beta, Cbt, Real};
        }

        static {
            EnumC0357d[] enumC0357dArr$values = $values();
            $VALUES = enumC0357dArr$values;
            $ENTRIES = EnumEntriesKt.a(enumC0357dArr$values);
        }

        private EnumC0357d(String str, int i, String str2) {
            this.flavorName = str2;
        }

        public static EnumEntries<EnumC0357d> getEntries() {
            return $ENTRIES;
        }

        public static EnumC0357d valueOf(String str) {
            return (EnumC0357d) Enum.valueOf(EnumC0357d.class, str);
        }

        public static EnumC0357d[] values() {
            return (EnumC0357d[]) $VALUES.clone();
        }

        public final String getFlavorName() {
            return this.flavorName;
        }
    }

    /* JADX INFO: renamed from: fq.d$e, reason: from toString */
    /* JADX INFO: compiled from: Endpoint.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lfq/d$e;", "Lfq/d;", "", "hostname", "", "port", "<init>", "(Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "I", "Lfq/i;", "c", "()Lfq/i;", "encryptType", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Ticket implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String hostname;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int port;

        public Ticket(String str, int i) {
            Intrinsics.j(str, "hostname");
            this.hostname = str;
            this.port = i;
        }

        @Override // Kz0.d
        /* JADX INFO: renamed from: a, reason: from getter */
        public int getPort() {
            return this.port;
        }

        @Override // Kz0.d
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getHostname() {
            return this.hostname;
        }

        @Override // Kz0.d
        public i c() {
            return i.V2SL;
        }

        @Override // Kz0.d
        public boolean d() {
            return c.a(this);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Ticket)) {
                return false;
            }
            Ticket ticket = (Ticket) other;
            return Intrinsics.e(this.hostname, ticket.hostname) && this.port == ticket.port;
        }

        public int hashCode() {
            return (this.hostname.hashCode() * 31) + Integer.hashCode(this.port);
        }

        public String toString() {
            return "Ticket(hostname=" + this.hostname + ", port=" + this.port + ")";
        }
    }

    /* JADX INFO: renamed from: fq.d$f, reason: from toString */
    /* JADX INFO: compiled from: Endpoint.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lfq/d$f;", "Lfq/d;", "", "hostname", "", "port", "<init>", "(Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "I", "Lfq/i;", "c", "()Lfq/i;", "encryptType", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TrailerDownload implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String hostname;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int port;

        public TrailerDownload(String str, int i) {
            Intrinsics.j(str, "hostname");
            this.hostname = str;
            this.port = i;
        }

        @Override // Kz0.d
        /* JADX INFO: renamed from: a, reason: from getter */
        public int getPort() {
            return this.port;
        }

        @Override // Kz0.d
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getHostname() {
            return this.hostname;
        }

        @Override // Kz0.d
        public i c() {
            return i.V2SL;
        }

        @Override // Kz0.d
        public boolean d() {
            return c.a(this);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrailerDownload)) {
                return false;
            }
            TrailerDownload trailerDownload = (TrailerDownload) other;
            return Intrinsics.e(this.hostname, trailerDownload.hostname) && this.port == trailerDownload.port;
        }

        public int hashCode() {
            return (this.hostname.hashCode() * 31) + Integer.hashCode(this.port);
        }

        public String toString() {
            return "TrailerDownload(hostname=" + this.hostname + ", port=" + this.port + ")";
        }
    }

    /* JADX INFO: renamed from: fq.d$g, reason: from toString */
    /* JADX INFO: compiled from: Endpoint.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lfq/d$g;", "Lfq/d;", "", "hostname", "", "port", "<init>", "(Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "I", "Lfq/i;", "c", "()Lfq/i;", "encryptType", "d", "()Z", "tcpNoDelay", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TrailerUpload implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String hostname;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int port;

        public TrailerUpload(String str, int i) {
            Intrinsics.j(str, "hostname");
            this.hostname = str;
            this.port = i;
        }

        @Override // Kz0.d
        /* JADX INFO: renamed from: a, reason: from getter */
        public int getPort() {
            return this.port;
        }

        @Override // Kz0.d
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getHostname() {
            return this.hostname;
        }

        @Override // Kz0.d
        public i c() {
            return i.V2SL;
        }

        @Override // Kz0.d
        public boolean d() {
            return false;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrailerUpload)) {
                return false;
            }
            TrailerUpload trailerUpload = (TrailerUpload) other;
            return Intrinsics.e(this.hostname, trailerUpload.hostname) && this.port == trailerUpload.port;
        }

        public int hashCode() {
            return (this.hostname.hashCode() * 31) + Integer.hashCode(this.port);
        }

        public String toString() {
            return "TrailerUpload(hostname=" + this.hostname + ", port=" + this.port + ")";
        }
    }

    /* JADX INFO: renamed from: a */
    int getPort();

    /* JADX INFO: renamed from: b */
    String getHostname();

    i c();

    boolean d();
}
