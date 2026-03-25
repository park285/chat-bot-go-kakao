package ry0;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.File;
import java.io.FileNotFoundException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import nl.a;
import nl.b;
import ry0.C0;
import ry0.InterfaceC1459U;
import ry0.N;
import ry0.w2;
import z5.g;

/* JADX INFO: compiled from: SecretChatKeyInfoTableRestoration.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJF\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nH\u0086@¢\u0006\u0004\b\u0010\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\f*\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\b*\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\f*\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u0013\u0010\u0018\u001a\u00020\f*\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0012J\u001b\u0010\u0019\u001a\u00020\b*\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u0013\u0010\u001a\u001a\u00020\f*\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0012¨\u0006\u001b"}, d2 = {"LYr/w2;", "LYr/U;", "<init>", "()V", "Lz5/g;", "db", "Ljava/io/File;", "backupFile", "", "totalCount", "Lkotlin/Function1;", "Lnl/a;", "", "onRestore", "n", "(Lz5/g;Ljava/io/File;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "o", "j", "(Lz5/g;)V", "Landroid/database/Cursor;", "cursor", "l", "(Lz5/g;Landroid/database/Cursor;)I", "h", "k", "m", "i", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class w2 implements InterfaceC1459U {
    public static final w2 a = new w2();

    /* JADX INFO: renamed from: Yr.w2$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: SecretChatKeyInfoTableRestoration.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.database.SecretChatKeyInfoTableRestoration$recreatePublicKeyInfoTableFromBackup$2", f = "SecretChatKeyInfoTableRestoration.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ g E;
        public final /* synthetic */ File F;
        public final /* synthetic */ Integer G;
        public final /* synthetic */ Function1<a, Unit> H;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(g gVar, File file, Integer num, Function1<? super a, Unit> function1, Continuation<? super M> continuation) {
            super(2, continuation);
            this.E = gVar;
            this.F = file;
            this.G = num;
            this.H = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit o(g gVar) {
            w2.a.j(gVar);
            return Unit.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int p(g gVar, Cursor cursor) {
            return w2.a.l(gVar, cursor);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit q(g gVar) {
            w2.a.h(gVar);
            return Unit.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit s(Function1 function1, int i) {
            if (function1 != null) {
                function1.invoke(new a.b(new b.d(0, i, 1, (DefaultConstructorMarker) null)));
            }
            return Unit.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit t(ry0.M m) {
            C0.m(m.getCoroutineContext());
            return Unit.a;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            M m = new M(this.E, this.F, this.G, this.H, continuation);
            m.D = obj;
            return m;
        }

        public final Object invokeSuspend(Object obj) throws FileNotFoundException {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            final ry0.M m = (ry0.M) this.D;
            w2 w2Var = w2.a;
            g gVar = this.E;
            File file = this.F;
            Function1<? super g, Unit> function1 = new Function1() { // from class: Yr.r2
                public final Object invoke(Object obj2) {
                    return w2.M.o((g) obj2);
                }
            };
            Function2<? super g, ? super Cursor, Integer> function2 = new Function2() { // from class: Yr.s2
                public final Object invoke(Object obj2, Object obj3) {
                    return Integer.valueOf(w2.M.p((g) obj2, (Cursor) obj3));
                }
            };
            Function1<? super g, Unit> function12 = new Function1() { // from class: Yr.t2
                public final Object invoke(Object obj2) {
                    return w2.M.q((g) obj2);
                }
            };
            Integer num = this.G;
            final Function1<a, Unit> function13 = this.H;
            w2Var.a(gVar, file, "public_key_info", function1, function2, function12, num, new Function1() { // from class: Yr.u2
                public final Object invoke(Object obj2) {
                    return w2.M.s(function13, ((Integer) obj2).intValue());
                }
            }, new Function0() { // from class: Yr.v2
                public final Object invoke() {
                    return w2.M.t(m);
                }
            });
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Yr.w2$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: SecretChatKeyInfoTableRestoration.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.database.SecretChatKeyInfoTableRestoration$recreateSecretKeyInfoTableFromBackup$2", f = "SecretChatKeyInfoTableRestoration.kt", l = {}, m = "invokeSuspend")
    public static final class C1548b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ g E;
        public final /* synthetic */ File F;
        public final /* synthetic */ Integer G;
        public final /* synthetic */ Function1<a, Unit> H;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1548b(g gVar, File file, Integer num, Function1<? super a, Unit> function1, Continuation<? super C1548b> continuation) {
            super(2, continuation);
            this.E = gVar;
            this.F = file;
            this.G = num;
            this.H = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit o(g gVar) {
            w2.a.k(gVar);
            return Unit.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int p(g gVar, Cursor cursor) {
            return w2.a.m(gVar, cursor);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit q(g gVar) {
            w2.a.i(gVar);
            return Unit.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit s(Function1 function1, int i) {
            if (function1 != null) {
                function1.invoke(new a.b(new b.e(0, i, 1, (DefaultConstructorMarker) null)));
            }
            return Unit.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit t(ry0.M m) {
            C0.m(m.getCoroutineContext());
            return Unit.a;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C1548b c1548b = new C1548b(this.E, this.F, this.G, this.H, continuation);
            c1548b.D = obj;
            return c1548b;
        }

        public final Object invokeSuspend(Object obj) throws FileNotFoundException {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            final ry0.M m = (ry0.M) this.D;
            w2 w2Var = w2.a;
            g gVar = this.E;
            File file = this.F;
            Function1<? super g, Unit> function1 = new Function1() { // from class: Yr.x2
                public final Object invoke(Object obj2) {
                    return w2.C1548b.o((g) obj2);
                }
            };
            Function2<? super g, ? super Cursor, Integer> function2 = new Function2() { // from class: Yr.y2
                public final Object invoke(Object obj2, Object obj3) {
                    return Integer.valueOf(w2.C1548b.p((g) obj2, (Cursor) obj3));
                }
            };
            Function1<? super g, Unit> function12 = new Function1() { // from class: Yr.z2
                public final Object invoke(Object obj2) {
                    return w2.C1548b.q((g) obj2);
                }
            };
            Integer num = this.G;
            final Function1<a, Unit> function13 = this.H;
            w2Var.a(gVar, file, "secret_key_info", function1, function2, function12, num, new Function1() { // from class: Yr.A2
                public final Object invoke(Object obj2) {
                    return w2.C1548b.s(function13, ((Integer) obj2).intValue());
                }
            }, new Function0() { // from class: Yr.B2
                public final Object invoke() {
                    return w2.C1548b.t(m);
                }
            });
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    @Override // ry0.InterfaceC1459U
    public void a(g gVar, File file, String str, Function1<? super g, Unit> function1, Function2<? super g, ? super Cursor, Integer> function2, Function1<? super g, Unit> function12, Integer num, Function1<? super Integer, Unit> function13, Function0<Unit> function0) throws FileNotFoundException {
        InterfaceC1459U.a.g(this, gVar, file, str, function1, function2, function12, num, function13, function0);
    }

    public final void h(g gVar) {
        gVar.j2("DROP INDEX IF EXISTS public_key_index1");
        gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS `public_key_index1` ON `public_key_info` (`user_id`, `pub_key_token`)");
    }

    public final void i(g gVar) {
        gVar.j2("DROP INDEX IF EXISTS secret_key_index1");
        gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS `secret_key_index1` ON `secret_key_info` (`chat_id`, `secret_key_token`)");
        gVar.j2("DROP INDEX IF EXISTS secret_key_index2");
        gVar.j2("CREATE INDEX IF NOT EXISTS `secret_key_index2` ON `secret_key_info` (`create_at`)");
    }

    public final void j(g gVar) {
        gVar.j2("DROP TABLE IF EXISTS public_key_info");
        gVar.j2("CREATE TABLE IF NOT EXISTS `public_key_info` (\n    `_id` INTEGER PRIMARY KEY AUTOINCREMENT,\n    `user_id` INTEGER NOT NULL,\n    `pub_key_token` INTEGER NOT NULL,\n    `encrypt_key` TEXT,\n    `sign_key` TEXT,\n    `chain_sign` TEXT,\n    `create_at` INTEGER,\n    `pk_set_token` INTEGER NOT NULL\n)");
    }

    public final void k(g gVar) {
        gVar.j2("DROP TABLE IF EXISTS secret_key_info");
        gVar.j2("CREATE TABLE IF NOT EXISTS `secret_key_info` (\n    `_id` INTEGER PRIMARY KEY AUTOINCREMENT,\n    `chat_id` INTEGER NOT NULL,\n    `secret_key_token` INTEGER NOT NULL,\n    `secret_key` TEXT,\n    `create_at` INTEGER\n)");
    }

    public final int l(g gVar, Cursor cursor) {
        int i = 0;
        if (!cursor.moveToFirst()) {
            return 0;
        }
        do {
            try {
                Result.Companion companion = Result.D;
                ContentValues contentValues = new ContentValues();
                contentValues.put("user_id", Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow("user_id"))));
                contentValues.put("pub_key_token", Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow("pub_key_token"))));
                int columnIndexOrThrow = cursor.getColumnIndexOrThrow("encrypt_key");
                Long lValueOf = null;
                contentValues.put("encrypt_key", cursor.isNull(columnIndexOrThrow) ? null : cursor.getString(columnIndexOrThrow));
                int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("sign_key");
                contentValues.put("sign_key", cursor.isNull(columnIndexOrThrow2) ? null : cursor.getString(columnIndexOrThrow2));
                int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("chain_sign");
                contentValues.put("chain_sign", cursor.isNull(columnIndexOrThrow3) ? null : cursor.getString(columnIndexOrThrow3));
                int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("create_at");
                if (!cursor.isNull(columnIndexOrThrow4)) {
                    lValueOf = Long.valueOf(cursor.getLong(columnIndexOrThrow4));
                }
                contentValues.put("create_at", lValueOf);
                contentValues.put("pk_set_token", Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow("pk_set_token"))));
                if (gVar.x1("public_key_info", 5, contentValues) != -1) {
                    i++;
                }
                Result.b(Unit.a);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                Result.b(ResultKt.a(th));
            }
        } while (cursor.moveToNext());
        return i;
    }

    public final int m(g gVar, Cursor cursor) {
        int i = 0;
        if (!cursor.moveToFirst()) {
            return 0;
        }
        do {
            try {
                Result.Companion companion = Result.D;
                ContentValues contentValues = new ContentValues();
                contentValues.put("chat_id", Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow("chat_id"))));
                contentValues.put("secret_key_token", Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow("secret_key_token"))));
                int columnIndexOrThrow = cursor.getColumnIndexOrThrow("secret_key");
                Long lValueOf = null;
                contentValues.put("secret_key", cursor.isNull(columnIndexOrThrow) ? null : cursor.getString(columnIndexOrThrow));
                int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("create_at");
                if (!cursor.isNull(columnIndexOrThrow2)) {
                    lValueOf = Long.valueOf(cursor.getLong(columnIndexOrThrow2));
                }
                contentValues.put("create_at", lValueOf);
                if (gVar.x1("secret_key_info", 5, contentValues) != -1) {
                    i++;
                }
                Result.b(Unit.a);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                Result.b(ResultKt.a(th));
            }
        } while (cursor.moveToNext());
        return i;
    }

    public final Object n(g gVar, File file, Integer num, Function1<? super a, Unit> function1, Continuation<? super Unit> continuation) {
        Object objF = N.f(new M(gVar, file, num, function1, null), continuation);
        return objF == rx0.a.f() ? objF : Unit.a;
    }

    public final Object o(g gVar, File file, Integer num, Function1<? super a, Unit> function1, Continuation<? super Unit> continuation) {
        Object objF = N.f(new C1548b(gVar, file, num, function1, null), continuation);
        return objF == rx0.a.f() ? objF : Unit.a;
    }
}
