package com.kakao.talk.core.user.data.local;

import Hr.a;
import Hr.b;
import Ir.c;
import Ir.h;
import Ir.j;
import android.content.Context;
import androidx.room.f;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory;
import ry0.C1560c;
import ry0.InterfaceC1569i;
import ry0.M;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;
import s5.r;
import s5.s;

/* JADX INFO: compiled from: CryptoUserDatabase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b'\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u0018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J4\u0010\u0018\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u001c\u0010\u0017\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0014H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/kakao/talk/core/user/data/local/CryptoUserDatabase;", "Ls5/s;", "LHr/b;", "<init>", "()V", "LIr/j;", "R", "()LIr/j;", "LSr/b;", "S", "()LSr/b;", "LIr/a;", "N", "()LIr/a;", "LIr/h;", "Q", "()LIr/h;", "LIr/c;", "O", "()LIr/c;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "a", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "o", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class CryptoUserDatabase extends s implements b {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final CryptoUserDatabasePassPhraseProvider p = new CryptoUserDatabasePassPhraseProvider();

    /* JADX INFO: renamed from: com.kakao.talk.core.user.data.local.CryptoUserDatabase$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CryptoUserDatabase.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ+\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/kakao/talk/core/user/data/local/CryptoUserDatabase$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kakao/talk/core/user/data/local/CryptoUserDatabase;", "a", "(Landroid/content/Context;)Lcom/kakao/talk/core/user/data/local/CryptoUserDatabase;", "", "c", "(Landroid/content/Context;)V", "b", "", "success", "", "firstReason", "recoverFailReason", "d", "(ZLjava/lang/Throwable;Ljava/lang/Throwable;)V", "", "DATABASE_VERSION", "I", "", "DATABASE_NAME", "Ljava/lang/String;", "Lcom/kakao/talk/core/user/data/local/CryptoUserDatabasePassPhraseProvider;", "passPhraseProvider", "Lcom/kakao/talk/core/user/data/local/CryptoUserDatabasePassPhraseProvider;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {

        /* JADX INFO: renamed from: com.kakao.talk.core.user.data.local.CryptoUserDatabase$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CryptoUserDatabase.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.user.data.local.CryptoUserDatabase$Companion$buildDatabase$2$2$1", f = "CryptoUserDatabase.kt", l = {73, 74, 75}, m = "invokeSuspend")
        public static final class C0293a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;

            public C0293a(Continuation<? super C0293a> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0293a(continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
            
                if (r7.set(r1, r6) != r0) goto L21;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = rx0.a.f()
                    int r1 = r6.C
                    r2 = 0
                    r3 = 3
                    r4 = 2
                    r5 = 1
                    if (r1 == 0) goto L26
                    if (r1 == r5) goto L22
                    if (r1 == r4) goto L1e
                    if (r1 != r3) goto L16
                    kotlin.ResultKt.b(r7)
                    goto L6e
                L16:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L1e:
                    kotlin.ResultKt.b(r7)
                    goto L57
                L22:
                    kotlin.ResultKt.b(r7)
                    goto L40
                L26:
                    kotlin.ResultKt.b(r7)
                    Yq.j r7 = Yq.j.C
                    Yq.c r7 = r7.n()
                    Z40.a r7 = r7.c()
                    java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.d(r2)
                    r6.C = r5
                    java.lang.Object r7 = r7.set(r1, r6)
                    if (r7 != r0) goto L40
                    goto L6d
                L40:
                    Yq.j r7 = Yq.j.C
                    Yq.c r7 = r7.n()
                    Z40.a r7 = r7.f()
                    java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.d(r2)
                    r6.C = r4
                    java.lang.Object r7 = r7.set(r1, r6)
                    if (r7 != r0) goto L57
                    goto L6d
                L57:
                    Xq.y2 r7 = Xq.y2.C
                    Xq.p1 r7 = r7.D()
                    Z40.a r7 = r7.N()
                    java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
                    r6.C = r3
                    java.lang.Object r6 = r7.set(r1, r6)
                    if (r6 != r0) goto L6e
                L6d:
                    return r0
                L6e:
                    kotlin.Unit r6 = kotlin.Unit.a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.user.data.local.CryptoUserDatabase.Companion.C0293a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void e(Companion companion, boolean z, Throwable th, Throwable th2, int i, Object obj) {
            if ((i & 4) != 0) {
                th2 = null;
            }
            companion.d(z, th, th2);
        }

        public final CryptoUserDatabase a(Context context) {
            Object objB;
            Object objB2;
            Intrinsics.j(context, "context");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            CryptoUserDatabase cryptoUserDatabaseB = b(context);
            objectRef.C = cryptoUserDatabaseB;
            try {
                Result.Companion companion = Result.D;
                objB = Result.b(cryptoUserDatabaseB.r().getWritableDatabase());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            Throwable thE = Result.e(objB);
            if (thE != null) {
                Companion companion3 = CryptoUserDatabase.INSTANCE;
                try {
                    companion3.c(context);
                    CryptoUserDatabase cryptoUserDatabaseB2 = companion3.b(context);
                    cryptoUserDatabaseB2.r().getWritableDatabase();
                    objectRef.C = cryptoUserDatabaseB2;
                    objB2 = Result.b(Unit.a);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.D;
                    objB2 = Result.b(ResultKt.a(th2));
                }
                if (Result.h(objB2)) {
                    i.d(N.a(d0.b()), (CoroutineContext) null, (O) null, new C0293a(null), 3, (Object) null);
                    e(CryptoUserDatabase.INSTANCE, true, thE, null, 4, null);
                }
                Throwable thE2 = Result.e(objB2);
                if (thE2 != null) {
                    CryptoUserDatabase.INSTANCE.d(false, thE, thE2);
                }
                Result.b(Result.a(objB2));
            }
            return (CryptoUserDatabase) objectRef.C;
        }

        public final CryptoUserDatabase b(Context context) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.i(applicationContext, "getApplicationContext(...)");
            s.a aVarF = r.a(applicationContext, CryptoUserDatabase.class, "crypto_user_database").f(new SupportOpenHelperFactory(CryptoUserDatabase.p.g()));
            t5.b[] bVarArrA = a.a.a();
            return (CryptoUserDatabase) aVarF.b((t5.b[]) Arrays.copyOf(bVarArrA, bVarArrA.length)).c().d();
        }

        public final void c(Context context) {
            Intrinsics.j(context, "context");
            context.deleteDatabase("crypto_user_database");
        }

        public final void d(boolean success, Throwable firstReason, Throwable recoverFailReason) {
            String str;
            if (success) {
                str = "recover get writableDatabase success after " + firstReason;
            } else {
                str = "recover fail by " + recoverFailReason + ", after " + firstReason;
            }
            if (recoverFailReason != null) {
                nx0.b.a(recoverFailReason, firstReason);
                Unit unit = Unit.a;
            }
            InterfaceC1569i.a.a(C1560c.a, new CryptoUserDatabaseNonCrashException(str, null, 2, null), null, 2, null);
        }

        public Companion() {
        }
    }

    public abstract Ir.a N();

    public abstract c O();

    public abstract h Q();

    public abstract j R();

    public abstract Sr.b S();

    @Override // Hr.b
    public <R> Object a(Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super R> continuation) {
        return f.d(this, function1, continuation);
    }
}
