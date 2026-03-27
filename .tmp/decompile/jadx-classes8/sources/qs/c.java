package qs;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import s5.B;
import s5.i;
import s5.j;
import s5.s;
import s5.v;
import uy0.g;
import z5.l;

/* JADX INFO: compiled from: OpenLinkProfileRoomDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class c implements qs.b {
    public final s a;
    public final j<ps.b> b;
    public final j<ps.b> c;
    public final i<ps.b> d;
    public final B e;
    public final B f;

    /* JADX INFO: compiled from: OpenLinkProfileRoomDao_Impl.java */
    public class a extends j<ps.b> {
        public a(s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `open_profile` (`link_id`,`user_id`,`profile_type`,`link_member_type`,`nickname`,`profile_image_url`,`f_profile_image_url`,`o_profile_image_url`,`token`,`profile_link_id`,`privilege`,`v`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(l lVar, ps.b bVar) {
            if (bVar.getLinkId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, bVar.getLinkId().longValue());
            }
            lVar.i1(2, bVar.getUserId());
            lVar.i1(3, bVar.getProfileType());
            lVar.i1(4, bVar.getLinkMemberType());
            if (bVar.getNickname() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, bVar.getNickname());
            }
            if (bVar.getProfileImageUrl() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, bVar.getProfileImageUrl());
            }
            if (bVar.getFProfileImageUrl() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, bVar.getFProfileImageUrl());
            }
            if (bVar.getOProfileImageUrl() == null) {
                lVar.N1(8);
            } else {
                lVar.S0(8, bVar.getOProfileImageUrl());
            }
            if (bVar.getToken() == null) {
                lVar.N1(9);
            } else {
                lVar.i1(9, bVar.getToken().intValue());
            }
            if (bVar.getProfileLinkId() == null) {
                lVar.N1(10);
            } else {
                lVar.i1(10, bVar.getProfileLinkId().intValue());
            }
            if (bVar.getPrivilege() == null) {
                lVar.N1(11);
            } else {
                lVar.i1(11, bVar.getPrivilege().intValue());
            }
            if (bVar.getV() == null) {
                lVar.N1(12);
            } else {
                lVar.S0(12, bVar.getV());
            }
        }
    }

    /* JADX INFO: compiled from: OpenLinkProfileRoomDao_Impl.java */
    public class b extends j<ps.b> {
        public b(s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR ABORT INTO `open_profile` (`link_id`,`user_id`,`profile_type`,`link_member_type`,`nickname`,`profile_image_url`,`f_profile_image_url`,`o_profile_image_url`,`token`,`profile_link_id`,`privilege`,`v`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(l lVar, ps.b bVar) {
            if (bVar.getLinkId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, bVar.getLinkId().longValue());
            }
            lVar.i1(2, bVar.getUserId());
            lVar.i1(3, bVar.getProfileType());
            lVar.i1(4, bVar.getLinkMemberType());
            if (bVar.getNickname() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, bVar.getNickname());
            }
            if (bVar.getProfileImageUrl() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, bVar.getProfileImageUrl());
            }
            if (bVar.getFProfileImageUrl() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, bVar.getFProfileImageUrl());
            }
            if (bVar.getOProfileImageUrl() == null) {
                lVar.N1(8);
            } else {
                lVar.S0(8, bVar.getOProfileImageUrl());
            }
            if (bVar.getToken() == null) {
                lVar.N1(9);
            } else {
                lVar.i1(9, bVar.getToken().intValue());
            }
            if (bVar.getProfileLinkId() == null) {
                lVar.N1(10);
            } else {
                lVar.i1(10, bVar.getProfileLinkId().intValue());
            }
            if (bVar.getPrivilege() == null) {
                lVar.N1(11);
            } else {
                lVar.i1(11, bVar.getPrivilege().intValue());
            }
            if (bVar.getV() == null) {
                lVar.N1(12);
            } else {
                lVar.S0(12, bVar.getV());
            }
        }
    }

    /* JADX INFO: renamed from: qs.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OpenLinkProfileRoomDao_Impl.java */
    public class C0467c extends i<ps.b> {
        public C0467c(s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE OR ABORT `open_profile` SET `link_id` = ?,`user_id` = ?,`profile_type` = ?,`link_member_type` = ?,`nickname` = ?,`profile_image_url` = ?,`f_profile_image_url` = ?,`o_profile_image_url` = ?,`token` = ?,`profile_link_id` = ?,`privilege` = ?,`v` = ? WHERE `link_id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(l lVar, ps.b bVar) {
            if (bVar.getLinkId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, bVar.getLinkId().longValue());
            }
            lVar.i1(2, bVar.getUserId());
            lVar.i1(3, bVar.getProfileType());
            lVar.i1(4, bVar.getLinkMemberType());
            if (bVar.getNickname() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, bVar.getNickname());
            }
            if (bVar.getProfileImageUrl() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, bVar.getProfileImageUrl());
            }
            if (bVar.getFProfileImageUrl() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, bVar.getFProfileImageUrl());
            }
            if (bVar.getOProfileImageUrl() == null) {
                lVar.N1(8);
            } else {
                lVar.S0(8, bVar.getOProfileImageUrl());
            }
            if (bVar.getToken() == null) {
                lVar.N1(9);
            } else {
                lVar.i1(9, bVar.getToken().intValue());
            }
            if (bVar.getProfileLinkId() == null) {
                lVar.N1(10);
            } else {
                lVar.i1(10, bVar.getProfileLinkId().intValue());
            }
            if (bVar.getPrivilege() == null) {
                lVar.N1(11);
            } else {
                lVar.i1(11, bVar.getPrivilege().intValue());
            }
            if (bVar.getV() == null) {
                lVar.N1(12);
            } else {
                lVar.S0(12, bVar.getV());
            }
            if (bVar.getLinkId() == null) {
                lVar.N1(13);
            } else {
                lVar.i1(13, bVar.getLinkId().longValue());
            }
        }
    }

    /* JADX INFO: compiled from: OpenLinkProfileRoomDao_Impl.java */
    public class d extends B {
        public d(s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM open_profile WHERE link_id = ?";
        }
    }

    /* JADX INFO: compiled from: OpenLinkProfileRoomDao_Impl.java */
    public class e extends B {
        public e(s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM open_profile";
        }
    }

    /* JADX INFO: compiled from: OpenLinkProfileRoomDao_Impl.java */
    public class f implements Callable<ps.b> {
        public final /* synthetic */ v C;

        public f(v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ps.b call() throws Exception {
            ps.b bVar = null;
            Cursor cursorC = w5.b.c(c.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "link_id");
                int iD2 = w5.a.d(cursorC, "user_id");
                int iD3 = w5.a.d(cursorC, "profile_type");
                int iD4 = w5.a.d(cursorC, "link_member_type");
                int iD5 = w5.a.d(cursorC, "nickname");
                int iD6 = w5.a.d(cursorC, "profile_image_url");
                int iD7 = w5.a.d(cursorC, "f_profile_image_url");
                int iD8 = w5.a.d(cursorC, "o_profile_image_url");
                int iD9 = w5.a.d(cursorC, "token");
                int iD10 = w5.a.d(cursorC, "profile_link_id");
                int iD11 = w5.a.d(cursorC, "privilege");
                int iD12 = w5.a.d(cursorC, "v");
                if (cursorC.moveToFirst()) {
                    bVar = new ps.b(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.getInt(iD3), cursorC.getInt(iD4), cursorC.isNull(iD5) ? null : cursorC.getString(iD5), cursorC.isNull(iD6) ? null : cursorC.getString(iD6), cursorC.isNull(iD7) ? null : cursorC.getString(iD7), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : Integer.valueOf(cursorC.getInt(iD9)), cursorC.isNull(iD10) ? null : Integer.valueOf(cursorC.getInt(iD10)), cursorC.isNull(iD11) ? null : Integer.valueOf(cursorC.getInt(iD11)), cursorC.isNull(iD12) ? null : cursorC.getString(iD12));
                }
                return bVar;
            } finally {
                cursorC.close();
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    public c(s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
        this.c = new b(sVar);
        this.d = new C0467c(sVar);
        this.e = new d(sVar);
        this.f = new e(sVar);
    }

    public static List<Class<?>> i() {
        return Collections.EMPTY_LIST;
    }

    @Override // qs.a
    public void a() {
        this.a.f();
        l lVarB = this.f.b();
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.f.h(lVarB);
        }
    }

    @Override // qs.a
    public int b(long j) {
        this.a.f();
        l lVarB = this.e.b();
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
            this.e.h(lVarB);
        }
    }

    @Override // qs.b
    public g<ps.b> c(long j) {
        v vVarE = v.e("SELECT * FROM open_profile WHERE link_id = ?", 1);
        vVarE.i1(1, j);
        return androidx.room.a.a(this.a, false, new String[]{"open_profile"}, new f(vVarE));
    }

    @Override // qs.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public long e(ps.b bVar) {
        this.a.f();
        this.a.g();
        try {
            long jM = this.c.m(bVar);
            this.a.K();
            return jM;
        } finally {
            this.a.m();
        }
    }

    @Override // qs.a
    public List<ps.b> getAll() {
        v vVarE = v.e("SELECT * FROM open_profile", 0);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "link_id");
            int iD2 = w5.a.d(cursorC, "user_id");
            int iD3 = w5.a.d(cursorC, "profile_type");
            int iD4 = w5.a.d(cursorC, "link_member_type");
            int iD5 = w5.a.d(cursorC, "nickname");
            int iD6 = w5.a.d(cursorC, "profile_image_url");
            int iD7 = w5.a.d(cursorC, "f_profile_image_url");
            int iD8 = w5.a.d(cursorC, "o_profile_image_url");
            int iD9 = w5.a.d(cursorC, "token");
            int iD10 = w5.a.d(cursorC, "profile_link_id");
            int iD11 = w5.a.d(cursorC, "privilege");
            int iD12 = w5.a.d(cursorC, "v");
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                arrayList.add(new ps.b(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.getInt(iD3), cursorC.getInt(iD4), cursorC.isNull(iD5) ? null : cursorC.getString(iD5), cursorC.isNull(iD6) ? null : cursorC.getString(iD6), cursorC.isNull(iD7) ? null : cursorC.getString(iD7), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : Integer.valueOf(cursorC.getInt(iD9)), cursorC.isNull(iD10) ? null : Integer.valueOf(cursorC.getInt(iD10)), cursorC.isNull(iD11) ? null : Integer.valueOf(cursorC.getInt(iD11)), cursorC.isNull(iD12) ? null : cursorC.getString(iD12)));
            }
            return arrayList;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // qs.a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public ps.b get(long j) {
        v vVarE = v.e("SELECT * FROM open_profile WHERE link_id = ?", 1);
        vVarE.i1(1, j);
        this.a.f();
        ps.b bVar = null;
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "link_id");
            int iD2 = w5.a.d(cursorC, "user_id");
            int iD3 = w5.a.d(cursorC, "profile_type");
            int iD4 = w5.a.d(cursorC, "link_member_type");
            int iD5 = w5.a.d(cursorC, "nickname");
            int iD6 = w5.a.d(cursorC, "profile_image_url");
            int iD7 = w5.a.d(cursorC, "f_profile_image_url");
            int iD8 = w5.a.d(cursorC, "o_profile_image_url");
            int iD9 = w5.a.d(cursorC, "token");
            int iD10 = w5.a.d(cursorC, "profile_link_id");
            int iD11 = w5.a.d(cursorC, "privilege");
            int iD12 = w5.a.d(cursorC, "v");
            if (cursorC.moveToFirst()) {
                bVar = new ps.b(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.getInt(iD3), cursorC.getInt(iD4), cursorC.isNull(iD5) ? null : cursorC.getString(iD5), cursorC.isNull(iD6) ? null : cursorC.getString(iD6), cursorC.isNull(iD7) ? null : cursorC.getString(iD7), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : Integer.valueOf(cursorC.getInt(iD9)), cursorC.isNull(iD10) ? null : Integer.valueOf(cursorC.getInt(iD10)), cursorC.isNull(iD11) ? null : Integer.valueOf(cursorC.getInt(iD11)), cursorC.isNull(iD12) ? null : cursorC.getString(iD12));
            }
            return bVar;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // qs.a
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int d(ps.b bVar) {
        this.a.f();
        this.a.g();
        try {
            int iJ = this.d.j(bVar);
            this.a.K();
            return iJ;
        } finally {
            this.a.m();
        }
    }
}
