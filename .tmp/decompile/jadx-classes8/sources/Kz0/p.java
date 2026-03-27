package Kz0;

import Kz0.f;
import Kz0.g;
import Kz0.z;
import com.kakao.talk.core.loco.exception.LocoException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: LocoSocket.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001BC\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b#\u0010$R\u001b\u0010)\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010\"\u001a\u00020\u00068@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010,R\u001b\u00100\u001a\u00020\b8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lfq/p;", "", "Lkotlin/Function0;", "Ljava/net/Socket;", "socketFactory", "Lkotlin/Function1;", "LKz0/g;", "sourceFactory", "LKz0/f;", "sinkFactory", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "o", "()Z", "", "hostname", "", "port", "Lkotlin/time/Duration;", "timeout", "", "j", "(Ljava/lang/String;IJ)V", "k", "()V", "verifier", "t", "(Lkotlin/jvm/functions/Function1;)V", "", "byteCount", "", "p", "(J)[B", "source", "u", "([B)LKz0/f;", "a", "Lkotlin/Lazy;", "m", "()Ljava/net/Socket;", "socket", "b", "n", "()LKz0/g;", "c", "l", "()LKz0/f;", "sink", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class p {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy socket;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy source;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy sink;

    public p(final Function0<? extends Socket> function0, final Function1<? super Socket, ? extends g> function1, final Function1<? super Socket, ? extends f> function12) {
        Intrinsics.j(function0, "socketFactory");
        Intrinsics.j(function1, "sourceFactory");
        Intrinsics.j(function12, "sinkFactory");
        this.socket = LazyKt__LazyJVMKt.b(new Function0() { // from class: fq.m
            public final Object invoke() {
                return p.r(function0);
            }
        });
        this.source = LazyKt__LazyJVMKt.b(new Function0() { // from class: fq.n
            public final Object invoke() {
                return p.s(function1, this);
            }
        });
        this.sink = LazyKt__LazyJVMKt.b(new Function0() { // from class: fq.o
            public final Object invoke() {
                return p.q(function12, this);
            }
        });
    }

    public static final Socket g() {
        return new Socket();
    }

    public static final g h(Socket socket) throws IOException {
        Intrinsics.j(socket, "it");
        InputStream inputStream = socket.getInputStream();
        Intrinsics.i(inputStream, "getInputStream(...)");
        return z.d(z.k(inputStream));
    }

    public static final f i(Socket socket) throws IOException {
        Intrinsics.j(socket, "it");
        OutputStream outputStream = socket.getOutputStream();
        Intrinsics.i(outputStream, "getOutputStream(...)");
        return z.c(z.g(outputStream));
    }

    public static final f q(Function1 function1, p pVar) {
        return (f) function1.invoke(pVar.m());
    }

    public static final Socket r(Function0 function0) {
        return (Socket) function0.invoke();
    }

    public static final g s(Function1 function1, p pVar) {
        return (g) function1.invoke(pVar.m());
    }

    public final void j(String hostname, int port, long timeout) throws IOException {
        Intrinsics.j(hostname, "hostname");
        m().connect(new InetSocketAddress(hostname, port), Duration.R(timeout, DurationUnit.MILLISECONDS));
    }

    public final void k() {
        try {
            l().close();
        } catch (Exception unused) {
        }
        try {
            n().close();
        } catch (Exception unused2) {
        }
        try {
            m().close();
        } catch (Exception unused3) {
        }
    }

    public final f l() {
        return (f) this.sink.getValue();
    }

    public final Socket m() {
        return (Socket) this.socket.getValue();
    }

    public final g n() {
        return (g) this.source.getValue();
    }

    public final boolean o() {
        return m().isConnected() && !m().isClosed();
    }

    public final byte[] p(long byteCount) {
        return n().d3(byteCount);
    }

    public final void t(Function1<? super Socket, Boolean> verifier) {
        Intrinsics.j(verifier, "verifier");
        if (((Boolean) verifier.invoke(m())).booleanValue()) {
            return;
        }
        k();
        throw new LocoException();
    }

    public final f u(byte[] source) {
        Intrinsics.j(source, "source");
        return l().write(source);
    }

    public /* synthetic */ p(Function0 function0, Function1 function1, Function1 function12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function0() { // from class: fq.j
            public final Object invoke() {
                return p.g();
            }
        } : function0, (i & 2) != 0 ? new Function1() { // from class: fq.k
            public final Object invoke(Object obj) {
                return p.h((Socket) obj);
            }
        } : function1, (i & 4) != 0 ? new Function1() { // from class: fq.l
            public final Object invoke(Object obj) {
                return p.i((Socket) obj);
            }
        } : function12);
    }
}
