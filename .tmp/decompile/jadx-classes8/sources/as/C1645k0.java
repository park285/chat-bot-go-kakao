package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: as.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OpenChatBotCommandDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1645k0 extends AbstractC1643j0 {
    public final s5.s b;
    public final s5.j<cs.y> c;
    public final s5.i<cs.y> d;
    public final s5.B e;
    public final s5.B f;
    public final s5.B g;

    /* JADX INFO: renamed from: as.k0$a */
    /* JADX INFO: compiled from: OpenChatBotCommandDao_Impl.java */
    public class a extends s5.j<cs.y> {
        public a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `openchat_bot_command` (`id`,`bot_id`,`chat_id`,`link_id`,`name`,`description`,`revision`,`updated_at`) VALUES (?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.y yVar) {
            lVar.S0(1, yVar.getId());
            lVar.i1(2, yVar.getBotId());
            lVar.i1(3, yVar.getChatId());
            lVar.i1(4, yVar.getLinkId());
            lVar.S0(5, yVar.getName());
            if (yVar.getDescription() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, yVar.getDescription());
            }
            lVar.i1(7, yVar.getRevision());
            lVar.i1(8, yVar.getUpdatedAt());
        }
    }

    /* JADX INFO: renamed from: as.k0$b */
    /* JADX INFO: compiled from: OpenChatBotCommandDao_Impl.java */
    public class b extends s5.i<cs.y> {
        public b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE OR ABORT `openchat_bot_command` SET `id` = ?,`bot_id` = ?,`chat_id` = ?,`link_id` = ?,`name` = ?,`description` = ?,`revision` = ?,`updated_at` = ? WHERE `id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.y yVar) {
            lVar.S0(1, yVar.getId());
            lVar.i1(2, yVar.getBotId());
            lVar.i1(3, yVar.getChatId());
            lVar.i1(4, yVar.getLinkId());
            lVar.S0(5, yVar.getName());
            if (yVar.getDescription() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, yVar.getDescription());
            }
            lVar.i1(7, yVar.getRevision());
            lVar.i1(8, yVar.getUpdatedAt());
            lVar.S0(9, yVar.getId());
        }
    }

    /* JADX INFO: renamed from: as.k0$c */
    /* JADX INFO: compiled from: OpenChatBotCommandDao_Impl.java */
    public class c extends s5.B {
        public c(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM openchat_bot_command WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: as.k0$d */
    /* JADX INFO: compiled from: OpenChatBotCommandDao_Impl.java */
    public class d extends s5.B {
        public d(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM openchat_bot_command WHERE chat_id=? AND link_Id=? ";
        }
    }

    /* JADX INFO: renamed from: as.k0$e */
    /* JADX INFO: compiled from: OpenChatBotCommandDao_Impl.java */
    public class e extends s5.B {
        public e(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM openchat_bot_command WHERE chat_id=?";
        }
    }

    public C1645k0(s5.s sVar) {
        this.b = sVar;
        this.c = new a(sVar);
        this.d = new b(sVar);
        this.e = new c(sVar);
        this.f = new d(sVar);
        this.g = new e(sVar);
    }

    public static List<Class<?>> i() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.AbstractC1643j0
    public void a(String str) {
        this.b.f();
        z5.l lVarB = this.e.b();
        lVarB.S0(1, str);
        try {
            this.b.g();
            try {
                lVarB.X();
                this.b.K();
            } finally {
                this.b.m();
            }
        } finally {
            this.e.h(lVarB);
        }
    }

    @Override // as.AbstractC1643j0
    public void b(long j, long j2) {
        this.b.f();
        z5.l lVarB = this.f.b();
        lVarB.i1(1, j);
        lVarB.i1(2, j2);
        try {
            this.b.g();
            try {
                lVarB.X();
                this.b.K();
            } finally {
                this.b.m();
            }
        } finally {
            this.f.h(lVarB);
        }
    }

    @Override // as.AbstractC1643j0
    public void c(long j) {
        this.b.f();
        z5.l lVarB = this.g.b();
        lVarB.i1(1, j);
        try {
            this.b.g();
            try {
                lVarB.X();
                this.b.K();
            } finally {
                this.b.m();
            }
        } finally {
            this.g.h(lVarB);
        }
    }

    @Override // as.AbstractC1643j0
    public cs.y d(String str) {
        s5.v vVarE = s5.v.e("SELECT * FROM openchat_bot_command WHERE id=?", 1);
        vVarE.S0(1, str);
        this.b.f();
        cs.y yVar = null;
        Cursor cursorC = w5.b.c(this.b, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "id");
            int iD2 = w5.a.d(cursorC, "bot_id");
            int iD3 = w5.a.d(cursorC, "chat_id");
            int iD4 = w5.a.d(cursorC, "link_id");
            int iD5 = w5.a.d(cursorC, "name");
            int iD6 = w5.a.d(cursorC, "description");
            int iD7 = w5.a.d(cursorC, "revision");
            int iD8 = w5.a.d(cursorC, "updated_at");
            if (cursorC.moveToFirst()) {
                yVar = new cs.y(cursorC.getString(iD), cursorC.getLong(iD2), cursorC.getLong(iD3), cursorC.getLong(iD4), cursorC.getString(iD5), cursorC.isNull(iD6) ? null : cursorC.getString(iD6), cursorC.getLong(iD7), cursorC.getLong(iD8));
            }
            return yVar;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.AbstractC1643j0
    public List<cs.y> e(long j) {
        s5.v vVarE = s5.v.e("SELECT * FROM openchat_bot_command WHERE link_Id=? ORDER BY updated_at DESC", 1);
        vVarE.i1(1, j);
        this.b.f();
        Cursor cursorC = w5.b.c(this.b, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "id");
            int iD2 = w5.a.d(cursorC, "bot_id");
            int iD3 = w5.a.d(cursorC, "chat_id");
            int iD4 = w5.a.d(cursorC, "link_id");
            int iD5 = w5.a.d(cursorC, "name");
            int iD6 = w5.a.d(cursorC, "description");
            int iD7 = w5.a.d(cursorC, "revision");
            int iD8 = w5.a.d(cursorC, "updated_at");
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                arrayList.add(new cs.y(cursorC.getString(iD), cursorC.getLong(iD2), cursorC.getLong(iD3), cursorC.getLong(iD4), cursorC.getString(iD5), cursorC.isNull(iD6) ? null : cursorC.getString(iD6), cursorC.getLong(iD7), cursorC.getLong(iD8)));
            }
            return arrayList;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.AbstractC1643j0
    public List<cs.y> f(String str, long j) {
        s5.v vVarE = s5.v.e("SELECT * FROM openchat_bot_command WHERE UPPER(name)=UPPER(?) AND link_Id=? ORDER BY updated_at DESC", 2);
        vVarE.S0(1, str);
        vVarE.i1(2, j);
        this.b.f();
        Cursor cursorC = w5.b.c(this.b, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "id");
            int iD2 = w5.a.d(cursorC, "bot_id");
            int iD3 = w5.a.d(cursorC, "chat_id");
            int iD4 = w5.a.d(cursorC, "link_id");
            int iD5 = w5.a.d(cursorC, "name");
            int iD6 = w5.a.d(cursorC, "description");
            int iD7 = w5.a.d(cursorC, "revision");
            int iD8 = w5.a.d(cursorC, "updated_at");
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                arrayList.add(new cs.y(cursorC.getString(iD), cursorC.getLong(iD2), cursorC.getLong(iD3), cursorC.getLong(iD4), cursorC.getString(iD5), cursorC.isNull(iD6) ? null : cursorC.getString(iD6), cursorC.getLong(iD7), cursorC.getLong(iD8)));
            }
            return arrayList;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.AbstractC1643j0
    public void g(cs.y yVar) {
        this.b.f();
        this.b.g();
        try {
            this.c.k(yVar);
            this.b.K();
        } finally {
            this.b.m();
        }
    }

    @Override // as.AbstractC1643j0
    public void h(cs.y yVar) {
        this.b.f();
        this.b.g();
        try {
            this.d.j(yVar);
            this.b.K();
        } finally {
            this.b.m();
        }
    }
}
