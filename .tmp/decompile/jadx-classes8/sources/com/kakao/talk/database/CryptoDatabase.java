package com.kakao.talk.database;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import as.InterfaceC1687o;
import com.kakao.talk.application.App;
import com.kakao.talk.core.exception.NonCrashLogException;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory;
import ry0.C1549x;
import ry0.C1560c;
import ry0.InterfaceC1569i;
import s5.r;
import s5.s;
import t5.b;
import yM.t;

/* JADX INFO: compiled from: CryptoDatabase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/kakao/talk/database/CryptoDatabase;", "Ls5/s;", "<init>", "()V", "Las/o;", "O", "()Las/o;", "o", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class CryptoDatabase extends s {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static volatile CryptoDatabase p;

    /* JADX INFO: renamed from: com.kakao.talk.database.CryptoDatabase$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CryptoDatabase.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0003R\u0014\u0010\u0015\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00178\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/kakao/talk/database/CryptoDatabase$a;", "", "<init>", "()V", "Lcom/kakao/talk/database/CryptoDatabase;", "e", "()Lcom/kakao/talk/database/CryptoDatabase;", "Landroid/content/Context;", "context", "a", "(Landroid/content/Context;)Lcom/kakao/talk/database/CryptoDatabase;", "", "c", "(Landroid/content/Context;)Z", "", "d", "()[B", "f", "", "b", "", "DATABASE_VERSION", "I", "", "DATABASE_NAME", "Ljava/lang/String;", "PASSPHRASE_ALIAS", "sInstance", "Lcom/kakao/talk/database/CryptoDatabase;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CryptoDatabase a(Context context) {
            Intrinsics.j(context, "context");
            Context applicationContext = context.getApplicationContext();
            Intrinsics.i(applicationContext, "getApplicationContext(...)");
            s.a aVarF = r.a(applicationContext, CryptoDatabase.class, "crypto_database").f(new SupportOpenHelperFactory(d()));
            b[] bVarArrA = C1549x.a.a();
            return (CryptoDatabase) aVarF.b((b[]) Arrays.copyOf(bVarArrA, bVarArrA.length)).g(s.d.WRITE_AHEAD_LOGGING).d();
        }

        public final void b() {
            Object objB;
            try {
                Result.Companion companion = Result.D;
                long length = App.I.a().getDatabasePath("crypto_database").length();
                long prefChatLogSearchDaoSize = t.E().getPrefChatLogSearchDaoSize();
                if (prefChatLogSearchDaoSize != -1 && length < prefChatLogSearchDaoSize * 0.1d) {
                    InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException("[FINDER] DB Invalid Length : " + length + " prev : " + prefChatLogSearchDaoSize), null, 2, null);
                }
                t.E().setPrefChatLogSearchDaoSize(length);
                objB = Result.b(Unit.a);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            Result.e(objB);
        }

        public final boolean c(Context context) {
            Unit unit;
            Intrinsics.j(context, "context");
            try {
                Result.Companion companion = Result.D;
                CryptoDatabase cryptoDatabase = CryptoDatabase.p;
                if (cryptoDatabase != null) {
                    cryptoDatabase.i();
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                Result.b(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                Result.b(ResultKt.a(th));
            }
            boolean zDeleteDatabase = context.deleteDatabase("crypto_database");
            CryptoDatabase.p = a(context);
            return zDeleteDatabase;
        }

        public final byte[] d() throws NoSuchAlgorithmException, IOException, InvalidKeyException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (!keyStore.containsAlias("crypto_db_passphrase_key")) {
                KeyGenerator keyGenerator = KeyGenerator.getInstance("HmacSHA256", "AndroidKeyStore");
                keyGenerator.init(new KeyGenParameterSpec.Builder("crypto_db_passphrase_key", 4).build());
                keyGenerator.generateKey();
            }
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(keyStore.getKey("crypto_db_passphrase_key", null));
            byte[] bytes = "crypto_database".getBytes(Charsets.b);
            Intrinsics.i(bytes, "getBytes(...)");
            byte[] bArrDoFinal = mac.doFinal(bytes);
            Intrinsics.i(bArrDoFinal, "doFinal(...)");
            return bArrDoFinal;
        }

        @JvmStatic
        public final CryptoDatabase e() {
            CryptoDatabase cryptoDatabase;
            CryptoDatabase cryptoDatabase2 = CryptoDatabase.p;
            if (cryptoDatabase2 != null) {
                return cryptoDatabase2;
            }
            synchronized (CryptoDatabase.class) {
                cryptoDatabase = CryptoDatabase.p;
                if (cryptoDatabase == null) {
                    Companion companion = CryptoDatabase.INSTANCE;
                    try {
                        try {
                            try {
                                CryptoDatabase.p = companion.a(App.I.a());
                            } catch (Exception e) {
                                InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException("[FINDER] chatLogSearchDao DB Exception", e), null, 2, null);
                            }
                        } catch (KeyStoreException e2) {
                            CryptoDatabase.p = companion.f(App.I.a());
                            InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException("[FINDER] chatLogSearchDao DB KeyStoreException ", e2), null, 2, null);
                        }
                        cryptoDatabase = CryptoDatabase.p;
                    } finally {
                        companion.b();
                    }
                }
            }
            return cryptoDatabase;
        }

        public final CryptoDatabase f(Context context) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (keyStore.containsAlias("crypto_db_passphrase_key")) {
                keyStore.deleteEntry("crypto_db_passphrase_key");
            }
            return a(context);
        }

        public Companion() {
        }
    }

    public abstract InterfaceC1687o O();
}
