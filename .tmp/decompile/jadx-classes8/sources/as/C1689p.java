package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import cs.C1919f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: as.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogSearchDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1689p implements InterfaceC1687o {
    public final s5.s a;
    public final s5.j<C1919f> b;
    public final s5.B c;
    public final s5.B d;
    public final s5.B e;

    /* JADX INFO: renamed from: as.p$a */
    /* JADX INFO: compiled from: ChatLogSearchDao_Impl.java */
    public class a extends s5.j<C1919f> {
        public a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `chat_log_search` (`id`,`type`,`chat_id`,`user_id`,`created_at`,`deleted_at`,`searchable_text`,`mention_ids`) VALUES (?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, C1919f c1919f) {
            lVar.i1(1, c1919f.getChatLogId());
            if (c1919f.getType() == null) {
                lVar.N1(2);
            } else {
                lVar.i1(2, c1919f.getType().intValue());
            }
            lVar.i1(3, c1919f.getChatId());
            if (c1919f.getUserId() == null) {
                lVar.N1(4);
            } else {
                lVar.i1(4, c1919f.getUserId().longValue());
            }
            if (c1919f.getCreatedAt() == null) {
                lVar.N1(5);
            } else {
                lVar.i1(5, c1919f.getCreatedAt().longValue());
            }
            if (c1919f.getDeletedAt() == null) {
                lVar.N1(6);
            } else {
                lVar.i1(6, c1919f.getDeletedAt().longValue());
            }
            if (c1919f.getSearchableText() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, c1919f.getSearchableText());
            }
            if (c1919f.getMentionIds() == null) {
                lVar.N1(8);
            } else {
                lVar.S0(8, c1919f.getMentionIds());
            }
        }
    }

    /* JADX INFO: renamed from: as.p$b */
    /* JADX INFO: compiled from: ChatLogSearchDao_Impl.java */
    public class b extends s5.B {
        public b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM chat_log_search where id = ?";
        }
    }

    /* JADX INFO: renamed from: as.p$c */
    /* JADX INFO: compiled from: ChatLogSearchDao_Impl.java */
    public class c extends s5.B {
        public c(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM chat_log_search where chat_id = ?";
        }
    }

    /* JADX INFO: renamed from: as.p$d */
    /* JADX INFO: compiled from: ChatLogSearchDao_Impl.java */
    public class d extends s5.B {
        public d(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE from chat_log_search";
        }
    }

    /* JADX INFO: renamed from: as.p$e */
    /* JADX INFO: compiled from: ChatLogSearchDao_Impl.java */
    public class e implements Callable<List<C1919f>> {
        public final /* synthetic */ s5.v C;

        public e(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1919f> call() throws Exception {
            Cursor cursorC = w5.b.c(C1689p.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "id");
                int iD2 = w5.a.d(cursorC, "type");
                int iD3 = w5.a.d(cursorC, "chat_id");
                int iD4 = w5.a.d(cursorC, "user_id");
                int iD5 = w5.a.d(cursorC, "created_at");
                int iD6 = w5.a.d(cursorC, "deleted_at");
                int iD7 = w5.a.d(cursorC, "searchable_text");
                int iD8 = w5.a.d(cursorC, "mention_ids");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new C1919f(cursorC.getLong(iD), cursorC.isNull(iD2) ? null : Integer.valueOf(cursorC.getInt(iD2)), cursorC.getLong(iD3), cursorC.isNull(iD4) ? null : Long.valueOf(cursorC.getLong(iD4)), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6)), cursorC.isNull(iD7) ? null : cursorC.getString(iD7), cursorC.isNull(iD8) ? null : cursorC.getString(iD8)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.p$f */
    /* JADX INFO: compiled from: ChatLogSearchDao_Impl.java */
    public class f implements Callable<List<C1919f>> {
        public final /* synthetic */ z5.j C;

        public f(z5.j jVar) {
            this.C = jVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1919f> call() throws Exception {
            Cursor cursorC = w5.b.c(C1689p.this.a, this.C, false, (CancellationSignal) null);
            try {
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(C1689p.this.m(cursorC));
                }
                return arrayList;
            } finally {
                cursorC.close();
            }
        }
    }

    public C1689p(s5.s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
        this.c = new b(sVar);
        this.d = new c(sVar);
        this.e = new d(sVar);
    }

    public static List<Class<?>> n() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.InterfaceC1687o
    public void a(long j) {
        this.a.f();
        z5.l lVarB = this.c.b();
        lVarB.i1(1, j);
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.c.h(lVarB);
        }
    }

    @Override // as.InterfaceC1687o
    public int b() {
        s5.v vVarE = s5.v.e("SELECT COUNT(*) FROM chat_log_search", 0);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            return cursorC.moveToFirst() ? cursorC.getInt(0) : 0;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.InterfaceC1687o
    public void c(List<Long> list) {
        this.a.f();
        StringBuilder sbB = w5.e.b();
        sbB.append("DELETE FROM chat_log_search where id IN (");
        w5.e.a(sbB, list.size());
        sbB.append(")");
        z5.l lVarJ = this.a.j(sbB.toString());
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            lVarJ.i1(i, it.next().longValue());
            i++;
        }
        this.a.g();
        try {
            lVarJ.X();
            this.a.K();
        } finally {
            this.a.m();
        }
    }

    @Override // as.InterfaceC1687o
    public void d() {
        this.a.f();
        z5.l lVarB = this.e.b();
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

    @Override // as.InterfaceC1687o
    public void e(long j) {
        this.a.f();
        z5.l lVarB = this.d.b();
        lVarB.i1(1, j);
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

    @Override // as.InterfaceC1687o
    public long f() {
        s5.v vVarE = s5.v.e("SELECT MIN(created_at) as minCreateAt FROM chat_log_search", 0);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            return cursorC.moveToFirst() ? cursorC.getLong(0) : 0L;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.InterfaceC1687o
    public Object g(z5.j jVar, Continuation<? super List<C1919f>> continuation) {
        return androidx.room.a.b(this.a, false, w5.b.a(), new f(jVar), continuation);
    }

    @Override // as.InterfaceC1687o
    public void h(C1919f c1919f) {
        this.a.f();
        this.a.g();
        try {
            this.b.k(c1919f);
            this.a.K();
        } finally {
            this.a.m();
        }
    }

    @Override // as.InterfaceC1687o
    public Object i(String str, int i, int i2, Continuation<? super List<C1919f>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM chat_log_search  WHERE searchable_text LIKE '%!'||?||'%' ESCAPE '!' AND deleted_at = 0 ORDER BY created_at DESC limit ? offset ?", 3);
        vVarE.S0(1, str);
        vVarE.i1(2, i);
        vVarE.i1(3, i2);
        return androidx.room.a.b(this.a, false, w5.b.a(), new e(vVarE), continuation);
    }

    @Override // as.InterfaceC1687o
    public void j(List<C1919f> list) {
        this.a.f();
        this.a.g();
        try {
            this.b.j(list);
            this.a.K();
        } finally {
            this.a.m();
        }
    }

    public final C1919f m(Cursor cursor) {
        int iC = w5.a.c(cursor, "id");
        int iC2 = w5.a.c(cursor, "type");
        int iC3 = w5.a.c(cursor, "chat_id");
        int iC4 = w5.a.c(cursor, "user_id");
        int iC5 = w5.a.c(cursor, "created_at");
        int iC6 = w5.a.c(cursor, "deleted_at");
        int iC7 = w5.a.c(cursor, "searchable_text");
        int iC8 = w5.a.c(cursor, "mention_ids");
        long j = iC == -1 ? 0L : cursor.getLong(iC);
        String string = null;
        Integer numValueOf = (iC2 == -1 || cursor.isNull(iC2)) ? null : Integer.valueOf(cursor.getInt(iC2));
        long j2 = iC3 != -1 ? cursor.getLong(iC3) : 0L;
        Long lValueOf = (iC4 == -1 || cursor.isNull(iC4)) ? null : Long.valueOf(cursor.getLong(iC4));
        Long lValueOf2 = (iC5 == -1 || cursor.isNull(iC5)) ? null : Long.valueOf(cursor.getLong(iC5));
        Long lValueOf3 = (iC6 == -1 || cursor.isNull(iC6)) ? null : Long.valueOf(cursor.getLong(iC6));
        String string2 = (iC7 == -1 || cursor.isNull(iC7)) ? null : cursor.getString(iC7);
        if (iC8 != -1 && !cursor.isNull(iC8)) {
            string = cursor.getString(iC8);
        }
        return new C1919f(j, numValueOf, j2, lValueOf, lValueOf2, lValueOf3, string2, string);
    }
}
