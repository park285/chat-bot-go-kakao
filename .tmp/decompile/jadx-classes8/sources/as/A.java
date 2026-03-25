package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: EmoticonFavoriteDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class A extends AbstractC1700y {
    public final s5.s a;
    public final s5.j<cs.n> b;
    public final s5.B c;
    public final s5.B d;
    public final s5.B e;

    /* JADX INFO: compiled from: EmoticonFavoriteDao_Impl.java */
    public class a implements Callable<List<cs.n>> {
        public final /* synthetic */ s5.v C;

        public a(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<cs.n> call() throws Exception {
            Cursor cursorC = w5.b.c(A.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "item_id");
                int iD2 = w5.a.d(cursorC, "emot_idx");
                int iD3 = w5.a.d(cursorC, "item_resource");
                int iD4 = w5.a.d(cursorC, "v");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new cs.n(cursorC.getString(iD), cursorC.getInt(iD2), cursorC.isNull(iD3) ? null : cursorC.getString(iD3), cursorC.isNull(iD4) ? null : cursorC.getString(iD4)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonFavoriteDao_Impl.java */
    public class b implements Callable<List<String>> {
        public final /* synthetic */ s5.v C;

        public b(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<String> call() throws Exception {
            Cursor cursorC = w5.b.c(A.this.a, this.C, false, (CancellationSignal) null);
            try {
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(cursorC.getString(0));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonFavoriteDao_Impl.java */
    public class c implements Callable<List<cs.n>> {
        public final /* synthetic */ s5.v C;

        public c(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<cs.n> call() throws Exception {
            Cursor cursorC = w5.b.c(A.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "item_id");
                int iD2 = w5.a.d(cursorC, "emot_idx");
                int iD3 = w5.a.d(cursorC, "item_resource");
                int iD4 = w5.a.d(cursorC, "v");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new cs.n(cursorC.getString(iD), cursorC.getInt(iD2), cursorC.isNull(iD3) ? null : cursorC.getString(iD3), cursorC.isNull(iD4) ? null : cursorC.getString(iD4)));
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

    /* JADX INFO: compiled from: EmoticonFavoriteDao_Impl.java */
    public class d extends s5.j<cs.n> {
        public d(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `favorite_emoticons` (`item_id`,`emot_idx`,`item_resource`,`v`) VALUES (?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.n nVar) {
            lVar.S0(1, nVar.getItemCode());
            lVar.i1(2, nVar.getEmotIdx());
            if (nVar.getItemResource() == null) {
                lVar.N1(3);
            } else {
                lVar.S0(3, nVar.getItemResource());
            }
            if (nVar.getV() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, nVar.getV());
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonFavoriteDao_Impl.java */
    public class e extends s5.B {
        public e(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM favorite_emoticons";
        }
    }

    /* JADX INFO: compiled from: EmoticonFavoriteDao_Impl.java */
    public class f extends s5.B {
        public f(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM favorite_emoticons WHERE item_id = ? AND emot_idx = ?";
        }
    }

    /* JADX INFO: compiled from: EmoticonFavoriteDao_Impl.java */
    public class g extends s5.B {
        public g(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE favorite_emoticons SET v = ? WHERE item_id = ? AND emot_idx = ?";
        }
    }

    /* JADX INFO: compiled from: EmoticonFavoriteDao_Impl.java */
    public class h implements Callable<Unit> {
        public final /* synthetic */ List C;

        public h(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            A.this.a.g();
            try {
                A.this.b.j(this.C);
                A.this.a.K();
                return Unit.a;
            } finally {
                A.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonFavoriteDao_Impl.java */
    public class i implements Callable<Unit> {
        public final /* synthetic */ cs.n C;

        public i(cs.n nVar) {
            this.C = nVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            A.this.a.g();
            try {
                A.this.b.k(this.C);
                A.this.a.K();
                return Unit.a;
            } finally {
                A.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonFavoriteDao_Impl.java */
    public class j implements Callable<Unit> {
        public j() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = A.this.c.b();
            try {
                A.this.a.g();
                try {
                    lVarB.X();
                    A.this.a.K();
                    return Unit.a;
                } finally {
                    A.this.a.m();
                }
            } finally {
                A.this.c.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonFavoriteDao_Impl.java */
    public class k implements Callable<Unit> {
        public final /* synthetic */ String C;
        public final /* synthetic */ int D;

        public k(String str, int i) {
            this.C = str;
            this.D = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = A.this.d.b();
            lVarB.S0(1, this.C);
            lVarB.i1(2, this.D);
            try {
                A.this.a.g();
                try {
                    lVarB.X();
                    A.this.a.K();
                    return Unit.a;
                } finally {
                    A.this.a.m();
                }
            } finally {
                A.this.d.h(lVarB);
            }
        }
    }

    public A(s5.s sVar) {
        this.a = sVar;
        this.b = new d(sVar);
        this.c = new e(sVar);
        this.d = new f(sVar);
        this.e = new g(sVar);
    }

    public static List<Class<?>> p() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.AbstractC1700y
    public Object a(Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new j(), continuation);
    }

    @Override // as.AbstractC1700y
    public Object b(final List<cs.n> list, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: as.z
            public final Object invoke(Object obj) {
                return this.C.q(list, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // as.AbstractC1700y
    public Object d(String str, int i2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new k(str, i2), continuation);
    }

    @Override // as.AbstractC1700y
    public Object e(Continuation<? super List<cs.n>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM favorite_emoticons ORDER BY `rowid` DESC", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new a(vVarE), continuation);
    }

    @Override // as.AbstractC1700y
    public uy0.g<List<cs.n>> f() {
        return androidx.room.a.a(this.a, false, new String[]{"favorite_emoticons"}, new c(s5.v.e("SELECT * FROM favorite_emoticons ORDER BY `rowid` DESC", 0)));
    }

    @Override // as.AbstractC1700y
    public Object g(Continuation<? super List<String>> continuation) {
        s5.v vVarE = s5.v.e("Select DISTINCT item_id From favorite_emoticons ORDER By `rowid` DESC", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new b(vVarE), continuation);
    }

    @Override // as.AbstractC1700y
    public Object h(List<cs.n> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new h(list), continuation);
    }

    @Override // as.AbstractC1700y
    public Object i(cs.n nVar, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new i(nVar), continuation);
    }

    public final /* synthetic */ Object q(List list, Continuation continuation) {
        return super.b(list, continuation);
    }
}
