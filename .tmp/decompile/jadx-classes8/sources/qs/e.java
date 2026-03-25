package qs;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;
import ps.OpenLinkEntity;
import s5.B;
import s5.i;
import s5.j;
import s5.s;
import s5.v;
import uy0.g;
import z5.l;

/* JADX INFO: compiled from: OpenLinkRoomDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class e implements qs.d {
    public final s a;
    public final j<OpenLinkEntity> b;
    public final Zr.b c = new Zr.b();
    public final j<OpenLinkEntity> d;
    public final i<OpenLinkEntity> e;
    public final B f;
    public final B g;

    /* JADX INFO: compiled from: OpenLinkRoomDao_Impl.java */
    public class a extends j<OpenLinkEntity> {
        public a(s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `open_link` (`id`,`user_id`,`token`,`name`,`url`,`image_url`,`type`,`member_limit`,`direct_chat_limit`,`active`,`expired`,`created_at`,`view_type`,`push_alert`,`icon_url`,`v`,`searchable`,`description`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(l lVar, OpenLinkEntity openLinkEntity) {
            if (openLinkEntity.getId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, openLinkEntity.getId().longValue());
            }
            lVar.i1(2, openLinkEntity.getUserId());
            if (openLinkEntity.getToken() == null) {
                lVar.N1(3);
            } else {
                lVar.i1(3, openLinkEntity.getToken().intValue());
            }
            if (openLinkEntity.getName() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, openLinkEntity.getName());
            }
            if (openLinkEntity.getUrl() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, openLinkEntity.getUrl());
            }
            if (openLinkEntity.getImageUrl() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, openLinkEntity.getImageUrl());
            }
            if (openLinkEntity.getType() == null) {
                lVar.N1(7);
            } else {
                lVar.i1(7, openLinkEntity.getType().intValue());
            }
            if (openLinkEntity.getMemberLimit() == null) {
                lVar.N1(8);
            } else {
                lVar.i1(8, openLinkEntity.getMemberLimit().intValue());
            }
            if (openLinkEntity.getDirectChatLimit() == null) {
                lVar.N1(9);
            } else {
                lVar.i1(9, openLinkEntity.getDirectChatLimit().intValue());
            }
            if (openLinkEntity.getActive() == null) {
                lVar.N1(10);
            } else {
                lVar.i1(10, openLinkEntity.getActive().intValue());
            }
            if (openLinkEntity.getExpired() == null) {
                lVar.N1(11);
            } else {
                lVar.i1(11, openLinkEntity.getExpired().intValue());
            }
            Long lValueOf = openLinkEntity.getCreatedAt() == null ? null : Long.valueOf(e.this.c.b(openLinkEntity.getCreatedAt()));
            if (lValueOf == null) {
                lVar.N1(12);
            } else {
                lVar.i1(12, lValueOf.longValue());
            }
            if (openLinkEntity.getViewType() == null) {
                lVar.N1(13);
            } else {
                lVar.i1(13, openLinkEntity.getViewType().intValue());
            }
            if (openLinkEntity.getPushAlert() == null) {
                lVar.N1(14);
            } else {
                lVar.i1(14, openLinkEntity.getPushAlert().intValue());
            }
            if (openLinkEntity.getIconUrl() == null) {
                lVar.N1(15);
            } else {
                lVar.S0(15, openLinkEntity.getIconUrl());
            }
            if (openLinkEntity.getV() == null) {
                lVar.N1(16);
            } else {
                lVar.S0(16, openLinkEntity.getV());
            }
            if (openLinkEntity.getSearchable() == null) {
                lVar.N1(17);
            } else {
                lVar.i1(17, openLinkEntity.getSearchable().intValue());
            }
            if (openLinkEntity.getDescription() == null) {
                lVar.N1(18);
            } else {
                lVar.S0(18, openLinkEntity.getDescription());
            }
        }
    }

    /* JADX INFO: compiled from: OpenLinkRoomDao_Impl.java */
    public class b extends j<OpenLinkEntity> {
        public b(s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR ABORT INTO `open_link` (`id`,`user_id`,`token`,`name`,`url`,`image_url`,`type`,`member_limit`,`direct_chat_limit`,`active`,`expired`,`created_at`,`view_type`,`push_alert`,`icon_url`,`v`,`searchable`,`description`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(l lVar, OpenLinkEntity openLinkEntity) {
            if (openLinkEntity.getId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, openLinkEntity.getId().longValue());
            }
            lVar.i1(2, openLinkEntity.getUserId());
            if (openLinkEntity.getToken() == null) {
                lVar.N1(3);
            } else {
                lVar.i1(3, openLinkEntity.getToken().intValue());
            }
            if (openLinkEntity.getName() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, openLinkEntity.getName());
            }
            if (openLinkEntity.getUrl() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, openLinkEntity.getUrl());
            }
            if (openLinkEntity.getImageUrl() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, openLinkEntity.getImageUrl());
            }
            if (openLinkEntity.getType() == null) {
                lVar.N1(7);
            } else {
                lVar.i1(7, openLinkEntity.getType().intValue());
            }
            if (openLinkEntity.getMemberLimit() == null) {
                lVar.N1(8);
            } else {
                lVar.i1(8, openLinkEntity.getMemberLimit().intValue());
            }
            if (openLinkEntity.getDirectChatLimit() == null) {
                lVar.N1(9);
            } else {
                lVar.i1(9, openLinkEntity.getDirectChatLimit().intValue());
            }
            if (openLinkEntity.getActive() == null) {
                lVar.N1(10);
            } else {
                lVar.i1(10, openLinkEntity.getActive().intValue());
            }
            if (openLinkEntity.getExpired() == null) {
                lVar.N1(11);
            } else {
                lVar.i1(11, openLinkEntity.getExpired().intValue());
            }
            Long lValueOf = openLinkEntity.getCreatedAt() == null ? null : Long.valueOf(e.this.c.b(openLinkEntity.getCreatedAt()));
            if (lValueOf == null) {
                lVar.N1(12);
            } else {
                lVar.i1(12, lValueOf.longValue());
            }
            if (openLinkEntity.getViewType() == null) {
                lVar.N1(13);
            } else {
                lVar.i1(13, openLinkEntity.getViewType().intValue());
            }
            if (openLinkEntity.getPushAlert() == null) {
                lVar.N1(14);
            } else {
                lVar.i1(14, openLinkEntity.getPushAlert().intValue());
            }
            if (openLinkEntity.getIconUrl() == null) {
                lVar.N1(15);
            } else {
                lVar.S0(15, openLinkEntity.getIconUrl());
            }
            if (openLinkEntity.getV() == null) {
                lVar.N1(16);
            } else {
                lVar.S0(16, openLinkEntity.getV());
            }
            if (openLinkEntity.getSearchable() == null) {
                lVar.N1(17);
            } else {
                lVar.i1(17, openLinkEntity.getSearchable().intValue());
            }
            if (openLinkEntity.getDescription() == null) {
                lVar.N1(18);
            } else {
                lVar.S0(18, openLinkEntity.getDescription());
            }
        }
    }

    /* JADX INFO: compiled from: OpenLinkRoomDao_Impl.java */
    public class c extends i<OpenLinkEntity> {
        public c(s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE OR ABORT `open_link` SET `id` = ?,`user_id` = ?,`token` = ?,`name` = ?,`url` = ?,`image_url` = ?,`type` = ?,`member_limit` = ?,`direct_chat_limit` = ?,`active` = ?,`expired` = ?,`created_at` = ?,`view_type` = ?,`push_alert` = ?,`icon_url` = ?,`v` = ?,`searchable` = ?,`description` = ? WHERE `id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(l lVar, OpenLinkEntity openLinkEntity) {
            if (openLinkEntity.getId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, openLinkEntity.getId().longValue());
            }
            lVar.i1(2, openLinkEntity.getUserId());
            if (openLinkEntity.getToken() == null) {
                lVar.N1(3);
            } else {
                lVar.i1(3, openLinkEntity.getToken().intValue());
            }
            if (openLinkEntity.getName() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, openLinkEntity.getName());
            }
            if (openLinkEntity.getUrl() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, openLinkEntity.getUrl());
            }
            if (openLinkEntity.getImageUrl() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, openLinkEntity.getImageUrl());
            }
            if (openLinkEntity.getType() == null) {
                lVar.N1(7);
            } else {
                lVar.i1(7, openLinkEntity.getType().intValue());
            }
            if (openLinkEntity.getMemberLimit() == null) {
                lVar.N1(8);
            } else {
                lVar.i1(8, openLinkEntity.getMemberLimit().intValue());
            }
            if (openLinkEntity.getDirectChatLimit() == null) {
                lVar.N1(9);
            } else {
                lVar.i1(9, openLinkEntity.getDirectChatLimit().intValue());
            }
            if (openLinkEntity.getActive() == null) {
                lVar.N1(10);
            } else {
                lVar.i1(10, openLinkEntity.getActive().intValue());
            }
            if (openLinkEntity.getExpired() == null) {
                lVar.N1(11);
            } else {
                lVar.i1(11, openLinkEntity.getExpired().intValue());
            }
            Long lValueOf = openLinkEntity.getCreatedAt() == null ? null : Long.valueOf(e.this.c.b(openLinkEntity.getCreatedAt()));
            if (lValueOf == null) {
                lVar.N1(12);
            } else {
                lVar.i1(12, lValueOf.longValue());
            }
            if (openLinkEntity.getViewType() == null) {
                lVar.N1(13);
            } else {
                lVar.i1(13, openLinkEntity.getViewType().intValue());
            }
            if (openLinkEntity.getPushAlert() == null) {
                lVar.N1(14);
            } else {
                lVar.i1(14, openLinkEntity.getPushAlert().intValue());
            }
            if (openLinkEntity.getIconUrl() == null) {
                lVar.N1(15);
            } else {
                lVar.S0(15, openLinkEntity.getIconUrl());
            }
            if (openLinkEntity.getV() == null) {
                lVar.N1(16);
            } else {
                lVar.S0(16, openLinkEntity.getV());
            }
            if (openLinkEntity.getSearchable() == null) {
                lVar.N1(17);
            } else {
                lVar.i1(17, openLinkEntity.getSearchable().intValue());
            }
            if (openLinkEntity.getDescription() == null) {
                lVar.N1(18);
            } else {
                lVar.S0(18, openLinkEntity.getDescription());
            }
            if (openLinkEntity.getId() == null) {
                lVar.N1(19);
            } else {
                lVar.i1(19, openLinkEntity.getId().longValue());
            }
        }
    }

    /* JADX INFO: compiled from: OpenLinkRoomDao_Impl.java */
    public class d extends B {
        public d(s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM open_link WHERE id = ?";
        }
    }

    /* JADX INFO: renamed from: qs.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OpenLinkRoomDao_Impl.java */
    public class C0468e extends B {
        public C0468e(s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM open_link";
        }
    }

    /* JADX INFO: compiled from: OpenLinkRoomDao_Impl.java */
    public class f implements Callable<OpenLinkEntity> {
        public final /* synthetic */ v C;

        public f(v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public OpenLinkEntity call() throws Exception {
            OpenLinkEntity openLinkEntity;
            Cursor cursorC = w5.b.c(e.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "id");
                int iD2 = w5.a.d(cursorC, "user_id");
                int iD3 = w5.a.d(cursorC, "token");
                int iD4 = w5.a.d(cursorC, "name");
                int iD5 = w5.a.d(cursorC, "url");
                int iD6 = w5.a.d(cursorC, "image_url");
                int iD7 = w5.a.d(cursorC, "type");
                int iD8 = w5.a.d(cursorC, "member_limit");
                int iD9 = w5.a.d(cursorC, "direct_chat_limit");
                int iD10 = w5.a.d(cursorC, "active");
                int iD11 = w5.a.d(cursorC, "expired");
                int iD12 = w5.a.d(cursorC, "created_at");
                int iD13 = w5.a.d(cursorC, "view_type");
                int iD14 = w5.a.d(cursorC, "push_alert");
                int iD15 = w5.a.d(cursorC, "icon_url");
                int iD16 = w5.a.d(cursorC, "v");
                int iD17 = w5.a.d(cursorC, "searchable");
                int iD18 = w5.a.d(cursorC, "description");
                if (cursorC.moveToFirst()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    String string = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                    String string2 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    String string3 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                    Integer numValueOf2 = cursorC.isNull(iD7) ? null : Integer.valueOf(cursorC.getInt(iD7));
                    Integer numValueOf3 = cursorC.isNull(iD8) ? null : Integer.valueOf(cursorC.getInt(iD8));
                    Integer numValueOf4 = cursorC.isNull(iD9) ? null : Integer.valueOf(cursorC.getInt(iD9));
                    Integer numValueOf5 = cursorC.isNull(iD10) ? null : Integer.valueOf(cursorC.getInt(iD10));
                    Integer numValueOf6 = cursorC.isNull(iD11) ? null : Integer.valueOf(cursorC.getInt(iD11));
                    Long lValueOf2 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    openLinkEntity = new OpenLinkEntity(lValueOf, j, numValueOf, string, string2, string3, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, lValueOf2 == null ? null : e.this.c.a(lValueOf2.longValue()), cursorC.isNull(iD13) ? null : Integer.valueOf(cursorC.getInt(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16), cursorC.isNull(iD17) ? null : Integer.valueOf(cursorC.getInt(iD17)), cursorC.isNull(iD18) ? null : cursorC.getString(iD18));
                } else {
                    openLinkEntity = null;
                }
                return openLinkEntity;
            } finally {
                cursorC.close();
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    public e(s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
        this.d = new b(sVar);
        this.e = new c(sVar);
        this.f = new d(sVar);
        this.g = new C0468e(sVar);
    }

    public static List<Class<?>> j() {
        return Collections.EMPTY_LIST;
    }

    @Override // qs.a
    public void a() {
        this.a.f();
        l lVarB = this.g.b();
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.g.h(lVarB);
        }
    }

    @Override // qs.a
    public int b(long j) {
        this.a.f();
        l lVarB = this.f.b();
        lVarB.i1(1, j);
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
            this.f.h(lVarB);
        }
    }

    @Override // qs.d
    public g<OpenLinkEntity> c(long j) {
        v vVarE = v.e("SELECT * FROM open_link WHERE id = ?", 1);
        vVarE.i1(1, j);
        return androidx.room.a.a(this.a, false, new String[]{"open_link"}, new f(vVarE));
    }

    @Override // qs.a
    public List<OpenLinkEntity> getAll() throws Throwable {
        v vVar;
        int i;
        int i2;
        Date dateA;
        e eVar = this;
        v vVarE = v.e("SELECT * FROM open_link", 0);
        eVar.a.f();
        Cursor cursorC = w5.b.c(eVar.a, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "id");
            int iD2 = w5.a.d(cursorC, "user_id");
            int iD3 = w5.a.d(cursorC, "token");
            int iD4 = w5.a.d(cursorC, "name");
            int iD5 = w5.a.d(cursorC, "url");
            int iD6 = w5.a.d(cursorC, "image_url");
            int iD7 = w5.a.d(cursorC, "type");
            int iD8 = w5.a.d(cursorC, "member_limit");
            int iD9 = w5.a.d(cursorC, "direct_chat_limit");
            int iD10 = w5.a.d(cursorC, "active");
            int iD11 = w5.a.d(cursorC, "expired");
            int iD12 = w5.a.d(cursorC, "created_at");
            int iD13 = w5.a.d(cursorC, "view_type");
            vVar = vVarE;
            try {
                int iD14 = w5.a.d(cursorC, "push_alert");
                int iD15 = w5.a.d(cursorC, "icon_url");
                int iD16 = w5.a.d(cursorC, "v");
                int iD17 = w5.a.d(cursorC, "searchable");
                int iD18 = w5.a.d(cursorC, "description");
                int i3 = iD13;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    String string = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                    String string2 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    String string3 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                    Integer numValueOf2 = cursorC.isNull(iD7) ? null : Integer.valueOf(cursorC.getInt(iD7));
                    Integer numValueOf3 = cursorC.isNull(iD8) ? null : Integer.valueOf(cursorC.getInt(iD8));
                    Integer numValueOf4 = cursorC.isNull(iD9) ? null : Integer.valueOf(cursorC.getInt(iD9));
                    Integer numValueOf5 = cursorC.isNull(iD10) ? null : Integer.valueOf(cursorC.getInt(iD10));
                    Integer numValueOf6 = cursorC.isNull(iD11) ? null : Integer.valueOf(cursorC.getInt(iD11));
                    Long lValueOf2 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    if (lValueOf2 == null) {
                        i = iD;
                        i2 = iD2;
                        dateA = null;
                    } else {
                        i = iD;
                        i2 = iD2;
                        dateA = eVar.c.a(lValueOf2.longValue());
                    }
                    int i4 = i3;
                    Integer numValueOf7 = cursorC.isNull(i4) ? null : Integer.valueOf(cursorC.getInt(i4));
                    int i5 = iD14;
                    Integer numValueOf8 = cursorC.isNull(i5) ? null : Integer.valueOf(cursorC.getInt(i5));
                    int i6 = iD15;
                    String string4 = cursorC.isNull(i6) ? null : cursorC.getString(i6);
                    int i7 = iD16;
                    String string5 = cursorC.isNull(i7) ? null : cursorC.getString(i7);
                    iD16 = i7;
                    int i8 = iD17;
                    Integer numValueOf9 = cursorC.isNull(i8) ? null : Integer.valueOf(cursorC.getInt(i8));
                    iD17 = i8;
                    int i9 = iD18;
                    iD18 = i9;
                    arrayList.add(new OpenLinkEntity(lValueOf, j, numValueOf, string, string2, string3, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, dateA, numValueOf7, numValueOf8, string4, string5, numValueOf9, cursorC.isNull(i9) ? null : cursorC.getString(i9)));
                    eVar = this;
                    i3 = i4;
                    iD14 = i5;
                    iD15 = i6;
                    iD = i;
                    iD2 = i2;
                }
                cursorC.close();
                vVar.k();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorC.close();
                vVar.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            vVar = vVarE;
        }
    }

    @Override // qs.a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public long e(OpenLinkEntity openLinkEntity) {
        this.a.f();
        this.a.g();
        try {
            long jM = this.d.m(openLinkEntity);
            this.a.K();
            return jM;
        } finally {
            this.a.m();
        }
    }

    @Override // qs.a
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public OpenLinkEntity get(long j) throws Throwable {
        v vVar;
        int iD;
        int iD2;
        int iD3;
        int iD4;
        int iD5;
        int iD6;
        int iD7;
        int iD8;
        int iD9;
        int iD10;
        int iD11;
        int iD12;
        int iD13;
        OpenLinkEntity openLinkEntity;
        v vVarE = v.e("SELECT * FROM open_link WHERE id = ?", 1);
        vVarE.i1(1, j);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "id");
            iD2 = w5.a.d(cursorC, "user_id");
            iD3 = w5.a.d(cursorC, "token");
            iD4 = w5.a.d(cursorC, "name");
            iD5 = w5.a.d(cursorC, "url");
            iD6 = w5.a.d(cursorC, "image_url");
            iD7 = w5.a.d(cursorC, "type");
            iD8 = w5.a.d(cursorC, "member_limit");
            iD9 = w5.a.d(cursorC, "direct_chat_limit");
            iD10 = w5.a.d(cursorC, "active");
            iD11 = w5.a.d(cursorC, "expired");
            iD12 = w5.a.d(cursorC, "created_at");
            iD13 = w5.a.d(cursorC, "view_type");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD14 = w5.a.d(cursorC, "push_alert");
            int iD15 = w5.a.d(cursorC, "icon_url");
            int iD16 = w5.a.d(cursorC, "v");
            int iD17 = w5.a.d(cursorC, "searchable");
            int iD18 = w5.a.d(cursorC, "description");
            if (cursorC.moveToFirst()) {
                Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                long j2 = cursorC.getLong(iD2);
                Integer numValueOf = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                String string = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                String string2 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                String string3 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                Integer numValueOf2 = cursorC.isNull(iD7) ? null : Integer.valueOf(cursorC.getInt(iD7));
                Integer numValueOf3 = cursorC.isNull(iD8) ? null : Integer.valueOf(cursorC.getInt(iD8));
                Integer numValueOf4 = cursorC.isNull(iD9) ? null : Integer.valueOf(cursorC.getInt(iD9));
                Integer numValueOf5 = cursorC.isNull(iD10) ? null : Integer.valueOf(cursorC.getInt(iD10));
                Integer numValueOf6 = cursorC.isNull(iD11) ? null : Integer.valueOf(cursorC.getInt(iD11));
                Long lValueOf2 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                openLinkEntity = new OpenLinkEntity(lValueOf, j2, numValueOf, string, string2, string3, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, lValueOf2 == null ? null : this.c.a(lValueOf2.longValue()), cursorC.isNull(iD13) ? null : Integer.valueOf(cursorC.getInt(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16), cursorC.isNull(iD17) ? null : Integer.valueOf(cursorC.getInt(iD17)), cursorC.isNull(iD18) ? null : cursorC.getString(iD18));
            } else {
                openLinkEntity = null;
            }
            cursorC.close();
            vVar.k();
            return openLinkEntity;
        } catch (Throwable th2) {
            th = th2;
            cursorC.close();
            vVar.k();
            throw th;
        }
    }

    @Override // qs.a
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public int d(OpenLinkEntity openLinkEntity) {
        this.a.f();
        this.a.g();
        try {
            int iJ = this.e.j(openLinkEntity);
            this.a.K();
            return iJ;
        } finally {
            this.a.m();
        }
    }
}
