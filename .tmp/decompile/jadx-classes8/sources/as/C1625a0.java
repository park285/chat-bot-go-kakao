package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import as.X;
import cs.InAppBrowserUrlTitle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: as.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InAppBrowserUrlDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1625a0 implements X {
    public final s5.s a;
    public final s5.j<cs.s> b;
    public final s5.i<cs.s> c;
    public final s5.i<InAppBrowserUrlTitle> d;
    public final s5.B e;
    public final s5.B f;
    public final s5.B g;

    /* JADX INFO: renamed from: as.a0$a */
    /* JADX INFO: compiled from: InAppBrowserUrlDao_Impl.java */
    public class a implements Callable<Integer> {
        public final /* synthetic */ long C;

        public a(long j) {
            this.C = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            z5.l lVarB = C1625a0.this.e.b();
            lVarB.i1(1, this.C);
            try {
                C1625a0.this.a.g();
                try {
                    Integer numValueOf = Integer.valueOf(lVarB.X());
                    C1625a0.this.a.K();
                    return numValueOf;
                } finally {
                    C1625a0.this.a.m();
                }
            } finally {
                C1625a0.this.e.h(lVarB);
            }
        }
    }

    /* JADX INFO: renamed from: as.a0$b */
    /* JADX INFO: compiled from: InAppBrowserUrlDao_Impl.java */
    public class b implements Callable<Unit> {
        public b() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = C1625a0.this.f.b();
            try {
                C1625a0.this.a.g();
                try {
                    lVarB.X();
                    C1625a0.this.a.K();
                    return Unit.a;
                } finally {
                    C1625a0.this.a.m();
                }
            } finally {
                C1625a0.this.f.h(lVarB);
            }
        }
    }

    /* JADX INFO: renamed from: as.a0$c */
    /* JADX INFO: compiled from: InAppBrowserUrlDao_Impl.java */
    public class c implements Callable<Unit> {
        public final /* synthetic */ int C;

        public c(int i) {
            this.C = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = C1625a0.this.g.b();
            lVarB.i1(1, this.C);
            try {
                C1625a0.this.a.g();
                try {
                    lVarB.X();
                    C1625a0.this.a.K();
                    return Unit.a;
                } finally {
                    C1625a0.this.a.m();
                }
            } finally {
                C1625a0.this.g.h(lVarB);
            }
        }
    }

    /* JADX INFO: renamed from: as.a0$d */
    /* JADX INFO: compiled from: InAppBrowserUrlDao_Impl.java */
    public class d implements Callable<List<cs.s>> {
        public final /* synthetic */ s5.v C;

        public d(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<cs.s> call() throws Exception {
            Cursor cursorC = w5.b.c(C1625a0.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "title");
                int iD3 = w5.a.d(cursorC, "url");
                int iD4 = w5.a.d(cursorC, "created_at");
                int iD5 = w5.a.d(cursorC, "v");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new cs.s(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.isNull(iD2) ? null : cursorC.getString(iD2), cursorC.getString(iD3), cursorC.isNull(iD4) ? null : Long.valueOf(cursorC.getLong(iD4)), cursorC.isNull(iD5) ? null : cursorC.getString(iD5)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.a0$e */
    /* JADX INFO: compiled from: InAppBrowserUrlDao_Impl.java */
    public class e implements Callable<List<cs.s>> {
        public final /* synthetic */ s5.v C;

        public e(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<cs.s> call() throws Exception {
            Cursor cursorC = w5.b.c(C1625a0.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "title");
                int iD3 = w5.a.d(cursorC, "url");
                int iD4 = w5.a.d(cursorC, "created_at");
                int iD5 = w5.a.d(cursorC, "v");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new cs.s(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.isNull(iD2) ? null : cursorC.getString(iD2), cursorC.getString(iD3), cursorC.isNull(iD4) ? null : Long.valueOf(cursorC.getLong(iD4)), cursorC.isNull(iD5) ? null : cursorC.getString(iD5)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.a0$f */
    /* JADX INFO: compiled from: InAppBrowserUrlDao_Impl.java */
    public class f extends s5.j<cs.s> {
        public f(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR IGNORE INTO `inapp_browser_url` (`_id`,`title`,`url`,`created_at`,`v`) VALUES (?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.s sVar) {
            if (sVar.getId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, sVar.getId().longValue());
            }
            if (sVar.getTitle() == null) {
                lVar.N1(2);
            } else {
                lVar.S0(2, sVar.getTitle());
            }
            lVar.S0(3, sVar.getUrl());
            if (sVar.getCreatedAt() == null) {
                lVar.N1(4);
            } else {
                lVar.i1(4, sVar.getCreatedAt().longValue());
            }
            if (sVar.getV() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, sVar.getV());
            }
        }
    }

    /* JADX INFO: renamed from: as.a0$g */
    /* JADX INFO: compiled from: InAppBrowserUrlDao_Impl.java */
    public class g extends s5.i<cs.s> {
        public g(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM `inapp_browser_url` WHERE `_id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.s sVar) {
            if (sVar.getId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, sVar.getId().longValue());
            }
        }
    }

    /* JADX INFO: renamed from: as.a0$h */
    /* JADX INFO: compiled from: InAppBrowserUrlDao_Impl.java */
    public class h extends s5.i<InAppBrowserUrlTitle> {
        public h(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE OR ABORT `inapp_browser_url` SET `_id` = ?,`title` = ? WHERE `_id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, InAppBrowserUrlTitle inAppBrowserUrlTitle) {
            lVar.i1(1, inAppBrowserUrlTitle.getId());
            lVar.S0(2, inAppBrowserUrlTitle.getTitle());
            lVar.i1(3, inAppBrowserUrlTitle.getId());
        }
    }

    /* JADX INFO: renamed from: as.a0$i */
    /* JADX INFO: compiled from: InAppBrowserUrlDao_Impl.java */
    public class i extends s5.B {
        public i(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM inapp_browser_url WHERE _id = ?";
        }
    }

    /* JADX INFO: renamed from: as.a0$j */
    /* JADX INFO: compiled from: InAppBrowserUrlDao_Impl.java */
    public class j extends s5.B {
        public j(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM inapp_browser_url";
        }
    }

    /* JADX INFO: renamed from: as.a0$k */
    /* JADX INFO: compiled from: InAppBrowserUrlDao_Impl.java */
    public class k extends s5.B {
        public k(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM inapp_browser_url WHERE _id NOT IN (SELECT _id FROM inapp_browser_url ORDER BY created_at DESC LIMIT ?)";
        }
    }

    /* JADX INFO: renamed from: as.a0$l */
    /* JADX INFO: compiled from: InAppBrowserUrlDao_Impl.java */
    public class l implements Callable<Unit> {
        public final /* synthetic */ cs.s C;

        public l(cs.s sVar) {
            this.C = sVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            C1625a0.this.a.g();
            try {
                C1625a0.this.b.k(this.C);
                C1625a0.this.a.K();
                return Unit.a;
            } finally {
                C1625a0.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: as.a0$m */
    /* JADX INFO: compiled from: InAppBrowserUrlDao_Impl.java */
    public class m implements Callable<Unit> {
        public final /* synthetic */ cs.s[] C;

        public m(cs.s[] sVarArr) {
            this.C = sVarArr;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            C1625a0.this.a.g();
            try {
                C1625a0.this.c.l(this.C);
                C1625a0.this.a.K();
                return Unit.a;
            } finally {
                C1625a0.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: as.a0$n */
    /* JADX INFO: compiled from: InAppBrowserUrlDao_Impl.java */
    public class n implements Callable<Integer> {
        public final /* synthetic */ InAppBrowserUrlTitle C;

        public n(InAppBrowserUrlTitle inAppBrowserUrlTitle) {
            this.C = inAppBrowserUrlTitle;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            C1625a0.this.a.g();
            try {
                int iJ = C1625a0.this.d.j(this.C);
                C1625a0.this.a.K();
                return Integer.valueOf(iJ);
            } finally {
                C1625a0.this.a.m();
            }
        }
    }

    public C1625a0(s5.s sVar) {
        this.a = sVar;
        this.b = new f(sVar);
        this.c = new g(sVar);
        this.d = new h(sVar);
        this.e = new i(sVar);
        this.f = new j(sVar);
        this.g = new k(sVar);
    }

    public static List<Class<?>> t() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.X
    public Object a(Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new b(), continuation);
    }

    @Override // as.X
    public Object b(long j2, Continuation<? super Integer> continuation) {
        return androidx.room.a.c(this.a, true, new a(j2), continuation);
    }

    @Override // as.X
    public Object c(String str, Continuation<? super List<cs.s>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM inapp_browser_url WHERE url = ? ORDER BY created_at DESC", 1);
        vVarE.S0(1, str);
        return androidx.room.a.b(this.a, false, w5.b.a(), new d(vVarE), continuation);
    }

    @Override // as.X
    public Object d(final String str, final String str2, final boolean z, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: as.Z
            public final Object invoke(Object obj) {
                return this.C.u(str, str2, z, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // as.X
    public Object e(final String str, final String str2, Continuation<? super Boolean> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: as.Y
            public final Object invoke(Object obj) {
                return this.C.v(str, str2, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // as.X
    public Object f(int i2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new c(i2), continuation);
    }

    @Override // as.X
    public Object g(cs.s[] sVarArr, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new m(sVarArr), continuation);
    }

    @Override // as.X
    public Object h(InAppBrowserUrlTitle inAppBrowserUrlTitle, Continuation<? super Integer> continuation) {
        return androidx.room.a.c(this.a, true, new n(inAppBrowserUrlTitle), continuation);
    }

    @Override // as.X
    public Object i(int i2, Continuation<? super List<cs.s>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM inapp_browser_url ORDER BY created_at DESC LIMIT ?", 1);
        vVarE.i1(1, i2);
        return androidx.room.a.b(this.a, false, w5.b.a(), new e(vVarE), continuation);
    }

    @Override // as.X
    public Object j(cs.s sVar, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new l(sVar), continuation);
    }

    public final /* synthetic */ Object u(String str, String str2, boolean z, Continuation continuation) {
        return X.a.a(this, str, str2, z, continuation);
    }

    public final /* synthetic */ Object v(String str, String str2, Continuation continuation) {
        return X.a.b(this, str, str2, continuation);
    }
}
