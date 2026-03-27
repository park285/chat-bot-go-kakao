package com.kakao.talk.database;

import android.content.Context;
import android.database.Cursor;
import as.A0;
import as.AbstractC1643j0;
import as.AbstractC1647l0;
import as.AbstractC1686n0;
import as.AbstractC1700y;
import as.B;
import as.E;
import as.E0;
import as.G;
import as.InterfaceC1624a;
import as.InterfaceC1631d0;
import as.InterfaceC1632e;
import as.InterfaceC1635f0;
import as.InterfaceC1639h0;
import as.InterfaceC1693r0;
import as.J;
import as.O;
import as.T;
import as.V;
import as.X;
import as.t0;
import as.x0;
import com.kakao.talk.application.App;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qs.d;
import ry0.InterfaceC2555p;
import ry0.q2;
import s5.r;
import s5.s;
import t5.b;
import z5.g;

/* JADX INFO: compiled from: SecondaryDatabase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 U2\u00020\u0001:\u0001VB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H&¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H&¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H&¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H&¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H&¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H&¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H&¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H&¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H&¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H&¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020@H&¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH&¢\u0006\u0004\bD\u0010EJ\u000f\u0010G\u001a\u00020FH&¢\u0006\u0004\bG\u0010HJ\u000f\u0010J\u001a\u00020IH&¢\u0006\u0004\bJ\u0010KJ\u000f\u0010M\u001a\u00020LH&¢\u0006\u0004\bM\u0010NJ\u000f\u0010P\u001a\u00020OH&¢\u0006\u0004\bP\u0010QJ\u000f\u0010S\u001a\u00020RH&¢\u0006\u0004\bS\u0010T¨\u0006W"}, d2 = {"Lcom/kakao/talk/database/SecondaryDatabase;", "Ls5/s;", "<init>", "()V", "Las/E0;", "m0", "()Las/E0;", "Las/n0;", "i0", "()Las/n0;", "Las/A0;", "l0", "()Las/A0;", "Las/J;", "V", "()Las/J;", "Las/B;", "S", "()Las/B;", "Las/y;", "R", "()Las/y;", "Las/t0;", "W", "()Las/t0;", "Las/E;", "T", "()Las/E;", "Las/G;", "U", "()Las/G;", "Las/X;", "a0", "()Las/X;", "Las/T;", "Y", "()Las/T;", "Las/d0;", "b0", "()Las/d0;", "Las/h0;", "d0", "()Las/h0;", "Las/f0;", "c0", "()Las/f0;", "Las/j0;", "e0", "()Las/j0;", "Las/e;", "P", "()Las/e;", "Ljs/b;", "Q", "()Ljs/b;", "Las/a;", "O", "()Las/a;", "Las/V;", "Z", "()Las/V;", "Lqs/d;", "h0", "()Lqs/d;", "Lqs/b;", "g0", "()Lqs/b;", "Las/r0;", "j0", "()Las/r0;", "Lks/b;", "n0", "()Lks/b;", "Las/l0;", "f0", "()Las/l0;", "Las/x0;", "k0", "()Las/x0;", "Las/O;", "X", "()Las/O;", "Lgs/p;", "o0", "()Lgs/p;", "o", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SecondaryDatabase extends s {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static volatile SecondaryDatabase p;

    /* JADX INFO: renamed from: com.kakao.talk.database.SecondaryDatabase$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SecondaryDatabase.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/kakao/talk/database/SecondaryDatabase$a;", "", "<init>", "()V", "Lcom/kakao/talk/database/SecondaryDatabase;", "c", "()Lcom/kakao/talk/database/SecondaryDatabase;", "", "b", "Landroid/content/Context;", "context", "a", "(Landroid/content/Context;)Lcom/kakao/talk/database/SecondaryDatabase;", "", "DATABASE_NAME", "Ljava/lang/String;", "", "DATABASE_VERSION", "I", "instance", "Lcom/kakao/talk/database/SecondaryDatabase;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {

        /* JADX INFO: renamed from: com.kakao.talk.database.SecondaryDatabase$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SecondaryDatabase.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/database/SecondaryDatabase$a$a", "Ls5/s$b;", "Lz5/g;", "db", "", "c", "(Lz5/g;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0301a extends s.b {
            public void c(g db) {
                Intrinsics.j(db, "db");
                Cursor cursorX3 = db.X3("PRAGMA secure_delete=true");
                if (cursorX3 != null) {
                    cursorX3.close();
                }
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SecondaryDatabase a(Context context) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.i(applicationContext, "getApplicationContext(...)");
            s.a aVarA = r.a(applicationContext, SecondaryDatabase.class, "KakaoTalk2.db").a(new C0301a());
            q2 q2Var = q2.a;
            Context applicationContext2 = context.getApplicationContext();
            Intrinsics.i(applicationContext2, "getApplicationContext(...)");
            b[] bVarArrC1 = q2Var.C1(applicationContext2, "KakaoTalk.db");
            return (SecondaryDatabase) aVarA.b((b[]) Arrays.copyOf(bVarArrC1, bVarArrC1.length)).c().g(s.d.WRITE_AHEAD_LOGGING).d();
        }

        public final void b() {
            SecondaryDatabase secondaryDatabase;
            synchronized (this) {
                try {
                    SecondaryDatabase secondaryDatabase2 = SecondaryDatabase.p;
                    if (secondaryDatabase2 != null && secondaryDatabase2.D() && (secondaryDatabase = SecondaryDatabase.p) != null) {
                        secondaryDatabase.i();
                    }
                    SecondaryDatabase.p = null;
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @JvmStatic
        public final SecondaryDatabase c() {
            SecondaryDatabase secondaryDatabaseA;
            SecondaryDatabase secondaryDatabase = SecondaryDatabase.p;
            if (secondaryDatabase != null) {
                return secondaryDatabase;
            }
            synchronized (this) {
                secondaryDatabaseA = SecondaryDatabase.p;
                if (secondaryDatabaseA == null) {
                    secondaryDatabaseA = SecondaryDatabase.INSTANCE.a(App.I.a());
                    SecondaryDatabase.p = secondaryDatabaseA;
                }
            }
            return secondaryDatabaseA;
        }

        public Companion() {
        }
    }

    public abstract InterfaceC1624a O();

    public abstract InterfaceC1632e P();

    public abstract js.b Q();

    public abstract AbstractC1700y R();

    public abstract B S();

    public abstract E T();

    public abstract G U();

    public abstract J V();

    public abstract t0 W();

    public abstract O X();

    public abstract T Y();

    public abstract V Z();

    public abstract X a0();

    public abstract InterfaceC1631d0 b0();

    public abstract InterfaceC1635f0 c0();

    public abstract InterfaceC1639h0 d0();

    public abstract AbstractC1643j0 e0();

    public abstract AbstractC1647l0 f0();

    public abstract qs.b g0();

    public abstract d h0();

    public abstract AbstractC1686n0 i0();

    public abstract InterfaceC1693r0 j0();

    public abstract x0 k0();

    public abstract A0 l0();

    public abstract E0 m0();

    public abstract ks.b n0();

    public abstract InterfaceC2555p o0();
}
