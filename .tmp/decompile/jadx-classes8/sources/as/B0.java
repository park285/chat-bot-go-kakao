package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import fr.S2EventEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: S2EventDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class B0 implements A0 {
    public final s5.s a;

    public B0(s5.s sVar) {
        this.a = sVar;
    }

    public static List<Class<?>> c() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.A0
    public List<S2EventEntity> a(int i) {
        s5.v vVarE = s5.v.e("SELECT * FROM s2_events LIMIT ?", 1);
        vVarE.i1(1, i);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "_id");
            int iD2 = w5.a.d(cursorC, "date");
            int iD3 = w5.a.d(cursorC, "page_id");
            int iD4 = w5.a.d(cursorC, "action_id");
            int iD5 = w5.a.d(cursorC, "metadata");
            int iD6 = w5.a.d(cursorC, "time_stamp");
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                arrayList.add(new S2EventEntity(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.isNull(iD2) ? null : cursorC.getString(iD2), cursorC.isNull(iD3) ? null : cursorC.getString(iD3), cursorC.isNull(iD4) ? null : Integer.valueOf(cursorC.getInt(iD4)), cursorC.isNull(iD5) ? null : cursorC.getString(iD5), cursorC.getLong(iD6)));
            }
            return arrayList;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.A0
    public void b(List<Long> list) {
        this.a.f();
        StringBuilder sbB = w5.e.b();
        sbB.append("DELETE FROM s2_events WHERE _id IN (");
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
}
