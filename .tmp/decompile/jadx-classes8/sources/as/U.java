package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.EmptyResultSetException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FilePathDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class U extends T {
    public final s5.s a;
    public final s5.j<cs.o> b;
    public final s5.i<cs.o> c;
    public final s5.B d;
    public final s5.B e;

    /* JADX INFO: compiled from: FilePathDao_Impl.java */
    public class a implements Callable<cs.o> {
        public final /* synthetic */ s5.v C;

        public a(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public cs.o call() throws Exception {
            cs.o oVar = null;
            String string = null;
            Cursor cursorC = w5.b.c(U.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "token");
                int iD2 = w5.a.d(cursorC, "name");
                int iD3 = w5.a.d(cursorC, "path");
                int iD4 = w5.a.d(cursorC, "v");
                if (cursorC.moveToFirst()) {
                    String string2 = cursorC.getString(iD);
                    String string3 = cursorC.getString(iD2);
                    String string4 = cursorC.getString(iD3);
                    if (!cursorC.isNull(iD4)) {
                        string = cursorC.getString(iD4);
                    }
                    oVar = new cs.o(string2, string3, string4, string);
                }
                if (oVar != null) {
                    return oVar;
                }
                throw new EmptyResultSetException("Query returned empty result set: " + this.C.a());
            } finally {
                cursorC.close();
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    /* JADX INFO: compiled from: FilePathDao_Impl.java */
    public class b extends s5.j<cs.o> {
        public b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `file_path` (`token`,`name`,`path`,`v`) VALUES (?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.o oVar) {
            lVar.S0(1, oVar.getKageToken());
            lVar.S0(2, oVar.getName());
            lVar.S0(3, oVar.getPath());
            if (oVar.getV() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, oVar.getV());
            }
        }
    }

    /* JADX INFO: compiled from: FilePathDao_Impl.java */
    public class c extends s5.i<cs.o> {
        public c(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE OR ABORT `file_path` SET `token` = ?,`name` = ?,`path` = ?,`v` = ? WHERE `token` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.o oVar) {
            lVar.S0(1, oVar.getKageToken());
            lVar.S0(2, oVar.getName());
            lVar.S0(3, oVar.getPath());
            if (oVar.getV() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, oVar.getV());
            }
            lVar.S0(5, oVar.getKageToken());
        }
    }

    /* JADX INFO: compiled from: FilePathDao_Impl.java */
    public class d extends s5.B {
        public d(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM file_path WHERE token = ?";
        }
    }

    /* JADX INFO: compiled from: FilePathDao_Impl.java */
    public class e extends s5.B {
        public e(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM file_path";
        }
    }

    /* JADX INFO: compiled from: FilePathDao_Impl.java */
    public class f implements Callable<Void> {
        public final /* synthetic */ String C;

        public f(String str) {
            this.C = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            z5.l lVarB = U.this.d.b();
            lVarB.S0(1, this.C);
            try {
                U.this.a.g();
                try {
                    lVarB.X();
                    U.this.a.K();
                    U.this.d.h(lVarB);
                    return null;
                } finally {
                    U.this.a.m();
                }
            } catch (Throwable th) {
                U.this.d.h(lVarB);
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: FilePathDao_Impl.java */
    public class g implements Callable<Integer> {
        public final /* synthetic */ s5.v C;

        public g(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            Cursor cursorC = w5.b.c(U.this.a, this.C, false, (CancellationSignal) null);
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

    /* JADX INFO: compiled from: FilePathDao_Impl.java */
    public class h implements Callable<String> {
        public final /* synthetic */ s5.v C;

        public h(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String call() throws Exception {
            String string = null;
            Cursor cursorC = w5.b.c(U.this.a, this.C, false, (CancellationSignal) null);
            try {
                if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                    string = cursorC.getString(0);
                }
                if (string != null) {
                    return string;
                }
                throw new EmptyResultSetException("Query returned empty result set: " + this.C.a());
            } finally {
                cursorC.close();
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    public U(s5.s sVar) {
        this.a = sVar;
        this.b = new b(sVar);
        this.c = new c(sVar);
        this.d = new d(sVar);
        this.e = new e(sVar);
    }

    public static List<Class<?>> i() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.T
    public Kw0.b a(String str) {
        return Kw0.b.j(new f(str));
    }

    @Override // as.T
    public Object b(Continuation<? super Integer> continuation) {
        s5.v vVarE = s5.v.e("SELECT count() FROM file_path", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new g(vVarE), continuation);
    }

    @Override // as.T
    public Kw0.v<String> c(String str) {
        s5.v vVarE = s5.v.e("SELECT path FROM file_path WHERE token = ?", 1);
        vVarE.S0(1, str);
        return s5.y.a(new h(vVarE));
    }

    @Override // as.T
    public Kw0.v<cs.o> d(String str) {
        s5.v vVarE = s5.v.e("SELECT * FROM file_path WHERE token = ?", 1);
        vVarE.S0(1, str);
        return s5.y.a(new a(vVarE));
    }

    @Override // as.T
    public void e(cs.o oVar) {
        this.a.f();
        this.a.g();
        try {
            this.b.k(oVar);
            this.a.K();
        } finally {
            this.a.m();
        }
    }

    @Override // as.T
    public void f(List<cs.o> list) {
        this.a.f();
        this.a.g();
        try {
            this.b.j(list);
            this.a.K();
        } finally {
            this.a.m();
        }
    }
}
