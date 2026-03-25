package js;

import android.database.Cursor;
import android.os.CancellationSignal;
import cs.C1918e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import s5.B;
import s5.i;
import s5.j;
import s5.s;
import s5.v;
import z5.l;

/* JADX INFO: compiled from: ChatLogMetaDAO_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class c implements js.b {
    public final s a;
    public final j<C1918e> b;
    public final i<C1918e> c;
    public final B d;
    public final B e;
    public final B f;
    public final B g;
    public final B h;

    /* JADX INFO: compiled from: ChatLogMetaDAO_Impl.java */
    public class a extends j<C1918e> {
        public a(s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `chat_log_meta` (`chat_id`,`log_id`,`type`,`link_id`,`content`,`extra`,`revision`,`extra_revision`) VALUES (?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(l lVar, C1918e c1918e) {
            lVar.i1(1, c1918e.getChatId());
            lVar.i1(2, c1918e.getLogId());
            lVar.i1(3, c1918e.getType());
            lVar.i1(4, c1918e.getLinkId());
            lVar.S0(5, c1918e.getContent());
            if (c1918e.getExtra() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, c1918e.getExtra());
            }
            lVar.i1(7, c1918e.getRevision());
            lVar.i1(8, c1918e.getExtraRevision());
        }
    }

    /* JADX INFO: compiled from: ChatLogMetaDAO_Impl.java */
    public class b extends i<C1918e> {
        public b(s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE OR ABORT `chat_log_meta` SET `chat_id` = ?,`log_id` = ?,`type` = ?,`link_id` = ?,`content` = ?,`extra` = ?,`revision` = ?,`extra_revision` = ? WHERE `chat_id` = ? AND `log_id` = ? AND `type` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(l lVar, C1918e c1918e) {
            lVar.i1(1, c1918e.getChatId());
            lVar.i1(2, c1918e.getLogId());
            lVar.i1(3, c1918e.getType());
            lVar.i1(4, c1918e.getLinkId());
            lVar.S0(5, c1918e.getContent());
            if (c1918e.getExtra() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, c1918e.getExtra());
            }
            lVar.i1(7, c1918e.getRevision());
            lVar.i1(8, c1918e.getExtraRevision());
            lVar.i1(9, c1918e.getChatId());
            lVar.i1(10, c1918e.getLogId());
            lVar.i1(11, c1918e.getType());
        }
    }

    /* JADX INFO: renamed from: js.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChatLogMetaDAO_Impl.java */
    public class C0426c extends B {
        public C0426c(s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE chat_log_meta SET content = ?, revision = ? WHERE chat_id = ? AND log_id = ? AND type = ?";
        }
    }

    /* JADX INFO: compiled from: ChatLogMetaDAO_Impl.java */
    public class d extends B {
        public d(s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE chat_log_meta SET content = ?, extra = COALESCE(?, extra), revision = ?, extra_revision = COALESCE(?, extra_revision) WHERE chat_id = ? AND log_id = ? AND type = ?";
        }
    }

    /* JADX INFO: compiled from: ChatLogMetaDAO_Impl.java */
    public class e extends B {
        public e(s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM chat_log_meta WHERE log_id = ?";
        }
    }

    /* JADX INFO: compiled from: ChatLogMetaDAO_Impl.java */
    public class f extends B {
        public f(s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM chat_log_meta WHERE log_id = ? AND type = ?";
        }
    }

    /* JADX INFO: compiled from: ChatLogMetaDAO_Impl.java */
    public class g extends B {
        public g(s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM chat_log_meta WHERE chat_id = ?";
        }
    }

    public c(s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
        this.c = new b(sVar);
        this.d = new C0426c(sVar);
        this.e = new d(sVar);
        this.f = new e(sVar);
        this.g = new f(sVar);
        this.h = new g(sVar);
    }

    public static List<Class<?>> j() {
        return Collections.EMPTY_LIST;
    }

    @Override // js.b
    public void a(long j) {
        this.a.f();
        l lVarB = this.h.b();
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
            this.h.h(lVarB);
        }
    }

    @Override // js.b
    public int b(long j, long j2, int i, String str, String str2, long j3, Long l) {
        this.a.f();
        l lVarB = this.e.b();
        lVarB.S0(1, str);
        if (str2 == null) {
            lVarB.N1(2);
        } else {
            lVarB.S0(2, str2);
        }
        lVarB.i1(3, j3);
        if (l == null) {
            lVarB.N1(4);
        } else {
            lVarB.i1(4, l.longValue());
        }
        lVarB.i1(5, j);
        lVarB.i1(6, j2);
        lVarB.i1(7, i);
        try {
            this.a.g();
            try {
                int iX = lVarB.X();
                this.a.K();
                return iX;
            } finally {
                this.a.m();
            }
        } finally {
            this.e.h(lVarB);
        }
    }

    @Override // js.b
    public int c(long j, long j2, long j3) {
        v vVarE = v.e("SELECT COUNT(DISTINCT log_id) FROM chat_log_meta INDEXED BY chat_log_meta_index2 WHERE chat_id = ? AND revision >= ? AND revision <= ?", 3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            return cursorC.moveToFirst() ? cursorC.getInt(0) : 0;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // js.b
    public void d(C1918e c1918e) {
        this.a.f();
        this.a.g();
        try {
            this.b.k(c1918e);
            this.a.K();
        } finally {
            this.a.m();
        }
    }

    @Override // js.b
    public void e(List<Long> list) {
        this.a.f();
        StringBuilder sbB = w5.e.b();
        sbB.append("DELETE FROM chat_log_meta WHERE log_id IN (");
        w5.e.a(sbB, list.size());
        sbB.append(")");
        l lVarJ = this.a.j(sbB.toString());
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

    @Override // js.b
    public List<C1918e> f(long j, long j2, long j3) {
        v vVarE = v.e("SELECT * FROM chat_log_meta WHERE chat_id = ? AND log_id >= ? AND log_id <= ?", 3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "chat_id");
            int iD2 = w5.a.d(cursorC, "log_id");
            int iD3 = w5.a.d(cursorC, "type");
            int iD4 = w5.a.d(cursorC, "link_id");
            int iD5 = w5.a.d(cursorC, "content");
            int iD6 = w5.a.d(cursorC, "extra");
            int iD7 = w5.a.d(cursorC, "revision");
            int iD8 = w5.a.d(cursorC, "extra_revision");
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                arrayList.add(new C1918e(cursorC.getLong(iD), cursorC.getLong(iD2), cursorC.getInt(iD3), cursorC.getLong(iD4), cursorC.getString(iD5), cursorC.isNull(iD6) ? null : cursorC.getString(iD6), cursorC.getLong(iD7), cursorC.getLong(iD8)));
            }
            return arrayList;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // js.b
    public void g(long j, int i) {
        this.a.f();
        l lVarB = this.g.b();
        lVarB.i1(1, j);
        lVarB.i1(2, i);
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

    @Override // js.b
    public List<C1918e> h(long j, long j2) {
        v vVarE = v.e("SELECT * FROM chat_log_meta WHERE chat_id = ? AND log_id = ?", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "chat_id");
            int iD2 = w5.a.d(cursorC, "log_id");
            int iD3 = w5.a.d(cursorC, "type");
            int iD4 = w5.a.d(cursorC, "link_id");
            int iD5 = w5.a.d(cursorC, "content");
            int iD6 = w5.a.d(cursorC, "extra");
            int iD7 = w5.a.d(cursorC, "revision");
            int iD8 = w5.a.d(cursorC, "extra_revision");
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                arrayList.add(new C1918e(cursorC.getLong(iD), cursorC.getLong(iD2), cursorC.getInt(iD3), cursorC.getLong(iD4), cursorC.getString(iD5), cursorC.isNull(iD6) ? null : cursorC.getString(iD6), cursorC.getLong(iD7), cursorC.getLong(iD8)));
            }
            return arrayList;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // js.b
    public void i(long j) {
        this.a.f();
        l lVarB = this.f.b();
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
            this.f.h(lVarB);
        }
    }
}
