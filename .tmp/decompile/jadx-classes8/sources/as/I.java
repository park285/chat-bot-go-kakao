package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import cs.ItemResourceEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: EmoticonItemResourceDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class I extends G {
    public final s5.s a;
    public final s5.j<ItemResourceEntity> b;
    public final s5.B c;
    public final s5.B d;

    /* JADX INFO: compiled from: EmoticonItemResourceDao_Impl.java */
    public class a implements Callable<Unit> {
        public final /* synthetic */ List C;

        public a(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("DELETE FROM item_resource WHERE item_id IN (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = I.this.a.j(sbB.toString());
            Iterator it = this.C.iterator();
            int i = 1;
            while (it.hasNext()) {
                lVarJ.S0(i, (String) it.next());
                i++;
            }
            I.this.a.g();
            try {
                lVarJ.X();
                I.this.a.K();
                return Unit.a;
            } finally {
                I.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonItemResourceDao_Impl.java */
    public class b extends s5.j<ItemResourceEntity> {
        public b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `item_resource` (`_id`,`item_category`,`item_id`,`enc`,`v`) VALUES (?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, ItemResourceEntity itemResourceEntity) {
            if (itemResourceEntity.getId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, itemResourceEntity.getId().longValue());
            }
            lVar.i1(2, itemResourceEntity.getItemCategory());
            lVar.S0(3, itemResourceEntity.getItemCode());
            if (itemResourceEntity.getEnc() == null) {
                lVar.N1(4);
            } else {
                lVar.i1(4, itemResourceEntity.getEnc().intValue());
            }
            if (itemResourceEntity.getV() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, itemResourceEntity.getV());
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonItemResourceDao_Impl.java */
    public class c extends s5.B {
        public c(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM item_resource";
        }
    }

    /* JADX INFO: compiled from: EmoticonItemResourceDao_Impl.java */
    public class d extends s5.B {
        public d(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM item_resource WHERE item_category = ? AND item_id = ?";
        }
    }

    /* JADX INFO: compiled from: EmoticonItemResourceDao_Impl.java */
    public class e implements Callable<Unit> {
        public final /* synthetic */ List C;

        public e(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            I.this.a.g();
            try {
                I.this.b.j(this.C);
                I.this.a.K();
                return Unit.a;
            } finally {
                I.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonItemResourceDao_Impl.java */
    public class f implements Callable<Integer> {
        public f() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            z5.l lVarB = I.this.c.b();
            try {
                I.this.a.g();
                try {
                    Integer numValueOf = Integer.valueOf(lVarB.X());
                    I.this.a.K();
                    return numValueOf;
                } finally {
                    I.this.a.m();
                }
            } finally {
                I.this.c.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonItemResourceDao_Impl.java */
    public class g implements Callable<Unit> {
        public final /* synthetic */ int C;
        public final /* synthetic */ String D;

        public g(int i, String str) {
            this.C = i;
            this.D = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = I.this.d.b();
            lVarB.i1(1, this.C);
            lVarB.S0(2, this.D);
            try {
                I.this.a.g();
                try {
                    lVarB.X();
                    I.this.a.K();
                    return Unit.a;
                } finally {
                    I.this.a.m();
                }
            } finally {
                I.this.d.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonItemResourceDao_Impl.java */
    public class h implements Callable<List<ItemResourceEntity>> {
        public final /* synthetic */ s5.v C;

        public h(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<ItemResourceEntity> call() throws Exception {
            Cursor cursorC = w5.b.c(I.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "item_category");
                int iD3 = w5.a.d(cursorC, "item_id");
                int iD4 = w5.a.d(cursorC, "enc");
                int iD5 = w5.a.d(cursorC, "v");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new ItemResourceEntity(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getInt(iD2), cursorC.getString(iD3), cursorC.isNull(iD4) ? null : Integer.valueOf(cursorC.getInt(iD4)), cursorC.isNull(iD5) ? null : cursorC.getString(iD5)));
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

    /* JADX INFO: compiled from: EmoticonItemResourceDao_Impl.java */
    public class i implements Callable<List<ItemResourceEntity>> {
        public final /* synthetic */ s5.v C;

        public i(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<ItemResourceEntity> call() throws Exception {
            Cursor cursorC = w5.b.c(I.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "item_category");
                int iD3 = w5.a.d(cursorC, "item_id");
                int iD4 = w5.a.d(cursorC, "enc");
                int iD5 = w5.a.d(cursorC, "v");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new ItemResourceEntity(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getInt(iD2), cursorC.getString(iD3), cursorC.isNull(iD4) ? null : Integer.valueOf(cursorC.getInt(iD4)), cursorC.isNull(iD5) ? null : cursorC.getString(iD5)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    public I(s5.s sVar) {
        this.a = sVar;
        this.b = new b(sVar);
        this.c = new c(sVar);
        this.d = new d(sVar);
    }

    public static List<Class<?>> o() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.G
    public Object a(Continuation<? super Integer> continuation) {
        return androidx.room.a.c(this.a, true, new f(), continuation);
    }

    @Override // as.G
    public Object b(final List<ItemResourceEntity> list, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: as.H
            public final Object invoke(Object obj) {
                return this.C.p(list, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // as.G
    public Object d(List<String> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new a(list), continuation);
    }

    @Override // as.G
    public Object e(String str, int i2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new g(i2, str), continuation);
    }

    @Override // as.G
    public Object f(String str, Continuation<? super List<ItemResourceEntity>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM item_resource WHERE item_id = ? AND v IS NOT NULL", 1);
        vVarE.S0(1, str);
        return androidx.room.a.b(this.a, false, w5.b.a(), new i(vVarE), continuation);
    }

    @Override // as.G
    public uy0.g<List<ItemResourceEntity>> g() {
        return androidx.room.a.a(this.a, false, new String[]{"item_resource"}, new h(s5.v.e("SELECT * FROM item_resource WHERE v IS NOT NULL", 0)));
    }

    @Override // as.G
    public Object h(List<ItemResourceEntity> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new e(list), continuation);
    }

    public final /* synthetic */ Object p(List list, Continuation continuation) {
        return super.b(list, continuation);
    }
}
