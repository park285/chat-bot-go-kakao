package Kz0;

import Kz0.f;
import Kz0.g;
import Kz0.z;
import iq.C2824a;
import iq.EnumC2825b;
import iq.h;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LocoSocketFactory.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lfq/i;", "encryptType", "Lkotlin/Function0;", "Ljava/net/Socket;", "socketFactory", "Lfq/p;", "c", "(Lfq/i;Lkotlin/jvm/functions/Function0;)Lfq/p;", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class s {

    /* JADX INFO: compiled from: LocoSocketFactory.kt */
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
    public static final p c(i iVar, Function0<? extends Socket> function0) throws NoWhenBranchMatchedException, NoSuchAlgorithmException {
        Intrinsics.j(iVar, "encryptType");
        Intrinsics.j(function0, "socketFactory");
        int i = a.a[iVar.ordinal()];
        if (i == 1) {
            return new p(function0, null, null, 6, null);
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        final EnumC2825b enumC2825b = EnumC2825b.AES_GCM128;
        final Key keyA = C2824a.a(enumC2825b);
        return new p(function0, new Function1() { // from class: fq.q
            public final Object invoke(Object obj) {
                return s.d(keyA, enumC2825b, (Socket) obj);
            }
        }, new Function1() { // from class: fq.r
            public final Object invoke(Object obj) {
                return s.e(keyA, enumC2825b, (Socket) obj);
            }
        });
    }

    public static final g d(Key key, EnumC2825b enumC2825b, Socket socket) throws IOException {
        Intrinsics.j(socket, "it");
        InputStream inputStream = socket.getInputStream();
        Intrinsics.i(inputStream, "getInputStream(...)");
        return z.d(new h(z.d(z.k(inputStream)), key, enumC2825b));
    }

    public static final f e(Key key, EnumC2825b enumC2825b, Socket socket) throws IOException {
        Intrinsics.j(socket, "it");
        OutputStream outputStream = socket.getOutputStream();
        Intrinsics.i(outputStream, "getOutputStream(...)");
        return z.c(new iq.f(z.c(z.g(outputStream)), key, enumC2825b));
    }
}
