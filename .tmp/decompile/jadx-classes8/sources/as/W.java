package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: GeoLocationLogDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class W implements V {
    public final s5.s a;
    public final s5.j<cs.r> b;
    public final s5.B c;

    /* JADX INFO: compiled from: GeoLocationLogDao_Impl.java */
    public class a extends s5.j<cs.r> {
        public a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR ABORT INTO `geo_location_log` (`_id`,`usedAt`,`osVersion`,`purpose`) VALUES (nullif(?, 0),?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.r rVar) {
            lVar.i1(1, rVar.getId());
            lVar.i1(2, rVar.getUsedAt());
            lVar.S0(3, rVar.getOsVersion());
            lVar.S0(4, rVar.getPurpose());
        }
    }

    /* JADX INFO: compiled from: GeoLocationLogDao_Impl.java */
    public class b extends s5.B {
        public b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM geo_location_log";
        }
    }

    /* JADX INFO: compiled from: GeoLocationLogDao_Impl.java */
    public class c implements Callable<Unit> {
        public final /* synthetic */ cs.r C;

        public c(cs.r rVar) {
            this.C = rVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            W.this.a.g();
            try {
                W.this.b.k(this.C);
                W.this.a.K();
                return Unit.a;
            } finally {
                W.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: GeoLocationLogDao_Impl.java */
    public class d implements Callable<Unit> {
        public d() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = W.this.c.b();
            try {
                W.this.a.g();
                try {
                    lVarB.X();
                    W.this.a.K();
                    return Unit.a;
                } finally {
                    W.this.a.m();
                }
            } finally {
                W.this.c.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: GeoLocationLogDao_Impl.java */
    public class e implements Callable<List<cs.r>> {
        public final /* synthetic */ s5.v C;

        public e(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<cs.r> call() throws Exception {
            Cursor cursorC = w5.b.c(W.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "usedAt");
                int iD3 = w5.a.d(cursorC, "osVersion");
                int iD4 = w5.a.d(cursorC, "purpose");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new cs.r(cursorC.getLong(iD), cursorC.getLong(iD2), cursorC.getString(iD3), cursorC.getString(iD4)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    public W(s5.s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
        this.c = new b(sVar);
    }

    public static List<Class<?>> g() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.V
    public Object a(Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new d(), continuation);
    }

    @Override // as.V
    public Object b(cs.r rVar, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new c(rVar), continuation);
    }

    @Override // as.V
    public Object c(Continuation<? super List<cs.r>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM geo_location_log", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new e(vVarE), continuation);
    }
}
