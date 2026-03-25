package com.kakao.talk.core.user.data.local;

import Xq.y2;
import android.util.Base64;
import com.kakao.talk.core.exception.NonCrashLogException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.text.Charsets;
import ry0.C1560c;
import ry0.InterfaceC1569i;
import ry0.M;
import uy0.g;
import uy0.i;

/* JADX INFO: compiled from: CryptoUserDatabasePassPhraseProvider.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0019\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/kakao/talk/core/user/data/local/CryptoUserDatabasePassPhraseProvider;", "", "<init>", "()V", "", "g", "()[B", "", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "seed", "d", "(J)[B", "e", "", "a", "[C", "keyValue", "UserPassPhraseProvideNonCrashException", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class CryptoUserDatabasePassPhraseProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final char[] keyValue;

    /* JADX INFO: compiled from: CryptoUserDatabasePassPhraseProvider.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/core/user/data/local/CryptoUserDatabasePassPhraseProvider$UserPassPhraseProvideNonCrashException;", "Lcom/kakao/talk/core/exception/NonCrashLogException;", "message", "", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UserPassPhraseProvideNonCrashException extends NonCrashLogException {
        /* JADX WARN: Multi-variable type inference failed */
        public UserPassPhraseProvideNonCrashException() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public /* synthetic */ UserPassPhraseProvideNonCrashException(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "UserPassPhraseProvideNonCrashException" : str, (i & 2) != 0 ? null : th);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserPassPhraseProvideNonCrashException(String str, Throwable th) {
            super(str, th);
            Intrinsics.j(str, "message");
        }
    }

    /* JADX INFO: compiled from: CryptoUserDatabasePassPhraseProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.CryptoUserDatabasePassPhraseProvider", f = "CryptoUserDatabasePassPhraseProvider.kt", l = {63, 78}, m = "getOrCreateRandomSalt")
    public static final class a extends ContinuationImpl {
        public Object C;
        public long D;
        public /* synthetic */ Object E;
        public int G;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return CryptoUserDatabasePassPhraseProvider.this.f(this);
        }
    }

    /* JADX INFO: compiled from: CryptoUserDatabasePassPhraseProvider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lry0/M;", "", "kotlin.jvm.PlatformType", "<anonymous>", "(Lry0/M;)[B"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.CryptoUserDatabasePassPhraseProvider$getPassPhrase$1", f = "CryptoUserDatabasePassPhraseProvider.kt", l = {36, 40, 50}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class b extends SuspendLambda implements Function2<M, Continuation<? super byte[]>, Object> {
        public Object C;
        public Object D;
        public Object E;
        public int F;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CryptoUserDatabasePassPhraseProvider.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            SecretKeyFactory secretKeyFactory;
            char[] cArr;
            CryptoUserDatabasePassPhraseProvider cryptoUserDatabasePassPhraseProvider;
            Object objF = rx0.a.f();
            int i = this.F;
            int i2 = 1;
            String str = null;
            try {
            } catch (Exception e) {
                InterfaceC1569i.a.a(C1560c.a.j(), new UserPassPhraseProvideNonCrashException(str, e, i2, str), null, 2, null);
                byte[] bArrF = Random.C.f(32);
                Z40.a<String> aVarB1 = y2.C.z().b1();
                String strEncodeToString = Base64.encodeToString(bArrF, 0);
                Intrinsics.i(strEncodeToString, "encodeToString(...)");
                this.C = bArrF;
                this.D = null;
                this.E = null;
                this.F = 3;
                if (aVarB1.set(strEncodeToString, this) != objF) {
                    return bArrF;
                }
            }
            if (i == 0) {
                ResultKt.b(obj);
                g gVarInvoke = y2.C.z().b1().invoke();
                this.F = 1;
                obj = i.G(gVarInvoke, this);
                if (obj == objF) {
                }
                return objF;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    byte[] bArr = (byte[]) this.C;
                    ResultKt.b(obj);
                    return bArr;
                }
                cryptoUserDatabasePassPhraseProvider = (CryptoUserDatabasePassPhraseProvider) this.E;
                cArr = (char[]) this.D;
                secretKeyFactory = (SecretKeyFactory) this.C;
                ResultKt.b(obj);
                return secretKeyFactory.generateSecret(new PBEKeySpec(cArr, cryptoUserDatabasePassPhraseProvider.d(((Number) obj).longValue()), 4096, 256)).getEncoded();
            }
            ResultKt.b(obj);
            if (((String) obj).length() <= 0) {
                obj = null;
            }
            String str2 = (String) obj;
            if (str2 != null) {
                return Base64.decode(str2, 0);
            }
            secretKeyFactory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            cArr = CryptoUserDatabasePassPhraseProvider.this.keyValue;
            cryptoUserDatabasePassPhraseProvider = CryptoUserDatabasePassPhraseProvider.this;
            this.C = secretKeyFactory;
            this.D = cArr;
            this.E = cryptoUserDatabasePassPhraseProvider;
            this.F = 2;
            obj = cryptoUserDatabasePassPhraseProvider.f(this);
            if (obj == objF) {
                return objF;
            }
            return secretKeyFactory.generateSecret(new PBEKeySpec(cArr, cryptoUserDatabasePassPhraseProvider.d(((Number) obj).longValue()), 4096, 256)).getEncoded();
        }

        public final Object invoke(M m, Continuation<? super byte[]> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public CryptoUserDatabasePassPhraseProvider() {
        Integer[] numArr = {4, 15, 81, 123, 77, 5, 23, 99, 2, 111, 10, 31, 54, 29, 109, 97};
        ArrayList arrayList = new ArrayList(16);
        for (int i = 0; i < 16; i++) {
            arrayList.add(Character.valueOf((char) numArr[i].intValue()));
        }
        this.keyValue = CollectionsKt.toCharArray(arrayList);
    }

    public final byte[] d(long seed) throws Exception {
        byte[] bArr = new byte[16];
        bArr[0] = 0;
        bArr[1] = 0;
        bArr[2] = 0;
        bArr[3] = 0;
        bArr[4] = 0;
        bArr[5] = 0;
        bArr[6] = 0;
        bArr[7] = 0;
        bArr[8] = 0;
        bArr[9] = 0;
        bArr[10] = 0;
        bArr[11] = 0;
        bArr[12] = 0;
        bArr[13] = 0;
        bArr[14] = 0;
        bArr[15] = 0;
        byte[] bArrE = e(seed);
        for (int i = 0; i < 16 && bArrE.length > i; i++) {
            bArr[i] = bArrE[i];
        }
        return bArr;
    }

    public final byte[] e(long seed) throws UnsupportedEncodingException {
        byte[] bytes = ("se" + seed + "ed").getBytes(Charsets.b);
        Intrinsics.i(bytes, "getBytes(...)");
        return bytes;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(kotlin.coroutines.Continuation<? super java.lang.Long> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.kakao.talk.core.user.data.local.CryptoUserDatabasePassPhraseProvider.a
            if (r0 == 0) goto L13
            r0 = r10
            com.kakao.talk.core.user.data.local.CryptoUserDatabasePassPhraseProvider$a r0 = (com.kakao.talk.core.user.data.local.CryptoUserDatabasePassPhraseProvider.a) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            com.kakao.talk.core.user.data.local.CryptoUserDatabasePassPhraseProvider$a r0 = new com.kakao.talk.core.user.data.local.CryptoUserDatabasePassPhraseProvider$a
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            long r0 = r0.D
            kotlin.ResultKt.b(r10)
            goto Lb5
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            java.lang.Object r9 = r0.C
            com.kakao.talk.core.user.data.local.CryptoUserDatabasePassPhraseProvider r9 = (com.kakao.talk.core.user.data.local.CryptoUserDatabasePassPhraseProvider) r9
            kotlin.ResultKt.b(r10)
            goto L5b
        L3f:
            kotlin.ResultKt.b(r10)
            Xq.y2 r10 = Xq.y2.C
            Xq.l1 r10 = r10.z()
            Z40.a r10 = r10.a1()
            uy0.g r10 = r10.invoke()
            r0.C = r9
            r0.G = r4
            java.lang.Object r10 = uy0.i.G(r10, r0)
            if (r10 != r1) goto L5b
            goto Lb3
        L5b:
            r9 = r10
            java.lang.Number r9 = (java.lang.Number) r9
            long r5 = r9.longValue()
            r7 = 0
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            r2 = 0
            if (r9 == 0) goto L6a
            goto L6b
        L6a:
            r10 = r2
        L6b:
            java.lang.Long r10 = (java.lang.Long) r10
            if (r10 == 0) goto L74
            long r9 = r10.longValue()
            goto Lb6
        L74:
            java.security.SecureRandom r9 = java.security.SecureRandom.getInstanceStrong()     // Catch: java.security.NoSuchAlgorithmException -> L7d
            long r9 = r9.nextLong()     // Catch: java.security.NoSuchAlgorithmException -> L7d
            goto L95
        L7d:
            r9 = move-exception
            Zq.c r10 = ry0.C1560c.a
            Zq.i r10 = r10.j()
            com.kakao.talk.core.user.data.local.CryptoUserDatabasePassPhraseProvider$UserPassPhraseProvideNonCrashException r5 = new com.kakao.talk.core.user.data.local.CryptoUserDatabasePassPhraseProvider$UserPassPhraseProvideNonCrashException
            r5.<init>(r2, r9, r4, r2)
            ry0.InterfaceC1569i.a.a(r10, r5, r2, r3, r2)
            java.security.SecureRandom r9 = new java.security.SecureRandom
            r9.<init>()
            long r9 = r9.nextLong()
        L95:
            int r5 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r5 == 0) goto L74
            Xq.y2 r4 = Xq.y2.C
            Xq.l1 r4 = r4.z()
            Z40.a r4 = r4.a1()
            java.lang.Long r5 = kotlin.coroutines.jvm.internal.Boxing.e(r9)
            r0.C = r2
            r0.D = r9
            r0.G = r3
            java.lang.Object r0 = r4.set(r5, r0)
            if (r0 != r1) goto Lb4
        Lb3:
            return r1
        Lb4:
            r0 = r9
        Lb5:
            r9 = r0
        Lb6:
            java.lang.Long r9 = kotlin.coroutines.jvm.internal.Boxing.e(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.user.data.local.CryptoUserDatabasePassPhraseProvider.f(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final byte[] g() {
        Object objF = ry0.i.f((CoroutineContext) null, new b(null), 1, (Object) null);
        Intrinsics.g(objF);
        return (byte[]) objF;
    }
}
