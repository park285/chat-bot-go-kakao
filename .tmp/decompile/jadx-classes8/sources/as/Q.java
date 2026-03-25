package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import cs.ExpiringMediaAlarmLogChatLogMapperEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ExpiringMediaAlarmLogDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Q implements O {
    public final s5.s a;
    public final s5.j<cs.l> b;
    public final s5.j<ExpiringMediaAlarmLogChatLogMapperEntity> c;
    public final cs.m d = new cs.m();
    public final s5.B e;
    public final s5.B f;
    public final s5.B g;

    /* JADX INFO: compiled from: ExpiringMediaAlarmLogDao_Impl.java */
    public class a implements Callable<Unit> {
        public final /* synthetic */ int C;

        public a(int i) {
            this.C = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = Q.this.g.b();
            lVarB.i1(1, this.C);
            try {
                Q.this.a.g();
                try {
                    lVarB.X();
                    Q.this.a.K();
                    return Unit.a;
                } finally {
                    Q.this.a.m();
                }
            } finally {
                Q.this.g.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaAlarmLogDao_Impl.java */
    public class b implements Callable<List<S>> {
        public final /* synthetic */ s5.v C;

        public b(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<S> call() throws Exception {
            Cursor cursorC = w5.b.c(Q.this.a, this.C, true, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "control_policy_n");
                int iD3 = w5.a.d(cursorC, "control_policy_d");
                int iD4 = w5.a.d(cursorC, "control_policy_e");
                int iD5 = w5.a.d(cursorC, "control_policy_h");
                int iD6 = w5.a.d(cursorC, "control_policy_m");
                int iD7 = w5.a.d(cursorC, "created_at");
                int iD8 = w5.a.d(cursorC, "is_read");
                v0.w wVar = new v0.w();
                while (cursorC.moveToNext()) {
                    long j = cursorC.getLong(iD);
                    if (!wVar.e(j)) {
                        wVar.k(j, new ArrayList());
                    }
                }
                cursorC.moveToPosition(-1);
                Q.this.s(wVar);
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new S(new cs.l(cursorC.getLong(iD), cursorC.getInt(iD2), cursorC.getInt(iD3), cursorC.getInt(iD4), cursorC.getInt(iD5), cursorC.getInt(iD6), cursorC.getLong(iD7), cursorC.getInt(iD8) != 0), (ArrayList) wVar.f(cursorC.getLong(iD))));
                }
                cursorC.close();
                return arrayList;
            } catch (Throwable th) {
                cursorC.close();
                throw th;
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaAlarmLogDao_Impl.java */
    public class c implements Callable<S> {
        public final /* synthetic */ s5.v C;

        public c(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public S call() throws Exception {
            S s = null;
            Cursor cursorC = w5.b.c(Q.this.a, this.C, true, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "control_policy_n");
                int iD3 = w5.a.d(cursorC, "control_policy_d");
                int iD4 = w5.a.d(cursorC, "control_policy_e");
                int iD5 = w5.a.d(cursorC, "control_policy_h");
                int iD6 = w5.a.d(cursorC, "control_policy_m");
                int iD7 = w5.a.d(cursorC, "created_at");
                int iD8 = w5.a.d(cursorC, "is_read");
                v0.w wVar = new v0.w();
                while (cursorC.moveToNext()) {
                    long j = cursorC.getLong(iD);
                    if (!wVar.e(j)) {
                        wVar.k(j, new ArrayList());
                    }
                }
                cursorC.moveToPosition(-1);
                Q.this.s(wVar);
                if (cursorC.moveToFirst()) {
                    s = new S(new cs.l(cursorC.getLong(iD), cursorC.getInt(iD2), cursorC.getInt(iD3), cursorC.getInt(iD4), cursorC.getInt(iD5), cursorC.getInt(iD6), cursorC.getLong(iD7), cursorC.getInt(iD8) != 0), (ArrayList) wVar.f(cursorC.getLong(iD)));
                }
                cursorC.close();
                this.C.k();
                return s;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaAlarmLogDao_Impl.java */
    public class d implements Callable<Integer> {
        public final /* synthetic */ s5.v C;

        public d(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            Cursor cursorC = w5.b.c(Q.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iValueOf = cursorC.moveToFirst() ? Integer.valueOf(cursorC.getInt(0)) : 0;
                cursorC.close();
                return iValueOf;
            } catch (Throwable th) {
                cursorC.close();
                throw th;
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaAlarmLogDao_Impl.java */
    public class e implements Callable<Boolean> {
        public final /* synthetic */ s5.v C;

        public e(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            Boolean boolValueOf;
            Cursor cursorC = w5.b.c(Q.this.a, this.C, false, (CancellationSignal) null);
            try {
                if (cursorC.moveToFirst()) {
                    boolValueOf = Boolean.valueOf(cursorC.getInt(0) != 0);
                } else {
                    boolValueOf = Boolean.FALSE;
                }
                cursorC.close();
                this.C.k();
                return boolValueOf;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaAlarmLogDao_Impl.java */
    public class f extends s5.j<cs.l> {
        public f(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `expiring_media_alarm_logs` (`_id`,`control_policy_n`,`control_policy_d`,`control_policy_e`,`control_policy_h`,`control_policy_m`,`created_at`,`is_read`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.l lVar2) {
            lVar.i1(1, lVar2.getId());
            lVar.i1(2, lVar2.getControlPolicy_n());
            lVar.i1(3, lVar2.getControlPolicy_d());
            lVar.i1(4, lVar2.getControlPolicy_e());
            lVar.i1(5, lVar2.getControlPolicy_h());
            lVar.i1(6, lVar2.getControlPolicy_m());
            lVar.i1(7, lVar2.getCreatedAt());
            lVar.i1(8, lVar2.getIsRead() ? 1L : 0L);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaAlarmLogDao_Impl.java */
    public class g extends s5.j<ExpiringMediaAlarmLogChatLogMapperEntity> {
        public g(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `expiring_media_alarm_log_chat_log_mapper` (`alarm_log_id`,`chat_log_id`,`kage_token`,`type`,`chat_log_created_at`) VALUES (?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, ExpiringMediaAlarmLogChatLogMapperEntity expiringMediaAlarmLogChatLogMapperEntity) {
            lVar.i1(1, expiringMediaAlarmLogChatLogMapperEntity.getAlarmLogId());
            lVar.i1(2, expiringMediaAlarmLogChatLogMapperEntity.getChatLogId());
            lVar.S0(3, expiringMediaAlarmLogChatLogMapperEntity.getKageToken());
            lVar.S0(4, Q.this.d.a(expiringMediaAlarmLogChatLogMapperEntity.getType()));
            lVar.i1(5, expiringMediaAlarmLogChatLogMapperEntity.getChatLogCreatedAt());
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaAlarmLogDao_Impl.java */
    public class h extends s5.B {
        public h(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE expiring_media_alarm_logs SET is_read = CASE WHEN ? THEN 1 ELSE 0 END";
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaAlarmLogDao_Impl.java */
    public class i extends s5.B {
        public i(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM expiring_media_alarm_logs";
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaAlarmLogDao_Impl.java */
    public class j extends s5.B {
        public j(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n        DELETE FROM expiring_media_alarm_logs\n        WHERE _id NOT IN (\n            SELECT _id\n            FROM expiring_media_alarm_logs\n            ORDER BY created_at DESC\n            LIMIT ?\n        )\n    ";
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaAlarmLogDao_Impl.java */
    public class k implements Callable<Long> {
        public final /* synthetic */ cs.l C;

        public k(cs.l lVar) {
            this.C = lVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            Q.this.a.g();
            try {
                Long lValueOf = Long.valueOf(Q.this.b.m(this.C));
                Q.this.a.K();
                return lValueOf;
            } finally {
                Q.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaAlarmLogDao_Impl.java */
    public class l implements Callable<Unit> {
        public final /* synthetic */ List C;

        public l(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            Q.this.a.g();
            try {
                Q.this.c.j(this.C);
                Q.this.a.K();
                return Unit.a;
            } finally {
                Q.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaAlarmLogDao_Impl.java */
    public class m implements Callable<Unit> {
        public final /* synthetic */ boolean C;

        public m(boolean z) {
            this.C = z;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = Q.this.e.b();
            lVarB.i1(1, this.C ? 1L : 0L);
            try {
                Q.this.a.g();
                try {
                    lVarB.X();
                    Q.this.a.K();
                    return Unit.a;
                } finally {
                    Q.this.a.m();
                }
            } finally {
                Q.this.e.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaAlarmLogDao_Impl.java */
    public class n implements Callable<Unit> {
        public n() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = Q.this.f.b();
            try {
                Q.this.a.g();
                try {
                    lVarB.X();
                    Q.this.a.K();
                    return Unit.a;
                } finally {
                    Q.this.a.m();
                }
            } finally {
                Q.this.f.h(lVarB);
            }
        }
    }

    public Q(s5.s sVar) {
        this.a = sVar;
        this.b = new f(sVar);
        this.c = new g(sVar);
        this.e = new h(sVar);
        this.f = new i(sVar);
        this.g = new j(sVar);
    }

    public static List<Class<?>> t() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.O
    public Object a(Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new n(), continuation);
    }

    @Override // as.O
    public Object b(boolean z, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new m(z), continuation);
    }

    @Override // as.O
    public Object c(int i2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new a(i2), continuation);
    }

    @Override // as.O
    public Object d(long j2, Continuation<? super S> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM expiring_media_alarm_logs WHERE _id = ?", 1);
        vVarE.i1(1, j2);
        return androidx.room.a.b(this.a, false, w5.b.a(), new c(vVarE), continuation);
    }

    @Override // as.O
    public Object e(List<ExpiringMediaAlarmLogChatLogMapperEntity> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new l(list), continuation);
    }

    @Override // as.O
    public Object f(cs.l lVar, Continuation<? super Long> continuation) {
        return androidx.room.a.c(this.a, true, new k(lVar), continuation);
    }

    @Override // as.O
    public uy0.g<Integer> g() {
        return androidx.room.a.a(this.a, false, new String[]{"expiring_media_alarm_logs"}, new d(s5.v.e("SELECT COUNT(*) FROM expiring_media_alarm_logs WHERE is_read = 0", 0)));
    }

    @Override // as.O
    public Object h(Continuation<? super Boolean> continuation) {
        s5.v vVarE = s5.v.e("SELECT COUNT(*) > 0 FROM expiring_media_alarm_logs", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new e(vVarE), continuation);
    }

    @Override // as.O
    public uy0.g<List<S>> i() {
        return androidx.room.a.a(this.a, false, new String[]{"expiring_media_alarm_log_chat_log_mapper", "expiring_media_alarm_logs"}, new b(s5.v.e("SELECT * FROM expiring_media_alarm_logs ORDER BY created_at DESC LIMIT 3", 0)));
    }

    public final void s(v0.w<ArrayList<ExpiringMediaAlarmLogChatLogMapperEntity>> wVar) {
        if (wVar.i()) {
            return;
        }
        if (wVar.o() > 999) {
            w5.d.b(wVar, true, new Function1() { // from class: as.P
                public final Object invoke(Object obj) {
                    return this.C.u((v0.w) obj);
                }
            });
            return;
        }
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT `alarm_log_id`,`chat_log_id`,`kage_token`,`type`,`chat_log_created_at` FROM `expiring_media_alarm_log_chat_log_mapper` WHERE `alarm_log_id` IN (");
        int iO = wVar.o();
        w5.e.a(sbB, iO);
        sbB.append(")");
        s5.v vVarE = s5.v.e(sbB.toString(), iO);
        int i2 = 1;
        for (int i3 = 0; i3 < wVar.o(); i3++) {
            vVarE.i1(i2, wVar.j(i3));
            i2++;
        }
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            int iC = w5.a.c(cursorC, "alarm_log_id");
            if (iC == -1) {
                cursorC.close();
                return;
            }
            while (cursorC.moveToNext()) {
                ArrayList arrayList = (ArrayList) wVar.f(cursorC.getLong(iC));
                if (arrayList != null) {
                    arrayList.add(new ExpiringMediaAlarmLogChatLogMapperEntity(cursorC.getLong(0), cursorC.getLong(1), cursorC.getString(2), this.d.b(cursorC.getString(3)), cursorC.getInt(4)));
                }
            }
        } finally {
            cursorC.close();
        }
    }

    public final /* synthetic */ Unit u(v0.w wVar) {
        s(wVar);
        return Unit.a;
    }
}
