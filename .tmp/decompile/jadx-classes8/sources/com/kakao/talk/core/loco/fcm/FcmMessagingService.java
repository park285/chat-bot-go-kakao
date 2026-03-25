package com.kakao.talk.core.loco.fcm;

import Kp.b;
import ar.C1602a;
import ar.C1603b;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.kakao.talk.core.loco.fcm.FcmMessagingService;
import eq.W;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import ry0.C0989d;
import ry0.C1298d;

/* JADX INFO: compiled from: FcmMessagingService.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/kakao/talk/core/loco/fcm/FcmMessagingService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "", "newToken", "", "r", "(Ljava/lang/String;)V", "Lcom/google/firebase/messaging/RemoteMessage;", "remoteMessage", "p", "(Lcom/google/firebase/messaging/RemoteMessage;)V", "plainMessage", "w", "(Ljava/lang/String;)Ljava/lang/String;", "Lar/b;", "J", "Lkotlin/Lazy;", "x", "()Lar/b;", "cipher", "K", "a", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class FcmMessagingService extends FirebaseMessagingService {

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final Lazy cipher = LazyKt__LazyJVMKt.b(new Function0() { // from class: Zp.a
        public final Object invoke() {
            return FcmMessagingService.v();
        }
    });

    /* JADX INFO: renamed from: com.kakao.talk.core.loco.fcm.FcmMessagingService$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FcmMessagingService.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/loco/fcm/FcmMessagingService$a;", "", "<init>", "()V", "", "saltSource", "Lar/b;", "b", "(J)Lar/b;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C1603b b(long saltSource) {
            byte[] bArr = new byte[16];
            if (saltSource == 0) {
                throw new IllegalStateException("Salt source must not be zero.");
            }
            byte[] bytes = String.valueOf(saltSource).getBytes(Charsets.b);
            Intrinsics.i(bytes, "getBytes(...)");
            for (int i = 0; i < 16 && bytes.length > i; i++) {
                bArr[i] = bytes[i];
            }
            return new C1603b(bArr, C1602a.a.e(), 0, 4, null);
        }

        public Companion() {
        }
    }

    public static final C1603b v() {
        return INSTANCE.b(C0989d.a(b.a).getUserId());
    }

    public void p(RemoteMessage remoteMessage) {
        Intrinsics.j(remoteMessage, "remoteMessage");
        C1298d c1298d = C1298d.b;
        String strS1 = remoteMessage.s1();
        String strJ0 = remoteMessage.j0();
        String str = (String) remoteMessage.s0().get("content");
        String strW = str != null ? w(str) : null;
        Map mapS0 = remoteMessage.s0();
        Intrinsics.i(mapS0, "getData(...)");
        c1298d.f0(new W.NewMessage(strS1, strJ0, strW, mapS0));
    }

    public void r(String newToken) {
        Intrinsics.j(newToken, "newToken");
        super.r(newToken);
        C1298d.b.f0(new W.NewToken(newToken));
    }

    public final String w(String plainMessage) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(x().a(plainMessage));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Throwable thE = Result.e(objB);
        if (thE != null) {
            thE.getMessage();
        }
        if (Result.g(objB)) {
            objB = null;
        }
        return (String) objB;
    }

    public final C1603b x() {
        return (C1603b) this.cipher.getValue();
    }
}
