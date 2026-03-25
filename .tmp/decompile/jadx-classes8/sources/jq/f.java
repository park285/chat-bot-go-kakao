package jq;

import Kz0.L;
import Kz0.N;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocoProtocol.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0015\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\nR$\u0010\u001c\u001a\u0004\u0018\u00010\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010#\u001a\u0004\u0018\u00010\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0011\u0010'\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Ljq/f;", "", "Ljq/b;", "header", "Ljq/a;", "body", "<init>", "(Ljq/b;Ljq/a;)V", "", "k", "()[B", "a", "Ljq/b;", "e", "()Ljq/b;", "b", "Ljq/a;", "c", "()Ljq/a;", "Lkotlin/Lazy;", "d", "byteArray", "LKz0/N;", "LKz0/N;", "h", "()LKz0/N;", "j", "(LKz0/N;)V", "source", "LKz0/L;", "LKz0/L;", "g", "()LKz0/L;", "i", "(LKz0/L;)V", "sink", "", "f", "()I", "id", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LocoHeader header;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final LocoBody body;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy byteArray;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public N source;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public L sink;

    public f(LocoHeader locoHeader, LocoBody locoBody) {
        Intrinsics.j(locoHeader, "header");
        Intrinsics.j(locoBody, "body");
        this.header = locoHeader;
        this.body = locoBody;
        this.byteArray = LazyKt__LazyJVMKt.b(new Function0() { // from class: jq.e
            public final Object invoke() {
                return f.b(this.C);
            }
        });
    }

    public static final byte[] b(f fVar) {
        Kz0.e eVar = new Kz0.e();
        eVar.V(LocoHeader.INSTANCE.b(fVar.header));
        eVar.V(LocoBody.INSTANCE.a(fVar.body));
        return eVar.a1();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final LocoBody getBody() {
        return this.body;
    }

    public final byte[] d() throws IOException {
        return (byte[]) this.byteArray.getValue();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final LocoHeader getHeader() {
        return this.header;
    }

    public final int f() {
        return this.header.getPacketId();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final L getSink() {
        return this.sink;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final N getSource() {
        return this.source;
    }

    public final void i(L l) {
        this.sink = l;
    }

    public final void j(N n) {
        this.source = n;
    }

    public final byte[] k() throws IOException {
        return d();
    }
}
