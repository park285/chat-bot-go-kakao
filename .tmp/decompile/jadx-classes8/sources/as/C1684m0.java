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

/* JADX INFO: renamed from: as.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OpenChatMemberDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1684m0 extends AbstractC1647l0 {
    public final s5.s a;
    public final s5.j<cs.z> b;
    public final s5.i<cs.z> c;
    public final s5.B d;
    public final s5.B e;
    public final s5.B f;

    /* JADX INFO: renamed from: as.m0$a */
    /* JADX INFO: compiled from: OpenChatMemberDao_Impl.java */
    public class a extends s5.j<cs.z> {
        public a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `open_chat_member` (`_id`,`link_id`,`user_id`,`type`,`profile_type`,`link_member_type`,`nickname`,`profile_image_url`,`full_profile_image_url`,`original_profile_image_url`,`involved_chat_id`,`profile_link_id`,`privilege`,`report`,`enc`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.z zVar) {
            if (zVar.getPrimaryKey() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, zVar.getPrimaryKey().longValue());
            }
            lVar.i1(2, zVar.getLinkId());
            lVar.i1(3, zVar.getUserId());
            lVar.i1(4, zVar.getType());
            if (zVar.getProfileType() == null) {
                lVar.N1(5);
            } else {
                lVar.i1(5, zVar.getProfileType().intValue());
            }
            lVar.i1(6, zVar.getMemberType());
            if (zVar.getNickname() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, zVar.getNickname());
            }
            if (zVar.getProfileImageUrl() == null) {
                lVar.N1(8);
            } else {
                lVar.S0(8, zVar.getProfileImageUrl());
            }
            if (zVar.getFullProfileImageUrl() == null) {
                lVar.N1(9);
            } else {
                lVar.S0(9, zVar.getFullProfileImageUrl());
            }
            if (zVar.getOriginalProfileImageUrl() == null) {
                lVar.N1(10);
            } else {
                lVar.S0(10, zVar.getOriginalProfileImageUrl());
            }
            lVar.i1(11, zVar.getInvolvedChatId());
            if (zVar.getProfileLinkId() == null) {
                lVar.N1(12);
            } else {
                lVar.i1(12, zVar.getProfileLinkId().longValue());
            }
            if (zVar.getPrivilege() == null) {
                lVar.N1(13);
            } else {
                lVar.i1(13, zVar.getPrivilege().longValue());
            }
            lVar.i1(14, zVar.getIsReported() ? 1L : 0L);
            lVar.i1(15, zVar.getEncryptType());
        }
    }

    /* JADX INFO: renamed from: as.m0$b */
    /* JADX INFO: compiled from: OpenChatMemberDao_Impl.java */
    public class b extends s5.i<cs.z> {
        public b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE OR ABORT `open_chat_member` SET `_id` = ?,`link_id` = ?,`user_id` = ?,`type` = ?,`profile_type` = ?,`link_member_type` = ?,`nickname` = ?,`profile_image_url` = ?,`full_profile_image_url` = ?,`original_profile_image_url` = ?,`involved_chat_id` = ?,`profile_link_id` = ?,`privilege` = ?,`report` = ?,`enc` = ? WHERE `_id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.z zVar) {
            if (zVar.getPrimaryKey() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, zVar.getPrimaryKey().longValue());
            }
            lVar.i1(2, zVar.getLinkId());
            lVar.i1(3, zVar.getUserId());
            lVar.i1(4, zVar.getType());
            if (zVar.getProfileType() == null) {
                lVar.N1(5);
            } else {
                lVar.i1(5, zVar.getProfileType().intValue());
            }
            lVar.i1(6, zVar.getMemberType());
            if (zVar.getNickname() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, zVar.getNickname());
            }
            if (zVar.getProfileImageUrl() == null) {
                lVar.N1(8);
            } else {
                lVar.S0(8, zVar.getProfileImageUrl());
            }
            if (zVar.getFullProfileImageUrl() == null) {
                lVar.N1(9);
            } else {
                lVar.S0(9, zVar.getFullProfileImageUrl());
            }
            if (zVar.getOriginalProfileImageUrl() == null) {
                lVar.N1(10);
            } else {
                lVar.S0(10, zVar.getOriginalProfileImageUrl());
            }
            lVar.i1(11, zVar.getInvolvedChatId());
            if (zVar.getProfileLinkId() == null) {
                lVar.N1(12);
            } else {
                lVar.i1(12, zVar.getProfileLinkId().longValue());
            }
            if (zVar.getPrivilege() == null) {
                lVar.N1(13);
            } else {
                lVar.i1(13, zVar.getPrivilege().longValue());
            }
            lVar.i1(14, zVar.getIsReported() ? 1L : 0L);
            lVar.i1(15, zVar.getEncryptType());
            if (zVar.getPrimaryKey() == null) {
                lVar.N1(16);
            } else {
                lVar.i1(16, zVar.getPrimaryKey().longValue());
            }
        }
    }

    /* JADX INFO: renamed from: as.m0$c */
    /* JADX INFO: compiled from: OpenChatMemberDao_Impl.java */
    public class c extends s5.B {
        public c(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE open_chat_member SET report = ? WHERE user_id = ? AND link_id = ?";
        }
    }

    /* JADX INFO: renamed from: as.m0$d */
    /* JADX INFO: compiled from: OpenChatMemberDao_Impl.java */
    public class d extends s5.B {
        public d(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM open_chat_member WHERE involved_chat_id = ?";
        }
    }

    /* JADX INFO: renamed from: as.m0$e */
    /* JADX INFO: compiled from: OpenChatMemberDao_Impl.java */
    public class e extends s5.B {
        public e(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM open_chat_member";
        }
    }

    /* JADX INFO: renamed from: as.m0$f */
    /* JADX INFO: compiled from: OpenChatMemberDao_Impl.java */
    public class f implements Callable<Unit> {
        public final /* synthetic */ boolean C;
        public final /* synthetic */ long D;
        public final /* synthetic */ long E;

        public f(boolean z, long j, long j2) {
            this.C = z;
            this.D = j;
            this.E = j2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = C1684m0.this.d.b();
            lVarB.i1(1, this.C ? 1L : 0L);
            lVarB.i1(2, this.D);
            lVarB.i1(3, this.E);
            try {
                C1684m0.this.a.g();
                try {
                    lVarB.X();
                    C1684m0.this.a.K();
                    return Unit.a;
                } finally {
                    C1684m0.this.a.m();
                }
            } finally {
                C1684m0.this.d.h(lVarB);
            }
        }
    }

    public C1684m0(s5.s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
        this.c = new b(sVar);
        this.d = new c(sVar);
        this.e = new d(sVar);
        this.f = new e(sVar);
    }

    public static List<Class<?>> j() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.AbstractC1647l0
    public int a() {
        this.a.f();
        z5.l lVarB = this.f.b();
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

    @Override // as.AbstractC1647l0
    public void b(long j) {
        this.a.f();
        z5.l lVarB = this.e.b();
        lVarB.i1(1, j);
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

    @Override // as.AbstractC1647l0
    public cs.z c(long j, long... jArr) throws Throwable {
        s5.v vVar;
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
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT * FROM open_chat_member WHERE link_id = ");
        sbB.append("?");
        sbB.append(" AND user_id = ");
        int length = jArr.length;
        w5.e.a(sbB, length);
        s5.v vVarE = s5.v.e(sbB.toString(), length + 1);
        vVarE.i1(1, j);
        int i = 2;
        for (long j2 : jArr) {
            vVarE.i1(i, j2);
            i++;
        }
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "link_id");
            iD3 = w5.a.d(cursorC, "user_id");
            iD4 = w5.a.d(cursorC, "type");
            iD5 = w5.a.d(cursorC, "profile_type");
            iD6 = w5.a.d(cursorC, "link_member_type");
            iD7 = w5.a.d(cursorC, "nickname");
            iD8 = w5.a.d(cursorC, "profile_image_url");
            iD9 = w5.a.d(cursorC, "full_profile_image_url");
            iD10 = w5.a.d(cursorC, "original_profile_image_url");
            iD11 = w5.a.d(cursorC, "involved_chat_id");
            iD12 = w5.a.d(cursorC, "profile_link_id");
            iD13 = w5.a.d(cursorC, "privilege");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            cs.z zVar = cursorC.moveToFirst() ? new cs.z(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.getLong(iD3), cursorC.getInt(iD4), cursorC.isNull(iD5) ? null : Integer.valueOf(cursorC.getInt(iD5)), cursorC.getInt(iD6), cursorC.isNull(iD7) ? null : cursorC.getString(iD7), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : cursorC.getString(iD10), cursorC.getLong(iD11), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.getInt(w5.a.d(cursorC, "report")) != 0, cursorC.getInt(w5.a.d(cursorC, "enc"))) : null;
            cursorC.close();
            vVar.k();
            return zVar;
        } catch (Throwable th2) {
            th = th2;
            cursorC.close();
            vVar.k();
            throw th;
        }
    }

    @Override // as.AbstractC1647l0
    public List<cs.z> d(long j, List<Long> list) throws Throwable {
        s5.v vVar;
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
        int iD14;
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT * FROM open_chat_member WHERE link_id = ");
        sbB.append("?");
        sbB.append(" AND user_id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        s5.v vVarE = s5.v.e(sbB.toString(), size + 1);
        vVarE.i1(1, j);
        Iterator<Long> it = list.iterator();
        int i = 2;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "link_id");
            iD3 = w5.a.d(cursorC, "user_id");
            iD4 = w5.a.d(cursorC, "type");
            iD5 = w5.a.d(cursorC, "profile_type");
            iD6 = w5.a.d(cursorC, "link_member_type");
            iD7 = w5.a.d(cursorC, "nickname");
            iD8 = w5.a.d(cursorC, "profile_image_url");
            iD9 = w5.a.d(cursorC, "full_profile_image_url");
            iD10 = w5.a.d(cursorC, "original_profile_image_url");
            iD11 = w5.a.d(cursorC, "involved_chat_id");
            iD12 = w5.a.d(cursorC, "profile_link_id");
            iD13 = w5.a.d(cursorC, "privilege");
            iD14 = w5.a.d(cursorC, "report");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "enc");
            int i2 = iD14;
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                int i3 = i2;
                int i4 = iD;
                int i5 = iD15;
                iD15 = i5;
                arrayList.add(new cs.z(lValueOf, cursorC.getLong(iD2), cursorC.getLong(iD3), cursorC.getInt(iD4), cursorC.isNull(iD5) ? null : Integer.valueOf(cursorC.getInt(iD5)), cursorC.getInt(iD6), cursorC.isNull(iD7) ? null : cursorC.getString(iD7), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : cursorC.getString(iD10), cursorC.getLong(iD11), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.getInt(i3) != 0, cursorC.getInt(i5)));
                iD = i4;
                i2 = i3;
            }
            cursorC.close();
            vVar.k();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorC.close();
            vVar.k();
            throw th;
        }
    }

    @Override // as.AbstractC1647l0
    public void e(cs.z... zVarArr) {
        this.a.f();
        this.a.g();
        try {
            this.b.l(zVarArr);
            this.a.K();
        } finally {
            this.a.m();
        }
    }

    @Override // as.AbstractC1647l0
    public Object f(long j, long j2, boolean z, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new f(z, j, j2), continuation);
    }

    @Override // as.AbstractC1647l0
    public void g(cs.z... zVarArr) {
        this.a.f();
        this.a.g();
        try {
            this.c.l(zVarArr);
            this.a.K();
        } finally {
            this.a.m();
        }
    }
}
