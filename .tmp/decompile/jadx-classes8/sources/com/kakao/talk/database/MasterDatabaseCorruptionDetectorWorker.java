package com.kakao.talk.database;

import V5.F;
import V5.O;
import V5.d;
import V5.h;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MasterDatabaseCorruptionDetectorWorker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/kakao/talk/database/MasterDatabaseCorruptionDetectorWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MasterDatabaseCorruptionDetectorWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MasterDatabaseCorruptionDetectorWorker.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\f\u0010\u000bJ\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\r\u0010\u000bJ\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/kakao/talk/database/MasterDatabaseCorruptionDetectorWorker$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "h", "(Landroid/content/Context;)V", "appContext", "c", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "d", "Landroid/database/sqlite/SQLiteDatabase;", "", "g", "(Landroid/database/sqlite/SQLiteDatabase;)Z", "f", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {

        /* JADX INFO: renamed from: com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MasterDatabaseCorruptionDetectorWorker.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$Companion", f = "MasterDatabaseCorruptionDetectorWorker.kt", l = {62, 63}, m = "checkDatabaseCorruption")
        public static final class C0296a extends ContinuationImpl {
            public Object C;
            public Object D;
            public /* synthetic */ Object E;
            public int G;

            public C0296a(Continuation<? super C0296a> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.E = obj;
                this.G |= Integer.MIN_VALUE;
                return Companion.this.c(null, this);
            }
        }

        /* JADX INFO: renamed from: com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$a$b */
        /* JADX INFO: compiled from: MasterDatabaseCorruptionDetectorWorker.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$Companion", f = "MasterDatabaseCorruptionDetectorWorker.kt", l = {75}, m = "checkDatabaseCorruptionByQuickCheck")
        public static final class b extends ContinuationImpl {
            public Object C;
            public Object D;
            public /* synthetic */ Object E;
            public int G;

            public b(Continuation<? super b> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.E = obj;
                this.G |= Integer.MIN_VALUE;
                return Companion.this.d(null, this);
            }
        }

        /* JADX INFO: renamed from: com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$a$c */
        /* JADX INFO: compiled from: MasterDatabaseCorruptionDetectorWorker.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$Companion", f = "MasterDatabaseCorruptionDetectorWorker.kt", l = {83, 85, 85, 89, 93}, m = "checkDatabaseCorruptionBySize")
        public static final class c extends ContinuationImpl {
            public Object C;
            public Object D;
            public long E;
            public long F;
            public /* synthetic */ Object G;
            public int I;

            public c(Continuation<? super c> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.G = obj;
                this.I |= Integer.MIN_VALUE;
                return Companion.this.e(null, this);
            }
        }

        /* JADX INFO: renamed from: com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$a$d */
        /* JADX INFO: compiled from: MasterDatabaseCorruptionDetectorWorker.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$Companion", f = "MasterDatabaseCorruptionDetectorWorker.kt", l = {107}, m = "markMasterDbCorrupted")
        public static final class d extends ContinuationImpl {
            public Object C;
            public /* synthetic */ Object D;
            public int F;

            public d(Continuation<? super d> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.D = obj;
                this.F |= Integer.MIN_VALUE;
                return Companion.this.f(null, this);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
        
            if (r5.e(r6, r0) == r1) goto L21;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object c(android.content.Context r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker.Companion.C0296a
                if (r0 == 0) goto L13
                r0 = r7
                com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$a$a r0 = (com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker.Companion.C0296a) r0
                int r1 = r0.G
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.G = r1
                goto L18
            L13:
                com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$a$a r0 = new com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$a$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.E
                java.lang.Object r1 = rx0.a.f()
                int r2 = r0.G
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L41
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                kotlin.ResultKt.b(r7)
                goto L5f
            L2c:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L34:
                java.lang.Object r5 = r0.D
                r6 = r5
                android.content.Context r6 = (android.content.Context) r6
                java.lang.Object r5 = r0.C
                com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$a r5 = (com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker.Companion) r5
                kotlin.ResultKt.b(r7)
                goto L51
            L41:
                kotlin.ResultKt.b(r7)
                r0.C = r5
                r0.D = r6
                r0.G = r4
                java.lang.Object r7 = r5.d(r6, r0)
                if (r7 != r1) goto L51
                goto L5e
            L51:
                r7 = 0
                r0.C = r7
                r0.D = r7
                r0.G = r3
                java.lang.Object r5 = r5.e(r6, r0)
                if (r5 != r1) goto L5f
            L5e:
                return r1
            L5f:
                kotlin.Unit r5 = kotlin.Unit.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker.Companion.c(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object d(android.content.Context r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker.Companion.b
                if (r0 == 0) goto L13
                r0 = r8
                com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$a$b r0 = (com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker.Companion.b) r0
                int r1 = r0.G
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.G = r1
                goto L18
            L13:
                com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$a$b r0 = new com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$a$b
                r0.<init>(r8)
            L18:
                java.lang.Object r6 = r0.E
                java.lang.Object r8 = rx0.a.f()
                int r1 = r0.G
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L3c
                if (r1 != r2) goto L34
                java.lang.Object r7 = r0.D
                java.io.Closeable r7 = (java.io.Closeable) r7
                java.lang.Object r8 = r0.C
                java.io.File r8 = (java.io.File) r8
                kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L32
                goto L67
            L32:
                r6 = move-exception
                goto L94
            L34:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L3c:
                kotlin.ResultKt.b(r6)
                java.lang.String r6 = "KakaoTalk.db"
                java.io.File r6 = r7.getDatabasePath(r6)
                java.lang.String r1 = r6.getAbsolutePath()
                android.database.sqlite.SQLiteDatabase r1 = android.database.sqlite.SQLiteDatabase.openDatabase(r1, r3, r2)
                com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$a r4 = com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker.INSTANCE     // Catch: java.lang.Throwable -> L88
                kotlin.jvm.internal.Intrinsics.g(r1)     // Catch: java.lang.Throwable -> L88
                boolean r5 = r4.g(r1)     // Catch: java.lang.Throwable -> L88
                if (r5 == 0) goto L8b
                r0.C = r6     // Catch: java.lang.Throwable -> L88
                r0.D = r1     // Catch: java.lang.Throwable -> L88
                r0.G = r2     // Catch: java.lang.Throwable -> L88
                java.lang.Object r7 = r4.f(r7, r0)     // Catch: java.lang.Throwable -> L88
                if (r7 != r8) goto L65
                return r8
            L65:
                r8 = r6
                r7 = r1
            L67:
                Zq.c r6 = ry0.C1560c.a     // Catch: java.lang.Throwable -> L32
                com.kakao.talk.log.noncrash.MasterDatabaseCorruptionNonCrashException r0 = new com.kakao.talk.log.noncrash.MasterDatabaseCorruptionNonCrashException     // Catch: java.lang.Throwable -> L32
                long r1 = r8.length()     // Catch: java.lang.Throwable -> L32
                java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L32
                r8.<init>()     // Catch: java.lang.Throwable -> L32
                java.lang.String r4 = "Master DB Corrupted By Quick Check: "
                r8.append(r4)     // Catch: java.lang.Throwable -> L32
                r8.append(r1)     // Catch: java.lang.Throwable -> L32
                java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L32
                r0.<init>(r8)     // Catch: java.lang.Throwable -> L32
                r8 = 2
                ry0.InterfaceC1569i.a.a(r6, r0, r3, r8, r3)     // Catch: java.lang.Throwable -> L32
                goto L8c
            L88:
                r6 = move-exception
                r7 = r1
                goto L94
            L8b:
                r7 = r1
            L8c:
                kotlin.Unit r6 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L32
                kotlin.io.CloseableKt.a(r7, r3)
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            L94:
                throw r6     // Catch: java.lang.Throwable -> L95
            L95:
                r8 = move-exception
                kotlin.io.CloseableKt.a(r7, r6)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker.Companion.d(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x00fd, code lost:
        
            if (((java.lang.Boolean) r2).booleanValue() == false) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x015b, code lost:
        
            if (r0.set(r1, r3) == r4) goto L50;
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00d2  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0100  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object e(android.content.Context r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
            /*
                Method dump skipped, instruction units count: 353
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker.Companion.e(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object f(android.content.Context r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker.Companion.d
                if (r0 == 0) goto L13
                r0 = r6
                com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$a$d r0 = (com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker.Companion.d) r0
                int r1 = r0.F
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.F = r1
                goto L18
            L13:
                com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$a$d r0 = new com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$a$d
                r0.<init>(r6)
            L18:
                java.lang.Object r4 = r0.D
                java.lang.Object r6 = rx0.a.f()
                int r1 = r0.F
                r2 = 1
                if (r1 == 0) goto L35
                if (r1 != r2) goto L2d
                java.lang.Object r5 = r0.C
                android.content.Context r5 = (android.content.Context) r5
                kotlin.ResultKt.b(r4)
                goto L51
            L2d:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L35:
                kotlin.ResultKt.b(r4)
                Xq.y2 r4 = Xq.y2.C
                Xq.l1 r4 = r4.z()
                Z40.a r4 = r4.y0()
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.a(r2)
                r0.C = r5
                r0.F = r2
                java.lang.Object r4 = r4.set(r1, r0)
                if (r4 != r6) goto L51
                return r6
            L51:
                com.kakao.talk.database.MasterDatabaseCorruptionResetWorker$a r4 = com.kakao.talk.database.MasterDatabaseCorruptionResetWorker.INSTANCE
                r6 = 2
                r0 = 0
                r1 = 0
                com.kakao.talk.database.MasterDatabaseCorruptionResetWorker.Companion.e(r4, r5, r1, r6, r0)
                kotlin.Unit r4 = kotlin.Unit.a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker.Companion.f(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final boolean g(SQLiteDatabase sQLiteDatabase) {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA quick_check", null);
            try {
                if (cursorRawQuery.moveToFirst()) {
                    boolean z = !Intrinsics.e(cursorRawQuery.getString(0), "ok");
                    CloseableKt.a(cursorRawQuery, (Throwable) null);
                    return z;
                }
                Unit unit = Unit.a;
                CloseableKt.a(cursorRawQuery, (Throwable) null);
                return false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.a(cursorRawQuery, th);
                    throw th2;
                }
            }
        }

        public final void h(Context context) {
            Intrinsics.j(context, "context");
            O.a.a(context).j("MasterDatabaseCorruptionDetector", h.KEEP, new F.a(MasterDatabaseCorruptionDetectorWorker.class, 1L, TimeUnit.DAYS).k(new d.a().e(true).a()).b());
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: MasterDatabaseCorruptionDetectorWorker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker", f = "MasterDatabaseCorruptionDetectorWorker.kt", l = {34}, m = "doWork")
    public static final class b extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return MasterDatabaseCorruptionDetectorWorker.this.doWork(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MasterDatabaseCorruptionDetectorWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.j(context, "appContext");
        Intrinsics.j(workerParameters, "params");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doWork(kotlin.coroutines.Continuation<? super androidx.work.c.a> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker.b
            if (r0 == 0) goto L13
            r0 = r5
            com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$b r0 = (com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker.b) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$b r0 = new com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$b
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r5)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L58
            goto L48
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r5)
            com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker$a r5 = com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker.INSTANCE     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L58
            android.content.Context r4 = r4.getApplicationContext()     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L58
            java.lang.String r2 = "getApplicationContext(...)"
            kotlin.jvm.internal.Intrinsics.i(r4, r2)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L58
            r0.E = r3     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L58
            java.lang.Object r4 = r5.c(r4, r0)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L58
            if (r4 != r1) goto L48
            return r1
        L48:
            androidx.work.c$a r4 = androidx.work.c.a.e()     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L58
            kotlin.jvm.internal.Intrinsics.g(r4)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L58
            return r4
        L50:
            androidx.work.c$a r4 = androidx.work.c.a.a()
            kotlin.jvm.internal.Intrinsics.g(r4)
            goto L5f
        L58:
            androidx.work.c$a r4 = androidx.work.c.a.d()
            kotlin.jvm.internal.Intrinsics.g(r4)
        L5f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.database.MasterDatabaseCorruptionDetectorWorker.doWork(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
