package Kz0;

import java.io.IOException;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SocketFactory.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lfq/i;", "encryptType", "Ljavax/net/ssl/TrustManager;", "trustManager", "", "tcpNoDelay", "Ljava/net/Socket;", "a", "(Lfq/i;Ljavax/net/ssl/TrustManager;Z)Ljava/net/Socket;", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class u {

    /* JADX INFO: compiled from: SocketFactory.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[i.values().length];
            try {
                iArr[i.SSL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i.V2SL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Socket a(i iVar, TrustManager trustManager, boolean z) throws NoWhenBranchMatchedException, NoSuchAlgorithmException, IOException, KeyManagementException {
        Intrinsics.j(iVar, "encryptType");
        int i = a.a[iVar.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            Socket socket = new Socket();
            socket.setSoTimeout(0);
            socket.setTcpNoDelay(z);
            return socket;
        }
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, new TrustManager[]{trustManager}, null);
        Socket socketCreateSocket = sSLContext.getSocketFactory().createSocket();
        SSLSocket sSLSocket = socketCreateSocket instanceof SSLSocket ? (SSLSocket) socketCreateSocket : null;
        if (sSLSocket != null) {
            sSLSocket.setUseClientMode(true);
        }
        socketCreateSocket.setSoTimeout(0);
        socketCreateSocket.setTcpNoDelay(true);
        Intrinsics.g(socketCreateSocket);
        return socketCreateSocket;
    }
}
