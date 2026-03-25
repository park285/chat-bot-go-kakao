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

/* JADX INFO: renamed from: as.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicRecentPlayListDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1641i0 implements InterfaceC1639h0 {
    public final s5.s a;
    public final s5.j<cs.x> b;
    public final s5.B c;

    /* JADX INFO: renamed from: as.i0$a */
    /* JADX INFO: compiled from: MusicRecentPlayListDao_Impl.java */
    public class a extends s5.j<cs.x> {
        public a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR IGNORE INTO `music_recent_playlist` (`_id`,`title`,`writer`,`thumbnails`,`song_count`,`song_ids`,`created_at`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.x xVar) {
            lVar.i1(1, xVar.getId());
            lVar.S0(2, xVar.getTitle());
            lVar.S0(3, xVar.getWriter());
            lVar.S0(4, xVar.getThumbnails());
            lVar.i1(5, xVar.getSongCount());
            lVar.S0(6, xVar.getSongIds());
            lVar.i1(7, xVar.getCreatedAt());
        }
    }

    /* JADX INFO: renamed from: as.i0$b */
    /* JADX INFO: compiled from: MusicRecentPlayListDao_Impl.java */
    public class b extends s5.B {
        public b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM music_recent_playlist WHERE _id = ?";
        }
    }

    /* JADX INFO: renamed from: as.i0$c */
    /* JADX INFO: compiled from: MusicRecentPlayListDao_Impl.java */
    public class c implements Callable<Unit> {
        public final /* synthetic */ cs.x C;

        public c(cs.x xVar) {
            this.C = xVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            C1641i0.this.a.g();
            try {
                C1641i0.this.b.k(this.C);
                C1641i0.this.a.K();
                return Unit.a;
            } finally {
                C1641i0.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: as.i0$d */
    /* JADX INFO: compiled from: MusicRecentPlayListDao_Impl.java */
    public class d implements Callable<List<cs.x>> {
        public final /* synthetic */ s5.v C;

        public d(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<cs.x> call() throws Exception {
            Cursor cursorC = w5.b.c(C1641i0.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "title");
                int iD3 = w5.a.d(cursorC, "writer");
                int iD4 = w5.a.d(cursorC, "thumbnails");
                int iD5 = w5.a.d(cursorC, "song_count");
                int iD6 = w5.a.d(cursorC, "song_ids");
                int iD7 = w5.a.d(cursorC, "created_at");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new cs.x(cursorC.getLong(iD), cursorC.getString(iD2), cursorC.getString(iD3), cursorC.getString(iD4), cursorC.getInt(iD5), cursorC.getString(iD6), cursorC.getLong(iD7)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.i0$e */
    /* JADX INFO: compiled from: MusicRecentPlayListDao_Impl.java */
    public class e implements Callable<Unit> {
        public final /* synthetic */ List C;

        public e(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("DELETE FROM music_recent_playlist WHERE _id IN (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = C1641i0.this.a.j(sbB.toString());
            Iterator it = this.C.iterator();
            int i = 1;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            C1641i0.this.a.g();
            try {
                lVarJ.X();
                C1641i0.this.a.K();
                return Unit.a;
            } finally {
                C1641i0.this.a.m();
            }
        }
    }

    public C1641i0(s5.s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
        this.c = new b(sVar);
    }

    public static List<Class<?>> f() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.InterfaceC1639h0
    public Object a(cs.x xVar, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new c(xVar), continuation);
    }

    @Override // as.InterfaceC1639h0
    public Object b(int i, Continuation<? super List<cs.x>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM music_recent_playlist ORDER BY _id DESC LIMIT ?", 1);
        vVarE.i1(1, i);
        return androidx.room.a.b(this.a, false, w5.b.a(), new d(vVarE), continuation);
    }

    @Override // as.InterfaceC1639h0
    public Object c(List<Long> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new e(list), continuation);
    }
}
