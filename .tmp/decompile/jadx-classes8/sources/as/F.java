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

/* JADX INFO: compiled from: EmoticonItemDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class F extends E {
    public final s5.s a;
    public final s5.j<cs.u> b;
    public final s5.B c;
    public final s5.B d;

    /* JADX INFO: compiled from: EmoticonItemDao_Impl.java */
    public class a implements Callable<cs.u> {
        public final /* synthetic */ s5.v C;

        public a(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public cs.u call() throws Exception {
            cs.u uVar = null;
            Cursor cursorC = w5.b.c(F.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "id");
                int iD2 = w5.a.d(cursorC, "category");
                int iD3 = w5.a.d(cursorC, "set_order");
                int iD4 = w5.a.d(cursorC, "enc");
                int iD5 = w5.a.d(cursorC, "v");
                if (cursorC.moveToFirst()) {
                    uVar = new cs.u(cursorC.getString(iD), cursorC.getInt(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.isNull(iD4) ? null : Integer.valueOf(cursorC.getInt(iD4)), cursorC.isNull(iD5) ? null : cursorC.getString(iD5));
                }
                return uVar;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonItemDao_Impl.java */
    public class b implements Callable<List<cs.u>> {
        public final /* synthetic */ s5.v C;

        public b(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<cs.u> call() throws Exception {
            Cursor cursorC = w5.b.c(F.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "id");
                int iD2 = w5.a.d(cursorC, "category");
                int iD3 = w5.a.d(cursorC, "set_order");
                int iD4 = w5.a.d(cursorC, "enc");
                int iD5 = w5.a.d(cursorC, "v");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new cs.u(cursorC.getString(iD), cursorC.getInt(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.isNull(iD4) ? null : Integer.valueOf(cursorC.getInt(iD4)), cursorC.isNull(iD5) ? null : cursorC.getString(iD5)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonItemDao_Impl.java */
    public class c implements Callable<List<cs.u>> {
        public final /* synthetic */ s5.v C;

        public c(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<cs.u> call() throws Exception {
            Cursor cursorC = w5.b.c(F.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "id");
                int iD2 = w5.a.d(cursorC, "category");
                int iD3 = w5.a.d(cursorC, "set_order");
                int iD4 = w5.a.d(cursorC, "enc");
                int iD5 = w5.a.d(cursorC, "v");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new cs.u(cursorC.getString(iD), cursorC.getInt(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.isNull(iD4) ? null : Integer.valueOf(cursorC.getInt(iD4)), cursorC.isNull(iD5) ? null : cursorC.getString(iD5)));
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

    /* JADX INFO: compiled from: EmoticonItemDao_Impl.java */
    public class d implements Callable<Unit> {
        public final /* synthetic */ List C;

        public d(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("DELETE FROM item WHERE id IN (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = F.this.a.j(sbB.toString());
            Iterator it = this.C.iterator();
            int i = 1;
            while (it.hasNext()) {
                lVarJ.S0(i, (String) it.next());
                i++;
            }
            F.this.a.g();
            try {
                lVarJ.X();
                F.this.a.K();
                return Unit.a;
            } finally {
                F.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonItemDao_Impl.java */
    public class e extends s5.j<cs.u> {
        public e(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `item` (`id`,`category`,`set_order`,`enc`,`v`) VALUES (?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.u uVar) {
            lVar.S0(1, uVar.getItemCode());
            lVar.i1(2, uVar.getCategoryValue());
            if (uVar.getOrder() == null) {
                lVar.N1(3);
            } else {
                lVar.i1(3, uVar.getOrder().intValue());
            }
            if (uVar.getEnc() == null) {
                lVar.N1(4);
            } else {
                lVar.i1(4, uVar.getEnc().intValue());
            }
            if (uVar.getV() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, uVar.getV());
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonItemDao_Impl.java */
    public class f extends s5.B {
        public f(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM item WHERE id == ?";
        }
    }

    /* JADX INFO: compiled from: EmoticonItemDao_Impl.java */
    public class g extends s5.B {
        public g(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM item";
        }
    }

    /* JADX INFO: compiled from: EmoticonItemDao_Impl.java */
    public class h implements Callable<Unit> {
        public final /* synthetic */ cs.u C;

        public h(cs.u uVar) {
            this.C = uVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            F.this.a.g();
            try {
                F.this.b.k(this.C);
                F.this.a.K();
                return Unit.a;
            } finally {
                F.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonItemDao_Impl.java */
    public class i implements Callable<Unit> {
        public final /* synthetic */ List C;

        public i(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            F.this.a.g();
            try {
                F.this.b.j(this.C);
                F.this.a.K();
                return Unit.a;
            } finally {
                F.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonItemDao_Impl.java */
    public class j implements Callable<Integer> {
        public j() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            z5.l lVarB = F.this.d.b();
            try {
                F.this.a.g();
                try {
                    Integer numValueOf = Integer.valueOf(lVarB.X());
                    F.this.a.K();
                    return numValueOf;
                } finally {
                    F.this.a.m();
                }
            } finally {
                F.this.d.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonItemDao_Impl.java */
    public class k implements Callable<List<cs.u>> {
        public final /* synthetic */ s5.v C;

        public k(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<cs.u> call() throws Exception {
            Cursor cursorC = w5.b.c(F.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "id");
                int iD2 = w5.a.d(cursorC, "category");
                int iD3 = w5.a.d(cursorC, "set_order");
                int iD4 = w5.a.d(cursorC, "enc");
                int iD5 = w5.a.d(cursorC, "v");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new cs.u(cursorC.getString(iD), cursorC.getInt(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.isNull(iD4) ? null : Integer.valueOf(cursorC.getInt(iD4)), cursorC.isNull(iD5) ? null : cursorC.getString(iD5)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonItemDao_Impl.java */
    public class l implements Callable<List<cs.u>> {
        public final /* synthetic */ s5.v C;

        public l(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<cs.u> call() throws Exception {
            Cursor cursorC = w5.b.c(F.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "id");
                int iD2 = w5.a.d(cursorC, "category");
                int iD3 = w5.a.d(cursorC, "set_order");
                int iD4 = w5.a.d(cursorC, "enc");
                int iD5 = w5.a.d(cursorC, "v");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new cs.u(cursorC.getString(iD), cursorC.getInt(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.isNull(iD4) ? null : Integer.valueOf(cursorC.getInt(iD4)), cursorC.isNull(iD5) ? null : cursorC.getString(iD5)));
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

    public F(s5.s sVar) {
        this.a = sVar;
        this.b = new e(sVar);
        this.c = new f(sVar);
        this.d = new g(sVar);
    }

    public static List<Class<?>> m() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.E
    public Object a(Continuation<? super Integer> continuation) {
        return androidx.room.a.c(this.a, true, new j(), continuation);
    }

    @Override // as.E
    public Object b(List<String> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new d(list), continuation);
    }

    @Override // as.E
    public uy0.g<List<cs.u>> c(int[] iArr) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT * FROM item WHERE id != 1100001 AND v IS NOT NULL AND category IN (");
        int length = iArr.length;
        w5.e.a(sbB, length);
        sbB.append(") ORDER BY set_order ASC");
        s5.v vVarE = s5.v.e(sbB.toString(), length);
        int i2 = 1;
        for (int i3 : iArr) {
            vVarE.i1(i2, i3);
            i2++;
        }
        return androidx.room.a.a(this.a, false, new String[]{"item"}, new c(vVarE));
    }

    @Override // as.E
    public Object d(Continuation<? super List<cs.u>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM item WHERE id != 1100001 AND v IS NOT NULL AND category NOT IN (0, 22) ORDER BY set_order ASC", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new k(vVarE), continuation);
    }

    @Override // as.E
    public uy0.g<List<cs.u>> e() {
        return androidx.room.a.a(this.a, false, new String[]{"item"}, new l(s5.v.e("SELECT * FROM item WHERE id != 1100001 AND v IS NOT NULL AND category NOT IN (0, 22) ORDER BY set_order ASC", 0)));
    }

    @Override // as.E
    public Object f(cs.u uVar, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new h(uVar), continuation);
    }

    @Override // as.E
    public Object g(List<cs.u> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new i(list), continuation);
    }

    @Override // as.E
    public Object h(int[] iArr, Continuation<? super List<cs.u>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT * FROM item WHERE id != 1100001 AND v IS NOT NULL AND category IN (");
        int length = iArr.length;
        w5.e.a(sbB, length);
        sbB.append(") ORDER BY set_order ASC");
        s5.v vVarE = s5.v.e(sbB.toString(), length);
        int i2 = 1;
        for (int i3 : iArr) {
            vVarE.i1(i2, i3);
            i2++;
        }
        return androidx.room.a.b(this.a, false, w5.b.a(), new b(vVarE), continuation);
    }

    @Override // as.E
    public Object i(String str, Continuation<? super cs.u> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM item WHERE id == ?", 1);
        vVarE.S0(1, str);
        return androidx.room.a.b(this.a, false, w5.b.a(), new a(vVarE), continuation);
    }
}
