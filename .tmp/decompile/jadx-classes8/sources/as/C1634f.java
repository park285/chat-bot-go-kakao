package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import cs.C1915b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: as.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogBookmarkDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1634f implements InterfaceC1632e {
    public final s5.s a;
    public final s5.j<C1915b> b;
    public final Zr.a c = new Zr.a();
    public final s5.B d;
    public final s5.B e;
    public final s5.B f;

    /* JADX INFO: renamed from: as.f$a */
    /* JADX INFO: compiled from: ChatLogBookmarkDao_Impl.java */
    public class a implements Callable<Integer> {
        public final /* synthetic */ s5.v C;

        public a(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            Cursor cursorC = w5.b.c(C1634f.this.a, this.C, false, (CancellationSignal) null);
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

    /* JADX INFO: renamed from: as.f$b */
    /* JADX INFO: compiled from: ChatLogBookmarkDao_Impl.java */
    public class b implements Callable<Integer> {
        public final /* synthetic */ s5.v C;

        public b(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            Cursor cursorC = w5.b.c(C1634f.this.a, this.C, false, (CancellationSignal) null);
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

    /* JADX INFO: renamed from: as.f$c */
    /* JADX INFO: compiled from: ChatLogBookmarkDao_Impl.java */
    public class c extends s5.j<C1915b> {
        public c(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `chat_log_bookmarks` (`bookmark_id`,`chat_id`,`chat_log_id`,`chat_message_type`,`bookmark_memo`) VALUES (nullif(?, 0),?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, C1915b c1915b) {
            lVar.i1(1, c1915b.getBookmarkId());
            lVar.i1(2, c1915b.getChatId());
            lVar.i1(3, c1915b.getChatLogId());
            lVar.i1(4, C1634f.this.c.a(c1915b.getChatMessageType()));
            if (c1915b.getBookmarkMemo() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, c1915b.getBookmarkMemo());
            }
        }
    }

    /* JADX INFO: renamed from: as.f$d */
    /* JADX INFO: compiled from: ChatLogBookmarkDao_Impl.java */
    public class d extends s5.B {
        public d(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "delete from chat_log_bookmarks where chat_log_id = ?";
        }
    }

    /* JADX INFO: renamed from: as.f$e */
    /* JADX INFO: compiled from: ChatLogBookmarkDao_Impl.java */
    public class e extends s5.B {
        public e(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "delete from chat_log_bookmarks where chat_id = ?";
        }
    }

    /* JADX INFO: renamed from: as.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChatLogBookmarkDao_Impl.java */
    public class C0210f extends s5.B {
        public C0210f(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "update chat_log_bookmarks set bookmark_memo=? where bookmark_id=?";
        }
    }

    /* JADX INFO: renamed from: as.f$g */
    /* JADX INFO: compiled from: ChatLogBookmarkDao_Impl.java */
    public class g implements Callable<Unit> {
        public final /* synthetic */ C1915b C;

        public g(C1915b c1915b) {
            this.C = c1915b;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            C1634f.this.a.g();
            try {
                C1634f.this.b.k(this.C);
                C1634f.this.a.K();
                return Unit.a;
            } finally {
                C1634f.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: as.f$h */
    /* JADX INFO: compiled from: ChatLogBookmarkDao_Impl.java */
    public class h implements Callable<Unit> {
        public final /* synthetic */ String C;
        public final /* synthetic */ long D;

        public h(String str, long j) {
            this.C = str;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = C1634f.this.f.b();
            String str = this.C;
            if (str == null) {
                lVarB.N1(1);
            } else {
                lVarB.S0(1, str);
            }
            lVarB.i1(2, this.D);
            try {
                C1634f.this.a.g();
                try {
                    lVarB.X();
                    C1634f.this.a.K();
                    return Unit.a;
                } finally {
                    C1634f.this.a.m();
                }
            } finally {
                C1634f.this.f.h(lVarB);
            }
        }
    }

    /* JADX INFO: renamed from: as.f$i */
    /* JADX INFO: compiled from: ChatLogBookmarkDao_Impl.java */
    public class i implements Callable<List<C1915b>> {
        public final /* synthetic */ s5.v C;

        public i(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1915b> call() throws Exception {
            Cursor cursorC = w5.b.c(C1634f.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "bookmark_id");
                int iD2 = w5.a.d(cursorC, "chat_id");
                int iD3 = w5.a.d(cursorC, "chat_log_id");
                int iD4 = w5.a.d(cursorC, "chat_message_type");
                int iD5 = w5.a.d(cursorC, "bookmark_memo");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new C1915b(cursorC.getLong(iD), cursorC.getLong(iD2), cursorC.getLong(iD3), C1634f.this.c.b(cursorC.getInt(iD4)), cursorC.isNull(iD5) ? null : cursorC.getString(iD5)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.f$j */
    /* JADX INFO: compiled from: ChatLogBookmarkDao_Impl.java */
    public class j implements Callable<List<C1915b>> {
        public final /* synthetic */ s5.v C;

        public j(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1915b> call() throws Exception {
            Cursor cursorC = w5.b.c(C1634f.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "bookmark_id");
                int iD2 = w5.a.d(cursorC, "chat_id");
                int iD3 = w5.a.d(cursorC, "chat_log_id");
                int iD4 = w5.a.d(cursorC, "chat_message_type");
                int iD5 = w5.a.d(cursorC, "bookmark_memo");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new C1915b(cursorC.getLong(iD), cursorC.getLong(iD2), cursorC.getLong(iD3), C1634f.this.c.b(cursorC.getInt(iD4)), cursorC.isNull(iD5) ? null : cursorC.getString(iD5)));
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

    /* JADX INFO: renamed from: as.f$k */
    /* JADX INFO: compiled from: ChatLogBookmarkDao_Impl.java */
    public class k implements Callable<C1915b> {
        public final /* synthetic */ s5.v C;

        public k(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1915b call() throws Exception {
            C1915b c1915b = null;
            Cursor cursorC = w5.b.c(C1634f.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "bookmark_id");
                int iD2 = w5.a.d(cursorC, "chat_id");
                int iD3 = w5.a.d(cursorC, "chat_log_id");
                int iD4 = w5.a.d(cursorC, "chat_message_type");
                int iD5 = w5.a.d(cursorC, "bookmark_memo");
                if (cursorC.moveToFirst()) {
                    c1915b = new C1915b(cursorC.getLong(iD), cursorC.getLong(iD2), cursorC.getLong(iD3), C1634f.this.c.b(cursorC.getInt(iD4)), cursorC.isNull(iD5) ? null : cursorC.getString(iD5));
                }
                return c1915b;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    public C1634f(s5.s sVar) {
        this.a = sVar;
        this.b = new c(sVar);
        this.d = new d(sVar);
        this.e = new e(sVar);
        this.f = new C0210f(sVar);
    }

    public static List<Class<?>> p() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.InterfaceC1632e
    public void a(long j2) {
        this.a.f();
        z5.l lVarB = this.d.b();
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
            this.d.h(lVarB);
        }
    }

    @Override // as.InterfaceC1632e
    public Object b(long j2, String str, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new h(str, j2), continuation);
    }

    @Override // as.InterfaceC1632e
    public void c(long j2) {
        this.a.f();
        z5.l lVarB = this.d.b();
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
            this.d.h(lVarB);
        }
    }

    @Override // as.InterfaceC1632e
    public void d(long j2) {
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

    @Override // as.InterfaceC1632e
    public void e(List<Long> list) {
        this.a.f();
        StringBuilder sbB = w5.e.b();
        sbB.append("delete from chat_log_bookmarks where chat_log_id in (");
        w5.e.a(sbB, list.size());
        sbB.append(")");
        z5.l lVarJ = this.a.j(sbB.toString());
        Iterator<Long> it = list.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            lVarJ.i1(i2, it.next().longValue());
            i2++;
        }
        this.a.g();
        try {
            lVarJ.X();
            this.a.K();
        } finally {
            this.a.m();
        }
    }

    @Override // as.InterfaceC1632e
    public Object f(long j2, Continuation<? super List<C1915b>> continuation) {
        s5.v vVarE = s5.v.e("select * from chat_log_bookmarks where chat_id = ?", 1);
        vVarE.i1(1, j2);
        return androidx.room.a.b(this.a, false, w5.b.a(), new i(vVarE), continuation);
    }

    @Override // as.InterfaceC1632e
    public Object g(Continuation<? super Integer> continuation) {
        s5.v vVarE = s5.v.e("select count(*) from chat_log_bookmarks", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new a(vVarE), continuation);
    }

    @Override // as.InterfaceC1632e
    public uy0.g<List<C1915b>> h(long j2) {
        s5.v vVarE = s5.v.e("select * from chat_log_bookmarks where chat_id = ? ORDER BY bookmark_id DESC", 1);
        vVarE.i1(1, j2);
        return androidx.room.a.a(this.a, false, new String[]{"chat_log_bookmarks"}, new j(vVarE));
    }

    @Override // as.InterfaceC1632e
    public Object i(int i2, int i3, Continuation<? super Integer> continuation) {
        s5.v vVarE = s5.v.e("\n        SELECT count(*) FROM (\n            SELECT chat_id FROM chat_log_bookmarks\n            GROUP BY chat_id\n            HAVING count(*) >= ? AND count(*) <= ?\n        )\n        ", 2);
        vVarE.i1(1, i2);
        vVarE.i1(2, i3);
        return androidx.room.a.b(this.a, false, w5.b.a(), new b(vVarE), continuation);
    }

    @Override // as.InterfaceC1632e
    public Object j(C1915b c1915b, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new g(c1915b), continuation);
    }

    @Override // as.InterfaceC1632e
    public Object k(long j2, long j3, Continuation<? super C1915b> continuation) {
        s5.v vVarE = s5.v.e("select * from chat_log_bookmarks where chat_id = ? AND chat_log_id = ?", 2);
        vVarE.i1(1, j2);
        vVarE.i1(2, j3);
        return androidx.room.a.b(this.a, false, w5.b.a(), new k(vVarE), continuation);
    }
}
