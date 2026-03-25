package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import cs.EmoticonInstantKeywordEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: EmoticonInstantKeywordDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class D extends B {
    public final s5.s a;
    public final s5.j<EmoticonInstantKeywordEntity> b;
    public final s5.B c;

    /* JADX INFO: compiled from: EmoticonInstantKeywordDao_Impl.java */
    public class a extends s5.j<EmoticonInstantKeywordEntity> {
        public a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `emoticon_instant_keyword` (`_id`,`kid`,`last_used_at`,`use_count`,`v`) VALUES (?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, EmoticonInstantKeywordEntity emoticonInstantKeywordEntity) {
            if (emoticonInstantKeywordEntity.getId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, emoticonInstantKeywordEntity.getId().longValue());
            }
            lVar.i1(2, emoticonInstantKeywordEntity.getKid());
            lVar.i1(3, emoticonInstantKeywordEntity.getLastUsedAt());
            lVar.i1(4, emoticonInstantKeywordEntity.getUseCount());
            if (emoticonInstantKeywordEntity.getV() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, emoticonInstantKeywordEntity.getV());
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonInstantKeywordDao_Impl.java */
    public class b extends s5.B {
        public b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM emoticon_instant_keyword";
        }
    }

    /* JADX INFO: compiled from: EmoticonInstantKeywordDao_Impl.java */
    public class c implements Callable<Unit> {
        public final /* synthetic */ List C;

        public c(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            D.this.a.g();
            try {
                D.this.b.j(this.C);
                D.this.a.K();
                return Unit.a;
            } finally {
                D.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonInstantKeywordDao_Impl.java */
    public class d implements Callable<Unit> {
        public d() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = D.this.c.b();
            try {
                D.this.a.g();
                try {
                    lVarB.X();
                    D.this.a.K();
                    return Unit.a;
                } finally {
                    D.this.a.m();
                }
            } finally {
                D.this.c.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonInstantKeywordDao_Impl.java */
    public class e implements Callable<List<EmoticonInstantKeywordEntity>> {
        public final /* synthetic */ s5.v C;

        public e(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<EmoticonInstantKeywordEntity> call() throws Exception {
            Cursor cursorC = w5.b.c(D.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "kid");
                int iD3 = w5.a.d(cursorC, "last_used_at");
                int iD4 = w5.a.d(cursorC, "use_count");
                int iD5 = w5.a.d(cursorC, "v");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new EmoticonInstantKeywordEntity(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getInt(iD2), cursorC.getLong(iD3), cursorC.getInt(iD4), cursorC.isNull(iD5) ? null : cursorC.getString(iD5)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    public D(s5.s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
        this.c = new b(sVar);
    }

    public static List<Class<?>> k() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.B
    public Object a(Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new d(), continuation);
    }

    @Override // as.B
    public Object b(long j, Continuation<? super List<EmoticonInstantKeywordEntity>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM emoticon_instant_keyword WHERE last_used_at >= ? ORDER BY last_used_at DESC ", 1);
        vVarE.i1(1, j);
        return androidx.room.a.b(this.a, false, w5.b.a(), new e(vVarE), continuation);
    }

    @Override // as.B
    public Object c(List<EmoticonInstantKeywordEntity> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new c(list), continuation);
    }

    @Override // as.B
    public Object d(final List<EmoticonInstantKeywordEntity> list, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: as.C
            public final Object invoke(Object obj) {
                return this.C.l(list, (Continuation) obj);
            }
        }, continuation);
    }

    public final /* synthetic */ Object l(List list, Continuation continuation) {
        return super.d(list, continuation);
    }
}
