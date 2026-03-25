package jq;

import Kz0.N;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: jq.b, reason: from toString */
/* JADX INFO: compiled from: LocoHeader.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0080\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0014B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0014\u0010\u000f¨\u0006\u001e"}, d2 = {"Ljq/b;", "", "", "packetId", "", "status", "Ljq/d;", "method", "bodyLength", "<init>", "(ISLjq/d;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "c", "b", "S", "d", "()S", "Ljq/d;", "()Ljq/d;", "e", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LocoHeader {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int packetId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final short status;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final d method;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int bodyLength;

    /* JADX INFO: renamed from: jq.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocoHeader.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Ljq/b$a;", "", "<init>", "()V", "Ljq/b;", "header", "LKz0/N;", "b", "(Ljq/b;)LKz0/N;", "LKz0/g;", "source", "a", "(LKz0/g;)Ljq/b;", "", "METHOD_LENGTH", "I", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LocoHeader a(Kz0.g source) throws IOException {
            Object objB;
            Intrinsics.j(source, "source");
            int iD4 = source.d4();
            short sD0 = source.D0();
            String str = new String(source.d3(11L), Charsets.b);
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.l(str.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            String string = str.subSequence(i, length + 1).toString();
            source.skip(1L);
            int iD42 = source.d4();
            try {
                Result.Companion companion = Result.D;
                objB = Result.b(d.valueOf(string));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            d dVar = d.NONE;
            if (Result.g(objB)) {
                objB = dVar;
            }
            return new LocoHeader(iD4, sD0, (d) objB, iD42);
        }

        public final N b(LocoHeader header) {
            Intrinsics.j(header, "header");
            Kz0.e eVar = new Kz0.e();
            eVar.g0(header.getPacketId());
            eVar.n0(header.getStatus());
            byte[] bytes = header.getMethod().name().getBytes(Charsets.b);
            Intrinsics.i(bytes, "getBytes(...)");
            eVar.R(ArraysKt___ArraysJvmKt.q(bytes, new byte[11], 0, 0, 0, 14, (Object) null));
            eVar.Y(0);
            eVar.g0(header.getBodyLength());
            return eVar;
        }

        public Companion() {
        }
    }

    public LocoHeader(int i, short s, d dVar, int i2) {
        Intrinsics.j(dVar, "method");
        this.packetId = i;
        this.status = s;
        this.method = dVar;
        this.bodyLength = i2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getBodyLength() {
        return this.bodyLength;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final d getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getPacketId() {
        return this.packetId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final short getStatus() {
        return this.status;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocoHeader)) {
            return false;
        }
        LocoHeader locoHeader = (LocoHeader) other;
        return this.packetId == locoHeader.packetId && this.status == locoHeader.status && this.method == locoHeader.method && this.bodyLength == locoHeader.bodyLength;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.packetId) * 31) + Short.hashCode(this.status)) * 31) + this.method.hashCode()) * 31) + Integer.hashCode(this.bodyLength);
    }

    public String toString() {
        int i = this.packetId;
        short s = this.status;
        return "LocoHeader(packetId=" + i + ", status=" + ((int) s) + ", method=" + this.method + ", bodyLength=" + this.bodyLength + ")";
    }
}
