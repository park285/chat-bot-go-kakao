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
import kotlin.jvm.internal.SourceDebugExtension;
import nl.a;
import nl.b;
import ry0.C0;
import ry0.C1545w;
import ry0.InterfaceC1459U;
import ry0.N;
import z5.g;

/* JADX INFO: renamed from: Yr.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatThreadTableRestoration.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007JF\u0010\u0010\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0005\u0018\u00010\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"LYr/w;", "LYr/U;", "<init>", "()V", "Lz5/g;", "", "f", "(Lz5/g;)V", "db", "Ljava/io/File;", "backupFile", "", "totalChatThreadCount", "Lkotlin/Function1;", "Lnl/a;", "onRestore", "h", "(Lz5/g;Ljava/io/File;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/database/Cursor;", "cursor", "g", "(Lz5/g;Landroid/database/Cursor;)I", "e", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1545w implements InterfaceC1459U {
    public static final C1545w a = new C1545w();

    /* JADX INFO: renamed from: Yr.w$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ChatThreadTableRestoration.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.database.ChatThreadTableRestoration$recreateTableFromBackup$2", f = "ChatThreadTableRestoration.kt", l = {}, m = "invokeSuspend")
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
            C1545w.a.f(gVar);
            return Unit.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int p(g gVar, Cursor cursor) {
            return C1545w.a.g(gVar, cursor);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit q(g gVar) {
            C1545w.a.e(gVar);
            return Unit.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit s(Function1 function1, int i) {
            if (function1 != null) {
                function1.invoke(new a.b(new b.c(0, i, 1, (DefaultConstructorMarker) null)));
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
            C1545w c1545w = C1545w.a;
            g gVar = this.E;
            File file = this.F;
            Function1<? super g, Unit> function1 = new Function1() { // from class: Yr.r
                public final Object invoke(Object obj2) {
                    return C1545w.M.o((g) obj2);
                }
            };
            Function2<? super g, ? super Cursor, Integer> function2 = new Function2() { // from class: Yr.s
                public final Object invoke(Object obj2, Object obj3) {
                    return Integer.valueOf(C1545w.M.p((g) obj2, (Cursor) obj3));
                }
            };
            Function1<? super g, Unit> function12 = new Function1() { // from class: Yr.t
                public final Object invoke(Object obj2) {
                    return C1545w.M.q((g) obj2);
                }
            };
            Integer num = this.G;
            final Function1<a, Unit> function13 = this.H;
            c1545w.a(gVar, file, "chat_threads", function1, function2, function12, num, new Function1() { // from class: Yr.u
                public final Object invoke(Object obj2) {
                    return C1545w.M.s(function13, ((Integer) obj2).intValue());
                }
            }, new Function0() { // from class: Yr.v
                public final Object invoke() {
                    return C1545w.M.t(m);
                }
            });
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(g gVar) {
        gVar.j2("DROP TABLE IF EXISTS chat_threads");
        gVar.j2("CREATE TABLE IF NOT EXISTS `chat_threads` (\n    `chat_id` INTEGER NOT NULL,\n    `thread_id` INTEGER NOT NULL,\n    `last_chat_log_id` INTEGER NOT NULL,\n    `last_read_log_id` INTEGER NOT NULL,\n    `last_display_log_id` INTEGER NOT NULL,\n    `mentioned_chat_log_id` INTEGER,\n    `new_chat_log_id` INTEGER,\n    `has_mention` INTEGER NOT NULL,\n    `has_new` INTEGER NOT NULL,\n    `is_participating` INTEGER NOT NULL,\n    `count` INTEGER NOT NULL,\n    `alarm_enabled` INTEGER NOT NULL,\n    `v` TEXT,\n    PRIMARY KEY(`chat_id`, `thread_id`)\n)");
    }

    @Override // ry0.InterfaceC1459U
    public void a(g gVar, File file, String str, Function1<? super g, Unit> function1, Function2<? super g, ? super Cursor, Integer> function2, Function1<? super g, Unit> function12, Integer num, Function1<? super Integer, Unit> function13, Function0<Unit> function0) throws FileNotFoundException {
        InterfaceC1459U.a.g(this, gVar, file, str, function1, function2, function12, num, function13, function0);
    }

    public final void e(g gVar) {
        gVar.j2("DROP INDEX IF EXISTS chat_threads_index1");
        gVar.j2("CREATE INDEX IF NOT EXISTS `chat_threads_index1` ON `chat_threads` (`chat_id`, `last_display_log_id`)");
        gVar.j2("DROP INDEX IF EXISTS chat_threads_index2");
        gVar.j2("CREATE INDEX IF NOT EXISTS `chat_threads_index2` ON `chat_threads` (`is_participating`)");
        gVar.j2("DROP INDEX IF EXISTS chat_threads_index3");
        gVar.j2("CREATE INDEX IF NOT EXISTS `chat_threads_index3` ON `chat_threads` (`has_mention`)");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0156 A[LOOP:0: B:50:0x0025->B:43:0x0156, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0155 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int g(z5.g r22, android.database.Cursor r23) {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1545w.g(z5.g, android.database.Cursor):int");
    }

    public final Object h(g gVar, File file, Integer num, Function1<? super a, Unit> function1, Continuation<? super Unit> continuation) {
        Object objF = N.f(new M(gVar, file, num, function1, null), continuation);
        return objF == rx0.a.f() ? objF : Unit.a;
    }
}
