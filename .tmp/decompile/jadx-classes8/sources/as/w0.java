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
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: RecentlyEmoticonDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class w0 extends t0 {
    public final s5.s b;
    public final s5.j<cs.E> c;
    public final s5.B d;

    /* JADX INFO: compiled from: RecentlyEmoticonDao_Impl.java */
    public class a implements Callable<Unit> {
        public final /* synthetic */ int[] C;
        public final /* synthetic */ int D;

        public a(int[] iArr, int i) {
            this.C = iArr;
            this.D = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("\n");
            sbB.append("        DELETE FROM recently_emoticons");
            sbB.append("\n");
            sbB.append("        WHERE emoticon_id IN (");
            sbB.append("\n");
            sbB.append("            SELECT emoticon_id FROM recently_emoticons");
            sbB.append("\n");
            sbB.append("            WHERE item_category IN (");
            int length = this.C.length;
            w5.e.a(sbB, length);
            sbB.append(")");
            sbB.append("\n");
            sbB.append("            ORDER BY last_used_at ASC");
            sbB.append("\n");
            sbB.append("            LIMIT ");
            sbB.append("?");
            sbB.append("\n");
            sbB.append("        )");
            sbB.append("\n");
            sbB.append("    ");
            z5.l lVarJ = w0.this.b.j(sbB.toString());
            int length2 = this.C.length;
            int i = 1;
            for (int i2 = 0; i2 < length2; i2++) {
                lVarJ.i1(i, r1[i2]);
                i++;
            }
            lVarJ.i1(length + 1, this.D);
            w0.this.b.g();
            try {
                lVarJ.X();
                w0.this.b.K();
                return Unit.a;
            } finally {
                w0.this.b.m();
            }
        }
    }

    /* JADX INFO: compiled from: RecentlyEmoticonDao_Impl.java */
    public class b extends s5.j<cs.E> {
        public b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `recently_emoticons` (`emoticon_id`,`last_used_at`,`count_used`,`v`,`item_id`,`item_category`) VALUES (?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.E e) {
            if (e.getEmoticonId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, e.getEmoticonId().longValue());
            }
            if (e.getLastUsedAt() == null) {
                lVar.N1(2);
            } else {
                lVar.i1(2, e.getLastUsedAt().longValue());
            }
            if (e.getCountUsed() == null) {
                lVar.N1(3);
            } else {
                lVar.i1(3, e.getCountUsed().intValue());
            }
            if (e.getV() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, e.getV());
            }
            if (e.getItemCode() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, e.getItemCode());
            }
            lVar.i1(6, e.getItemCategory());
        }
    }

    /* JADX INFO: compiled from: RecentlyEmoticonDao_Impl.java */
    public class c extends s5.B {
        public c(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM recently_emoticons";
        }
    }

    /* JADX INFO: compiled from: RecentlyEmoticonDao_Impl.java */
    public class d implements Callable<Unit> {
        public final /* synthetic */ List C;

        public d(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            w0.this.b.g();
            try {
                w0.this.c.j(this.C);
                w0.this.b.K();
                return Unit.a;
            } finally {
                w0.this.b.m();
            }
        }
    }

    /* JADX INFO: compiled from: RecentlyEmoticonDao_Impl.java */
    public class e implements Callable<Unit> {
        public e() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = w0.this.d.b();
            try {
                w0.this.b.g();
                try {
                    lVarB.X();
                    w0.this.b.K();
                    return Unit.a;
                } finally {
                    w0.this.b.m();
                }
            } finally {
                w0.this.d.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: RecentlyEmoticonDao_Impl.java */
    public class f implements Callable<List<cs.E>> {
        public final /* synthetic */ s5.v C;

        public f(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<cs.E> call() throws Exception {
            Cursor cursorC = w5.b.c(w0.this.b, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "emoticon_id");
                int iD2 = w5.a.d(cursorC, "last_used_at");
                int iD3 = w5.a.d(cursorC, "count_used");
                int iD4 = w5.a.d(cursorC, "v");
                int iD5 = w5.a.d(cursorC, "item_id");
                int iD6 = w5.a.d(cursorC, "item_category");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new cs.E(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.isNull(iD2) ? null : Long.valueOf(cursorC.getLong(iD2)), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.isNull(iD4) ? null : cursorC.getString(iD4), cursorC.isNull(iD5) ? null : cursorC.getString(iD5), cursorC.getInt(iD6)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: compiled from: RecentlyEmoticonDao_Impl.java */
    public class g implements Callable<List<cs.E>> {
        public final /* synthetic */ s5.v C;

        public g(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<cs.E> call() throws Exception {
            Cursor cursorC = w5.b.c(w0.this.b, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "emoticon_id");
                int iD2 = w5.a.d(cursorC, "last_used_at");
                int iD3 = w5.a.d(cursorC, "count_used");
                int iD4 = w5.a.d(cursorC, "v");
                int iD5 = w5.a.d(cursorC, "item_id");
                int iD6 = w5.a.d(cursorC, "item_category");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new cs.E(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.isNull(iD2) ? null : Long.valueOf(cursorC.getLong(iD2)), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.isNull(iD4) ? null : cursorC.getString(iD4), cursorC.isNull(iD5) ? null : cursorC.getString(iD5), cursorC.getInt(iD6)));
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

    /* JADX INFO: compiled from: RecentlyEmoticonDao_Impl.java */
    public class h implements Callable<List<cs.E>> {
        public final /* synthetic */ s5.v C;

        public h(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<cs.E> call() throws Exception {
            Cursor cursorC = w5.b.c(w0.this.b, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "emoticon_id");
                int iD2 = w5.a.d(cursorC, "last_used_at");
                int iD3 = w5.a.d(cursorC, "count_used");
                int iD4 = w5.a.d(cursorC, "v");
                int iD5 = w5.a.d(cursorC, "item_id");
                int iD6 = w5.a.d(cursorC, "item_category");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new cs.E(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.isNull(iD2) ? null : Long.valueOf(cursorC.getLong(iD2)), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.isNull(iD4) ? null : cursorC.getString(iD4), cursorC.isNull(iD5) ? null : cursorC.getString(iD5), cursorC.getInt(iD6)));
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

    /* JADX INFO: compiled from: RecentlyEmoticonDao_Impl.java */
    public class i implements Callable<Integer> {
        public final /* synthetic */ s5.v C;

        public i(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            Cursor cursorC = w5.b.c(w0.this.b, this.C, false, (CancellationSignal) null);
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

    /* JADX INFO: compiled from: RecentlyEmoticonDao_Impl.java */
    public class j implements Callable<Unit> {
        public final /* synthetic */ List C;

        public j(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("DELETE FROM recently_emoticons WHERE item_id IN (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = w0.this.b.j(sbB.toString());
            Iterator it = this.C.iterator();
            int i = 1;
            while (it.hasNext()) {
                lVarJ.S0(i, (String) it.next());
                i++;
            }
            w0.this.b.g();
            try {
                lVarJ.X();
                w0.this.b.K();
                return Unit.a;
            } finally {
                w0.this.b.m();
            }
        }
    }

    public w0(s5.s sVar) {
        this.b = sVar;
        this.c = new b(sVar);
        this.d = new c(sVar);
    }

    public static List<Class<?>> t() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.t0
    public Object a(Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.b, true, new e(), continuation);
    }

    @Override // as.t0
    public Object b(List<String> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.b, true, new j(list), continuation);
    }

    @Override // as.t0
    public Object c(final List<? extends HM.s> list, final int i2, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.b, new Function1() { // from class: as.v0
            public final Object invoke(Object obj) {
                return this.C.u(list, i2, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // as.t0
    public Object e(int i2, int[] iArr, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.b, true, new a(iArr, i2), continuation);
    }

    @Override // as.t0
    public Object f(Continuation<? super List<cs.E>> continuation) {
        s5.v vVarE = s5.v.e("SELECT DISTINCT * FROM recently_emoticons WHERE item_id != 1100001 ORDER BY last_used_at DESC ", 0);
        return androidx.room.a.b(this.b, false, w5.b.a(), new f(vVarE), continuation);
    }

    @Override // as.t0
    public uy0.g<List<cs.E>> g() {
        return androidx.room.a.a(this.b, false, new String[]{"recently_emoticons"}, new g(s5.v.e("SELECT DISTINCT * FROM recently_emoticons WHERE item_id != 1100001 ORDER BY last_used_at DESC ", 0)));
    }

    @Override // as.t0
    public Object h(int[] iArr, Continuation<? super Integer> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT COUNT(*) FROM recently_emoticons WHERE item_category IN (");
        int length = iArr.length;
        w5.e.a(sbB, length);
        sbB.append(")");
        s5.v vVarE = s5.v.e(sbB.toString(), length);
        int i2 = 1;
        for (int i3 : iArr) {
            vVarE.i1(i2, i3);
            i2++;
        }
        return androidx.room.a.b(this.b, false, w5.b.a(), new i(vVarE), continuation);
    }

    @Override // as.t0
    public uy0.g<List<cs.E>> i(int[] iArr, int i2) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT DISTINCT * FROM recently_emoticons WHERE item_id != 1100001  AND item_category IN (");
        int length = iArr.length;
        w5.e.a(sbB, length);
        sbB.append(") ORDER BY last_used_at DESC LIMIT (");
        sbB.append("?");
        sbB.append(")");
        int i3 = length + 1;
        s5.v vVarE = s5.v.e(sbB.toString(), i3);
        int i4 = 1;
        for (int i5 : iArr) {
            vVarE.i1(i4, i5);
            i4++;
        }
        vVarE.i1(i3, i2);
        return androidx.room.a.a(this.b, false, new String[]{"recently_emoticons"}, new h(vVarE));
    }

    @Override // as.t0
    public Object j(List<cs.E> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.b, true, new d(list), continuation);
    }

    @Override // as.t0
    public Object k(final List<cs.E> list, final List<? extends HM.s> list2, final int i2, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.b, new Function1() { // from class: as.u0
            public final Object invoke(Object obj) {
                return this.C.v(list, list2, i2, (Continuation) obj);
            }
        }, continuation);
    }

    public final /* synthetic */ Object u(List list, int i2, Continuation continuation) {
        return super.c(list, i2, continuation);
    }

    public final /* synthetic */ Object v(List list, List list2, int i2, Continuation continuation) {
        return super.k(list, list2, i2, continuation);
    }
}
