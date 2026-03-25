package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: as.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatThreadDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1697v implements InterfaceC1696u {
    public final s5.s a;
    public final s5.j<q00.a> b;
    public final s5.B c;
    public final s5.B d;
    public final s5.B e;
    public final s5.B f;
    public final s5.B g;

    /* JADX INFO: renamed from: as.v$a */
    /* JADX INFO: compiled from: ChatThreadDao_Impl.java */
    public class a implements Callable<List<q00.a>> {
        public final /* synthetic */ s5.v C;

        public a(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<q00.a> call() throws Exception {
            Cursor cursorC = w5.b.c(C1697v.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "chat_id");
                int iD2 = w5.a.d(cursorC, "thread_id");
                int iD3 = w5.a.d(cursorC, "last_chat_log_id");
                int iD4 = w5.a.d(cursorC, "last_read_log_id");
                int iD5 = w5.a.d(cursorC, "last_display_log_id");
                int iD6 = w5.a.d(cursorC, "mentioned_chat_log_id");
                int iD7 = w5.a.d(cursorC, "new_chat_log_id");
                int iD8 = w5.a.d(cursorC, "has_mention");
                int iD9 = w5.a.d(cursorC, "has_new");
                int iD10 = w5.a.d(cursorC, "is_participating");
                int iD11 = w5.a.d(cursorC, "count");
                int iD12 = w5.a.d(cursorC, "alarm_enabled");
                int iD13 = w5.a.d(cursorC, "v");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new q00.a(cursorC.getLong(iD), cursorC.getLong(iD2), cursorC.getLong(iD3), cursorC.getLong(iD4), cursorC.getLong(iD5), cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.getInt(iD8) != 0, cursorC.getInt(iD9) != 0, cursorC.getInt(iD10) != 0, cursorC.getLong(iD11), cursorC.getInt(iD12) != 0, cursorC.isNull(iD13) ? null : cursorC.getString(iD13)));
                }
                return arrayList;
            } finally {
                cursorC.close();
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    /* JADX INFO: renamed from: as.v$b */
    /* JADX INFO: compiled from: ChatThreadDao_Impl.java */
    public class b implements Callable<List<q00.a>> {
        public final /* synthetic */ s5.v C;

        public b(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<q00.a> call() throws Exception {
            Cursor cursorC = w5.b.c(C1697v.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "chat_id");
                int iD2 = w5.a.d(cursorC, "thread_id");
                int iD3 = w5.a.d(cursorC, "last_chat_log_id");
                int iD4 = w5.a.d(cursorC, "last_read_log_id");
                int iD5 = w5.a.d(cursorC, "last_display_log_id");
                int iD6 = w5.a.d(cursorC, "mentioned_chat_log_id");
                int iD7 = w5.a.d(cursorC, "new_chat_log_id");
                int iD8 = w5.a.d(cursorC, "has_mention");
                int iD9 = w5.a.d(cursorC, "has_new");
                int iD10 = w5.a.d(cursorC, "is_participating");
                int iD11 = w5.a.d(cursorC, "count");
                int iD12 = w5.a.d(cursorC, "alarm_enabled");
                int iD13 = w5.a.d(cursorC, "v");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new q00.a(cursorC.getLong(iD), cursorC.getLong(iD2), cursorC.getLong(iD3), cursorC.getLong(iD4), cursorC.getLong(iD5), cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.getInt(iD8) != 0, cursorC.getInt(iD9) != 0, cursorC.getInt(iD10) != 0, cursorC.getLong(iD11), cursorC.getInt(iD12) != 0, cursorC.isNull(iD13) ? null : cursorC.getString(iD13)));
                }
                return arrayList;
            } finally {
                cursorC.close();
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    /* JADX INFO: renamed from: as.v$c */
    /* JADX INFO: compiled from: ChatThreadDao_Impl.java */
    public class c implements Callable<q00.a> {
        public final /* synthetic */ s5.v C;

        public c(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public q00.a call() throws Exception {
            Cursor cursorC = w5.b.c(C1697v.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "chat_id");
                int iD2 = w5.a.d(cursorC, "thread_id");
                int iD3 = w5.a.d(cursorC, "last_chat_log_id");
                int iD4 = w5.a.d(cursorC, "last_read_log_id");
                int iD5 = w5.a.d(cursorC, "last_display_log_id");
                int iD6 = w5.a.d(cursorC, "mentioned_chat_log_id");
                int iD7 = w5.a.d(cursorC, "new_chat_log_id");
                int iD8 = w5.a.d(cursorC, "has_mention");
                int iD9 = w5.a.d(cursorC, "has_new");
                int iD10 = w5.a.d(cursorC, "is_participating");
                int iD11 = w5.a.d(cursorC, "count");
                int iD12 = w5.a.d(cursorC, "alarm_enabled");
                int iD13 = w5.a.d(cursorC, "v");
                if (cursorC.moveToFirst()) {
                    aVar = new q00.a(cursorC.getLong(iD), cursorC.getLong(iD2), cursorC.getLong(iD3), cursorC.getLong(iD4), cursorC.getLong(iD5), cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.getInt(iD8) != 0, cursorC.getInt(iD9) != 0, cursorC.getInt(iD10) != 0, cursorC.getLong(iD11), cursorC.getInt(iD12) != 0, cursorC.isNull(iD13) ? null : cursorC.getString(iD13));
                }
                return aVar;
            } finally {
                cursorC.close();
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    /* JADX INFO: renamed from: as.v$d */
    /* JADX INFO: compiled from: ChatThreadDao_Impl.java */
    public class d implements Callable<q00.a> {
        public final /* synthetic */ s5.v C;

        public d(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public q00.a call() throws Exception {
            Cursor cursorC = w5.b.c(C1697v.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "chat_id");
                int iD2 = w5.a.d(cursorC, "thread_id");
                int iD3 = w5.a.d(cursorC, "last_chat_log_id");
                int iD4 = w5.a.d(cursorC, "last_read_log_id");
                int iD5 = w5.a.d(cursorC, "last_display_log_id");
                int iD6 = w5.a.d(cursorC, "mentioned_chat_log_id");
                int iD7 = w5.a.d(cursorC, "new_chat_log_id");
                int iD8 = w5.a.d(cursorC, "has_mention");
                int iD9 = w5.a.d(cursorC, "has_new");
                int iD10 = w5.a.d(cursorC, "is_participating");
                int iD11 = w5.a.d(cursorC, "count");
                int iD12 = w5.a.d(cursorC, "alarm_enabled");
                int iD13 = w5.a.d(cursorC, "v");
                if (cursorC.moveToFirst()) {
                    aVar = new q00.a(cursorC.getLong(iD), cursorC.getLong(iD2), cursorC.getLong(iD3), cursorC.getLong(iD4), cursorC.getLong(iD5), cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.getInt(iD8) != 0, cursorC.getInt(iD9) != 0, cursorC.getInt(iD10) != 0, cursorC.getLong(iD11), cursorC.getInt(iD12) != 0, cursorC.isNull(iD13) ? null : cursorC.getString(iD13));
                }
                return aVar;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.v$e */
    /* JADX INFO: compiled from: ChatThreadDao_Impl.java */
    public class e implements Callable<List<q00.a>> {
        public final /* synthetic */ s5.v C;

        public e(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<q00.a> call() throws Exception {
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            e eVar = this;
            Cursor cursorC = w5.b.c(C1697v.this.a, eVar.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "chat_id");
                iD2 = w5.a.d(cursorC, "thread_id");
                iD3 = w5.a.d(cursorC, "last_chat_log_id");
                iD4 = w5.a.d(cursorC, "last_read_log_id");
                iD5 = w5.a.d(cursorC, "last_display_log_id");
                iD6 = w5.a.d(cursorC, "mentioned_chat_log_id");
                iD7 = w5.a.d(cursorC, "new_chat_log_id");
                iD8 = w5.a.d(cursorC, "has_mention");
                iD9 = w5.a.d(cursorC, "has_new");
                iD10 = w5.a.d(cursorC, "is_participating");
                iD11 = w5.a.d(cursorC, "count");
                iD12 = w5.a.d(cursorC, "alarm_enabled");
                iD13 = w5.a.d(cursorC, "v");
            } catch (Throwable th) {
                th = th;
            }
            try {
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new q00.a(cursorC.getLong(iD), cursorC.getLong(iD2), cursorC.getLong(iD3), cursorC.getLong(iD4), cursorC.getLong(iD5), cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.getInt(iD8) != 0, cursorC.getInt(iD9) != 0, cursorC.getInt(iD10) != 0, cursorC.getLong(iD11), cursorC.getInt(iD12) != 0, cursorC.isNull(iD13) ? null : cursorC.getString(iD13)));
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                eVar = this;
                cursorC.close();
                eVar.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.v$f */
    /* JADX INFO: compiled from: ChatThreadDao_Impl.java */
    public class f extends s5.j<q00.a> {
        public f(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `chat_threads` (`chat_id`,`thread_id`,`last_chat_log_id`,`last_read_log_id`,`last_display_log_id`,`mentioned_chat_log_id`,`new_chat_log_id`,`has_mention`,`has_new`,`is_participating`,`count`,`alarm_enabled`,`v`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, q00.a aVar) {
            lVar.i1(1, aVar.b());
            lVar.i1(2, aVar.k());
            lVar.i1(3, aVar.f());
            lVar.i1(4, aVar.h());
            lVar.i1(5, aVar.g());
            if (aVar.i() == null) {
                lVar.N1(6);
            } else {
                lVar.i1(6, aVar.i().longValue());
            }
            if (aVar.j() == null) {
                lVar.N1(7);
            } else {
                lVar.i1(7, aVar.j().longValue());
            }
            lVar.i1(8, aVar.d() ? 1L : 0L);
            lVar.i1(9, aVar.e() ? 1L : 0L);
            lVar.i1(10, aVar.m() ? 1L : 0L);
            lVar.i1(11, aVar.c());
            lVar.i1(12, aVar.a() ? 1L : 0L);
            if (aVar.l() == null) {
                lVar.N1(13);
            } else {
                lVar.S0(13, aVar.l());
            }
        }
    }

    /* JADX INFO: renamed from: as.v$g */
    /* JADX INFO: compiled from: ChatThreadDao_Impl.java */
    public class g extends s5.B {
        public g(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n        UPDATE chat_threads\n        SET last_read_log_id = last_chat_log_id, has_new = 0, has_mention = 0, mentioned_chat_log_id = 0, new_chat_log_id = 0\n        WHERE chat_id = ? AND thread_id = ?\n        ";
        }
    }

    /* JADX INFO: renamed from: as.v$h */
    /* JADX INFO: compiled from: ChatThreadDao_Impl.java */
    public class h extends s5.B {
        public h(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n        UPDATE chat_threads\n        SET last_read_log_id = last_chat_log_id, has_new = 0, has_mention = 0, mentioned_chat_log_id = 0, new_chat_log_id = 0 \n        ";
        }
    }

    /* JADX INFO: renamed from: as.v$i */
    /* JADX INFO: compiled from: ChatThreadDao_Impl.java */
    public class i extends s5.B {
        public i(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n        DELETE FROM chat_threads\n        WHERE chat_id = ?\n        ";
        }
    }

    /* JADX INFO: renamed from: as.v$j */
    /* JADX INFO: compiled from: ChatThreadDao_Impl.java */
    public class j extends s5.B {
        public j(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n        DELETE FROM chat_threads\n        ";
        }
    }

    /* JADX INFO: renamed from: as.v$k */
    /* JADX INFO: compiled from: ChatThreadDao_Impl.java */
    public class k extends s5.B {
        public k(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n        UPDATE chat_threads\n        SET alarm_enabled = ?, is_participating = 1\n        WHERE chat_id = ? AND thread_id = ?\n        ";
        }
    }

    /* JADX INFO: renamed from: as.v$l */
    /* JADX INFO: compiled from: ChatThreadDao_Impl.java */
    public class l implements Callable<Long> {
        public final /* synthetic */ q00.a C;

        public l(q00.a aVar) {
            this.C = aVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            C1697v.this.a.g();
            try {
                Long lValueOf = Long.valueOf(C1697v.this.b.m(this.C));
                C1697v.this.a.K();
                return lValueOf;
            } finally {
                C1697v.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: as.v$m */
    /* JADX INFO: compiled from: ChatThreadDao_Impl.java */
    public class m implements Callable<Unit> {
        public final /* synthetic */ long C;
        public final /* synthetic */ long D;

        public m(long j, long j2) {
            this.C = j;
            this.D = j2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = C1697v.this.c.b();
            lVarB.i1(1, this.C);
            lVarB.i1(2, this.D);
            try {
                C1697v.this.a.g();
                try {
                    lVarB.X();
                    C1697v.this.a.K();
                    return Unit.a;
                } finally {
                    C1697v.this.a.m();
                }
            } finally {
                C1697v.this.c.h(lVarB);
            }
        }
    }

    /* JADX INFO: renamed from: as.v$n */
    /* JADX INFO: compiled from: ChatThreadDao_Impl.java */
    public class n implements Callable<List<q00.a>> {
        public final /* synthetic */ s5.v C;

        public n(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<q00.a> call() throws Exception {
            Cursor cursorC = w5.b.c(C1697v.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "chat_id");
                int iD2 = w5.a.d(cursorC, "thread_id");
                int iD3 = w5.a.d(cursorC, "last_chat_log_id");
                int iD4 = w5.a.d(cursorC, "last_read_log_id");
                int iD5 = w5.a.d(cursorC, "last_display_log_id");
                int iD6 = w5.a.d(cursorC, "mentioned_chat_log_id");
                int iD7 = w5.a.d(cursorC, "new_chat_log_id");
                int iD8 = w5.a.d(cursorC, "has_mention");
                int iD9 = w5.a.d(cursorC, "has_new");
                int iD10 = w5.a.d(cursorC, "is_participating");
                int iD11 = w5.a.d(cursorC, "count");
                int iD12 = w5.a.d(cursorC, "alarm_enabled");
                int iD13 = w5.a.d(cursorC, "v");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new q00.a(cursorC.getLong(iD), cursorC.getLong(iD2), cursorC.getLong(iD3), cursorC.getLong(iD4), cursorC.getLong(iD5), cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.getInt(iD8) != 0, cursorC.getInt(iD9) != 0, cursorC.getInt(iD10) != 0, cursorC.getLong(iD11), cursorC.getInt(iD12) != 0, cursorC.isNull(iD13) ? null : cursorC.getString(iD13)));
                }
                return arrayList;
            } finally {
                cursorC.close();
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    public C1697v(s5.s sVar) {
        this.a = sVar;
        this.b = new f(sVar);
        this.c = new g(sVar);
        this.d = new h(sVar);
        this.e = new i(sVar);
        this.f = new j(sVar);
        this.g = new k(sVar);
    }

    public static List<Class<?>> q() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.InterfaceC1696u
    public uy0.g<q00.a> a(long j2, long j3) {
        s5.v vVarE = s5.v.e("\n        SELECT * FROM chat_threads\n        WHERE chat_id = ? AND thread_id = ?\n        ", 2);
        vVarE.i1(1, j2);
        vVarE.i1(2, j3);
        return androidx.room.a.a(this.a, false, new String[]{"chat_threads"}, new c(vVarE));
    }

    @Override // as.InterfaceC1696u
    public Object b(long j2, long j3, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new m(j2, j3), continuation);
    }

    @Override // as.InterfaceC1696u
    public uy0.g<List<q00.a>> c(int i2) {
        s5.v vVarE = s5.v.e("\n        SELECT * FROM chat_threads WHERE (has_mention > 0 OR (is_participating > 0 AND alarm_enabled > 0))\n        ORDER BY last_display_log_id DESC\n        LIMIT ?\n        ", 1);
        vVarE.i1(1, i2);
        return androidx.room.a.a(this.a, false, new String[]{"chat_threads"}, new b(vVarE));
    }

    @Override // as.InterfaceC1696u
    public Object d(long j2, long j3, Continuation<? super q00.a> continuation) {
        s5.v vVarE = s5.v.e("\n        SELECT * FROM chat_threads\n        WHERE chat_id = ? AND thread_id = ?\n        ", 2);
        vVarE.i1(1, j2);
        vVarE.i1(2, j3);
        return androidx.room.a.b(this.a, false, w5.b.a(), new d(vVarE), continuation);
    }

    @Override // as.InterfaceC1696u
    public void e() {
        this.a.f();
        z5.l lVarB = this.d.b();
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.d.h(lVarB);
        }
    }

    @Override // as.InterfaceC1696u
    public uy0.g<List<q00.a>> f(long j2, int i2) {
        s5.v vVarE = s5.v.e("\n        SELECT * FROM chat_threads\n        WHERE chat_id = ? AND (has_mention > 0 OR (has_new > 0 AND alarm_enabled > 0)) \n        ORDER BY last_display_log_id DESC\n        LIMIT ?\n        ", 2);
        vVarE.i1(1, j2);
        vVarE.i1(2, i2);
        return androidx.room.a.a(this.a, false, new String[]{"chat_threads"}, new n(vVarE));
    }

    @Override // as.InterfaceC1696u
    public Object g(long j2, List<Long> list, Continuation<? super List<q00.a>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("        SELECT * FROM chat_threads");
        sbB.append("\n");
        sbB.append("        WHERE chat_id = ");
        sbB.append("?");
        sbB.append(" AND thread_id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("        ");
        s5.v vVarE = s5.v.e(sbB.toString(), size + 1);
        vVarE.i1(1, j2);
        Iterator<Long> it = list.iterator();
        int i2 = 2;
        while (it.hasNext()) {
            vVarE.i1(i2, it.next().longValue());
            i2++;
        }
        return androidx.room.a.b(this.a, false, w5.b.a(), new e(vVarE), continuation);
    }

    @Override // as.InterfaceC1696u
    public void h() {
        this.a.f();
        z5.l lVarB = this.f.b();
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.f.h(lVarB);
        }
    }

    @Override // as.InterfaceC1696u
    public uy0.g<List<q00.a>> i(long j2, int i2) {
        s5.v vVarE = s5.v.e("\n        SELECT * FROM chat_threads\n        WHERE chat_id = ? \n        ORDER BY last_display_log_id DESC\n        LIMIT ?\n        ", 2);
        vVarE.i1(1, j2);
        vVarE.i1(2, i2);
        return androidx.room.a.a(this.a, false, new String[]{"chat_threads"}, new a(vVarE));
    }

    @Override // as.InterfaceC1696u
    public void j(long j2, long j3, boolean z) {
        this.a.f();
        z5.l lVarB = this.g.b();
        lVarB.i1(1, z ? 1L : 0L);
        lVarB.i1(2, j2);
        lVarB.i1(3, j3);
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.g.h(lVarB);
        }
    }

    @Override // as.InterfaceC1696u
    public int k(z5.j jVar) {
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, jVar, false, (CancellationSignal) null);
        try {
            return cursorC.moveToFirst() ? cursorC.getInt(0) : 0;
        } finally {
            cursorC.close();
        }
    }

    @Override // as.InterfaceC1696u
    public void l(long j2) {
        this.a.f();
        z5.l lVarB = this.e.b();
        lVarB.i1(1, j2);
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.e.h(lVarB);
        }
    }

    @Override // as.InterfaceC1696u
    public Object m(q00.a aVar, Continuation<? super Long> continuation) {
        return androidx.room.a.c(this.a, true, new l(aVar), continuation);
    }
}
