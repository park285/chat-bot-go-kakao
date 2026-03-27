package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: RecommendedUserDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class z0 extends x0 {
    public final s5.s a;
    public final s5.j<cs.F> b;
    public final s5.B c;
    public final s5.B d;

    /* JADX INFO: compiled from: RecommendedUserDao_Impl.java */
    public class a implements Callable<Unit> {
        public final /* synthetic */ long[] C;

        public a(long[] jArr) {
            this.C = jArr;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("DELETE FROM recommended_friends WHERE user_id IN (");
            w5.e.a(sbB, this.C.length);
            sbB.append(")");
            z5.l lVarJ = z0.this.a.j(sbB.toString());
            int i = 1;
            for (long j : this.C) {
                lVarJ.i1(i, j);
                i++;
            }
            z0.this.a.g();
            try {
                lVarJ.X();
                z0.this.a.K();
                return Unit.a;
            } finally {
                z0.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: RecommendedUserDao_Impl.java */
    public class b extends s5.j<cs.F> {
        public b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `recommended_friends` (`_id`,`user_id`,`nick_name`,`profile_image_url`,`full_profile_image_url`,`original_profile_image_url`,`type`,`phone_number`,`status_message`,`uuid`,`account_id`,`user_type`,`ext`,`screen_token`,`suspended`,`direct_chat_id`,`access_permit`,`verified_creator`,`hidden`,`suspected_impostor`,`enc`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.F f) {
            if (f.getPrimaryKey() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, f.getPrimaryKey().longValue());
            }
            lVar.i1(2, f.getUserId());
            if (f.getNickName() == null) {
                lVar.N1(3);
            } else {
                lVar.S0(3, f.getNickName());
            }
            if (f.getProfileImageUrl() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, f.getProfileImageUrl());
            }
            if (f.getFullProfileImageUrl() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, f.getFullProfileImageUrl());
            }
            if (f.getOriginalProfileImageUrl() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, f.getOriginalProfileImageUrl());
            }
            lVar.i1(7, f.getType());
            if (f.getPhoneNumber() == null) {
                lVar.N1(8);
            } else {
                lVar.S0(8, f.getPhoneNumber());
            }
            if (f.getStatusMessage() == null) {
                lVar.N1(9);
            } else {
                lVar.S0(9, f.getStatusMessage());
            }
            if (f.getUuid() == null) {
                lVar.N1(10);
            } else {
                lVar.S0(10, f.getUuid());
            }
            if (f.getAccountId() == null) {
                lVar.N1(11);
            } else {
                lVar.i1(11, f.getAccountId().longValue());
            }
            lVar.i1(12, f.getUserType());
            if (f.getExt() == null) {
                lVar.N1(13);
            } else {
                lVar.S0(13, f.getExt());
            }
            lVar.i1(14, f.getScreenToken());
            if ((f.getSuspended() == null ? null : Integer.valueOf(f.getSuspended().booleanValue() ? 1 : 0)) == null) {
                lVar.N1(15);
            } else {
                lVar.i1(15, r4.intValue());
            }
            lVar.i1(16, f.getDirectChatId());
            if (f.getAccessPermit() == null) {
                lVar.N1(17);
            } else {
                lVar.S0(17, f.getAccessPermit());
            }
            lVar.i1(18, f.getVerifiedCreator() ? 1L : 0L);
            if ((f.getHidden() != null ? Integer.valueOf(f.getHidden().booleanValue() ? 1 : 0) : null) == null) {
                lVar.N1(19);
            } else {
                lVar.i1(19, r0.intValue());
            }
            lVar.i1(20, f.getSuspectedImpostor() ? 1L : 0L);
            if (f.getEncryptType() == null) {
                lVar.N1(21);
            } else {
                lVar.i1(21, f.getEncryptType().intValue());
            }
        }
    }

    /* JADX INFO: compiled from: RecommendedUserDao_Impl.java */
    public class c extends s5.B {
        public c(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM recommended_friends";
        }
    }

    /* JADX INFO: compiled from: RecommendedUserDao_Impl.java */
    public class d extends s5.B {
        public d(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n            UPDATE recommended_friends \n            SET \n                nick_name = ?,\n                profile_image_url = ?,\n                full_profile_image_url = ?,\n                original_profile_image_url = ?,\n                status_message = ?,\n                suspended = ?,\n                suspected_impostor = ?,\n                access_permit = ?,\n                verified_creator = ?\n            WHERE user_id = ?\n        ";
        }
    }

    /* JADX INFO: compiled from: RecommendedUserDao_Impl.java */
    public class e implements Callable<Unit> {
        public final /* synthetic */ cs.F[] C;

        public e(cs.F[] fArr) {
            this.C = fArr;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z0.this.a.g();
            try {
                z0.this.b.l(this.C);
                z0.this.a.K();
                return Unit.a;
            } finally {
                z0.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: RecommendedUserDao_Impl.java */
    public class f implements Callable<Integer> {
        public f() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            z5.l lVarB = z0.this.c.b();
            try {
                z0.this.a.g();
                try {
                    Integer numValueOf = Integer.valueOf(lVarB.X());
                    z0.this.a.K();
                    return numValueOf;
                } finally {
                    z0.this.a.m();
                }
            } finally {
                z0.this.c.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: RecommendedUserDao_Impl.java */
    public class g implements Callable<List<cs.F>> {
        public final /* synthetic */ s5.v C;

        public g(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<cs.F> call() throws Exception {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Cursor cursorC = w5.b.c(z0.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "user_id");
                int iD3 = w5.a.d(cursorC, "nick_name");
                int iD4 = w5.a.d(cursorC, "profile_image_url");
                int iD5 = w5.a.d(cursorC, "full_profile_image_url");
                int iD6 = w5.a.d(cursorC, "original_profile_image_url");
                int iD7 = w5.a.d(cursorC, "type");
                int iD8 = w5.a.d(cursorC, "phone_number");
                int iD9 = w5.a.d(cursorC, "status_message");
                int iD10 = w5.a.d(cursorC, "uuid");
                int iD11 = w5.a.d(cursorC, "account_id");
                int iD12 = w5.a.d(cursorC, "user_type");
                int iD13 = w5.a.d(cursorC, "ext");
                int iD14 = w5.a.d(cursorC, "screen_token");
                int iD15 = w5.a.d(cursorC, "suspended");
                int iD16 = w5.a.d(cursorC, "direct_chat_id");
                int iD17 = w5.a.d(cursorC, "access_permit");
                int iD18 = w5.a.d(cursorC, "verified_creator");
                int iD19 = w5.a.d(cursorC, "hidden");
                int iD20 = w5.a.d(cursorC, "suspected_impostor");
                int iD21 = w5.a.d(cursorC, "enc");
                int i = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    String string = cursorC.isNull(iD3) ? null : cursorC.getString(iD3);
                    String string2 = cursorC.isNull(iD4) ? null : cursorC.getString(iD4);
                    String string3 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    String string4 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                    int i2 = cursorC.getInt(iD7);
                    String string5 = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string6 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    String string7 = cursorC.isNull(iD10) ? null : cursorC.getString(iD10);
                    Long lValueOf2 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    int i3 = cursorC.getInt(iD12);
                    String string8 = cursorC.isNull(iD13) ? null : cursorC.getString(iD13);
                    int i4 = i;
                    long j2 = cursorC.getLong(i4);
                    int i5 = iD;
                    int i6 = iD15;
                    Integer numValueOf = cursorC.isNull(i6) ? null : Integer.valueOf(cursorC.getInt(i6));
                    if (numValueOf == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    iD15 = i6;
                    int i7 = iD16;
                    long j3 = cursorC.getLong(i7);
                    iD16 = i7;
                    int i8 = iD17;
                    String string9 = cursorC.isNull(i8) ? null : cursorC.getString(i8);
                    iD17 = i8;
                    int i9 = iD18;
                    boolean z = cursorC.getInt(i9) != 0;
                    iD18 = i9;
                    int i10 = iD19;
                    Integer numValueOf2 = cursorC.isNull(i10) ? null : Integer.valueOf(cursorC.getInt(i10));
                    if (numValueOf2 == null) {
                        boolValueOf2 = null;
                    } else {
                        boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                    }
                    iD19 = i10;
                    int i11 = iD20;
                    boolean z2 = cursorC.getInt(i11) != 0;
                    iD20 = i11;
                    int i12 = iD21;
                    iD21 = i12;
                    arrayList.add(new cs.F(lValueOf, j, string, string2, string3, string4, i2, string5, string6, string7, lValueOf2, i3, string8, j2, boolValueOf, j3, string9, z, boolValueOf2, z2, cursorC.isNull(i12) ? null : Integer.valueOf(cursorC.getInt(i12))));
                    iD = i5;
                    i = i4;
                }
                return arrayList;
            } finally {
                cursorC.close();
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    /* JADX INFO: compiled from: RecommendedUserDao_Impl.java */
    public class h implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public h(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(z0.this.a, this.C, false, (CancellationSignal) null);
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

    public z0(s5.s sVar) {
        this.a = sVar;
        this.b = new b(sVar);
        this.c = new c(sVar);
        this.d = new d(sVar);
    }

    public static List<Class<?>> m() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.x0
    public Object a(Continuation<? super Integer> continuation) {
        return androidx.room.a.c(this.a, true, new f(), continuation);
    }

    @Override // as.x0
    public Object b(final cs.F[] fArr, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: as.y0
            public final Object invoke(Object obj) {
                return this.C.n(fArr, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // as.x0
    public Object d(long[] jArr, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new a(jArr), continuation);
    }

    @Override // as.x0
    public Object e(Continuation<? super List<Long>> continuation) {
        s5.v vVarE = s5.v.e("SELECT user_id FROM recommended_friends", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new h(vVarE), continuation);
    }

    @Override // as.x0
    public uy0.g<List<cs.F>> f() {
        return androidx.room.a.a(this.a, false, new String[]{"recommended_friends"}, new g(s5.v.e("SELECT * FROM recommended_friends", 0)));
    }

    @Override // as.x0
    public Object g(cs.F[] fArr, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new e(fArr), continuation);
    }

    public final /* synthetic */ Object n(cs.F[] fArr, Continuation continuation) {
        return super.b(fArr, continuation);
    }
}
