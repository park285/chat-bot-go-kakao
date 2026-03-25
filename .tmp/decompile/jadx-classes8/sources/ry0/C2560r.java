package ry0;

import android.database.Cursor;
import android.os.CancellationSignal;
import cs.I;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import s5.B;
import s5.s;
import s5.v;

/* JADX INFO: renamed from: gs.r, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UrlLogDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2560r implements InterfaceC2555p {
    public final s a;
    public final s5.j<I> b;
    public final s5.i<I> c;
    public final B d;
    public final B e;
    public final B f;
    public final s5.k<I> g;

    /* JADX INFO: renamed from: gs.r$a */
    /* JADX INFO: compiled from: UrlLogDao_Impl.java */
    public class a implements Callable<Unit> {
        public final /* synthetic */ I C;

        public a(I i) {
            this.C = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            C2560r.this.a.g();
            try {
                C2560r.this.c.j(this.C);
                C2560r.this.a.K();
                return Unit.a;
            } finally {
                C2560r.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: gs.r$b */
    /* JADX INFO: compiled from: UrlLogDao_Impl.java */
    public class b implements Callable<Unit> {
        public final /* synthetic */ I C;

        public b(I i) {
            this.C = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            C2560r.this.a.g();
            try {
                C2560r.this.g.c(this.C);
                C2560r.this.a.K();
                return Unit.a;
            } finally {
                C2560r.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: gs.r$c */
    /* JADX INFO: compiled from: UrlLogDao_Impl.java */
    public class c implements Callable<List<Long>> {
        public final /* synthetic */ v C;

        public c(v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(C2560r.this.a, this.C, false, (CancellationSignal) null);
            try {
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(Long.valueOf(cursorC.getLong(0)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: gs.r$d */
    /* JADX INFO: compiled from: UrlLogDao_Impl.java */
    public class d implements Callable<List<I>> {
        public final /* synthetic */ v C;

        public d(v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<I> call() throws Exception {
            Boolean boolValueOf;
            Cursor cursorC = w5.b.c(C2560r.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "chat_id");
                int iD2 = w5.a.d(cursorC, "chat_room_id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "url");
                int iD5 = w5.a.d(cursorC, "title");
                int iD6 = w5.a.d(cursorC, "description");
                int iD7 = w5.a.d(cursorC, "image_url");
                int iD8 = w5.a.d(cursorC, "created_at");
                int iD9 = w5.a.d(cursorC, "suspected");
                int iD10 = w5.a.d(cursorC, "user_id");
                int iD11 = w5.a.d(cursorC, "scrap_status");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    Long lValueOf2 = cursorC.isNull(iD2) ? null : Long.valueOf(cursorC.getLong(iD2));
                    Integer numValueOf = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    String string = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                    String string2 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    String string3 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                    String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    Integer numValueOf2 = cursorC.isNull(iD8) ? null : Integer.valueOf(cursorC.getInt(iD8));
                    Integer numValueOf3 = cursorC.isNull(iD9) ? null : Integer.valueOf(cursorC.getInt(iD9));
                    if (numValueOf3 == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf3.intValue() != 0);
                    }
                    arrayList.add(new I(lValueOf, lValueOf2, numValueOf, string, string2, string3, string4, numValueOf2, boolValueOf, cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Integer.valueOf(cursorC.getInt(iD11))));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: gs.r$e */
    /* JADX INFO: compiled from: UrlLogDao_Impl.java */
    public class e extends s5.j<I> {
        public e(s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR IGNORE INTO `url_log` (`chat_id`,`chat_room_id`,`type`,`url`,`title`,`description`,`image_url`,`created_at`,`suspected`,`user_id`,`scrap_status`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, I i) {
            if (i.getChatLogId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, i.getChatLogId().longValue());
            }
            if (i.getChatId() == null) {
                lVar.N1(2);
            } else {
                lVar.i1(2, i.getChatId().longValue());
            }
            if (i.getType() == null) {
                lVar.N1(3);
            } else {
                lVar.i1(3, i.getType().intValue());
            }
            if (i.getUrl() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, i.getUrl());
            }
            if (i.getTitle() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, i.getTitle());
            }
            if (i.getDescription() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, i.getDescription());
            }
            if (i.getImageUrl() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, i.getImageUrl());
            }
            if (i.getCreatedAt() == null) {
                lVar.N1(8);
            } else {
                lVar.i1(8, i.getCreatedAt().intValue());
            }
            if ((i.getSuspected() == null ? null : Integer.valueOf(i.getSuspected().booleanValue() ? 1 : 0)) == null) {
                lVar.N1(9);
            } else {
                lVar.i1(9, r3.intValue());
            }
            if (i.getUserId() == null) {
                lVar.N1(10);
            } else {
                lVar.i1(10, i.getUserId().longValue());
            }
            if (i.getScrapStatus() == null) {
                lVar.N1(11);
            } else {
                lVar.i1(11, i.getScrapStatus().intValue());
            }
        }
    }

    /* JADX INFO: renamed from: gs.r$f */
    /* JADX INFO: compiled from: UrlLogDao_Impl.java */
    public class f extends s5.i<I> {
        public f(s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE OR ABORT `url_log` SET `chat_id` = ?,`chat_room_id` = ?,`type` = ?,`url` = ?,`title` = ?,`description` = ?,`image_url` = ?,`created_at` = ?,`suspected` = ?,`user_id` = ?,`scrap_status` = ? WHERE `chat_id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, I i) {
            if (i.getChatLogId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, i.getChatLogId().longValue());
            }
            if (i.getChatId() == null) {
                lVar.N1(2);
            } else {
                lVar.i1(2, i.getChatId().longValue());
            }
            if (i.getType() == null) {
                lVar.N1(3);
            } else {
                lVar.i1(3, i.getType().intValue());
            }
            if (i.getUrl() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, i.getUrl());
            }
            if (i.getTitle() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, i.getTitle());
            }
            if (i.getDescription() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, i.getDescription());
            }
            if (i.getImageUrl() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, i.getImageUrl());
            }
            if (i.getCreatedAt() == null) {
                lVar.N1(8);
            } else {
                lVar.i1(8, i.getCreatedAt().intValue());
            }
            if ((i.getSuspected() == null ? null : Integer.valueOf(i.getSuspected().booleanValue() ? 1 : 0)) == null) {
                lVar.N1(9);
            } else {
                lVar.i1(9, r3.intValue());
            }
            if (i.getUserId() == null) {
                lVar.N1(10);
            } else {
                lVar.i1(10, i.getUserId().longValue());
            }
            if (i.getScrapStatus() == null) {
                lVar.N1(11);
            } else {
                lVar.i1(11, i.getScrapStatus().intValue());
            }
            if (i.getChatLogId() == null) {
                lVar.N1(12);
            } else {
                lVar.i1(12, i.getChatLogId().longValue());
            }
        }
    }

    /* JADX INFO: renamed from: gs.r$g */
    /* JADX INFO: compiled from: UrlLogDao_Impl.java */
    public class g extends B {
        public g(s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM url_log WHERE chat_id = ?";
        }
    }

    /* JADX INFO: renamed from: gs.r$h */
    /* JADX INFO: compiled from: UrlLogDao_Impl.java */
    public class h extends B {
        public h(s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM url_log WHERE chat_room_id = ?";
        }
    }

    /* JADX INFO: renamed from: gs.r$i */
    /* JADX INFO: compiled from: UrlLogDao_Impl.java */
    public class i extends B {
        public i(s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM url_log";
        }
    }

    /* JADX INFO: renamed from: gs.r$j */
    /* JADX INFO: compiled from: UrlLogDao_Impl.java */
    public class j extends s5.j<I> {
        public j(s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT INTO `url_log` (`chat_id`,`chat_room_id`,`type`,`url`,`title`,`description`,`image_url`,`created_at`,`suspected`,`user_id`,`scrap_status`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, I i) {
            if (i.getChatLogId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, i.getChatLogId().longValue());
            }
            if (i.getChatId() == null) {
                lVar.N1(2);
            } else {
                lVar.i1(2, i.getChatId().longValue());
            }
            if (i.getType() == null) {
                lVar.N1(3);
            } else {
                lVar.i1(3, i.getType().intValue());
            }
            if (i.getUrl() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, i.getUrl());
            }
            if (i.getTitle() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, i.getTitle());
            }
            if (i.getDescription() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, i.getDescription());
            }
            if (i.getImageUrl() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, i.getImageUrl());
            }
            if (i.getCreatedAt() == null) {
                lVar.N1(8);
            } else {
                lVar.i1(8, i.getCreatedAt().intValue());
            }
            if ((i.getSuspected() == null ? null : Integer.valueOf(i.getSuspected().booleanValue() ? 1 : 0)) == null) {
                lVar.N1(9);
            } else {
                lVar.i1(9, r3.intValue());
            }
            if (i.getUserId() == null) {
                lVar.N1(10);
            } else {
                lVar.i1(10, i.getUserId().longValue());
            }
            if (i.getScrapStatus() == null) {
                lVar.N1(11);
            } else {
                lVar.i1(11, i.getScrapStatus().intValue());
            }
        }
    }

    /* JADX INFO: renamed from: gs.r$k */
    /* JADX INFO: compiled from: UrlLogDao_Impl.java */
    public class k extends s5.i<I> {
        public k(s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE `url_log` SET `chat_id` = ?,`chat_room_id` = ?,`type` = ?,`url` = ?,`title` = ?,`description` = ?,`image_url` = ?,`created_at` = ?,`suspected` = ?,`user_id` = ?,`scrap_status` = ? WHERE `chat_id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, I i) {
            if (i.getChatLogId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, i.getChatLogId().longValue());
            }
            if (i.getChatId() == null) {
                lVar.N1(2);
            } else {
                lVar.i1(2, i.getChatId().longValue());
            }
            if (i.getType() == null) {
                lVar.N1(3);
            } else {
                lVar.i1(3, i.getType().intValue());
            }
            if (i.getUrl() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, i.getUrl());
            }
            if (i.getTitle() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, i.getTitle());
            }
            if (i.getDescription() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, i.getDescription());
            }
            if (i.getImageUrl() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, i.getImageUrl());
            }
            if (i.getCreatedAt() == null) {
                lVar.N1(8);
            } else {
                lVar.i1(8, i.getCreatedAt().intValue());
            }
            if ((i.getSuspected() == null ? null : Integer.valueOf(i.getSuspected().booleanValue() ? 1 : 0)) == null) {
                lVar.N1(9);
            } else {
                lVar.i1(9, r3.intValue());
            }
            if (i.getUserId() == null) {
                lVar.N1(10);
            } else {
                lVar.i1(10, i.getUserId().longValue());
            }
            if (i.getScrapStatus() == null) {
                lVar.N1(11);
            } else {
                lVar.i1(11, i.getScrapStatus().intValue());
            }
            if (i.getChatLogId() == null) {
                lVar.N1(12);
            } else {
                lVar.i1(12, i.getChatLogId().longValue());
            }
        }
    }

    /* JADX INFO: renamed from: gs.r$l */
    /* JADX INFO: compiled from: UrlLogDao_Impl.java */
    public class l implements Callable<Unit> {
        public final /* synthetic */ I C;

        public l(I i) {
            this.C = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            C2560r.this.a.g();
            try {
                C2560r.this.b.k(this.C);
                C2560r.this.a.K();
                return Unit.a;
            } finally {
                C2560r.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: gs.r$m */
    /* JADX INFO: compiled from: UrlLogDao_Impl.java */
    public class m implements Callable<Unit> {
        public final /* synthetic */ List C;

        public m(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            C2560r.this.a.g();
            try {
                C2560r.this.b.j(this.C);
                C2560r.this.a.K();
                return Unit.a;
            } finally {
                C2560r.this.a.m();
            }
        }
    }

    public C2560r(s sVar) {
        this.a = sVar;
        this.b = new e(sVar);
        this.c = new f(sVar);
        this.d = new g(sVar);
        this.e = new h(sVar);
        this.f = new i(sVar);
        this.g = new s5.k<>(new j(sVar), new k(sVar));
    }

    public static List<Class<?>> p() {
        return Collections.EMPTY_LIST;
    }

    @Override // ry0.InterfaceC2555p
    public int a(long j2) {
        this.a.f();
        z5.l lVarB = this.d.b();
        lVarB.i1(1, j2);
        try {
            this.a.g();
            try {
                int iX = lVarB.X();
                this.a.K();
                return iX;
            } finally {
                this.a.m();
            }
        } finally {
            this.d.h(lVarB);
        }
    }

    @Override // ry0.InterfaceC2555p
    public Object b(List<I> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new m(list), continuation);
    }

    @Override // ry0.InterfaceC2555p
    public int c(List<Long> list) {
        this.a.f();
        StringBuilder sbB = w5.e.b();
        sbB.append("DELETE FROM url_log WHERE chat_id IN (");
        w5.e.a(sbB, list.size());
        sbB.append(")");
        z5.l lVarJ = this.a.j(sbB.toString());
        Iterator<Long> it = list.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            lVarJ.i1(i2, it.next().longValue());
            i2++;
        }
        this.a.g();
        try {
            int iX = lVarJ.X();
            this.a.K();
            return iX;
        } finally {
            this.a.m();
        }
    }

    @Override // ry0.InterfaceC2555p
    public Object d(Continuation<? super List<Long>> continuation) {
        v vVarE = v.e("\n        SELECT chat_room_id\n        FROM url_log\n        GROUP BY chat_room_id\n        ORDER BY MAX(chat_id) DESC\n        ", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new c(vVarE), continuation);
    }

    @Override // ry0.InterfaceC2555p
    public long e(List<Long> list, long j2, int i2, String str) {
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("        SELECT COUNT(*) FROM url_log");
        sbB.append("\n");
        sbB.append("        WHERE chat_room_id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("          AND (");
        sbB.append("?");
        sbB.append(" <= 0 OR user_id = ");
        sbB.append("?");
        sbB.append(")");
        sbB.append("\n");
        sbB.append("          AND (");
        sbB.append("?");
        sbB.append(" <= 0 OR created_at <= ");
        sbB.append("?");
        sbB.append(")");
        sbB.append("\n");
        sbB.append("          AND (");
        sbB.append("\n");
        sbB.append("              ");
        sbB.append("?");
        sbB.append(" IS NULL OR (");
        sbB.append("\n");
        sbB.append("                  url LIKE '%' || ");
        sbB.append("?");
        sbB.append(" || '%' OR");
        sbB.append("\n");
        sbB.append("                  title LIKE '%' || ");
        sbB.append("?");
        sbB.append(" || '%' OR");
        sbB.append("\n");
        sbB.append("                  description LIKE '%' || ");
        sbB.append("?");
        sbB.append(" || '%'");
        sbB.append("\n");
        sbB.append("              )");
        sbB.append("\n");
        sbB.append("          )");
        sbB.append("\n");
        sbB.append("        ");
        int i3 = size + 8;
        v vVarE = v.e(sbB.toString(), i3);
        Iterator<Long> it = list.iterator();
        int i4 = 1;
        while (it.hasNext()) {
            vVarE.i1(i4, it.next().longValue());
            i4++;
        }
        vVarE.i1(size + 1, j2);
        vVarE.i1(size + 2, j2);
        long j3 = i2;
        vVarE.i1(size + 3, j3);
        vVarE.i1(size + 4, j3);
        int i5 = size + 5;
        if (str == null) {
            vVarE.N1(i5);
        } else {
            vVarE.S0(i5, str);
        }
        int i6 = size + 6;
        if (str == null) {
            vVarE.N1(i6);
        } else {
            vVarE.S0(i6, str);
        }
        int i7 = size + 7;
        if (str == null) {
            vVarE.N1(i7);
        } else {
            vVarE.S0(i7, str);
        }
        if (str == null) {
            vVarE.N1(i3);
        } else {
            vVarE.S0(i3, str);
        }
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            return cursorC.moveToFirst() ? cursorC.getLong(0) : 0L;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // ry0.InterfaceC2555p
    public Object f(List<Long> list, long j2, int i2, String str, boolean z, long j3, int i3, Continuation<? super List<I>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("        SELECT * FROM url_log");
        sbB.append("\n");
        sbB.append("        WHERE chat_room_id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("          AND (");
        sbB.append("?");
        sbB.append(" <= 0 OR user_id = ");
        sbB.append("?");
        sbB.append(")");
        sbB.append("\n");
        sbB.append("          AND (");
        sbB.append("?");
        sbB.append(" <= 0 OR created_at <= ");
        sbB.append("?");
        sbB.append(")");
        sbB.append("\n");
        sbB.append("          AND (");
        sbB.append("\n");
        sbB.append("              ");
        sbB.append("?");
        sbB.append(" IS NULL OR (");
        sbB.append("\n");
        sbB.append("                  url LIKE '%' || ");
        sbB.append("?");
        sbB.append(" || '%' OR");
        sbB.append("\n");
        sbB.append("                  title LIKE '%' || ");
        sbB.append("?");
        sbB.append(" || '%' OR");
        sbB.append("\n");
        sbB.append("                  description LIKE '%' || ");
        sbB.append("?");
        sbB.append(" || '%'");
        sbB.append("\n");
        sbB.append("              )");
        sbB.append("\n");
        sbB.append("          )");
        sbB.append("\n");
        sbB.append("          AND (");
        sbB.append("\n");
        sbB.append("              (");
        sbB.append("?");
        sbB.append(" = 1 AND chat_id < ");
        sbB.append("?");
        sbB.append(") OR");
        sbB.append("\n");
        sbB.append("              (");
        sbB.append("?");
        sbB.append(" = 0 AND chat_id > ");
        sbB.append("?");
        sbB.append(")");
        sbB.append("\n");
        sbB.append("          )");
        sbB.append("\n");
        sbB.append("        ORDER BY chat_id DESC");
        sbB.append("\n");
        sbB.append("        LIMIT CASE WHEN ");
        sbB.append("?");
        sbB.append(" > 0 THEN ");
        sbB.append("?");
        sbB.append(" ELSE -1 END");
        sbB.append("\n");
        sbB.append("        ");
        int i4 = size + 14;
        v vVarE = v.e(sbB.toString(), i4);
        Iterator<Long> it = list.iterator();
        int i5 = 1;
        while (it.hasNext()) {
            vVarE.i1(i5, it.next().longValue());
            i5++;
        }
        vVarE.i1(size + 1, j2);
        vVarE.i1(size + 2, j2);
        long j4 = i2;
        vVarE.i1(size + 3, j4);
        vVarE.i1(size + 4, j4);
        int i6 = size + 5;
        if (str == null) {
            vVarE.N1(i6);
        } else {
            vVarE.S0(i6, str);
        }
        int i7 = size + 6;
        if (str == null) {
            vVarE.N1(i7);
        } else {
            vVarE.S0(i7, str);
        }
        int i8 = size + 7;
        if (str == null) {
            vVarE.N1(i8);
        } else {
            vVarE.S0(i8, str);
        }
        int i9 = size + 8;
        if (str == null) {
            vVarE.N1(i9);
        } else {
            vVarE.S0(i9, str);
        }
        vVarE.i1(size + 9, z ? 1L : 0L);
        vVarE.i1(size + 10, j3);
        vVarE.i1(size + 11, z ? 1L : 0L);
        vVarE.i1(size + 12, j3);
        long j5 = i3;
        vVarE.i1(size + 13, j5);
        vVarE.i1(i4, j5);
        return androidx.room.a.b(this.a, false, w5.b.a(), new d(vVarE), continuation);
    }

    @Override // ry0.InterfaceC2555p
    public Object g(I i2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new b(i2), continuation);
    }

    @Override // ry0.InterfaceC2555p
    public Long h(long j2) {
        v vVarE = v.e("\n        SELECT chat_id FROM url_log\n        WHERE chat_room_id = ? AND chat_id > 0\n        ORDER BY chat_id ASC\n        LIMIT 1\n        ", 1);
        vVarE.i1(1, j2);
        this.a.f();
        Long lValueOf = null;
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                lValueOf = Long.valueOf(cursorC.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // ry0.InterfaceC2555p
    public void i(long j2) {
        this.a.f();
        z5.l lVarB = this.e.b();
        lVarB.i1(1, j2);
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.e.h(lVarB);
        }
    }

    @Override // ry0.InterfaceC2555p
    public Object j(I i2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new l(i2), continuation);
    }

    @Override // ry0.InterfaceC2555p
    public Object k(I i2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new a(i2), continuation);
    }
}
