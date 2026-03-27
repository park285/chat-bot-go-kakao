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
import ry0.C1527q;
import ry0.InterfaceC1459U;
import ry0.N;
import z5.g;

/* JADX INFO: renamed from: Yr.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomTableRestoration.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007JF\u0010\u0010\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0005\u0018\u00010\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"LYr/q;", "LYr/U;", "<init>", "()V", "Lz5/g;", "", "f", "(Lz5/g;)V", "db", "Ljava/io/File;", "backupFile", "", "totalChatRoomCount", "Lkotlin/Function1;", "Lnl/a;", "onRestore", "h", "(Lz5/g;Ljava/io/File;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/database/Cursor;", "cursor", "g", "(Lz5/g;Landroid/database/Cursor;)I", "e", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1527q implements InterfaceC1459U {
    public static final C1527q a = new C1527q();

    /* JADX INFO: renamed from: Yr.q$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ChatRoomTableRestoration.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.database.ChatRoomTableRestoration$recreateTableFromBackup$2", f = "ChatRoomTableRestoration.kt", l = {}, m = "invokeSuspend")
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
            C1527q.a.f(gVar);
            return Unit.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int p(g gVar, Cursor cursor) {
            return C1527q.a.g(gVar, cursor);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit q(g gVar) {
            C1527q.a.e(gVar);
            return Unit.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit s(Function1 function1, int i) {
            if (function1 != null) {
                function1.invoke(new a.b(new b.b(0, i, 1, (DefaultConstructorMarker) null)));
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
            C1527q c1527q = C1527q.a;
            g gVar = this.E;
            File file = this.F;
            Function1<? super g, Unit> function1 = new Function1() { // from class: Yr.l
                public final Object invoke(Object obj2) {
                    return C1527q.M.o((g) obj2);
                }
            };
            Function2<? super g, ? super Cursor, Integer> function2 = new Function2() { // from class: Yr.m
                public final Object invoke(Object obj2, Object obj3) {
                    return Integer.valueOf(C1527q.M.p((g) obj2, (Cursor) obj3));
                }
            };
            Function1<? super g, Unit> function12 = new Function1() { // from class: Yr.n
                public final Object invoke(Object obj2) {
                    return C1527q.M.q((g) obj2);
                }
            };
            Integer num = this.G;
            final Function1<a, Unit> function13 = this.H;
            c1527q.a(gVar, file, "chat_rooms", function1, function2, function12, num, new Function1() { // from class: Yr.o
                public final Object invoke(Object obj2) {
                    return C1527q.M.s(function13, ((Integer) obj2).intValue());
                }
            }, new Function0() { // from class: Yr.p
                public final Object invoke() {
                    return C1527q.M.t(m);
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
        gVar.j2("DROP TABLE IF EXISTS chat_rooms");
        gVar.j2("CREATE TABLE IF NOT EXISTS `chat_rooms` (\n    `_id` INTEGER PRIMARY KEY AUTOINCREMENT,\n    `id` INTEGER NOT NULL,\n    `type` TEXT,\n    `members` TEXT,\n    `active_member_ids` TEXT,\n    `last_log_id` INTEGER,\n    `last_message` TEXT,\n    `last_updated_at` INTEGER,\n    `unread_count` INTEGER,\n    `watermarks` TEXT,\n    `temporary_message` TEXT,\n    `v` TEXT,\n    `ext` TEXT,\n    `last_read_log_id` INTEGER,\n    `last_update_seen_id` INTEGER,\n    `active_members_count` INTEGER,\n    `meta` TEXT, `is_hint` INTEGER,\n    `private_meta` TEXT,\n    `last_chat_log_type` INTEGER,\n    `schat_token` INTEGER,\n    `last_skey_token` INTEGER,\n    `last_pk_tokens` TEXT,\n    `link_id` INTEGER,\n    `moim_meta` TEXT,\n    `invite_info` TEXT,\n    `blinded_member_ids` TEXT,\n    `mute_until_at` INTEGER,\n    `last_joined_log_id` INTEGER\n)");
    }

    @Override // ry0.InterfaceC1459U
    public void a(g gVar, File file, String str, Function1<? super g, Unit> function1, Function2<? super g, ? super Cursor, Integer> function2, Function1<? super g, Unit> function12, Integer num, Function1<? super Integer, Unit> function13, Function0<Unit> function0) throws FileNotFoundException {
        InterfaceC1459U.a.g(this, gVar, file, str, function1, function2, function12, num, function13, function0);
    }

    public final void e(g gVar) {
        gVar.j2("DROP INDEX IF EXISTS chat_rooms_index1");
        gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS `chat_rooms_index1` ON `chat_rooms` (`id`)");
        gVar.j2("DROP INDEX IF EXISTS chat_rooms_index2");
        gVar.j2("CREATE INDEX IF NOT EXISTS `chat_rooms_index2` ON `chat_rooms` (`last_updated_at`)");
        gVar.j2("DROP INDEX IF EXISTS chat_rooms_index4");
        gVar.j2("CREATE INDEX IF NOT EXISTS `chat_rooms_index4` ON `chat_rooms` (`unread_count`)");
        gVar.j2("DROP INDEX IF EXISTS chat_rooms_index5");
        gVar.j2("CREATE INDEX IF NOT EXISTS `chat_rooms_index5` ON `chat_rooms` (`link_id`)");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(115:226|6|7|218|8|(1:10)(1:11)|12|(1:14)(1:15)|16|(1:18)(1:19)|20|(1:22)(1:23)|24|(1:26)(1:27)|28|(1:30)(1:31)|32|(1:34)(1:35)|36|(1:38)(1:39)|40|(1:42)(1:43)|44|(1:46)(1:47)|48|(1:50)(1:51)|52|(1:54)(1:55)|56|57|214|58|(1:60)(1:61)|62|63|212|64|(1:66)(1:67)|68|69|216|70|(1:72)(1:73)|74|75|(3:248|76|(1:78)(1:79))|(1:81)(70:82|83|(1:85)|238|87|88|244|89|(1:91)(1:92)|93|94|210|95|(1:97)(1:98)|99|100|228|101|(1:103)(1:104)|105|106|236|107|(1:109)(1:110)|111|112|222|113|(1:115)(1:116)|117|118|232|119|(1:121)(1:122)|123|124|224|125|(1:127)(1:128)|129|130|240|131|(1:133)(1:134)|135|136|230|137|(1:139)(1:140)|141|142|220|143|(1:145)(1:146)|147|148|246|149|(1:152)|151|153|154|242|155|156|(1:158)|234|159|206|(2:250|208)(1:209))|86|238|87|88|244|89|(0)(0)|93|94|210|95|(0)(0)|99|100|228|101|(0)(0)|105|106|236|107|(0)(0)|111|112|222|113|(0)(0)|117|118|232|119|(0)(0)|123|124|224|125|(0)(0)|129|130|240|131|(0)(0)|135|136|230|137|(0)(0)|141|142|220|143|(0)(0)|147|148|246|149|(0)|151|153|154|242|155|156|(0)|234|159|206|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(70:(46:226|6|7|218|8|(1:10)(1:11)|12|(1:14)(1:15)|16|(1:18)(1:19)|20|(1:22)(1:23)|24|(1:26)(1:27)|28|(1:30)(1:31)|32|(1:34)(1:35)|36|(1:38)(1:39)|40|(1:42)(1:43)|44|(1:46)(1:47)|48|(1:50)(1:51)|52|(1:54)(1:55)|56|57|214|58|(1:60)(1:61)|62|63|212|64|(1:66)(1:67)|68|69|216|70|(1:72)(1:73)|74|75|(3:248|76|(1:78)(1:79)))|(1:81)(70:82|83|(1:85)|238|87|88|244|89|(1:91)(1:92)|93|94|210|95|(1:97)(1:98)|99|100|228|101|(1:103)(1:104)|105|106|236|107|(1:109)(1:110)|111|112|222|113|(1:115)(1:116)|117|118|232|119|(1:121)(1:122)|123|124|224|125|(1:127)(1:128)|129|130|240|131|(1:133)(1:134)|135|136|230|137|(1:139)(1:140)|141|142|220|143|(1:145)(1:146)|147|148|246|149|(1:152)|151|153|154|242|155|156|(1:158)|234|159|206|(2:250|208)(1:209))|86|238|87|88|244|89|(0)(0)|93|94|210|95|(0)(0)|99|100|228|101|(0)(0)|105|106|236|107|(0)(0)|111|112|222|113|(0)(0)|117|118|232|119|(0)(0)|123|124|224|125|(0)(0)|129|130|240|131|(0)(0)|135|136|230|137|(0)(0)|141|142|220|143|(0)(0)|147|148|246|149|(0)|151|153|154|242|155|156|(0)|234|159|206|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0337, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x033a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x033e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x033f, code lost:
    
        r25 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0346, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0347, code lost:
    
        r25 = r16;
        r16 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0350, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0351, code lost:
    
        r25 = r16;
        r16 = r17;
        r17 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0359, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x035a, code lost:
    
        r25 = r16;
        r16 = r17;
        r17 = r18;
        r18 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0367, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0368, code lost:
    
        r25 = r16;
        r16 = r17;
        r17 = r18;
        r18 = r19;
        r19 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0374, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0375, code lost:
    
        r25 = r16;
        r16 = r17;
        r17 = r18;
        r18 = r19;
        r19 = r20;
        r20 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0386, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0387, code lost:
    
        r25 = r16;
        r16 = r17;
        r17 = r18;
        r18 = r19;
        r19 = r20;
        r20 = r21;
        r21 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0397, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0398, code lost:
    
        r25 = r16;
        r16 = r17;
        r17 = r18;
        r18 = r19;
        r19 = r20;
        r20 = r21;
        r21 = r22;
        r22 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03ad, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x03ae, code lost:
    
        r25 = r16;
        r16 = r17;
        r17 = r18;
        r18 = r19;
        r19 = r20;
        r20 = r21;
        r21 = r22;
        r22 = r23;
        r23 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x03c2, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x03c3, code lost:
    
        r25 = r16;
        r16 = r17;
        r17 = r18;
        r18 = r19;
        r19 = r20;
        r20 = r21;
        r21 = r22;
        r22 = r23;
        r23 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x03d8, code lost:
    
        r24 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x03dc, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x03dd, code lost:
    
        r26 = r2;
        r4 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x03e4, code lost:
    
        r25 = r16;
        r16 = r17;
        r17 = r18;
        r18 = r19;
        r19 = r20;
        r20 = r21;
        r21 = r22;
        r22 = r23;
        r23 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x03f7, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x03fa, code lost:
    
        r4 = r25;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0240 A[Catch: all -> 0x03ad, TryCatch #9 {all -> 0x03ad, blocks: (B:101:0x0233, B:105:0x0248, B:104:0x0240), top: B:228:0x0233 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x025c A[Catch: all -> 0x0397, TryCatch #13 {all -> 0x0397, blocks: (B:107:0x024f, B:111:0x0264, B:110:0x025c), top: B:236:0x024f }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0278 A[Catch: all -> 0x0386, TryCatch #6 {all -> 0x0386, blocks: (B:113:0x026b, B:117:0x027c, B:116:0x0278), top: B:222:0x026b }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0290 A[Catch: all -> 0x0374, TryCatch #11 {all -> 0x0374, blocks: (B:119:0x0283, B:123:0x0298, B:122:0x0290), top: B:232:0x0283 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02ac A[Catch: all -> 0x0367, TryCatch #7 {all -> 0x0367, blocks: (B:125:0x029f, B:129:0x02b0, B:128:0x02ac), top: B:224:0x029f }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02c4 A[Catch: all -> 0x0359, TryCatch #15 {all -> 0x0359, blocks: (B:131:0x02b7, B:135:0x02c8, B:134:0x02c4), top: B:240:0x02b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02dc A[Catch: all -> 0x0350, TryCatch #10 {all -> 0x0350, blocks: (B:137:0x02cf, B:141:0x02e0, B:140:0x02dc), top: B:230:0x02cf }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02f4 A[Catch: all -> 0x0346, TryCatch #5 {all -> 0x0346, blocks: (B:143:0x02e7, B:147:0x02fc, B:146:0x02f4), top: B:220:0x02e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0310 A[Catch: all -> 0x033e, TryCatch #18 {all -> 0x033e, blocks: (B:149:0x0303, B:153:0x0319, B:152:0x0310), top: B:246:0x0303 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x049e A[LOOP:0: B:226:0x0061->B:209:0x049e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x049d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x020c A[Catch: all -> 0x03dc, TryCatch #17 {all -> 0x03dc, blocks: (B:89:0x01ff, B:93:0x0210, B:92:0x020c), top: B:244:0x01ff }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0224 A[Catch: all -> 0x03c2, TryCatch #0 {all -> 0x03c2, blocks: (B:95:0x0217, B:99:0x022c, B:98:0x0224), top: B:210:0x0217 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int g(z5.g r38, android.database.Cursor r39) {
        /*
            Method dump skipped, instruction units count: 1218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1527q.g(z5.g, android.database.Cursor):int");
    }

    public final Object h(g gVar, File file, Integer num, Function1<? super a, Unit> function1, Continuation<? super Unit> continuation) {
        Object objF = N.f(new M(gVar, file, num, function1, null), continuation);
        return objF == rx0.a.f() ? objF : Unit.a;
    }
}
