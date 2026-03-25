package Lo;

import Lo.p;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import s5.B;

/* JADX INFO: compiled from: BotCommandLogDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class t implements p {
    public final s5.s a;
    public final s5.j<u> b;
    public final s5.i<u> c;
    public final B d;
    public final B e;
    public final B f;

    /* JADX INFO: compiled from: BotCommandLogDao_Impl.java */
    public class a implements Callable<Unit> {
        public final /* synthetic */ long C;

        public a(long j) {
            this.C = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = t.this.f.b();
            lVarB.i1(1, this.C);
            try {
                t.this.a.g();
                try {
                    lVarB.X();
                    t.this.a.K();
                    return Unit.a;
                } finally {
                    t.this.a.m();
                }
            } finally {
                t.this.f.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: BotCommandLogDao_Impl.java */
    public class b implements Callable<Integer> {
        public final /* synthetic */ s5.v C;

        public b(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            Cursor cursorC = w5.b.c(t.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iValueOf = cursorC.moveToFirst() ? Integer.valueOf(cursorC.getInt(0)) : 0;
                cursorC.close();
                this.C.k();
                return iValueOf;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: BotCommandLogDao_Impl.java */
    public class c implements Callable<List<u>> {
        public final /* synthetic */ s5.v C;

        public c(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<u> call() throws Exception {
            Cursor cursorC = w5.b.c(t.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "message");
                int iD3 = w5.a.d(cursorC, "attachment");
                int iD4 = w5.a.d(cursorC, "bookmarkAt");
                int iD5 = w5.a.d(cursorC, "encType");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new u(cursorC.getLong(iD), cursorC.isNull(iD2) ? null : cursorC.getString(iD2), cursorC.isNull(iD3) ? null : cursorC.getString(iD3), cursorC.getLong(iD4), cursorC.getInt(iD5)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: compiled from: BotCommandLogDao_Impl.java */
    public class d implements Callable<List<u>> {
        public final /* synthetic */ s5.v C;

        public d(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<u> call() throws Exception {
            Cursor cursorC = w5.b.c(t.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "message");
                int iD3 = w5.a.d(cursorC, "attachment");
                int iD4 = w5.a.d(cursorC, "bookmarkAt");
                int iD5 = w5.a.d(cursorC, "encType");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new u(cursorC.getLong(iD), cursorC.isNull(iD2) ? null : cursorC.getString(iD2), cursorC.isNull(iD3) ? null : cursorC.getString(iD3), cursorC.getLong(iD4), cursorC.getInt(iD5)));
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

    /* JADX INFO: compiled from: BotCommandLogDao_Impl.java */
    public class e implements Callable<Integer> {
        public final /* synthetic */ s5.v C;

        public e(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            Cursor cursorC = w5.b.c(t.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iValueOf = cursorC.moveToFirst() ? Integer.valueOf(cursorC.getInt(0)) : 0;
                cursorC.close();
                this.C.k();
                return iValueOf;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: BotCommandLogDao_Impl.java */
    public class f extends s5.j<u> {
        public f(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR ABORT INTO `bot_command_logs` (`_id`,`message`,`attachment`,`bookmarkAt`,`encType`) VALUES (nullif(?, 0),?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, u uVar) {
            lVar.i1(1, uVar.getId());
            if (uVar.getMessage() == null) {
                lVar.N1(2);
            } else {
                lVar.S0(2, uVar.getMessage());
            }
            if (uVar.getAttachment() == null) {
                lVar.N1(3);
            } else {
                lVar.S0(3, uVar.getAttachment());
            }
            lVar.i1(4, uVar.getBookmarkAt());
            lVar.i1(5, uVar.getEncType());
        }
    }

    /* JADX INFO: compiled from: BotCommandLogDao_Impl.java */
    public class g extends s5.i<u> {
        public g(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE OR ABORT `bot_command_logs` SET `_id` = ?,`message` = ?,`attachment` = ?,`bookmarkAt` = ?,`encType` = ? WHERE `_id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, u uVar) {
            lVar.i1(1, uVar.getId());
            if (uVar.getMessage() == null) {
                lVar.N1(2);
            } else {
                lVar.S0(2, uVar.getMessage());
            }
            if (uVar.getAttachment() == null) {
                lVar.N1(3);
            } else {
                lVar.S0(3, uVar.getAttachment());
            }
            lVar.i1(4, uVar.getBookmarkAt());
            lVar.i1(5, uVar.getEncType());
            lVar.i1(6, uVar.getId());
        }
    }

    /* JADX INFO: compiled from: BotCommandLogDao_Impl.java */
    public class h extends B {
        public h(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM bot_command_logs WHERE _id IN (SELECT _id FROM bot_command_logs ORDER BY bookmarkAt ASC, _id ASC LIMIT ?)";
        }
    }

    /* JADX INFO: compiled from: BotCommandLogDao_Impl.java */
    public class i extends B {
        public i(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM bot_command_logs WHERE _id NOT IN (SELECT _id FROM bot_command_logs ORDER BY bookmarkAt DESC, _id DESC LIMIT ?)";
        }
    }

    /* JADX INFO: compiled from: BotCommandLogDao_Impl.java */
    public class j extends B {
        public j(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM bot_command_logs WHERE _id == ?";
        }
    }

    /* JADX INFO: compiled from: BotCommandLogDao_Impl.java */
    public class k implements Callable<Unit> {
        public final /* synthetic */ u C;

        public k(u uVar) {
            this.C = uVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            t.this.a.g();
            try {
                t.this.b.k(this.C);
                t.this.a.K();
                return Unit.a;
            } finally {
                t.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: BotCommandLogDao_Impl.java */
    public class l implements Callable<Unit> {
        public final /* synthetic */ u C;

        public l(u uVar) {
            this.C = uVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            t.this.a.g();
            try {
                t.this.c.j(this.C);
                t.this.a.K();
                return Unit.a;
            } finally {
                t.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: BotCommandLogDao_Impl.java */
    public class m implements Callable<Unit> {
        public final /* synthetic */ int C;

        public m(int i) {
            this.C = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = t.this.d.b();
            lVarB.i1(1, this.C);
            try {
                t.this.a.g();
                try {
                    lVarB.X();
                    t.this.a.K();
                    return Unit.a;
                } finally {
                    t.this.a.m();
                }
            } finally {
                t.this.d.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: BotCommandLogDao_Impl.java */
    public class n implements Callable<Unit> {
        public final /* synthetic */ int C;

        public n(int i) {
            this.C = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = t.this.e.b();
            lVarB.i1(1, this.C);
            try {
                t.this.a.g();
                try {
                    lVarB.X();
                    t.this.a.K();
                    return Unit.a;
                } finally {
                    t.this.a.m();
                }
            } finally {
                t.this.e.h(lVarB);
            }
        }
    }

    public t(s5.s sVar) {
        this.a = sVar;
        this.b = new f(sVar);
        this.c = new g(sVar);
        this.d = new h(sVar);
        this.e = new i(sVar);
        this.f = new j(sVar);
    }

    public static List<Class<?>> v() {
        return Collections.EMPTY_LIST;
    }

    @Override // Lo.p
    public Object a(final long j2, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: Lo.r
            public final Object invoke(Object obj) {
                return this.C.x(j2, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // Lo.p
    public Object b(u uVar, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new l(uVar), continuation);
    }

    @Override // Lo.p
    public Object c(int i2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new n(i2), continuation);
    }

    @Override // Lo.p
    public Object d(final u uVar, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: Lo.q
            public final Object invoke(Object obj) {
                return this.C.w(uVar, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // Lo.p
    public Object e(int i2, Continuation<? super List<u>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM bot_command_logs ORDER BY bookmarkAt DESC, _id DESC LIMIT ?", 1);
        vVarE.i1(1, i2);
        return androidx.room.a.b(this.a, false, w5.b.a(), new c(vVarE), continuation);
    }

    @Override // Lo.p
    public uy0.g<List<u>> f(int i2) {
        s5.v vVarE = s5.v.e("SELECT * FROM bot_command_logs ORDER BY bookmarkAt DESC, _id DESC LIMIT ?", 1);
        vVarE.i1(1, i2);
        return androidx.room.a.a(this.a, false, new String[]{"bot_command_logs"}, new d(vVarE));
    }

    @Override // Lo.p
    public Object g(final u uVar, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: Lo.s
            public final Object invoke(Object obj) {
                return this.C.y(uVar, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // Lo.p
    public Object h(long j2, Continuation<? super Integer> continuation) {
        s5.v vVarE = s5.v.e("SELECT COUNT(*) FROM bot_command_logs WHERE bookmarkAt > 0 AND _id != ?", 1);
        vVarE.i1(1, j2);
        return androidx.room.a.b(this.a, false, w5.b.a(), new e(vVarE), continuation);
    }

    @Override // Lo.p
    public Object i(int i2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new m(i2), continuation);
    }

    @Override // Lo.p
    public Object j(long j2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new a(j2), continuation);
    }

    @Override // Lo.p
    public Object k(Continuation<? super Integer> continuation) {
        s5.v vVarE = s5.v.e("SELECT COUNT(_id) FROM bot_command_logs", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new b(vVarE), continuation);
    }

    @Override // Lo.p
    public Object l(u uVar, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new k(uVar), continuation);
    }

    public final /* synthetic */ Object w(u uVar, Continuation continuation) {
        return p.a.a(this, uVar, continuation);
    }

    public final /* synthetic */ Object x(long j2, Continuation continuation) {
        return p.a.c(this, j2, continuation);
    }

    public final /* synthetic */ Object y(u uVar, Continuation continuation) {
        return p.a.f(this, uVar, continuation);
    }
}
