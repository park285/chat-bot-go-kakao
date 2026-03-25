package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SecretKeyInfoDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class D0 implements C0 {
    public final s5.s a;
    public final s5.j<cs.G> b;
    public final s5.B c;
    public final s5.B d;

    /* JADX INFO: compiled from: SecretKeyInfoDao_Impl.java */
    public class a extends s5.j<cs.G> {
        public a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR ABORT INTO `secret_key_info` (`_id`,`chat_id`,`secret_key_token`,`secret_key`,`create_at`) VALUES (?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.G g) {
            if (g.getId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, g.getId().longValue());
            }
            lVar.i1(2, g.getChatId());
            lVar.i1(3, g.getSecretKeyToken());
            if (g.getSecretKey() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, g.getSecretKey());
            }
            if (g.getCreateAt() == null) {
                lVar.N1(5);
            } else {
                lVar.i1(5, g.getCreateAt().longValue());
            }
        }
    }

    /* JADX INFO: compiled from: SecretKeyInfoDao_Impl.java */
    public class b extends s5.B {
        public b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM secret_key_info WHERE chat_id = ?";
        }
    }

    /* JADX INFO: compiled from: SecretKeyInfoDao_Impl.java */
    public class c extends s5.B {
        public c(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM secret_key_info WHERE create_at < ?";
        }
    }

    public D0(s5.s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
        this.c = new b(sVar);
        this.d = new c(sVar);
    }

    public static List<Class<?>> e() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.C0
    public int a(long j) {
        this.a.f();
        z5.l lVarB = this.c.b();
        lVarB.i1(1, j);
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
            this.c.h(lVarB);
        }
    }

    @Override // as.C0
    public long b(cs.G g) {
        this.a.f();
        this.a.g();
        try {
            long jM = this.b.m(g);
            this.a.K();
            return jM;
        } finally {
            this.a.m();
        }
    }

    @Override // as.C0
    public cs.G c(long j, long j2) {
        s5.v vVarE = s5.v.e("SELECT * FROM secret_key_info WHERE chat_id = ? AND secret_key_token = ?", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        this.a.f();
        cs.G g = null;
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "_id");
            int iD2 = w5.a.d(cursorC, "chat_id");
            int iD3 = w5.a.d(cursorC, "secret_key_token");
            int iD4 = w5.a.d(cursorC, "secret_key");
            int iD5 = w5.a.d(cursorC, "create_at");
            if (cursorC.moveToFirst()) {
                g = new cs.G(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.getLong(iD3), cursorC.isNull(iD4) ? null : cursorC.getString(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)));
            }
            return g;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.C0
    public int d(long j) {
        this.a.f();
        z5.l lVarB = this.d.b();
        lVarB.i1(1, j);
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
            this.d.h(lVarB);
        }
    }
}
