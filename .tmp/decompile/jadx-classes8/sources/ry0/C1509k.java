package ry0;

import android.database.Cursor;
import java.io.File;
import java.io.FileNotFoundException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nl.a;
import nl.b;
import ry0.C0;
import ry0.C1509k;
import ry0.InterfaceC1459U;
import ry0.N;
import z5.g;

/* JADX INFO: renamed from: Yr.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogTableRestoration.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJF\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b\u0018\u00010\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\b*\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\b*\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0013¨\u0006\u0019"}, d2 = {"LYr/k;", "LYr/U;", "<init>", "()V", "Lz5/g;", "db", "Ljava/io/File;", "backupFile", "", "k", "(Lz5/g;Ljava/io/File;)V", "", "totalChatLogCount", "Lkotlin/Function1;", "Lnl/a;", "onRestore", "o", "(Lz5/g;Ljava/io/File;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "(Lz5/g;)V", "Landroid/database/Cursor;", "cursor", "j", "(Lz5/g;Landroid/database/Cursor;)I", "h", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1509k implements InterfaceC1459U {
    public static final C1509k a = new C1509k();

    /* JADX INFO: renamed from: Yr.k$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ChatLogTableRestoration.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.database.ChatLogTableRestoration$recreateTableForThreadFromBackupSuspend$2", f = "ChatLogTableRestoration.kt", l = {}, m = "invokeSuspend")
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

        public static final Unit o(g gVar) {
            C1509k.a.i(gVar);
            return Unit.a;
        }

        public static final int p(g gVar, Cursor cursor) {
            return C1509k.a.j(gVar, cursor);
        }

        public static final Unit q(g gVar) {
            C1509k.a.h(gVar);
            return Unit.a;
        }

        public static final Unit s(Function1 function1, int i) {
            if (function1 != null) {
                function1.invoke(new a.b(new b.a(0, i, 1, (DefaultConstructorMarker) null)));
            }
            return Unit.a;
        }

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
            C1509k c1509k = C1509k.a;
            g gVar = this.E;
            File file = this.F;
            Function1<? super g, Unit> function1 = new Function1() { // from class: Yr.f
                public final Object invoke(Object obj2) {
                    return C1509k.M.o((g) obj2);
                }
            };
            Function2<? super g, ? super Cursor, Integer> function2 = new Function2() { // from class: Yr.g
                public final Object invoke(Object obj2, Object obj3) {
                    return Integer.valueOf(C1509k.M.p((g) obj2, (Cursor) obj3));
                }
            };
            Function1<? super g, Unit> function12 = new Function1() { // from class: Yr.h
                public final Object invoke(Object obj2) {
                    return C1509k.M.q((g) obj2);
                }
            };
            Integer num = this.G;
            final Function1<a, Unit> function13 = this.H;
            c1509k.a(gVar, file, "chat_logs", function1, function2, function12, num, new Function1() { // from class: Yr.i
                public final Object invoke(Object obj2) {
                    return C1509k.M.s(function13, ((Integer) obj2).intValue());
                }
            }, new Function0() { // from class: Yr.j
                public final Object invoke() {
                    return C1509k.M.t(m);
                }
            });
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public static final Unit l(g gVar) {
        Intrinsics.j(gVar, "$this$recreateTableFromBackup");
        a.i(gVar);
        return Unit.a;
    }

    public static final int m(g gVar, Cursor cursor) {
        Intrinsics.j(gVar, "$this$recreateTableFromBackup");
        Intrinsics.j(cursor, "cursor");
        return a.j(gVar, cursor);
    }

    public static final Unit n(g gVar) {
        Intrinsics.j(gVar, "$this$recreateTableFromBackup");
        a.h(gVar);
        return Unit.a;
    }

    @Override // ry0.InterfaceC1459U
    public void a(g gVar, File file, String str, Function1<? super g, Unit> function1, Function2<? super g, ? super Cursor, Integer> function2, Function1<? super g, Unit> function12, Integer num, Function1<? super Integer, Unit> function13, Function0<Unit> function0) throws FileNotFoundException {
        InterfaceC1459U.a.g(this, gVar, file, str, function1, function2, function12, num, function13, function0);
    }

    public final void h(g gVar) {
        gVar.j2("DROP INDEX IF EXISTS chat_logs_index1");
        gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS `chat_logs_index1` ON `chat_logs` (`chat_id`, `id`)");
        gVar.j2("DROP INDEX IF EXISTS chat_logs_index2");
        gVar.j2("CREATE INDEX IF NOT EXISTS `chat_logs_index2` ON `chat_logs` (`chat_id`, `created_at`)");
        gVar.j2("DROP INDEX IF EXISTS chat_logs_index4");
        gVar.j2("CREATE INDEX IF NOT EXISTS `chat_logs_index4` ON `chat_logs` (`chat_id`, `type`)");
        C1481b.a.d(gVar);
    }

    public final void i(g gVar) {
        gVar.j2("DROP TABLE IF EXISTS chat_logs");
        gVar.j2("CREATE TABLE IF NOT EXISTS `chat_logs` (\n    `_id` INTEGER PRIMARY KEY AUTOINCREMENT,\n    `id` INTEGER NOT NULL,\n    `thread_id` INTEGER,\n    `scope` INTEGER,\n    `type` INTEGER,\n    `chat_id` INTEGER NOT NULL,\n    `user_id` INTEGER,\n    `message` TEXT,\n    `attachment` TEXT,\n    `created_at` INTEGER,\n    `deleted_at` INTEGER,\n    `client_message_id` INTEGER,\n    `prev_id` INTEGER,\n    `referer` INTEGER,\n    `supplement` TEXT,\n    `v` TEXT\n)");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0095 A[Catch: all -> 0x008a, TryCatch #3 {all -> 0x008a, blocks: (B:14:0x0075, B:18:0x0086, B:17:0x007e, B:21:0x008f, B:23:0x0095, B:27:0x00a6, B:26:0x009e, B:28:0x00a9, B:32:0x00be, B:36:0x00d2, B:40:0x00e6, B:44:0x00fe, B:48:0x0116, B:52:0x012e, B:56:0x0146, B:60:0x015e, B:59:0x0156, B:55:0x013e, B:51:0x0126, B:47:0x010e, B:43:0x00f6, B:39:0x00e2, B:35:0x00ce, B:31:0x00b6), top: B:100:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b6 A[Catch: all -> 0x008a, TryCatch #3 {all -> 0x008a, blocks: (B:14:0x0075, B:18:0x0086, B:17:0x007e, B:21:0x008f, B:23:0x0095, B:27:0x00a6, B:26:0x009e, B:28:0x00a9, B:32:0x00be, B:36:0x00d2, B:40:0x00e6, B:44:0x00fe, B:48:0x0116, B:52:0x012e, B:56:0x0146, B:60:0x015e, B:59:0x0156, B:55:0x013e, B:51:0x0126, B:47:0x010e, B:43:0x00f6, B:39:0x00e2, B:35:0x00ce, B:31:0x00b6), top: B:100:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce A[Catch: all -> 0x008a, TryCatch #3 {all -> 0x008a, blocks: (B:14:0x0075, B:18:0x0086, B:17:0x007e, B:21:0x008f, B:23:0x0095, B:27:0x00a6, B:26:0x009e, B:28:0x00a9, B:32:0x00be, B:36:0x00d2, B:40:0x00e6, B:44:0x00fe, B:48:0x0116, B:52:0x012e, B:56:0x0146, B:60:0x015e, B:59:0x0156, B:55:0x013e, B:51:0x0126, B:47:0x010e, B:43:0x00f6, B:39:0x00e2, B:35:0x00ce, B:31:0x00b6), top: B:100:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e2 A[Catch: all -> 0x008a, TryCatch #3 {all -> 0x008a, blocks: (B:14:0x0075, B:18:0x0086, B:17:0x007e, B:21:0x008f, B:23:0x0095, B:27:0x00a6, B:26:0x009e, B:28:0x00a9, B:32:0x00be, B:36:0x00d2, B:40:0x00e6, B:44:0x00fe, B:48:0x0116, B:52:0x012e, B:56:0x0146, B:60:0x015e, B:59:0x0156, B:55:0x013e, B:51:0x0126, B:47:0x010e, B:43:0x00f6, B:39:0x00e2, B:35:0x00ce, B:31:0x00b6), top: B:100:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f6 A[Catch: all -> 0x008a, TryCatch #3 {all -> 0x008a, blocks: (B:14:0x0075, B:18:0x0086, B:17:0x007e, B:21:0x008f, B:23:0x0095, B:27:0x00a6, B:26:0x009e, B:28:0x00a9, B:32:0x00be, B:36:0x00d2, B:40:0x00e6, B:44:0x00fe, B:48:0x0116, B:52:0x012e, B:56:0x0146, B:60:0x015e, B:59:0x0156, B:55:0x013e, B:51:0x0126, B:47:0x010e, B:43:0x00f6, B:39:0x00e2, B:35:0x00ce, B:31:0x00b6), top: B:100:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010e A[Catch: all -> 0x008a, TryCatch #3 {all -> 0x008a, blocks: (B:14:0x0075, B:18:0x0086, B:17:0x007e, B:21:0x008f, B:23:0x0095, B:27:0x00a6, B:26:0x009e, B:28:0x00a9, B:32:0x00be, B:36:0x00d2, B:40:0x00e6, B:44:0x00fe, B:48:0x0116, B:52:0x012e, B:56:0x0146, B:60:0x015e, B:59:0x0156, B:55:0x013e, B:51:0x0126, B:47:0x010e, B:43:0x00f6, B:39:0x00e2, B:35:0x00ce, B:31:0x00b6), top: B:100:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0126 A[Catch: all -> 0x008a, TryCatch #3 {all -> 0x008a, blocks: (B:14:0x0075, B:18:0x0086, B:17:0x007e, B:21:0x008f, B:23:0x0095, B:27:0x00a6, B:26:0x009e, B:28:0x00a9, B:32:0x00be, B:36:0x00d2, B:40:0x00e6, B:44:0x00fe, B:48:0x0116, B:52:0x012e, B:56:0x0146, B:60:0x015e, B:59:0x0156, B:55:0x013e, B:51:0x0126, B:47:0x010e, B:43:0x00f6, B:39:0x00e2, B:35:0x00ce, B:31:0x00b6), top: B:100:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013e A[Catch: all -> 0x008a, TryCatch #3 {all -> 0x008a, blocks: (B:14:0x0075, B:18:0x0086, B:17:0x007e, B:21:0x008f, B:23:0x0095, B:27:0x00a6, B:26:0x009e, B:28:0x00a9, B:32:0x00be, B:36:0x00d2, B:40:0x00e6, B:44:0x00fe, B:48:0x0116, B:52:0x012e, B:56:0x0146, B:60:0x015e, B:59:0x0156, B:55:0x013e, B:51:0x0126, B:47:0x010e, B:43:0x00f6, B:39:0x00e2, B:35:0x00ce, B:31:0x00b6), top: B:100:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0156 A[Catch: all -> 0x008a, TryCatch #3 {all -> 0x008a, blocks: (B:14:0x0075, B:18:0x0086, B:17:0x007e, B:21:0x008f, B:23:0x0095, B:27:0x00a6, B:26:0x009e, B:28:0x00a9, B:32:0x00be, B:36:0x00d2, B:40:0x00e6, B:44:0x00fe, B:48:0x0116, B:52:0x012e, B:56:0x0146, B:60:0x015e, B:59:0x0156, B:55:0x013e, B:51:0x0126, B:47:0x010e, B:43:0x00f6, B:39:0x00e2, B:35:0x00ce, B:31:0x00b6), top: B:100:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0170 A[Catch: all -> 0x01b0, TryCatch #0 {all -> 0x01b0, blocks: (B:62:0x0163, B:66:0x0174, B:65:0x0170), top: B:94:0x0163 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0188 A[Catch: all -> 0x01ab, TryCatch #4 {all -> 0x01ab, blocks: (B:68:0x017b, B:72:0x018d, B:71:0x0188), top: B:102:0x017b }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a1 A[Catch: all -> 0x01a9, TryCatch #2 {all -> 0x01a9, blocks: (B:74:0x0197, B:76:0x01a1, B:77:0x01a3), top: B:98:0x0197 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d3 A[LOOP:0: B:104:0x002b->B:93:0x01d3, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int j(z5.g r23, android.database.Cursor r24) {
        /*
            Method dump skipped, instruction units count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1509k.j(z5.g, android.database.Cursor):int");
    }

    public final void k(g db, File backupFile) {
        Intrinsics.j(db, "db");
        InterfaceC1459U.a.h(this, db, backupFile, "chat_logs", new Function1() { // from class: Yr.c
            public final Object invoke(Object obj) {
                return C1509k.l((g) obj);
            }
        }, new Function2() { // from class: Yr.d
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C1509k.m((g) obj, (Cursor) obj2));
            }
        }, new Function1() { // from class: Yr.e
            public final Object invoke(Object obj) {
                return C1509k.n((g) obj);
            }
        }, null, null, null, 224, null);
    }

    public final Object o(g gVar, File file, Integer num, Function1<? super a, Unit> function1, Continuation<? super Unit> continuation) {
        Object objF = N.f(new M(gVar, file, num, function1, null), continuation);
        return objF == rx0.a.f() ? objF : Unit.a;
    }
}
