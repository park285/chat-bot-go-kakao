package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import cs.CallLogEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: as.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CallLogDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1626b implements InterfaceC1624a {
    public final s5.s a;
    public final s5.j<CallLogEntity> b;
    public final s5.i<CallLogEntity> c;
    public final s5.B d;
    public final s5.B e;

    /* JADX INFO: renamed from: as.b$a */
    /* JADX INFO: compiled from: CallLogDao_Impl.java */
    public class a extends u5.a<CallLogEntity> {
        public a(s5.v vVar, s5.s sVar, String... strArr) {
            super(vVar, sVar, strArr);
        }

        public List<CallLogEntity> o(Cursor cursor) {
            int iD = w5.a.d(cursor, "call_log_id");
            int iD2 = w5.a.d(cursor, "chat_room_id");
            int iD3 = w5.a.d(cursor, "call_nested_count");
            int iD4 = w5.a.d(cursor, "last_call_type");
            int iD5 = w5.a.d(cursor, "is_my_chat_log");
            int iD6 = w5.a.d(cursor, "last_call_time");
            ArrayList arrayList = new ArrayList(cursor.getCount());
            while (cursor.moveToNext()) {
                arrayList.add(new CallLogEntity(cursor.getLong(iD), cursor.getLong(iD2), cursor.getInt(iD3), cursor.getString(iD4), cursor.getInt(iD5) != 0, cursor.getLong(iD6)));
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: as.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallLogDao_Impl.java */
    public class CallableC0208b implements Callable<CallLogEntity> {
        public final /* synthetic */ s5.v C;

        public CallableC0208b(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CallLogEntity call() throws Exception {
            CallLogEntity callLogEntity = null;
            Cursor cursorC = w5.b.c(C1626b.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "call_log_id");
                int iD2 = w5.a.d(cursorC, "chat_room_id");
                int iD3 = w5.a.d(cursorC, "call_nested_count");
                int iD4 = w5.a.d(cursorC, "last_call_type");
                int iD5 = w5.a.d(cursorC, "is_my_chat_log");
                int iD6 = w5.a.d(cursorC, "last_call_time");
                if (cursorC.moveToFirst()) {
                    callLogEntity = new CallLogEntity(cursorC.getLong(iD), cursorC.getLong(iD2), cursorC.getInt(iD3), cursorC.getString(iD4), cursorC.getInt(iD5) != 0, cursorC.getLong(iD6));
                }
                return callLogEntity;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.b$c */
    /* JADX INFO: compiled from: CallLogDao_Impl.java */
    public class c extends s5.j<CallLogEntity> {
        public c(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR IGNORE INTO `call_log` (`call_log_id`,`chat_room_id`,`call_nested_count`,`last_call_type`,`is_my_chat_log`,`last_call_time`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, CallLogEntity callLogEntity) {
            lVar.i1(1, callLogEntity.getCallLogId());
            lVar.i1(2, callLogEntity.getChatRoomId());
            lVar.i1(3, callLogEntity.getCallNestedCount());
            lVar.S0(4, callLogEntity.getLastCallType());
            lVar.i1(5, callLogEntity.getIsMyChatLog() ? 1L : 0L);
            lVar.i1(6, callLogEntity.getLastCallTime());
        }
    }

    /* JADX INFO: renamed from: as.b$d */
    /* JADX INFO: compiled from: CallLogDao_Impl.java */
    public class d extends s5.i<CallLogEntity> {
        public d(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE OR ABORT `call_log` SET `call_log_id` = ?,`chat_room_id` = ?,`call_nested_count` = ?,`last_call_type` = ?,`is_my_chat_log` = ?,`last_call_time` = ? WHERE `call_log_id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, CallLogEntity callLogEntity) {
            lVar.i1(1, callLogEntity.getCallLogId());
            lVar.i1(2, callLogEntity.getChatRoomId());
            lVar.i1(3, callLogEntity.getCallNestedCount());
            lVar.S0(4, callLogEntity.getLastCallType());
            lVar.i1(5, callLogEntity.getIsMyChatLog() ? 1L : 0L);
            lVar.i1(6, callLogEntity.getLastCallTime());
            lVar.i1(7, callLogEntity.getCallLogId());
        }
    }

    /* JADX INFO: renamed from: as.b$e */
    /* JADX INFO: compiled from: CallLogDao_Impl.java */
    public class e extends s5.B {
        public e(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "delete from call_log where call_log_id = ?";
        }
    }

    /* JADX INFO: renamed from: as.b$f */
    /* JADX INFO: compiled from: CallLogDao_Impl.java */
    public class f extends s5.B {
        public f(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "delete from call_log";
        }
    }

    /* JADX INFO: renamed from: as.b$g */
    /* JADX INFO: compiled from: CallLogDao_Impl.java */
    public class g implements Callable<Unit> {
        public final /* synthetic */ CallLogEntity C;

        public g(CallLogEntity callLogEntity) {
            this.C = callLogEntity;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            C1626b.this.a.g();
            try {
                C1626b.this.b.k(this.C);
                C1626b.this.a.K();
                return Unit.a;
            } finally {
                C1626b.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: as.b$h */
    /* JADX INFO: compiled from: CallLogDao_Impl.java */
    public class h implements Callable<Unit> {
        public final /* synthetic */ CallLogEntity C;

        public h(CallLogEntity callLogEntity) {
            this.C = callLogEntity;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            C1626b.this.a.g();
            try {
                C1626b.this.c.j(this.C);
                C1626b.this.a.K();
                return Unit.a;
            } finally {
                C1626b.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: as.b$i */
    /* JADX INFO: compiled from: CallLogDao_Impl.java */
    public class i implements Callable<Unit> {
        public final /* synthetic */ long C;

        public i(long j) {
            this.C = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = C1626b.this.d.b();
            lVarB.i1(1, this.C);
            try {
                C1626b.this.a.g();
                try {
                    lVarB.X();
                    C1626b.this.a.K();
                    return Unit.a;
                } finally {
                    C1626b.this.a.m();
                }
            } finally {
                C1626b.this.d.h(lVarB);
            }
        }
    }

    /* JADX INFO: renamed from: as.b$j */
    /* JADX INFO: compiled from: CallLogDao_Impl.java */
    public class j extends u5.a<CallLogEntity> {
        public j(s5.v vVar, s5.s sVar, String... strArr) {
            super(vVar, sVar, strArr);
        }

        public List<CallLogEntity> o(Cursor cursor) {
            int iD = w5.a.d(cursor, "call_log_id");
            int iD2 = w5.a.d(cursor, "chat_room_id");
            int iD3 = w5.a.d(cursor, "call_nested_count");
            int iD4 = w5.a.d(cursor, "last_call_type");
            int iD5 = w5.a.d(cursor, "is_my_chat_log");
            int iD6 = w5.a.d(cursor, "last_call_time");
            ArrayList arrayList = new ArrayList(cursor.getCount());
            while (cursor.moveToNext()) {
                arrayList.add(new CallLogEntity(cursor.getLong(iD), cursor.getLong(iD2), cursor.getInt(iD3), cursor.getString(iD4), cursor.getInt(iD5) != 0, cursor.getLong(iD6)));
            }
            return arrayList;
        }
    }

    public C1626b(s5.s sVar) {
        this.a = sVar;
        this.b = new c(sVar);
        this.c = new d(sVar);
        this.d = new e(sVar);
        this.e = new f(sVar);
    }

    public static List<Class<?>> m() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.InterfaceC1624a
    public Object a(CallLogEntity callLogEntity, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new h(callLogEntity), continuation);
    }

    @Override // as.InterfaceC1624a
    public Object b(CallLogEntity callLogEntity, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new g(callLogEntity), continuation);
    }

    @Override // as.InterfaceC1624a
    public int c() {
        s5.v vVarE = s5.v.e("select count(*) from call_log", 0);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            return cursorC.moveToFirst() ? cursorC.getInt(0) : 0;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.InterfaceC1624a
    public androidx.paging.p0<Integer, CallLogEntity> d(long j2) {
        s5.v vVarE = s5.v.e("select * from call_log where chat_room_id = ? order by call_log_id desc", 1);
        vVarE.i1(1, j2);
        return new a(vVarE, this.a, "call_log");
    }

    @Override // as.InterfaceC1624a
    public Object e(long j2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new i(j2), continuation);
    }

    @Override // as.InterfaceC1624a
    public List<CallLogEntity> f() {
        s5.v vVarE = s5.v.e("select * from call_log order by call_log_id desc LIMIT 10", 0);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "call_log_id");
            int iD2 = w5.a.d(cursorC, "chat_room_id");
            int iD3 = w5.a.d(cursorC, "call_nested_count");
            int iD4 = w5.a.d(cursorC, "last_call_type");
            int iD5 = w5.a.d(cursorC, "is_my_chat_log");
            int iD6 = w5.a.d(cursorC, "last_call_time");
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                arrayList.add(new CallLogEntity(cursorC.getLong(iD), cursorC.getLong(iD2), cursorC.getInt(iD3), cursorC.getString(iD4), cursorC.getInt(iD5) != 0, cursorC.getLong(iD6)));
            }
            return arrayList;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.InterfaceC1624a
    public androidx.paging.p0<Integer, CallLogEntity> g() {
        return new j(s5.v.e("select * from call_log order by call_log_id desc", 0), this.a, "call_log");
    }

    @Override // as.InterfaceC1624a
    public Object h(Continuation<? super CallLogEntity> continuation) {
        s5.v vVarE = s5.v.e("select * from call_log order by call_log_id desc LIMIT 1", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new CallableC0208b(vVarE), continuation);
    }
}
