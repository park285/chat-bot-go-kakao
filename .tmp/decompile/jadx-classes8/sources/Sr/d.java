package Sr;

import Sr.b;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import s5.B;
import s5.v;

/* JADX INFO: compiled from: UserProfileDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class d implements Sr.b {
    public final s5.s a;
    public final B b;
    public final B c;
    public final B d;
    public final B e;
    public final B f;
    public final B g;
    public final B h;
    public final B i;
    public final s5.k<UserProfileEntity> j;

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class a extends s5.i<UserProfileEntity> {
        public a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE `user_profile` SET `id` = ?,`profile_id` = ?,`profile_action` = ?,`birthday_bottom_sheet_last_seen` = ? WHERE `id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, UserProfileEntity userProfileEntity) {
            lVar.i1(1, userProfileEntity.getId());
            if (userProfileEntity.getProfileId() == null) {
                lVar.N1(2);
            } else {
                lVar.S0(2, userProfileEntity.getProfileId());
            }
            if (userProfileEntity.getProfileAction() == null) {
                lVar.N1(3);
            } else {
                lVar.S0(3, userProfileEntity.getProfileAction());
            }
            lVar.i1(4, userProfileEntity.getBirthdayBottomSheetLastSeen());
            lVar.i1(5, userProfileEntity.getId());
        }
    }

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class b implements Callable<Unit> {
        public b() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = d.this.b.b();
            try {
                d.this.a.g();
                try {
                    lVarB.X();
                    d.this.a.K();
                    return Unit.a;
                } finally {
                    d.this.a.m();
                }
            } finally {
                d.this.b.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class c implements Callable<Integer> {
        public final /* synthetic */ String C;
        public final /* synthetic */ long D;

        public c(String str, long j) {
            this.C = str;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            z5.l lVarB = d.this.c.b();
            String str = this.C;
            if (str == null) {
                lVarB.N1(1);
            } else {
                lVarB.S0(1, str);
            }
            lVarB.i1(2, this.D);
            try {
                d.this.a.g();
                try {
                    Integer numValueOf = Integer.valueOf(lVarB.X());
                    d.this.a.K();
                    return numValueOf;
                } finally {
                    d.this.a.m();
                }
            } finally {
                d.this.c.h(lVarB);
            }
        }
    }

    /* JADX INFO: renamed from: Sr.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class CallableC0159d implements Callable<Integer> {
        public final /* synthetic */ long C;
        public final /* synthetic */ long D;

        public CallableC0159d(long j, long j2) {
            this.C = j;
            this.D = j2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            z5.l lVarB = d.this.d.b();
            lVarB.i1(1, this.C);
            lVarB.i1(2, this.D);
            try {
                d.this.a.g();
                try {
                    Integer numValueOf = Integer.valueOf(lVarB.X());
                    d.this.a.K();
                    return numValueOf;
                } finally {
                    d.this.a.m();
                }
            } finally {
                d.this.d.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class e implements Callable<Unit> {
        public e() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = d.this.h.b();
            try {
                d.this.a.g();
                try {
                    lVarB.X();
                    d.this.a.K();
                    return Unit.a;
                } finally {
                    d.this.a.m();
                }
            } finally {
                d.this.h.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class f implements Callable<Unit> {
        public final /* synthetic */ UserProfileEntity[] C;

        public f(UserProfileEntity[] userProfileEntityArr) {
            this.C = userProfileEntityArr;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            d.this.a.g();
            try {
                d.this.j.d(this.C);
                d.this.a.K();
                return Unit.a;
            } finally {
                d.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class g implements Callable<UserProfileEntity> {
        public final /* synthetic */ v C;

        public g(v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserProfileEntity call() throws Exception {
            UserProfileEntity userProfileEntity = null;
            Cursor cursorC = w5.b.c(d.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "id");
                int iD2 = w5.a.d(cursorC, "profile_id");
                int iD3 = w5.a.d(cursorC, "profile_action");
                int iD4 = w5.a.d(cursorC, "birthday_bottom_sheet_last_seen");
                if (cursorC.moveToFirst()) {
                    userProfileEntity = new UserProfileEntity(cursorC.getLong(iD), cursorC.isNull(iD2) ? null : cursorC.getString(iD2), cursorC.isNull(iD3) ? null : cursorC.getString(iD3), cursorC.getLong(iD4));
                }
                return userProfileEntity;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class h extends B {
        public h(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM user_profile";
        }
    }

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class i implements Callable<UserProfileEntity> {
        public final /* synthetic */ v C;

        public i(v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserProfileEntity call() throws Exception {
            UserProfileEntity userProfileEntity = null;
            Cursor cursorC = w5.b.c(d.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "id");
                int iD2 = w5.a.d(cursorC, "profile_id");
                int iD3 = w5.a.d(cursorC, "profile_action");
                int iD4 = w5.a.d(cursorC, "birthday_bottom_sheet_last_seen");
                if (cursorC.moveToFirst()) {
                    userProfileEntity = new UserProfileEntity(cursorC.getLong(iD), cursorC.isNull(iD2) ? null : cursorC.getString(iD2), cursorC.isNull(iD3) ? null : cursorC.getString(iD3), cursorC.getLong(iD4));
                }
                return userProfileEntity;
            } finally {
                cursorC.close();
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class j implements Callable<List<UserProfileEntity>> {
        public final /* synthetic */ v C;

        public j(v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<UserProfileEntity> call() throws Exception {
            Cursor cursorC = w5.b.c(d.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "id");
                int iD2 = w5.a.d(cursorC, "profile_id");
                int iD3 = w5.a.d(cursorC, "profile_action");
                int iD4 = w5.a.d(cursorC, "birthday_bottom_sheet_last_seen");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new UserProfileEntity(cursorC.getLong(iD), cursorC.isNull(iD2) ? null : cursorC.getString(iD2), cursorC.isNull(iD3) ? null : cursorC.getString(iD3), cursorC.getLong(iD4)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class k implements Callable<List<UserProfileEntity>> {
        public final /* synthetic */ v C;

        public k(v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<UserProfileEntity> call() throws Exception {
            Cursor cursorC = w5.b.c(d.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "id");
                int iD2 = w5.a.d(cursorC, "profile_id");
                int iD3 = w5.a.d(cursorC, "profile_action");
                int iD4 = w5.a.d(cursorC, "birthday_bottom_sheet_last_seen");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new UserProfileEntity(cursorC.getLong(iD), cursorC.isNull(iD2) ? null : cursorC.getString(iD2), cursorC.isNull(iD3) ? null : cursorC.getString(iD3), cursorC.getLong(iD4)));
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

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class l implements Callable<Unit> {
        public final /* synthetic */ List C;

        public l(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("UPDATE user_profile SET profile_action = null WHERE id in (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = d.this.a.j(sbB.toString());
            Iterator it = this.C.iterator();
            int i = 1;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            d.this.a.g();
            try {
                lVarJ.X();
                d.this.a.K();
                return Unit.a;
            } finally {
                d.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class m implements Callable<Unit> {
        public final /* synthetic */ long[] C;

        public m(long[] jArr) {
            this.C = jArr;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("DELETE FROM user_profile WHERE id IN (");
            w5.e.a(sbB, this.C.length);
            sbB.append(")");
            z5.l lVarJ = d.this.a.j(sbB.toString());
            int i = 1;
            for (long j : this.C) {
                lVarJ.i1(i, j);
                i++;
            }
            d.this.a.g();
            try {
                lVarJ.X();
                d.this.a.K();
                return Unit.a;
            } finally {
                d.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class n extends B {
        public n(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user_profile SET profile_action = ? WHERE id = ?";
        }
    }

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class o extends B {
        public o(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user_profile SET birthday_bottom_sheet_last_seen = ? WHERE id = ?";
        }
    }

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class p extends B {
        public p(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n            UPDATE user_profile \n            SET profile_action = ?,\n            profile_id = ?\n            WHERE id = ?\n        ";
        }
    }

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class q extends B {
        public q(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user_profile SET profile_id = ? WHERE id = ?";
        }
    }

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class r extends B {
        public r(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user_profile SET profile_id = NULL WHERE profile_id = ?";
        }
    }

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class s extends B {
        public s(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user_profile SET profile_id = NULL";
        }
    }

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class t extends B {
        public t(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user_profile SET birthday_bottom_sheet_last_seen = 0";
        }
    }

    /* JADX INFO: compiled from: UserProfileDao_Impl.java */
    public class u extends s5.j<UserProfileEntity> {
        public u(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT INTO `user_profile` (`id`,`profile_id`,`profile_action`,`birthday_bottom_sheet_last_seen`) VALUES (?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, UserProfileEntity userProfileEntity) {
            lVar.i1(1, userProfileEntity.getId());
            if (userProfileEntity.getProfileId() == null) {
                lVar.N1(2);
            } else {
                lVar.S0(2, userProfileEntity.getProfileId());
            }
            if (userProfileEntity.getProfileAction() == null) {
                lVar.N1(3);
            } else {
                lVar.S0(3, userProfileEntity.getProfileAction());
            }
            lVar.i1(4, userProfileEntity.getBirthdayBottomSheetLastSeen());
        }
    }

    public d(s5.s sVar) {
        this.a = sVar;
        this.b = new h(sVar);
        this.c = new n(sVar);
        this.d = new o(sVar);
        this.e = new p(sVar);
        this.f = new q(sVar);
        this.g = new r(sVar);
        this.h = new s(sVar);
        this.i = new t(sVar);
        this.j = new s5.k<>(new u(sVar), new a(sVar));
    }

    public static List<Class<?>> z() {
        return Collections.EMPTY_LIST;
    }

    public final /* synthetic */ Object A(UserProfileEntity[] userProfileEntityArr, Continuation continuation) {
        return b.a.a(this, userProfileEntityArr, continuation);
    }

    @Override // Sr.b
    public uy0.g<List<UserProfileEntity>> a(List<Long> list) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT * FROM user_profile WHERE id in (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        v vVarE = v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            vVarE.i1(i2, it.next().longValue());
            i2++;
        }
        return androidx.room.a.a(this.a, false, new String[]{"user_profile"}, new k(vVarE));
    }

    @Override // Sr.b
    public Object b(long j2, Continuation<? super UserProfileEntity> continuation) {
        v vVarE = v.e("SELECT * FROM user_profile WHERE id = ?", 1);
        vVarE.i1(1, j2);
        return androidx.room.a.b(this.a, false, w5.b.a(), new g(vVarE), continuation);
    }

    @Override // Sr.b
    public uy0.g<UserProfileEntity> c(long j2) {
        v vVarE = v.e("SELECT * FROM user_profile WHERE id = ?", 1);
        vVarE.i1(1, j2);
        return androidx.room.a.a(this.a, false, new String[]{"user_profile"}, new i(vVarE));
    }

    @Override // Sr.b
    public Object d(Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new e(), continuation);
    }

    @Override // Sr.b
    public Object e(List<Long> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new l(list), continuation);
    }

    @Override // Sr.b
    public Object f(List<Long> list, Continuation<? super List<UserProfileEntity>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT * FROM user_profile WHERE id in (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        v vVarE = v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            vVarE.i1(i2, it.next().longValue());
            i2++;
        }
        return androidx.room.a.b(this.a, false, w5.b.a(), new j(vVarE), continuation);
    }

    @Override // Sr.b
    public Object g(long[] jArr, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new m(jArr), continuation);
    }

    @Override // Sr.b
    public Object h(UserProfileEntity[] userProfileEntityArr, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new f(userProfileEntityArr), continuation);
    }

    @Override // Sr.b
    public Object i(long j2, String str, Continuation<? super Integer> continuation) {
        return androidx.room.a.c(this.a, true, new c(str, j2), continuation);
    }

    @Override // Sr.b
    public void j(UserProfileEntity... userProfileEntityArr) {
        this.a.f();
        this.a.g();
        try {
            this.j.d(userProfileEntityArr);
            this.a.K();
        } finally {
            this.a.m();
        }
    }

    @Override // Sr.b
    public int k(long j2, String str) {
        this.a.f();
        z5.l lVarB = this.f.b();
        if (str == null) {
            lVarB.N1(1);
        } else {
            lVarB.S0(1, str);
        }
        lVarB.i1(2, j2);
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

    @Override // Sr.b
    public UserProfileEntity l(long j2) {
        v vVarE = v.e("SELECT * FROM user_profile WHERE id = ?", 1);
        vVarE.i1(1, j2);
        this.a.f();
        UserProfileEntity userProfileEntity = null;
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "id");
            int iD2 = w5.a.d(cursorC, "profile_id");
            int iD3 = w5.a.d(cursorC, "profile_action");
            int iD4 = w5.a.d(cursorC, "birthday_bottom_sheet_last_seen");
            if (cursorC.moveToFirst()) {
                userProfileEntity = new UserProfileEntity(cursorC.getLong(iD), cursorC.isNull(iD2) ? null : cursorC.getString(iD2), cursorC.isNull(iD3) ? null : cursorC.getString(iD3), cursorC.getLong(iD4));
            }
            return userProfileEntity;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // Sr.b
    public void m(UserProfileEntity... userProfileEntityArr) {
        this.a.g();
        try {
            b.a.b(this, userProfileEntityArr);
            this.a.K();
        } finally {
            this.a.m();
        }
    }

    @Override // Sr.b
    public List<UserProfileEntity> n(List<Long> list) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT * FROM user_profile WHERE id in (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        v vVarE = v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            vVarE.i1(i2, it.next().longValue());
            i2++;
        }
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "id");
            int iD2 = w5.a.d(cursorC, "profile_id");
            int iD3 = w5.a.d(cursorC, "profile_action");
            int iD4 = w5.a.d(cursorC, "birthday_bottom_sheet_last_seen");
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                arrayList.add(new UserProfileEntity(cursorC.getLong(iD), cursorC.isNull(iD2) ? null : cursorC.getString(iD2), cursorC.isNull(iD3) ? null : cursorC.getString(iD3), cursorC.getLong(iD4)));
            }
            return arrayList;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // Sr.b
    public Object o(long j2, long j3, Continuation<? super Integer> continuation) {
        return androidx.room.a.c(this.a, true, new CallableC0159d(j3, j2), continuation);
    }

    @Override // Sr.b
    public void p(String str) {
        this.a.f();
        z5.l lVarB = this.g.b();
        lVarB.S0(1, str);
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

    @Override // Sr.b
    public Object q(final UserProfileEntity[] userProfileEntityArr, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: Sr.c
            public final Object invoke(Object obj) {
                return this.C.A(userProfileEntityArr, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // Sr.b
    public Object r(Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new b(), continuation);
    }
}
