package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import cs.C1923j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: EmoticonKeywordDictionaryDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class L extends J {
    public final s5.s a;
    public final s5.j<C1923j> b;
    public final s5.B c;

    /* JADX INFO: compiled from: EmoticonKeywordDictionaryDao_Impl.java */
    public class a extends s5.j<C1923j> {
        public a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `emoticon_keyword_dictionary` (`keyword_id`,`keyword`,`matching_texts`,`hint_icon`,`related_ids`,`v`) VALUES (?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, C1923j c1923j) {
            lVar.i1(1, c1923j.getKeywordId());
            lVar.S0(2, c1923j.getKeyword());
            lVar.S0(3, c1923j.getMatchingTexts());
            if (c1923j.getHintIcon() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, c1923j.getHintIcon());
            }
            lVar.S0(5, c1923j.getRelatedIds());
            if (c1923j.getV() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, c1923j.getV());
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonKeywordDictionaryDao_Impl.java */
    public class b extends s5.B {
        public b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM emoticon_keyword_dictionary";
        }
    }

    /* JADX INFO: compiled from: EmoticonKeywordDictionaryDao_Impl.java */
    public class c implements Callable<Unit> {
        public final /* synthetic */ List C;

        public c(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            L.this.a.g();
            try {
                L.this.b.j(this.C);
                L.this.a.K();
                return Unit.a;
            } finally {
                L.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonKeywordDictionaryDao_Impl.java */
    public class d implements Callable<Unit> {
        public d() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = L.this.c.b();
            try {
                L.this.a.g();
                try {
                    lVarB.X();
                    L.this.a.K();
                    return Unit.a;
                } finally {
                    L.this.a.m();
                }
            } finally {
                L.this.c.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonKeywordDictionaryDao_Impl.java */
    public class e implements Callable<List<C1923j>> {
        public final /* synthetic */ s5.v C;

        public e(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1923j> call() throws Exception {
            Cursor cursorC = w5.b.c(L.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "keyword_id");
                int iD2 = w5.a.d(cursorC, "keyword");
                int iD3 = w5.a.d(cursorC, "matching_texts");
                int iD4 = w5.a.d(cursorC, "hint_icon");
                int iD5 = w5.a.d(cursorC, "related_ids");
                int iD6 = w5.a.d(cursorC, "v");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new C1923j(cursorC.getInt(iD), cursorC.getString(iD2), cursorC.getString(iD3), cursorC.isNull(iD4) ? null : cursorC.getString(iD4), cursorC.getString(iD5), cursorC.isNull(iD6) ? null : cursorC.getString(iD6)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: compiled from: EmoticonKeywordDictionaryDao_Impl.java */
    public class f implements Callable<Unit> {
        public final /* synthetic */ List C;

        public f(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("DELETE FROM emoticon_keyword_dictionary WHERE keyword_id IN (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = L.this.a.j(sbB.toString());
            Iterator it = this.C.iterator();
            int i = 1;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Integer) it.next()).intValue());
                i++;
            }
            L.this.a.g();
            try {
                lVarJ.X();
                L.this.a.K();
                return Unit.a;
            } finally {
                L.this.a.m();
            }
        }
    }

    public L(s5.s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
        this.c = new b(sVar);
    }

    public static List<Class<?>> l() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.J
    public Object a(Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new d(), continuation);
    }

    @Override // as.J
    public Object b(List<Integer> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new f(list), continuation);
    }

    @Override // as.J
    public Object c(Continuation<? super List<C1923j>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM emoticon_keyword_dictionary", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new e(vVarE), continuation);
    }

    @Override // as.J
    public Object d(List<C1923j> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new c(list), continuation);
    }

    @Override // as.J
    public Object e(final List<C1923j> list, final boolean z, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: as.K
            public final Object invoke(Object obj) {
                return this.C.m(list, z, (Continuation) obj);
            }
        }, continuation);
    }

    public final /* synthetic */ Object m(List list, boolean z, Continuation continuation) {
        return super.e(list, z, continuation);
    }
}
