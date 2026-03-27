package fr;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import s5.j;
import s5.s;
import s5.v;
import z5.l;

/* JADX INFO: renamed from: fr.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: S2EventDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2518b implements InterfaceC2517a {
    public final s a;
    public final j<S2EventEntity> b;

    /* JADX INFO: renamed from: fr.b$a */
    /* JADX INFO: compiled from: S2EventDao_Impl.java */
    public class a extends j<S2EventEntity> {
        public a(s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR ABORT INTO `s2_events` (`_id`,`date`,`page_id`,`action_id`,`metadata`,`time_stamp`) VALUES (?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(l lVar, S2EventEntity s2EventEntity) {
            if (s2EventEntity.getId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, s2EventEntity.getId().longValue());
            }
            if (s2EventEntity.getDate() == null) {
                lVar.N1(2);
            } else {
                lVar.S0(2, s2EventEntity.getDate());
            }
            if (s2EventEntity.getPageId() == null) {
                lVar.N1(3);
            } else {
                lVar.S0(3, s2EventEntity.getPageId());
            }
            if (s2EventEntity.getActionId() == null) {
                lVar.N1(4);
            } else {
                lVar.i1(4, s2EventEntity.getActionId().intValue());
            }
            if (s2EventEntity.getMetadata() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, s2EventEntity.getMetadata());
            }
            lVar.i1(6, s2EventEntity.getTimestamp());
        }
    }

    /* JADX INFO: renamed from: fr.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: S2EventDao_Impl.java */
    public class CallableC0358b implements Callable<Unit> {
        public final /* synthetic */ Collection C;

        public CallableC0358b(Collection collection) {
            this.C = collection;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            C2518b.this.a.g();
            try {
                C2518b.this.b.j(this.C);
                C2518b.this.a.K();
                return Unit.a;
            } finally {
                C2518b.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: fr.b$c */
    /* JADX INFO: compiled from: S2EventDao_Impl.java */
    public class c implements Callable<List<S2EventEntity>> {
        public final /* synthetic */ v C;

        public c(v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<S2EventEntity> call() throws Exception {
            Cursor cursorC = w5.b.c(C2518b.this.a, this.C, false, (CancellationSignal) null);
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
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: fr.b$d */
    /* JADX INFO: compiled from: S2EventDao_Impl.java */
    public class d implements Callable<Unit> {
        public final /* synthetic */ List C;

        public d(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("DELETE FROM s2_events WHERE _id IN (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            l lVarJ = C2518b.this.a.j(sbB.toString());
            Iterator it = this.C.iterator();
            int i = 1;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            C2518b.this.a.g();
            try {
                lVarJ.X();
                C2518b.this.a.K();
                return Unit.a;
            } finally {
                C2518b.this.a.m();
            }
        }
    }

    public C2518b(s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
    }

    public static List<Class<?>> f() {
        return Collections.EMPTY_LIST;
    }

    @Override // fr.InterfaceC2517a
    public Object a(Collection<S2EventEntity> collection, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new CallableC0358b(collection), continuation);
    }

    @Override // fr.InterfaceC2517a
    public Object b(int i, Continuation<? super List<S2EventEntity>> continuation) {
        v vVarE = v.e("SELECT * FROM s2_events LIMIT ?", 1);
        vVarE.i1(1, i);
        return androidx.room.a.b(this.a, false, w5.b.a(), new c(vVarE), continuation);
    }

    @Override // fr.InterfaceC2517a
    public Object e(List<Long> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new d(list), continuation);
    }
}
