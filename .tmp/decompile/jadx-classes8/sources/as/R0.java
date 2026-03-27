package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: WarehouseInfoDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class R0 implements Q0 {
    public final s5.s a;
    public final s5.j<cs.J> b;
    public final s5.B c;
    public final s5.B d;
    public final s5.B e;
    public final s5.B f;
    public final s5.B g;
    public final s5.B h;
    public final s5.B i;
    public final s5.B j;
    public final s5.B k;
    public final s5.B l;
    public final s5.B m;
    public final s5.B n;
    public final s5.B o;

    /* JADX INFO: compiled from: WarehouseInfoDao_Impl.java */
    public class a extends s5.B {
        public a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE warehouse_info SET permission = ? WHERE chat_id = ?";
        }
    }

    /* JADX INFO: compiled from: WarehouseInfoDao_Impl.java */
    public class b extends s5.B {
        public b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE warehouse_info SET staff = ? WHERE chat_id = ?";
        }
    }

    /* JADX INFO: compiled from: WarehouseInfoDao_Impl.java */
    public class c extends s5.B {
        public c(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE warehouse_info SET pinCode = ?, pinCode_expired_at = ? WHERE chat_id = ?";
        }
    }

    /* JADX INFO: compiled from: WarehouseInfoDao_Impl.java */
    public class d extends s5.B {
        public d(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE warehouse_info SET restrictions = ? WHERE chat_id = ?";
        }
    }

    /* JADX INFO: compiled from: WarehouseInfoDao_Impl.java */
    public class e extends s5.B {
        public e(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE warehouse_info SET name = ?, description =?, host_id =?, accessible_pre_chat =?, status=?, revision=?, create_at =? WHERE chat_id = ? AND revision < ?";
        }
    }

    /* JADX INFO: compiled from: WarehouseInfoDao_Impl.java */
    public class f implements Callable<Unit> {
        public final /* synthetic */ String C;
        public final /* synthetic */ String D;
        public final /* synthetic */ String E;
        public final /* synthetic */ boolean F;
        public final /* synthetic */ String G;
        public final /* synthetic */ int H;
        public final /* synthetic */ long I;
        public final /* synthetic */ long J;

        public f(String str, String str2, String str3, boolean z, String str4, int i, long j, long j2) {
            this.C = str;
            this.D = str2;
            this.E = str3;
            this.F = z;
            this.G = str4;
            this.H = i;
            this.I = j;
            this.J = j2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = R0.this.o.b();
            lVarB.S0(1, this.C);
            String str = this.D;
            if (str == null) {
                lVarB.N1(2);
            } else {
                lVarB.S0(2, str);
            }
            lVarB.S0(3, this.E);
            lVarB.i1(4, this.F ? 1L : 0L);
            lVarB.S0(5, this.G);
            lVarB.i1(6, this.H);
            lVarB.i1(7, this.I);
            lVarB.i1(8, this.J);
            lVarB.i1(9, this.H);
            try {
                R0.this.a.g();
                try {
                    lVarB.X();
                    R0.this.a.K();
                    return Unit.a;
                } finally {
                    R0.this.a.m();
                }
            } finally {
                R0.this.o.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: WarehouseInfoDao_Impl.java */
    public class g implements Callable<List<cs.J>> {
        public final /* synthetic */ s5.v C;

        public g(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<cs.J> call() throws Exception {
            Cursor cursor;
            Cursor cursorC = w5.b.c(R0.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "chat_id");
                int iD3 = w5.a.d(cursorC, "name");
                int iD4 = w5.a.d(cursorC, "description");
                int iD5 = w5.a.d(cursorC, "profile_url");
                int iD6 = w5.a.d(cursorC, "host_id");
                int iD7 = w5.a.d(cursorC, "accessible_pre_chat");
                int iD8 = w5.a.d(cursorC, "members_invitable");
                int iD9 = w5.a.d(cursorC, "status");
                int iD10 = w5.a.d(cursorC, "revision");
                int iD11 = w5.a.d(cursorC, "is_show_welcome");
                int iD12 = w5.a.d(cursorC, "accessible_log_id");
                int iD13 = w5.a.d(cursorC, "user_delete_all_id");
                int iD14 = w5.a.d(cursorC, "create_at");
                int iD15 = w5.a.d(cursorC, "warehouse_backup_status");
                int iD16 = w5.a.d(cursorC, "ai_chat_bot_management_role");
                int iD17 = w5.a.d(cursorC, "permission");
                int iD18 = w5.a.d(cursorC, "staff");
                int iD19 = w5.a.d(cursorC, "pinCode");
                int iD20 = w5.a.d(cursorC, "pinCode_expired_at");
                int iD21 = w5.a.d(cursorC, "restrictions");
                int i = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    String string = cursorC.getString(iD3);
                    String string2 = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                    String string3 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    String string4 = cursorC.getString(iD6);
                    boolean z = cursorC.getInt(iD7) != 0;
                    boolean z2 = cursorC.getInt(iD8) != 0;
                    String string5 = cursorC.getString(iD9);
                    int i2 = cursorC.getInt(iD10);
                    boolean z3 = cursorC.getInt(iD11) != 0;
                    long j2 = cursorC.getLong(iD12);
                    long j3 = cursorC.getLong(iD13);
                    int i3 = i;
                    long j4 = cursorC.getLong(i3);
                    int i4 = iD;
                    int i5 = iD15;
                    String string6 = cursorC.getString(i5);
                    iD15 = i5;
                    int i6 = iD13;
                    int i7 = iD16;
                    dw.e eVarU = R0.this.u(cursorC.getString(i7));
                    int i8 = iD17;
                    String string7 = cursorC.getString(i8);
                    int i9 = iD18;
                    String string8 = cursorC.getString(i9);
                    int i10 = iD19;
                    String string9 = cursorC.getString(i10);
                    iD19 = i10;
                    int i11 = iD20;
                    long j5 = cursorC.getLong(i11);
                    iD20 = i11;
                    int i12 = iD21;
                    cursor = cursorC;
                    try {
                        arrayList.add(new cs.J(lValueOf, j, string, string2, string3, string4, z, z2, string5, i2, z3, j2, j3, j4, string6, eVarU, string7, string8, string9, j5, cursorC.isNull(i12) ? null : cursorC.getString(i12)));
                        iD21 = i12;
                        cursorC = cursor;
                        iD = i4;
                        iD18 = i9;
                        i = i3;
                        iD16 = i7;
                        iD17 = i8;
                        iD13 = i6;
                    } catch (Throwable th) {
                        th = th;
                        cursor.close();
                        throw th;
                    }
                }
                cursorC.close();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorC;
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    /* JADX INFO: compiled from: WarehouseInfoDao_Impl.java */
    public class h implements Callable<cs.J> {
        public final /* synthetic */ s5.v C;

        public h(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public cs.J call() throws Exception {
            h hVar;
            cs.J j;
            Cursor cursorC = w5.b.c(R0.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "chat_id");
                int iD3 = w5.a.d(cursorC, "name");
                int iD4 = w5.a.d(cursorC, "description");
                int iD5 = w5.a.d(cursorC, "profile_url");
                int iD6 = w5.a.d(cursorC, "host_id");
                int iD7 = w5.a.d(cursorC, "accessible_pre_chat");
                int iD8 = w5.a.d(cursorC, "members_invitable");
                int iD9 = w5.a.d(cursorC, "status");
                int iD10 = w5.a.d(cursorC, "revision");
                int iD11 = w5.a.d(cursorC, "is_show_welcome");
                int iD12 = w5.a.d(cursorC, "accessible_log_id");
                int iD13 = w5.a.d(cursorC, "user_delete_all_id");
                int iD14 = w5.a.d(cursorC, "create_at");
                try {
                    int iD15 = w5.a.d(cursorC, "warehouse_backup_status");
                    int iD16 = w5.a.d(cursorC, "ai_chat_bot_management_role");
                    int iD17 = w5.a.d(cursorC, "permission");
                    int iD18 = w5.a.d(cursorC, "staff");
                    int iD19 = w5.a.d(cursorC, "pinCode");
                    int iD20 = w5.a.d(cursorC, "pinCode_expired_at");
                    int iD21 = w5.a.d(cursorC, "restrictions");
                    if (cursorC.moveToFirst()) {
                        Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                        long j2 = cursorC.getLong(iD2);
                        String string = cursorC.getString(iD3);
                        String string2 = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                        String string3 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                        String string4 = cursorC.getString(iD6);
                        boolean z = cursorC.getInt(iD7) != 0;
                        boolean z2 = cursorC.getInt(iD8) != 0;
                        String string5 = cursorC.getString(iD9);
                        int i = cursorC.getInt(iD10);
                        boolean z3 = cursorC.getInt(iD11) != 0;
                        long j3 = cursorC.getLong(iD12);
                        long j4 = cursorC.getLong(iD13);
                        hVar = this;
                        try {
                            j = new cs.J(lValueOf, j2, string, string2, string3, string4, z, z2, string5, i, z3, j3, j4, cursorC.getLong(iD14), cursorC.getString(iD15), R0.this.u(cursorC.getString(iD16)), cursorC.getString(iD17), cursorC.getString(iD18), cursorC.getString(iD19), cursorC.getLong(iD20), cursorC.isNull(iD21) ? null : cursorC.getString(iD21));
                        } catch (Throwable th) {
                            th = th;
                            cursorC.close();
                            hVar.C.k();
                            throw th;
                        }
                    } else {
                        hVar = this;
                        j = null;
                    }
                    cursorC.close();
                    hVar.C.k();
                    return j;
                } catch (Throwable th2) {
                    th = th2;
                    hVar = this;
                }
            } catch (Throwable th3) {
                th = th3;
                hVar = this;
            }
        }
    }

    /* JADX INFO: compiled from: WarehouseInfoDao_Impl.java */
    public static /* synthetic */ class i {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[dw.e.values().length];
            a = iArr;
            try {
                iArr[dw.e.HOST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[dw.e.STAFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[dw.e.MEMBER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: WarehouseInfoDao_Impl.java */
    public class j extends s5.j<cs.J> {
        public j(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `warehouse_info` (`_id`,`chat_id`,`name`,`description`,`profile_url`,`host_id`,`accessible_pre_chat`,`members_invitable`,`status`,`revision`,`is_show_welcome`,`accessible_log_id`,`user_delete_all_id`,`create_at`,`warehouse_backup_status`,`ai_chat_bot_management_role`,`permission`,`staff`,`pinCode`,`pinCode_expired_at`,`restrictions`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.J j) {
            if (j.getId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, j.getId().longValue());
            }
            lVar.i1(2, j.getChatId());
            lVar.S0(3, j.getName());
            if (j.getDescription() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, j.getDescription());
            }
            if (j.getProfileImageUrl() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, j.getProfileImageUrl());
            }
            lVar.S0(6, j.getHostId());
            lVar.i1(7, j.getAccessiblePrevChat() ? 1L : 0L);
            lVar.i1(8, j.getMembersInvitable() ? 1L : 0L);
            lVar.S0(9, j.getStatus());
            lVar.i1(10, j.getRevision());
            lVar.i1(11, j.getIsShowWelcomeNotice() ? 1L : 0L);
            lVar.i1(12, j.getAccessibleLogId());
            lVar.i1(13, j.getUserDeleteAllId());
            lVar.i1(14, j.getCreateAt());
            lVar.S0(15, j.getWarehouseBackupStatus());
            lVar.S0(16, R0.this.t(j.getAiChatBotManagementRole()));
            lVar.S0(17, j.getPermission());
            lVar.S0(18, j.getStaff());
            lVar.S0(19, j.getPinCode());
            lVar.i1(20, j.getPinCodeExpiredAt());
            if (j.getRestrictions() == null) {
                lVar.N1(21);
            } else {
                lVar.S0(21, j.getRestrictions());
            }
        }
    }

    /* JADX INFO: compiled from: WarehouseInfoDao_Impl.java */
    public class k extends s5.B {
        public k(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM warehouse_info WHERE chat_id = ?";
        }
    }

    /* JADX INFO: compiled from: WarehouseInfoDao_Impl.java */
    public class l extends s5.B {
        public l(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE warehouse_info SET accessible_log_id = ? WHERE chat_id = ?";
        }
    }

    /* JADX INFO: compiled from: WarehouseInfoDao_Impl.java */
    public class m extends s5.B {
        public m(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE warehouse_info SET user_delete_all_id = ? WHERE chat_id = ?";
        }
    }

    /* JADX INFO: compiled from: WarehouseInfoDao_Impl.java */
    public class n extends s5.B {
        public n(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE warehouse_info SET accessible_pre_chat = ? WHERE chat_id = ?";
        }
    }

    /* JADX INFO: compiled from: WarehouseInfoDao_Impl.java */
    public class o extends s5.B {
        public o(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE warehouse_info SET members_invitable = ? WHERE chat_id = ?";
        }
    }

    /* JADX INFO: compiled from: WarehouseInfoDao_Impl.java */
    public class p extends s5.B {
        public p(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE warehouse_info SET ai_chat_bot_management_role = ? WHERE chat_id = ?";
        }
    }

    /* JADX INFO: compiled from: WarehouseInfoDao_Impl.java */
    public class q extends s5.B {
        public q(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE warehouse_info SET create_at = ? WHERE chat_id = ?";
        }
    }

    /* JADX INFO: compiled from: WarehouseInfoDao_Impl.java */
    public class r extends s5.B {
        public r(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE warehouse_info SET warehouse_backup_status = ? WHERE chat_id = ?";
        }
    }

    public R0(s5.s sVar) {
        this.a = sVar;
        this.b = new j(sVar);
        this.c = new k(sVar);
        this.d = new l(sVar);
        this.e = new m(sVar);
        this.f = new n(sVar);
        this.g = new o(sVar);
        this.h = new p(sVar);
        this.i = new q(sVar);
        this.j = new r(sVar);
        this.k = new a(sVar);
        this.l = new b(sVar);
        this.m = new c(sVar);
        this.n = new d(sVar);
        this.o = new e(sVar);
    }

    public static List<Class<?>> v() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.Q0
    public void a(long j2) {
        this.a.f();
        z5.l lVarB = this.c.b();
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
            this.c.h(lVarB);
        }
    }

    @Override // as.Q0
    public void b(long j2, long j3) {
        this.a.f();
        z5.l lVarB = this.e.b();
        lVarB.i1(1, j3);
        lVarB.i1(2, j2);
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

    @Override // as.Q0
    public void c(long j2, String str, long j3) {
        this.a.f();
        z5.l lVarB = this.m.b();
        lVarB.S0(1, str);
        lVarB.i1(2, j3);
        lVarB.i1(3, j2);
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.m.h(lVarB);
        }
    }

    @Override // as.Q0
    public List<cs.J> d() throws Throwable {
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
        s5.v vVarE = s5.v.e("SELECT * FROM warehouse_info", 0);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "chat_id");
            iD3 = w5.a.d(cursorC, "name");
            iD4 = w5.a.d(cursorC, "description");
            iD5 = w5.a.d(cursorC, "profile_url");
            iD6 = w5.a.d(cursorC, "host_id");
            iD7 = w5.a.d(cursorC, "accessible_pre_chat");
            iD8 = w5.a.d(cursorC, "members_invitable");
            iD9 = w5.a.d(cursorC, "status");
            iD10 = w5.a.d(cursorC, "revision");
            iD11 = w5.a.d(cursorC, "is_show_welcome");
            iD12 = w5.a.d(cursorC, "accessible_log_id");
            iD13 = w5.a.d(cursorC, "user_delete_all_id");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD14 = w5.a.d(cursorC, "create_at");
            int iD15 = w5.a.d(cursorC, "warehouse_backup_status");
            int iD16 = w5.a.d(cursorC, "ai_chat_bot_management_role");
            int iD17 = w5.a.d(cursorC, "permission");
            int iD18 = w5.a.d(cursorC, "staff");
            int iD19 = w5.a.d(cursorC, "pinCode");
            int iD20 = w5.a.d(cursorC, "pinCode_expired_at");
            int iD21 = w5.a.d(cursorC, "restrictions");
            int i2 = iD14;
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                long j2 = cursorC.getLong(iD2);
                String string = cursorC.getString(iD3);
                String string2 = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                String string3 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                String string4 = cursorC.getString(iD6);
                boolean z = cursorC.getInt(iD7) != 0;
                boolean z2 = cursorC.getInt(iD8) != 0;
                String string5 = cursorC.getString(iD9);
                int i3 = cursorC.getInt(iD10);
                boolean z3 = cursorC.getInt(iD11) != 0;
                long j3 = cursorC.getLong(iD12);
                long j4 = cursorC.getLong(iD13);
                int i4 = i2;
                long j5 = cursorC.getLong(i4);
                i2 = i4;
                int i5 = iD15;
                String string6 = cursorC.getString(i5);
                iD15 = i5;
                int i6 = iD16;
                int i7 = iD12;
                dw.e eVarU = u(cursorC.getString(i6));
                int i8 = iD17;
                String string7 = cursorC.getString(i8);
                int i9 = iD18;
                String string8 = cursorC.getString(i9);
                iD18 = i9;
                int i10 = iD19;
                String string9 = cursorC.getString(i10);
                iD19 = i10;
                int i11 = iD20;
                long j6 = cursorC.getLong(i11);
                iD20 = i11;
                int i12 = iD21;
                iD21 = i12;
                arrayList.add(new cs.J(lValueOf, j2, string, string2, string3, string4, z, z2, string5, i3, z3, j3, j4, j5, string6, eVarU, string7, string8, string9, j6, cursorC.isNull(i12) ? null : cursorC.getString(i12)));
                iD17 = i8;
                iD12 = i7;
                iD16 = i6;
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

    @Override // as.Q0
    public void e(long j2, String str) {
        this.a.f();
        z5.l lVarB = this.k.b();
        lVarB.S0(1, str);
        lVarB.i1(2, j2);
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.k.h(lVarB);
        }
    }

    @Override // as.Q0
    public void f(long j2, long j3) {
        this.a.f();
        z5.l lVarB = this.i.b();
        lVarB.i1(1, j3);
        lVarB.i1(2, j2);
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.i.h(lVarB);
        }
    }

    @Override // as.Q0
    public void g(long j2, long j3) {
        this.a.f();
        z5.l lVarB = this.d.b();
        lVarB.i1(1, j3);
        lVarB.i1(2, j2);
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.d.h(lVarB);
        }
    }

    @Override // as.Q0
    public androidx.lifecycle.H<List<cs.J>> getAll() {
        return this.a.q().e(new String[]{"warehouse_info"}, false, new g(s5.v.e("SELECT * FROM warehouse_info", 0)));
    }

    @Override // as.Q0
    public Object h(long j2, Continuation<? super cs.J> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM warehouse_info WHERE chat_id = ?", 1);
        vVarE.i1(1, j2);
        return androidx.room.a.b(this.a, false, w5.b.a(), new h(vVarE), continuation);
    }

    @Override // as.Q0
    public void i(long j2, String str) {
        this.a.f();
        z5.l lVarB = this.j.b();
        lVarB.S0(1, str);
        lVarB.i1(2, j2);
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.j.h(lVarB);
        }
    }

    @Override // as.Q0
    public void j(long j2, dw.e eVar) {
        this.a.f();
        z5.l lVarB = this.h.b();
        lVarB.S0(1, t(eVar));
        lVarB.i1(2, j2);
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.h.h(lVarB);
        }
    }

    @Override // as.Q0
    public void k(long j2, String str) {
        this.a.f();
        z5.l lVarB = this.n.b();
        lVarB.S0(1, str);
        lVarB.i1(2, j2);
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.n.h(lVarB);
        }
    }

    @Override // as.Q0
    public Object l(long j2, String str, String str2, String str3, boolean z, String str4, int i2, long j3, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new f(str, str2, str3, z, str4, i2, j3, j2), continuation);
    }

    @Override // as.Q0
    public void m(long j2, boolean z) {
        this.a.f();
        z5.l lVarB = this.f.b();
        lVarB.i1(1, z ? 1L : 0L);
        lVarB.i1(2, j2);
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

    @Override // as.Q0
    public void n(cs.J j2) {
        this.a.f();
        this.a.g();
        try {
            this.b.k(j2);
            this.a.K();
        } finally {
            this.a.m();
        }
    }

    @Override // as.Q0
    public void o(long j2, String str) {
        this.a.f();
        z5.l lVarB = this.l.b();
        lVarB.S0(1, str);
        lVarB.i1(2, j2);
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.l.h(lVarB);
        }
    }

    public final String t(dw.e eVar) {
        int i2 = i.a[eVar.ordinal()];
        if (i2 == 1) {
            return "HOST";
        }
        if (i2 == 2) {
            return "STAFF";
        }
        if (i2 == 3) {
            return "MEMBER";
        }
        throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + eVar);
    }

    public final dw.e u(String str) {
        str.getClass();
        switch (str) {
            case "MEMBER":
                return dw.e.MEMBER;
            case "HOST":
                return dw.e.HOST;
            case "STAFF":
                return dw.e.STAFF;
            default:
                throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + str);
        }
    }
}
