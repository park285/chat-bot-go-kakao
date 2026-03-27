package Ir;

import Ir.j;
import Kr.UserEntity;
import Qr.PartialUpdateNewBadgeUpdateAtModel;
import Qr.PartialUpdateUserModel;
import Qr.UserAddOrUpdateModel;
import Qr.UserAddOrUpdateModelFromChatData;
import Qr.UserAddOrUpdateModelFromChatInfo;
import Qr.UserAddOrUpdateModelFromMember;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: UserDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class v implements j {
    public final s5.B A;
    public final s5.k<UserEntity> B;
    public final s5.s a;
    public final s5.i<UserEntity> b;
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
    public final s5.B p;
    public final s5.B q;
    public final s5.B r;
    public final s5.B s;
    public final s5.B t;
    public final s5.B u;
    public final s5.B v;
    public final s5.B w;
    public final s5.B x;
    public final s5.B y;
    public final s5.B z;

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class A implements Callable<Integer> {
        public final /* synthetic */ UserEntity[] C;

        public A(UserEntity[] userEntityArr) {
            this.C = userEntityArr;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            v.this.a.g();
            try {
                int iL = v.this.b.l(this.C);
                v.this.a.K();
                return Integer.valueOf(iL);
            } finally {
                v.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class A0 implements Callable<Boolean> {
        public final /* synthetic */ s5.v C;

        public A0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            Boolean boolValueOf = null;
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
            try {
                if (cursorC.moveToFirst()) {
                    Integer numValueOf = cursorC.isNull(0) ? null : Integer.valueOf(cursorC.getInt(0));
                    if (numValueOf != null) {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                }
                return boolValueOf;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class B extends s5.B {
        public B(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM user";
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class B0 implements Callable<Boolean> {
        public final /* synthetic */ s5.v C;

        public B0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            Boolean boolValueOf = null;
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
            try {
                if (cursorC.moveToFirst()) {
                    Integer numValueOf = cursorC.isNull(0) ? null : Integer.valueOf(cursorC.getInt(0));
                    if (numValueOf != null) {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                }
                return boolValueOf;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C implements Callable<Unit> {
        public C() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = v.this.c.b();
            try {
                v.this.a.g();
                try {
                    lVarB.X();
                    v.this.a.K();
                    return Unit.a;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.c.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0 implements Callable<Unit> {
        public final /* synthetic */ List C;

        public C0(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("DELETE FROM user WHERE id IN (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = v.this.a.j(sbB.toString());
            Iterator it = this.C.iterator();
            int i = 1;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            v.this.a.g();
            try {
                lVarJ.X();
                v.this.a.K();
                return Unit.a;
            } finally {
                v.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class D implements Callable<Unit> {
        public D() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = v.this.e.b();
            try {
                v.this.a.g();
                try {
                    lVarB.X();
                    v.this.a.K();
                    return Unit.a;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.e.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class D0 implements Callable<Unit> {
        public final /* synthetic */ List C;

        public D0(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("UPDATE user SET contact_name = null, phonetic_name = null WHERE id IN (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = v.this.a.j(sbB.toString());
            Iterator it = this.C.iterator();
            int i = 1;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            v.this.a.g();
            try {
                lVarJ.X();
                v.this.a.K();
                return Unit.a;
            } finally {
                v.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class E implements Callable<Unit> {
        public final /* synthetic */ long C;

        public E(long j) {
            this.C = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = v.this.f.b();
            lVarB.i1(1, this.C);
            try {
                v.this.a.g();
                try {
                    lVarB.X();
                    v.this.a.K();
                    return Unit.a;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.f.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class E0 implements Callable<Unit> {
        public final /* synthetic */ List C;

        public E0(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("UPDATE user SET hidden = 1, favorite = 0 WHERE id in (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = v.this.a.j(sbB.toString());
            Iterator it = this.C.iterator();
            int i = 1;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            v.this.a.g();
            try {
                lVarJ.X();
                v.this.a.K();
                return Unit.a;
            } finally {
                v.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class F implements Callable<Integer> {
        public final /* synthetic */ String C;
        public final /* synthetic */ long D;

        public F(String str, long j) {
            this.C = str;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            z5.l lVarB = v.this.g.b();
            String str = this.C;
            if (str == null) {
                lVarB.N1(1);
            } else {
                lVarB.S0(1, str);
            }
            lVarB.i1(2, this.D);
            try {
                v.this.a.g();
                try {
                    Integer numValueOf = Integer.valueOf(lVarB.X());
                    v.this.a.K();
                    return numValueOf;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.g.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class F0 implements Callable<Unit> {
        public final /* synthetic */ List C;

        public F0(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("UPDATE user SET relation = -3, favorite = 0, hidden = 0, brand_new = 0, phonetic_name = null, phone_number = '', friend_nickname = null, raw_phone_number = null, new_badge_seen_at = 0, new_badge_updated_at = 0, screen_token = 0 WHERE id IN (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = v.this.a.j(sbB.toString());
            Iterator it = this.C.iterator();
            int i = 1;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            v.this.a.g();
            try {
                lVarJ.X();
                v.this.a.K();
                return Unit.a;
            } finally {
                v.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class G implements Callable<Unit> {
        public final /* synthetic */ String C;
        public final /* synthetic */ String D;
        public final /* synthetic */ long E;

        public G(String str, String str2, long j) {
            this.C = str;
            this.D = str2;
            this.E = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = v.this.h.b();
            String str = this.C;
            if (str == null) {
                lVarB.N1(1);
            } else {
                lVarB.S0(1, str);
            }
            String str2 = this.D;
            if (str2 == null) {
                lVarB.N1(2);
            } else {
                lVarB.S0(2, str2);
            }
            lVarB.i1(3, this.E);
            try {
                v.this.a.g();
                try {
                    lVarB.X();
                    v.this.a.K();
                    return Unit.a;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.h.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class G0 implements Callable<Unit> {
        public final /* synthetic */ List C;
        public final /* synthetic */ boolean D;

        public G0(List list, boolean z) {
            this.C = list;
            this.D = z;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("UPDATE user SET brand_new = ");
            sbB.append("?");
            sbB.append(" WHERE id in (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = v.this.a.j(sbB.toString());
            lVarJ.i1(1, this.D ? 1L : 0L);
            Iterator it = this.C.iterator();
            int i = 2;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            v.this.a.g();
            try {
                lVarJ.X();
                v.this.a.K();
                return Unit.a;
            } finally {
                v.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class H implements Callable<Unit> {
        public final /* synthetic */ boolean C;
        public final /* synthetic */ long D;

        public H(boolean z, long j) {
            this.C = z;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = v.this.j.b();
            lVarB.i1(1, this.C ? 1L : 0L);
            lVarB.i1(2, this.D);
            try {
                v.this.a.g();
                try {
                    lVarB.X();
                    v.this.a.K();
                    return Unit.a;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.j.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class H0 extends s5.B {
        public H0(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user SET favorite = ? WHERE id = ?";
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class I implements Callable<Unit> {
        public final /* synthetic */ String C;
        public final /* synthetic */ long D;

        public I(String str, long j) {
            this.C = str;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = v.this.k.b();
            String str = this.C;
            if (str == null) {
                lVarB.N1(1);
            } else {
                lVarB.S0(1, str);
            }
            lVarB.i1(2, this.D);
            try {
                v.this.a.g();
                try {
                    lVarB.X();
                    v.this.a.K();
                    return Unit.a;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.k.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class J implements Callable<Unit> {
        public final /* synthetic */ String C;
        public final /* synthetic */ long D;

        public J(String str, long j) {
            this.C = str;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = v.this.m.b();
            String str = this.C;
            if (str == null) {
                lVarB.N1(1);
            } else {
                lVarB.S0(1, str);
            }
            lVarB.i1(2, this.D);
            try {
                v.this.a.g();
                try {
                    lVarB.X();
                    v.this.a.K();
                    return Unit.a;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.m.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class K implements Callable<Unit> {
        public final /* synthetic */ String C;
        public final /* synthetic */ String D;
        public final /* synthetic */ long E;

        public K(String str, String str2, long j) {
            this.C = str;
            this.D = str2;
            this.E = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = v.this.o.b();
            String str = this.C;
            if (str == null) {
                lVarB.N1(1);
            } else {
                lVarB.S0(1, str);
            }
            String str2 = this.D;
            if (str2 == null) {
                lVarB.N1(2);
            } else {
                lVarB.S0(2, str2);
            }
            lVarB.i1(3, this.E);
            try {
                v.this.a.g();
                try {
                    lVarB.X();
                    v.this.a.K();
                    return Unit.a;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.o.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class L extends s5.B {
        public L(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user SET suspended = ? WHERE id = ?";
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class M implements Callable<Unit> {
        public final /* synthetic */ long C;
        public final /* synthetic */ long D;

        public M(long j, long j2) {
            this.C = j;
            this.D = j2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = v.this.r.b();
            lVarB.i1(1, this.C);
            lVarB.i1(2, this.D);
            try {
                v.this.a.g();
                try {
                    lVarB.X();
                    v.this.a.K();
                    return Unit.a;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.r.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class N implements Callable<Unit> {
        public final /* synthetic */ boolean C;
        public final /* synthetic */ long D;

        public N(boolean z, long j) {
            this.C = z;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = v.this.s.b();
            lVarB.i1(1, this.C ? 1L : 0L);
            lVarB.i1(2, this.D);
            try {
                v.this.a.g();
                try {
                    lVarB.X();
                    v.this.a.K();
                    return Unit.a;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.s.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class O implements Callable<Unit> {
        public final /* synthetic */ long C;
        public final /* synthetic */ int D;
        public final /* synthetic */ int E;
        public final /* synthetic */ boolean F;
        public final /* synthetic */ String G;
        public final /* synthetic */ String H;
        public final /* synthetic */ boolean I;
        public final /* synthetic */ String J;
        public final /* synthetic */ long K;

        public O(long j, int i, int i2, boolean z, String str, String str2, boolean z2, String str3, long j2) {
            this.C = j;
            this.D = i;
            this.E = i2;
            this.F = z;
            this.G = str;
            this.H = str2;
            this.I = z2;
            this.J = str3;
            this.K = j2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = v.this.t.b();
            lVarB.i1(1, this.C);
            lVarB.i1(2, this.D);
            lVarB.i1(3, this.E);
            lVarB.i1(4, this.F ? 1L : 0L);
            lVarB.S0(5, this.G);
            String str = this.H;
            if (str == null) {
                lVarB.N1(6);
            } else {
                lVarB.S0(6, str);
            }
            lVarB.i1(7, this.I ? 1L : 0L);
            String str2 = this.J;
            if (str2 == null) {
                lVarB.N1(8);
            } else {
                lVarB.S0(8, str2);
            }
            lVarB.i1(9, this.K);
            try {
                v.this.a.g();
                try {
                    lVarB.X();
                    v.this.a.K();
                    return Unit.a;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.t.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class P implements Callable<Unit> {
        public final /* synthetic */ long C;
        public final /* synthetic */ int D;
        public final /* synthetic */ int E;
        public final /* synthetic */ boolean F;
        public final /* synthetic */ boolean G;
        public final /* synthetic */ String H;
        public final /* synthetic */ String I;
        public final /* synthetic */ long J;
        public final /* synthetic */ String K;
        public final /* synthetic */ String L;
        public final /* synthetic */ String M;
        public final /* synthetic */ String N;
        public final /* synthetic */ boolean O;
        public final /* synthetic */ String P;
        public final /* synthetic */ boolean Q;
        public final /* synthetic */ boolean R;
        public final /* synthetic */ boolean S;
        public final /* synthetic */ boolean T;
        public final /* synthetic */ long U;

        public P(long j, int i, int i2, boolean z, boolean z2, String str, String str2, long j2, String str3, String str4, String str5, String str6, boolean z3, String str7, boolean z4, boolean z5, boolean z6, boolean z7, long j3) {
            this.C = j;
            this.D = i;
            this.E = i2;
            this.F = z;
            this.G = z2;
            this.H = str;
            this.I = str2;
            this.J = j2;
            this.K = str3;
            this.L = str4;
            this.M = str5;
            this.N = str6;
            this.O = z3;
            this.P = str7;
            this.Q = z4;
            this.R = z5;
            this.S = z6;
            this.T = z7;
            this.U = j3;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = v.this.u.b();
            lVarB.i1(1, this.C);
            lVarB.i1(2, this.D);
            lVarB.i1(3, this.E);
            lVarB.i1(4, this.F ? 1L : 0L);
            lVarB.i1(5, this.G ? 1L : 0L);
            lVarB.S0(6, this.H);
            String str = this.I;
            if (str == null) {
                lVarB.N1(7);
            } else {
                lVarB.S0(7, str);
            }
            lVarB.i1(8, this.J);
            String str2 = this.K;
            if (str2 == null) {
                lVarB.N1(9);
            } else {
                lVarB.S0(9, str2);
            }
            String str3 = this.L;
            if (str3 == null) {
                lVarB.N1(10);
            } else {
                lVarB.S0(10, str3);
            }
            String str4 = this.M;
            if (str4 == null) {
                lVarB.N1(11);
            } else {
                lVarB.S0(11, str4);
            }
            lVarB.S0(12, this.N);
            lVarB.i1(13, this.O ? 1L : 0L);
            String str5 = this.P;
            if (str5 == null) {
                lVarB.N1(14);
            } else {
                lVarB.S0(14, str5);
            }
            lVarB.i1(15, this.Q ? 1L : 0L);
            lVarB.i1(16, this.R ? 1L : 0L);
            lVarB.i1(17, this.S ? 1L : 0L);
            lVarB.i1(18, this.T ? 1L : 0L);
            lVarB.i1(19, this.U);
            try {
                v.this.a.g();
                try {
                    lVarB.X();
                    v.this.a.K();
                    return Unit.a;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.u.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class Q implements Callable<Unit> {
        public final /* synthetic */ String C;
        public final /* synthetic */ String D;
        public final /* synthetic */ String E;
        public final /* synthetic */ String F;
        public final /* synthetic */ String G;
        public final /* synthetic */ boolean H;
        public final /* synthetic */ boolean I;
        public final /* synthetic */ long J;
        public final /* synthetic */ boolean K;
        public final /* synthetic */ boolean L;
        public final /* synthetic */ long M;

        public Q(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, long j, boolean z3, boolean z4, long j2) {
            this.C = str;
            this.D = str2;
            this.E = str3;
            this.F = str4;
            this.G = str5;
            this.H = z;
            this.I = z2;
            this.J = j;
            this.K = z3;
            this.L = z4;
            this.M = j2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = v.this.v.b();
            lVarB.S0(1, this.C);
            String str = this.D;
            if (str == null) {
                lVarB.N1(2);
            } else {
                lVarB.S0(2, str);
            }
            String str2 = this.E;
            if (str2 == null) {
                lVarB.N1(3);
            } else {
                lVarB.S0(3, str2);
            }
            String str3 = this.F;
            if (str3 == null) {
                lVarB.N1(4);
            } else {
                lVarB.S0(4, str3);
            }
            String str4 = this.G;
            if (str4 == null) {
                lVarB.N1(5);
            } else {
                lVarB.S0(5, str4);
            }
            lVarB.i1(6, this.H ? 1L : 0L);
            lVarB.i1(7, this.I ? 1L : 0L);
            lVarB.i1(8, this.J);
            lVarB.i1(9, this.K ? 1L : 0L);
            lVarB.i1(10, this.L ? 1L : 0L);
            lVarB.i1(11, this.M);
            try {
                v.this.a.g();
                try {
                    lVarB.X();
                    v.this.a.K();
                    return Unit.a;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.v.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class R implements Callable<Unit> {
        public final /* synthetic */ long C;
        public final /* synthetic */ boolean D;
        public final /* synthetic */ long E;

        public R(long j, boolean z, long j2) {
            this.C = j;
            this.D = z;
            this.E = j2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = v.this.w.b();
            lVarB.i1(1, this.C);
            lVarB.i1(2, this.D ? 1L : 0L);
            lVarB.i1(3, this.E);
            try {
                v.this.a.g();
                try {
                    lVarB.X();
                    v.this.a.K();
                    return Unit.a;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.w.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class S implements Callable<Unit> {
        public final /* synthetic */ String C;
        public final /* synthetic */ long D;

        public S(String str, long j) {
            this.C = str;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = v.this.x.b();
            lVarB.S0(1, this.C);
            lVarB.i1(2, this.D);
            try {
                v.this.a.g();
                try {
                    lVarB.X();
                    v.this.a.K();
                    return Unit.a;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.x.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class T implements Callable<Unit> {
        public final /* synthetic */ String C;
        public final /* synthetic */ long D;

        public T(String str, long j) {
            this.C = str;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = v.this.p.b();
            String str = this.C;
            if (str == null) {
                lVarB.N1(1);
            } else {
                lVarB.S0(1, str);
            }
            lVarB.i1(2, this.D);
            try {
                v.this.a.g();
                try {
                    lVarB.X();
                    v.this.a.K();
                    return Unit.a;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.p.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class U implements Callable<Unit> {
        public final /* synthetic */ String C;
        public final /* synthetic */ boolean D;
        public final /* synthetic */ long E;

        public U(String str, boolean z, long j) {
            this.C = str;
            this.D = z;
            this.E = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = v.this.y.b();
            String str = this.C;
            if (str == null) {
                lVarB.N1(1);
            } else {
                lVarB.S0(1, str);
            }
            lVarB.i1(2, this.D ? 1L : 0L);
            lVarB.i1(3, this.E);
            try {
                v.this.a.g();
                try {
                    lVarB.X();
                    v.this.a.K();
                    return Unit.a;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.y.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class V extends s5.B {
        public V(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user SET contact_name = null, phonetic_name = null";
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class W implements Callable<Unit> {
        public final /* synthetic */ long C;
        public final /* synthetic */ long D;

        public W(long j, long j2) {
            this.C = j;
            this.D = j2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = v.this.z.b();
            lVarB.i1(1, this.C);
            lVarB.i1(2, this.D);
            try {
                v.this.a.g();
                try {
                    lVarB.X();
                    v.this.a.K();
                    return Unit.a;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.z.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class X implements Callable<Unit> {
        public final /* synthetic */ boolean C;
        public final /* synthetic */ String D;
        public final /* synthetic */ String E;
        public final /* synthetic */ String F;
        public final /* synthetic */ String G;
        public final /* synthetic */ String H;
        public final /* synthetic */ String I;
        public final /* synthetic */ long J;

        public X(boolean z, String str, String str2, String str3, String str4, String str5, String str6, long j) {
            this.C = z;
            this.D = str;
            this.E = str2;
            this.F = str3;
            this.G = str4;
            this.H = str5;
            this.I = str6;
            this.J = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = v.this.A.b();
            lVarB.i1(1, this.C ? 1L : 0L);
            lVarB.S0(2, this.D);
            String str = this.E;
            if (str == null) {
                lVarB.N1(3);
            } else {
                lVarB.S0(3, str);
            }
            String str2 = this.F;
            if (str2 == null) {
                lVarB.N1(4);
            } else {
                lVarB.S0(4, str2);
            }
            String str3 = this.G;
            if (str3 == null) {
                lVarB.N1(5);
            } else {
                lVarB.S0(5, str3);
            }
            String str4 = this.H;
            if (str4 == null) {
                lVarB.N1(6);
            } else {
                lVarB.S0(6, str4);
            }
            String str5 = this.I;
            if (str5 == null) {
                lVarB.N1(7);
            } else {
                lVarB.S0(7, str5);
            }
            lVarB.i1(8, this.J);
            try {
                v.this.a.g();
                try {
                    lVarB.X();
                    v.this.a.K();
                    return Unit.a;
                } finally {
                    v.this.a.m();
                }
            } finally {
                v.this.A.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class Y implements Callable<Unit> {
        public final /* synthetic */ UserEntity[] C;

        public Y(UserEntity[] userEntityArr) {
            this.C = userEntityArr;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            v.this.a.g();
            try {
                v.this.B.d(this.C);
                v.this.a.K();
                return Unit.a;
            } finally {
                v.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class Z implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public Z(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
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

    /* JADX INFO: renamed from: Ir.v$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class CallableC0722a implements Callable<Unit> {
        public final /* synthetic */ List C;
        public final /* synthetic */ long D;

        public CallableC0722a(List list, long j) {
            this.C = list;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("UPDATE user SET created_at = ");
            sbB.append("?");
            sbB.append(" WHERE id in (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = v.this.a.j(sbB.toString());
            lVarJ.i1(1, this.D);
            Iterator it = this.C.iterator();
            int i = 2;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            v.this.a.g();
            try {
                lVarJ.X();
                v.this.a.K();
                return Unit.a;
            } finally {
                v.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: Ir.v$a0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class CallableC0723a0 implements Callable<List<UserEntity>> {
        public final /* synthetic */ s5.v C;

        public CallableC0723a0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<UserEntity> call() throws Exception {
            CallableC0723a0 callableC0723a0;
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
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "account_id");
                iD4 = w5.a.d(cursorC, "nickname");
                iD5 = w5.a.d(cursorC, "profile_image_url");
                iD6 = w5.a.d(cursorC, "full_profile_image_url");
                iD7 = w5.a.d(cursorC, "original_profile_image_url");
                iD8 = w5.a.d(cursorC, "status_message");
                iD9 = w5.a.d(cursorC, "relation");
                iD10 = w5.a.d(cursorC, "phone_number");
                iD11 = w5.a.d(cursorC, "raw_phone_number");
                iD12 = w5.a.d(cursorC, "phonetic_name");
                iD13 = w5.a.d(cursorC, "brand_new");
                iD14 = w5.a.d(cursorC, "favorite");
            } catch (Throwable th) {
                th = th;
                callableC0723a0 = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "blocked");
                int iD16 = w5.a.d(cursorC, "friend_nickname");
                int iD17 = w5.a.d(cursorC, "user_type");
                int iD18 = w5.a.d(cursorC, "hidden");
                int iD19 = w5.a.d(cursorC, "purged");
                int iD20 = w5.a.d(cursorC, "suspended");
                int iD21 = w5.a.d(cursorC, "involved_chat_ids");
                int iD22 = w5.a.d(cursorC, "contact_name");
                int iD23 = w5.a.d(cursorC, "created_at");
                int iD24 = w5.a.d(cursorC, "new_badge_updated_at");
                int iD25 = w5.a.d(cursorC, "new_badge_seen_at");
                int iD26 = w5.a.d(cursorC, "screen_token");
                int iD27 = w5.a.d(cursorC, "access_permit");
                int iD28 = w5.a.d(cursorC, "suspected_impostor");
                int iD29 = w5.a.d(cursorC, "country_iso");
                int iD30 = w5.a.d(cursorC, "memorial");
                int iD31 = w5.a.d(cursorC, "verified_creator");
                int i = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Long lValueOf2 = cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3));
                    String string = cursorC.getString(iD4);
                    String string2 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    String string3 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                    String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    String string5 = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    int i2 = cursorC.getInt(iD9);
                    String string6 = cursorC.getString(iD10);
                    String string7 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                    String string8 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                    boolean z = cursorC.getInt(iD13) != 0;
                    int i3 = i;
                    boolean z2 = cursorC.getInt(i3) != 0;
                    int i4 = iD;
                    int i5 = iD15;
                    boolean z3 = cursorC.getInt(i5) != 0;
                    iD15 = i5;
                    int i6 = iD16;
                    String string9 = cursorC.isNull(i6) ? null : cursorC.getString(i6);
                    iD16 = i6;
                    int i7 = iD17;
                    int i8 = cursorC.getInt(i7);
                    iD17 = i7;
                    int i9 = iD18;
                    boolean z4 = cursorC.getInt(i9) != 0;
                    iD18 = i9;
                    int i10 = iD19;
                    boolean z5 = cursorC.getInt(i10) != 0;
                    iD19 = i10;
                    int i11 = iD20;
                    boolean z6 = cursorC.getInt(i11) != 0;
                    iD20 = i11;
                    int i12 = iD21;
                    String string10 = cursorC.isNull(i12) ? null : cursorC.getString(i12);
                    iD21 = i12;
                    int i13 = iD22;
                    String string11 = cursorC.isNull(i13) ? null : cursorC.getString(i13);
                    iD22 = i13;
                    int i14 = iD23;
                    Long lValueOf3 = cursorC.isNull(i14) ? null : Long.valueOf(cursorC.getLong(i14));
                    iD23 = i14;
                    int i15 = iD24;
                    Long lValueOf4 = cursorC.isNull(i15) ? null : Long.valueOf(cursorC.getLong(i15));
                    iD24 = i15;
                    int i16 = iD25;
                    Long lValueOf5 = cursorC.isNull(i16) ? null : Long.valueOf(cursorC.getLong(i16));
                    iD25 = i16;
                    int i17 = iD26;
                    Long lValueOf6 = cursorC.isNull(i17) ? null : Long.valueOf(cursorC.getLong(i17));
                    iD26 = i17;
                    int i18 = iD27;
                    String string12 = cursorC.isNull(i18) ? null : cursorC.getString(i18);
                    iD27 = i18;
                    int i19 = iD28;
                    boolean z7 = cursorC.getInt(i19) != 0;
                    iD28 = i19;
                    int i20 = iD29;
                    String string13 = cursorC.isNull(i20) ? null : cursorC.getString(i20);
                    iD29 = i20;
                    int i21 = iD30;
                    boolean z8 = cursorC.getInt(i21) != 0;
                    iD30 = i21;
                    int i22 = iD31;
                    iD31 = i22;
                    arrayList.add(new UserEntity(lValueOf, j, lValueOf2, string, string2, string3, string4, string5, i2, string6, string7, string8, z, z2, z3, string9, i8, z4, z5, z6, string10, string11, lValueOf3, lValueOf4, lValueOf5, lValueOf6, string12, z7, string13, z8, cursorC.getInt(i22) != 0));
                    iD = i4;
                    i = i3;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                callableC0723a0 = this;
                cursorC.close();
                callableC0723a0.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ir.v$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class CallableC0724b implements Callable<Unit> {
        public final /* synthetic */ List C;
        public final /* synthetic */ boolean D;

        public CallableC0724b(List list, boolean z) {
            this.C = list;
            this.D = z;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("UPDATE user SET hidden = ");
            sbB.append("?");
            sbB.append(" WHERE id in (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = v.this.a.j(sbB.toString());
            lVarJ.i1(1, this.D ? 1L : 0L);
            Iterator it = this.C.iterator();
            int i = 2;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            v.this.a.g();
            try {
                lVarJ.X();
                v.this.a.K();
                return Unit.a;
            } finally {
                v.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: Ir.v$b0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class CallableC0725b0 implements Callable<List<UserEntity>> {
        public final /* synthetic */ s5.v C;

        public CallableC0725b0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<UserEntity> call() throws Exception {
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "account_id");
                int iD4 = w5.a.d(cursorC, "nickname");
                int iD5 = w5.a.d(cursorC, "profile_image_url");
                int iD6 = w5.a.d(cursorC, "full_profile_image_url");
                int iD7 = w5.a.d(cursorC, "original_profile_image_url");
                int iD8 = w5.a.d(cursorC, "status_message");
                int iD9 = w5.a.d(cursorC, "relation");
                int iD10 = w5.a.d(cursorC, "phone_number");
                int iD11 = w5.a.d(cursorC, "raw_phone_number");
                int iD12 = w5.a.d(cursorC, "phonetic_name");
                int iD13 = w5.a.d(cursorC, "brand_new");
                int iD14 = w5.a.d(cursorC, "favorite");
                int iD15 = w5.a.d(cursorC, "blocked");
                int iD16 = w5.a.d(cursorC, "friend_nickname");
                int iD17 = w5.a.d(cursorC, "user_type");
                int iD18 = w5.a.d(cursorC, "hidden");
                int iD19 = w5.a.d(cursorC, "purged");
                int iD20 = w5.a.d(cursorC, "suspended");
                int iD21 = w5.a.d(cursorC, "involved_chat_ids");
                int iD22 = w5.a.d(cursorC, "contact_name");
                int iD23 = w5.a.d(cursorC, "created_at");
                int iD24 = w5.a.d(cursorC, "new_badge_updated_at");
                int iD25 = w5.a.d(cursorC, "new_badge_seen_at");
                int iD26 = w5.a.d(cursorC, "screen_token");
                int iD27 = w5.a.d(cursorC, "access_permit");
                int iD28 = w5.a.d(cursorC, "suspected_impostor");
                int iD29 = w5.a.d(cursorC, "country_iso");
                int iD30 = w5.a.d(cursorC, "memorial");
                int iD31 = w5.a.d(cursorC, "verified_creator");
                int i = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Long lValueOf2 = cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3));
                    String string = cursorC.getString(iD4);
                    String string2 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    String string3 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                    String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    String string5 = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    int i2 = cursorC.getInt(iD9);
                    String string6 = cursorC.getString(iD10);
                    String string7 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                    String string8 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                    boolean z = cursorC.getInt(iD13) != 0;
                    int i3 = i;
                    boolean z2 = cursorC.getInt(i3) != 0;
                    int i4 = iD;
                    int i5 = iD15;
                    boolean z3 = cursorC.getInt(i5) != 0;
                    iD15 = i5;
                    int i6 = iD16;
                    String string9 = cursorC.isNull(i6) ? null : cursorC.getString(i6);
                    iD16 = i6;
                    int i7 = iD17;
                    int i8 = cursorC.getInt(i7);
                    iD17 = i7;
                    int i9 = iD18;
                    boolean z4 = cursorC.getInt(i9) != 0;
                    iD18 = i9;
                    int i10 = iD19;
                    boolean z5 = cursorC.getInt(i10) != 0;
                    iD19 = i10;
                    int i11 = iD20;
                    boolean z6 = cursorC.getInt(i11) != 0;
                    iD20 = i11;
                    int i12 = iD21;
                    String string10 = cursorC.isNull(i12) ? null : cursorC.getString(i12);
                    iD21 = i12;
                    int i13 = iD22;
                    String string11 = cursorC.isNull(i13) ? null : cursorC.getString(i13);
                    iD22 = i13;
                    int i14 = iD23;
                    Long lValueOf3 = cursorC.isNull(i14) ? null : Long.valueOf(cursorC.getLong(i14));
                    iD23 = i14;
                    int i15 = iD24;
                    Long lValueOf4 = cursorC.isNull(i15) ? null : Long.valueOf(cursorC.getLong(i15));
                    iD24 = i15;
                    int i16 = iD25;
                    Long lValueOf5 = cursorC.isNull(i16) ? null : Long.valueOf(cursorC.getLong(i16));
                    iD25 = i16;
                    int i17 = iD26;
                    Long lValueOf6 = cursorC.isNull(i17) ? null : Long.valueOf(cursorC.getLong(i17));
                    iD26 = i17;
                    int i18 = iD27;
                    String string12 = cursorC.isNull(i18) ? null : cursorC.getString(i18);
                    iD27 = i18;
                    int i19 = iD28;
                    boolean z7 = cursorC.getInt(i19) != 0;
                    iD28 = i19;
                    int i20 = iD29;
                    String string13 = cursorC.isNull(i20) ? null : cursorC.getString(i20);
                    iD29 = i20;
                    int i21 = iD30;
                    boolean z8 = cursorC.getInt(i21) != 0;
                    iD30 = i21;
                    int i22 = iD31;
                    iD31 = i22;
                    arrayList.add(new UserEntity(lValueOf, j, lValueOf2, string, string2, string3, string4, string5, i2, string6, string7, string8, z, z2, z3, string9, i8, z4, z5, z6, string10, string11, lValueOf3, lValueOf4, lValueOf5, lValueOf6, string12, z7, string13, z8, cursorC.getInt(i22) != 0));
                    iD = i4;
                    i = i3;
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

    /* JADX INFO: renamed from: Ir.v$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class CallableC0726c implements Callable<Unit> {
        public final /* synthetic */ List C;
        public final /* synthetic */ long D;

        public CallableC0726c(List list, long j) {
            this.C = list;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("UPDATE user SET new_badge_seen_at = ");
            sbB.append("?");
            sbB.append(" WHERE id in (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = v.this.a.j(sbB.toString());
            lVarJ.i1(1, this.D);
            Iterator it = this.C.iterator();
            int i = 2;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            v.this.a.g();
            try {
                lVarJ.X();
                v.this.a.K();
                return Unit.a;
            } finally {
                v.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: Ir.v$c0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class CallableC0727c0 implements Callable<List<UserEntity>> {
        public final /* synthetic */ s5.v C;

        public CallableC0727c0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<UserEntity> call() throws Exception {
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "account_id");
                int iD4 = w5.a.d(cursorC, "nickname");
                int iD5 = w5.a.d(cursorC, "profile_image_url");
                int iD6 = w5.a.d(cursorC, "full_profile_image_url");
                int iD7 = w5.a.d(cursorC, "original_profile_image_url");
                int iD8 = w5.a.d(cursorC, "status_message");
                int iD9 = w5.a.d(cursorC, "relation");
                int iD10 = w5.a.d(cursorC, "phone_number");
                int iD11 = w5.a.d(cursorC, "raw_phone_number");
                int iD12 = w5.a.d(cursorC, "phonetic_name");
                int iD13 = w5.a.d(cursorC, "brand_new");
                int iD14 = w5.a.d(cursorC, "favorite");
                int iD15 = w5.a.d(cursorC, "blocked");
                int iD16 = w5.a.d(cursorC, "friend_nickname");
                int iD17 = w5.a.d(cursorC, "user_type");
                int iD18 = w5.a.d(cursorC, "hidden");
                int iD19 = w5.a.d(cursorC, "purged");
                int iD20 = w5.a.d(cursorC, "suspended");
                int iD21 = w5.a.d(cursorC, "involved_chat_ids");
                int iD22 = w5.a.d(cursorC, "contact_name");
                int iD23 = w5.a.d(cursorC, "created_at");
                int iD24 = w5.a.d(cursorC, "new_badge_updated_at");
                int iD25 = w5.a.d(cursorC, "new_badge_seen_at");
                int iD26 = w5.a.d(cursorC, "screen_token");
                int iD27 = w5.a.d(cursorC, "access_permit");
                int iD28 = w5.a.d(cursorC, "suspected_impostor");
                int iD29 = w5.a.d(cursorC, "country_iso");
                int iD30 = w5.a.d(cursorC, "memorial");
                int iD31 = w5.a.d(cursorC, "verified_creator");
                int i = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Long lValueOf2 = cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3));
                    String string = cursorC.getString(iD4);
                    String string2 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    String string3 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                    String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    String string5 = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    int i2 = cursorC.getInt(iD9);
                    String string6 = cursorC.getString(iD10);
                    String string7 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                    String string8 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                    boolean z = cursorC.getInt(iD13) != 0;
                    int i3 = i;
                    boolean z2 = cursorC.getInt(i3) != 0;
                    int i4 = iD;
                    int i5 = iD15;
                    boolean z3 = cursorC.getInt(i5) != 0;
                    iD15 = i5;
                    int i6 = iD16;
                    String string9 = cursorC.isNull(i6) ? null : cursorC.getString(i6);
                    iD16 = i6;
                    int i7 = iD17;
                    int i8 = cursorC.getInt(i7);
                    iD17 = i7;
                    int i9 = iD18;
                    boolean z4 = cursorC.getInt(i9) != 0;
                    iD18 = i9;
                    int i10 = iD19;
                    boolean z5 = cursorC.getInt(i10) != 0;
                    iD19 = i10;
                    int i11 = iD20;
                    boolean z6 = cursorC.getInt(i11) != 0;
                    iD20 = i11;
                    int i12 = iD21;
                    String string10 = cursorC.isNull(i12) ? null : cursorC.getString(i12);
                    iD21 = i12;
                    int i13 = iD22;
                    String string11 = cursorC.isNull(i13) ? null : cursorC.getString(i13);
                    iD22 = i13;
                    int i14 = iD23;
                    Long lValueOf3 = cursorC.isNull(i14) ? null : Long.valueOf(cursorC.getLong(i14));
                    iD23 = i14;
                    int i15 = iD24;
                    Long lValueOf4 = cursorC.isNull(i15) ? null : Long.valueOf(cursorC.getLong(i15));
                    iD24 = i15;
                    int i16 = iD25;
                    Long lValueOf5 = cursorC.isNull(i16) ? null : Long.valueOf(cursorC.getLong(i16));
                    iD25 = i16;
                    int i17 = iD26;
                    Long lValueOf6 = cursorC.isNull(i17) ? null : Long.valueOf(cursorC.getLong(i17));
                    iD26 = i17;
                    int i18 = iD27;
                    String string12 = cursorC.isNull(i18) ? null : cursorC.getString(i18);
                    iD27 = i18;
                    int i19 = iD28;
                    boolean z7 = cursorC.getInt(i19) != 0;
                    iD28 = i19;
                    int i20 = iD29;
                    String string13 = cursorC.isNull(i20) ? null : cursorC.getString(i20);
                    iD29 = i20;
                    int i21 = iD30;
                    boolean z8 = cursorC.getInt(i21) != 0;
                    iD30 = i21;
                    int i22 = iD31;
                    iD31 = i22;
                    arrayList.add(new UserEntity(lValueOf, j, lValueOf2, string, string2, string3, string4, string5, i2, string6, string7, string8, z, z2, z3, string9, i8, z4, z5, z6, string10, string11, lValueOf3, lValueOf4, lValueOf5, lValueOf6, string12, z7, string13, z8, cursorC.getInt(i22) != 0));
                    iD = i4;
                    i = i3;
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

    /* JADX INFO: renamed from: Ir.v$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class CallableC0728d implements Callable<Unit> {
        public final /* synthetic */ List C;
        public final /* synthetic */ long D;

        public CallableC0728d(List list, long j) {
            this.C = list;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("UPDATE user SET new_badge_updated_at = ");
            sbB.append("?");
            sbB.append(" WHERE id in (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = v.this.a.j(sbB.toString());
            lVarJ.i1(1, this.D);
            Iterator it = this.C.iterator();
            int i = 2;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            v.this.a.g();
            try {
                lVarJ.X();
                v.this.a.K();
                return Unit.a;
            } finally {
                v.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: Ir.v$d0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0729d0 extends s5.B {
        public C0729d0(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user SET brand_new = 0 WHERE brand_new = 1 AND created_at <= ?";
        }
    }

    /* JADX INFO: renamed from: Ir.v$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class CallableC0730e implements Callable<Unit> {
        public final /* synthetic */ List C;
        public final /* synthetic */ int D;

        public CallableC0730e(List list, int i) {
            this.C = list;
            this.D = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("UPDATE user SET relation = ");
            sbB.append("?");
            sbB.append(" WHERE id IN (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = v.this.a.j(sbB.toString());
            lVarJ.i1(1, this.D);
            Iterator it = this.C.iterator();
            int i = 2;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            v.this.a.g();
            try {
                lVarJ.X();
                v.this.a.K();
                return Unit.a;
            } finally {
                v.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: Ir.v$e0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class CallableC0731e0 implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public CallableC0731e0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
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

    /* JADX INFO: renamed from: Ir.v$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class CallableC0732f implements Callable<Unit> {
        public final /* synthetic */ List C;

        public CallableC0732f(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("UPDATE user SET relation = -4, favorite = 0, hidden = 0, brand_new = 0, phonetic_name = null, phone_number = '', friend_nickname = null, raw_phone_number = null, new_badge_seen_at = 0, new_badge_updated_at = 0, screen_token = 0 WHERE id IN (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = v.this.a.j(sbB.toString());
            Iterator it = this.C.iterator();
            int i = 1;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            v.this.a.g();
            try {
                lVarJ.X();
                v.this.a.K();
                return Unit.a;
            } finally {
                v.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: Ir.v$f0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class CallableC0733f0 implements Callable<List<UserEntity>> {
        public final /* synthetic */ s5.v C;

        public CallableC0733f0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<UserEntity> call() throws Exception {
            CallableC0733f0 callableC0733f0;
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
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "account_id");
                iD4 = w5.a.d(cursorC, "nickname");
                iD5 = w5.a.d(cursorC, "profile_image_url");
                iD6 = w5.a.d(cursorC, "full_profile_image_url");
                iD7 = w5.a.d(cursorC, "original_profile_image_url");
                iD8 = w5.a.d(cursorC, "status_message");
                iD9 = w5.a.d(cursorC, "relation");
                iD10 = w5.a.d(cursorC, "phone_number");
                iD11 = w5.a.d(cursorC, "raw_phone_number");
                iD12 = w5.a.d(cursorC, "phonetic_name");
                iD13 = w5.a.d(cursorC, "brand_new");
                iD14 = w5.a.d(cursorC, "favorite");
            } catch (Throwable th) {
                th = th;
                callableC0733f0 = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "blocked");
                int iD16 = w5.a.d(cursorC, "friend_nickname");
                int iD17 = w5.a.d(cursorC, "user_type");
                int iD18 = w5.a.d(cursorC, "hidden");
                int iD19 = w5.a.d(cursorC, "purged");
                int iD20 = w5.a.d(cursorC, "suspended");
                int iD21 = w5.a.d(cursorC, "involved_chat_ids");
                int iD22 = w5.a.d(cursorC, "contact_name");
                int iD23 = w5.a.d(cursorC, "created_at");
                int iD24 = w5.a.d(cursorC, "new_badge_updated_at");
                int iD25 = w5.a.d(cursorC, "new_badge_seen_at");
                int iD26 = w5.a.d(cursorC, "screen_token");
                int iD27 = w5.a.d(cursorC, "access_permit");
                int iD28 = w5.a.d(cursorC, "suspected_impostor");
                int iD29 = w5.a.d(cursorC, "country_iso");
                int iD30 = w5.a.d(cursorC, "memorial");
                int iD31 = w5.a.d(cursorC, "verified_creator");
                int i = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Long lValueOf2 = cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3));
                    String string = cursorC.getString(iD4);
                    String string2 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    String string3 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                    String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    String string5 = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    int i2 = cursorC.getInt(iD9);
                    String string6 = cursorC.getString(iD10);
                    String string7 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                    String string8 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                    boolean z = cursorC.getInt(iD13) != 0;
                    int i3 = i;
                    boolean z2 = cursorC.getInt(i3) != 0;
                    int i4 = iD;
                    int i5 = iD15;
                    boolean z3 = cursorC.getInt(i5) != 0;
                    iD15 = i5;
                    int i6 = iD16;
                    String string9 = cursorC.isNull(i6) ? null : cursorC.getString(i6);
                    iD16 = i6;
                    int i7 = iD17;
                    int i8 = cursorC.getInt(i7);
                    iD17 = i7;
                    int i9 = iD18;
                    boolean z4 = cursorC.getInt(i9) != 0;
                    iD18 = i9;
                    int i10 = iD19;
                    boolean z5 = cursorC.getInt(i10) != 0;
                    iD19 = i10;
                    int i11 = iD20;
                    boolean z6 = cursorC.getInt(i11) != 0;
                    iD20 = i11;
                    int i12 = iD21;
                    String string10 = cursorC.isNull(i12) ? null : cursorC.getString(i12);
                    iD21 = i12;
                    int i13 = iD22;
                    String string11 = cursorC.isNull(i13) ? null : cursorC.getString(i13);
                    iD22 = i13;
                    int i14 = iD23;
                    Long lValueOf3 = cursorC.isNull(i14) ? null : Long.valueOf(cursorC.getLong(i14));
                    iD23 = i14;
                    int i15 = iD24;
                    Long lValueOf4 = cursorC.isNull(i15) ? null : Long.valueOf(cursorC.getLong(i15));
                    iD24 = i15;
                    int i16 = iD25;
                    Long lValueOf5 = cursorC.isNull(i16) ? null : Long.valueOf(cursorC.getLong(i16));
                    iD25 = i16;
                    int i17 = iD26;
                    Long lValueOf6 = cursorC.isNull(i17) ? null : Long.valueOf(cursorC.getLong(i17));
                    iD26 = i17;
                    int i18 = iD27;
                    String string12 = cursorC.isNull(i18) ? null : cursorC.getString(i18);
                    iD27 = i18;
                    int i19 = iD28;
                    boolean z7 = cursorC.getInt(i19) != 0;
                    iD28 = i19;
                    int i20 = iD29;
                    String string13 = cursorC.isNull(i20) ? null : cursorC.getString(i20);
                    iD29 = i20;
                    int i21 = iD30;
                    boolean z8 = cursorC.getInt(i21) != 0;
                    iD30 = i21;
                    int i22 = iD31;
                    iD31 = i22;
                    arrayList.add(new UserEntity(lValueOf, j, lValueOf2, string, string2, string3, string4, string5, i2, string6, string7, string8, z, z2, z3, string9, i8, z4, z5, z6, string10, string11, lValueOf3, lValueOf4, lValueOf5, lValueOf6, string12, z7, string13, z8, cursorC.getInt(i22) != 0));
                    iD = i4;
                    i = i3;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                callableC0733f0 = this;
                cursorC.close();
                callableC0733f0.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ir.v$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0734g extends s5.B {
        public C0734g(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user SET friend_nickname = ? WHERE id = ?";
        }
    }

    /* JADX INFO: renamed from: Ir.v$g0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class CallableC0735g0 implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public CallableC0735g0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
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

    /* JADX INFO: renamed from: Ir.v$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0736h extends s5.B {
        public C0736h(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user SET full_profile_image_url = ? WHERE id = ?";
        }
    }

    /* JADX INFO: renamed from: Ir.v$h0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class CallableC0737h0 implements Callable<List<UserEntity>> {
        public final /* synthetic */ s5.v C;

        public CallableC0737h0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<UserEntity> call() throws Exception {
            CallableC0737h0 callableC0737h0;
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
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "account_id");
                iD4 = w5.a.d(cursorC, "nickname");
                iD5 = w5.a.d(cursorC, "profile_image_url");
                iD6 = w5.a.d(cursorC, "full_profile_image_url");
                iD7 = w5.a.d(cursorC, "original_profile_image_url");
                iD8 = w5.a.d(cursorC, "status_message");
                iD9 = w5.a.d(cursorC, "relation");
                iD10 = w5.a.d(cursorC, "phone_number");
                iD11 = w5.a.d(cursorC, "raw_phone_number");
                iD12 = w5.a.d(cursorC, "phonetic_name");
                iD13 = w5.a.d(cursorC, "brand_new");
                iD14 = w5.a.d(cursorC, "favorite");
            } catch (Throwable th) {
                th = th;
                callableC0737h0 = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "blocked");
                int iD16 = w5.a.d(cursorC, "friend_nickname");
                int iD17 = w5.a.d(cursorC, "user_type");
                int iD18 = w5.a.d(cursorC, "hidden");
                int iD19 = w5.a.d(cursorC, "purged");
                int iD20 = w5.a.d(cursorC, "suspended");
                int iD21 = w5.a.d(cursorC, "involved_chat_ids");
                int iD22 = w5.a.d(cursorC, "contact_name");
                int iD23 = w5.a.d(cursorC, "created_at");
                int iD24 = w5.a.d(cursorC, "new_badge_updated_at");
                int iD25 = w5.a.d(cursorC, "new_badge_seen_at");
                int iD26 = w5.a.d(cursorC, "screen_token");
                int iD27 = w5.a.d(cursorC, "access_permit");
                int iD28 = w5.a.d(cursorC, "suspected_impostor");
                int iD29 = w5.a.d(cursorC, "country_iso");
                int iD30 = w5.a.d(cursorC, "memorial");
                int iD31 = w5.a.d(cursorC, "verified_creator");
                int i = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Long lValueOf2 = cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3));
                    String string = cursorC.getString(iD4);
                    String string2 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    String string3 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                    String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    String string5 = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    int i2 = cursorC.getInt(iD9);
                    String string6 = cursorC.getString(iD10);
                    String string7 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                    String string8 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                    boolean z = cursorC.getInt(iD13) != 0;
                    int i3 = i;
                    boolean z2 = cursorC.getInt(i3) != 0;
                    int i4 = iD;
                    int i5 = iD15;
                    boolean z3 = cursorC.getInt(i5) != 0;
                    iD15 = i5;
                    int i6 = iD16;
                    String string9 = cursorC.isNull(i6) ? null : cursorC.getString(i6);
                    iD16 = i6;
                    int i7 = iD17;
                    int i8 = cursorC.getInt(i7);
                    iD17 = i7;
                    int i9 = iD18;
                    boolean z4 = cursorC.getInt(i9) != 0;
                    iD18 = i9;
                    int i10 = iD19;
                    boolean z5 = cursorC.getInt(i10) != 0;
                    iD19 = i10;
                    int i11 = iD20;
                    boolean z6 = cursorC.getInt(i11) != 0;
                    iD20 = i11;
                    int i12 = iD21;
                    String string10 = cursorC.isNull(i12) ? null : cursorC.getString(i12);
                    iD21 = i12;
                    int i13 = iD22;
                    String string11 = cursorC.isNull(i13) ? null : cursorC.getString(i13);
                    iD22 = i13;
                    int i14 = iD23;
                    Long lValueOf3 = cursorC.isNull(i14) ? null : Long.valueOf(cursorC.getLong(i14));
                    iD23 = i14;
                    int i15 = iD24;
                    Long lValueOf4 = cursorC.isNull(i15) ? null : Long.valueOf(cursorC.getLong(i15));
                    iD24 = i15;
                    int i16 = iD25;
                    Long lValueOf5 = cursorC.isNull(i16) ? null : Long.valueOf(cursorC.getLong(i16));
                    iD25 = i16;
                    int i17 = iD26;
                    Long lValueOf6 = cursorC.isNull(i17) ? null : Long.valueOf(cursorC.getLong(i17));
                    iD26 = i17;
                    int i18 = iD27;
                    String string12 = cursorC.isNull(i18) ? null : cursorC.getString(i18);
                    iD27 = i18;
                    int i19 = iD28;
                    boolean z7 = cursorC.getInt(i19) != 0;
                    iD28 = i19;
                    int i20 = iD29;
                    String string13 = cursorC.isNull(i20) ? null : cursorC.getString(i20);
                    iD29 = i20;
                    int i21 = iD30;
                    boolean z8 = cursorC.getInt(i21) != 0;
                    iD30 = i21;
                    int i22 = iD31;
                    iD31 = i22;
                    arrayList.add(new UserEntity(lValueOf, j, lValueOf2, string, string2, string3, string4, string5, i2, string6, string7, string8, z, z2, z3, string9, i8, z4, z5, z6, string10, string11, lValueOf3, lValueOf4, lValueOf5, lValueOf6, string12, z7, string13, z8, cursorC.getInt(i22) != 0));
                    iD = i4;
                    i = i3;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                callableC0737h0 = this;
                cursorC.close();
                callableC0737h0.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ir.v$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0738i extends s5.B {
        public C0738i(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user SET involved_chat_ids = ? WHERE id = ?";
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class i0 implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public i0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
            try {
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(Long.valueOf(cursorC.getLong(0)));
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

    /* JADX INFO: renamed from: Ir.v$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0739j extends s5.B {
        public C0739j(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user SET original_profile_image_url = ? WHERE id = ?";
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class j0 extends s5.B {
        public j0(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user SET access_permit = ? WHERE id = ?";
        }
    }

    /* JADX INFO: renamed from: Ir.v$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0740k extends s5.B {
        public C0740k(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user SET phone_number = ?, raw_phone_number = ? WHERE id = ?";
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class k0 implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public k0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
            try {
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(Long.valueOf(cursorC.getLong(0)));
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

    /* JADX INFO: renamed from: Ir.v$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0741l extends s5.B {
        public C0741l(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user SET profile_image_url = ? WHERE id = ?";
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class l0 implements Callable<UserEntity> {
        public final /* synthetic */ s5.v C;

        public l0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserEntity call() throws Exception {
            UserEntity userEntity;
            l0 l0Var = this;
            Cursor cursorC = w5.b.c(v.this.a, l0Var.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "account_id");
                int iD4 = w5.a.d(cursorC, "nickname");
                int iD5 = w5.a.d(cursorC, "profile_image_url");
                int iD6 = w5.a.d(cursorC, "full_profile_image_url");
                int iD7 = w5.a.d(cursorC, "original_profile_image_url");
                int iD8 = w5.a.d(cursorC, "status_message");
                int iD9 = w5.a.d(cursorC, "relation");
                int iD10 = w5.a.d(cursorC, "phone_number");
                int iD11 = w5.a.d(cursorC, "raw_phone_number");
                int iD12 = w5.a.d(cursorC, "phonetic_name");
                int iD13 = w5.a.d(cursorC, "brand_new");
                int iD14 = w5.a.d(cursorC, "favorite");
                try {
                    int iD15 = w5.a.d(cursorC, "blocked");
                    int iD16 = w5.a.d(cursorC, "friend_nickname");
                    int iD17 = w5.a.d(cursorC, "user_type");
                    int iD18 = w5.a.d(cursorC, "hidden");
                    int iD19 = w5.a.d(cursorC, "purged");
                    int iD20 = w5.a.d(cursorC, "suspended");
                    int iD21 = w5.a.d(cursorC, "involved_chat_ids");
                    int iD22 = w5.a.d(cursorC, "contact_name");
                    int iD23 = w5.a.d(cursorC, "created_at");
                    int iD24 = w5.a.d(cursorC, "new_badge_updated_at");
                    int iD25 = w5.a.d(cursorC, "new_badge_seen_at");
                    int iD26 = w5.a.d(cursorC, "screen_token");
                    int iD27 = w5.a.d(cursorC, "access_permit");
                    int iD28 = w5.a.d(cursorC, "suspected_impostor");
                    int iD29 = w5.a.d(cursorC, "country_iso");
                    int iD30 = w5.a.d(cursorC, "memorial");
                    int iD31 = w5.a.d(cursorC, "verified_creator");
                    if (cursorC.moveToFirst()) {
                        userEntity = new UserEntity(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3)), cursorC.getString(iD4), cursorC.isNull(iD5) ? null : cursorC.getString(iD5), cursorC.isNull(iD6) ? null : cursorC.getString(iD6), cursorC.isNull(iD7) ? null : cursorC.getString(iD7), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.getInt(iD9), cursorC.getString(iD10), cursorC.isNull(iD11) ? null : cursorC.getString(iD11), cursorC.isNull(iD12) ? null : cursorC.getString(iD12), cursorC.getInt(iD13) != 0, cursorC.getInt(iD14) != 0, cursorC.getInt(iD15) != 0, cursorC.isNull(iD16) ? null : cursorC.getString(iD16), cursorC.getInt(iD17), cursorC.getInt(iD18) != 0, cursorC.getInt(iD19) != 0, cursorC.getInt(iD20) != 0, cursorC.isNull(iD21) ? null : cursorC.getString(iD21), cursorC.isNull(iD22) ? null : cursorC.getString(iD22), cursorC.isNull(iD23) ? null : Long.valueOf(cursorC.getLong(iD23)), cursorC.isNull(iD24) ? null : Long.valueOf(cursorC.getLong(iD24)), cursorC.isNull(iD25) ? null : Long.valueOf(cursorC.getLong(iD25)), cursorC.isNull(iD26) ? null : Long.valueOf(cursorC.getLong(iD26)), cursorC.isNull(iD27) ? null : cursorC.getString(iD27), cursorC.getInt(iD28) != 0, cursorC.isNull(iD29) ? null : cursorC.getString(iD29), cursorC.getInt(iD30) != 0, cursorC.getInt(iD31) != 0);
                    } else {
                        userEntity = null;
                    }
                    cursorC.close();
                    this.C.k();
                    return userEntity;
                } catch (Throwable th) {
                    th = th;
                    l0Var = this;
                    cursorC.close();
                    l0Var.C.k();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: Ir.v$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0742m extends s5.B {
        public C0742m(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user SET purged = ?, hidden = 0, friend_nickname = '' WHERE id = ?";
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class m0 implements Callable<List<UserEntity>> {
        public final /* synthetic */ s5.v C;

        public m0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<UserEntity> call() throws Exception {
            m0 m0Var;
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
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "account_id");
                iD4 = w5.a.d(cursorC, "nickname");
                iD5 = w5.a.d(cursorC, "profile_image_url");
                iD6 = w5.a.d(cursorC, "full_profile_image_url");
                iD7 = w5.a.d(cursorC, "original_profile_image_url");
                iD8 = w5.a.d(cursorC, "status_message");
                iD9 = w5.a.d(cursorC, "relation");
                iD10 = w5.a.d(cursorC, "phone_number");
                iD11 = w5.a.d(cursorC, "raw_phone_number");
                iD12 = w5.a.d(cursorC, "phonetic_name");
                iD13 = w5.a.d(cursorC, "brand_new");
                iD14 = w5.a.d(cursorC, "favorite");
            } catch (Throwable th) {
                th = th;
                m0Var = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "blocked");
                int iD16 = w5.a.d(cursorC, "friend_nickname");
                int iD17 = w5.a.d(cursorC, "user_type");
                int iD18 = w5.a.d(cursorC, "hidden");
                int iD19 = w5.a.d(cursorC, "purged");
                int iD20 = w5.a.d(cursorC, "suspended");
                int iD21 = w5.a.d(cursorC, "involved_chat_ids");
                int iD22 = w5.a.d(cursorC, "contact_name");
                int iD23 = w5.a.d(cursorC, "created_at");
                int iD24 = w5.a.d(cursorC, "new_badge_updated_at");
                int iD25 = w5.a.d(cursorC, "new_badge_seen_at");
                int iD26 = w5.a.d(cursorC, "screen_token");
                int iD27 = w5.a.d(cursorC, "access_permit");
                int iD28 = w5.a.d(cursorC, "suspected_impostor");
                int iD29 = w5.a.d(cursorC, "country_iso");
                int iD30 = w5.a.d(cursorC, "memorial");
                int iD31 = w5.a.d(cursorC, "verified_creator");
                int i = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Long lValueOf2 = cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3));
                    String string = cursorC.getString(iD4);
                    String string2 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    String string3 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                    String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    String string5 = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    int i2 = cursorC.getInt(iD9);
                    String string6 = cursorC.getString(iD10);
                    String string7 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                    String string8 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                    boolean z = cursorC.getInt(iD13) != 0;
                    int i3 = i;
                    boolean z2 = cursorC.getInt(i3) != 0;
                    int i4 = iD;
                    int i5 = iD15;
                    boolean z3 = cursorC.getInt(i5) != 0;
                    iD15 = i5;
                    int i6 = iD16;
                    String string9 = cursorC.isNull(i6) ? null : cursorC.getString(i6);
                    iD16 = i6;
                    int i7 = iD17;
                    int i8 = cursorC.getInt(i7);
                    iD17 = i7;
                    int i9 = iD18;
                    boolean z4 = cursorC.getInt(i9) != 0;
                    iD18 = i9;
                    int i10 = iD19;
                    boolean z5 = cursorC.getInt(i10) != 0;
                    iD19 = i10;
                    int i11 = iD20;
                    boolean z6 = cursorC.getInt(i11) != 0;
                    iD20 = i11;
                    int i12 = iD21;
                    String string10 = cursorC.isNull(i12) ? null : cursorC.getString(i12);
                    iD21 = i12;
                    int i13 = iD22;
                    String string11 = cursorC.isNull(i13) ? null : cursorC.getString(i13);
                    iD22 = i13;
                    int i14 = iD23;
                    Long lValueOf3 = cursorC.isNull(i14) ? null : Long.valueOf(cursorC.getLong(i14));
                    iD23 = i14;
                    int i15 = iD24;
                    Long lValueOf4 = cursorC.isNull(i15) ? null : Long.valueOf(cursorC.getLong(i15));
                    iD24 = i15;
                    int i16 = iD25;
                    Long lValueOf5 = cursorC.isNull(i16) ? null : Long.valueOf(cursorC.getLong(i16));
                    iD25 = i16;
                    int i17 = iD26;
                    Long lValueOf6 = cursorC.isNull(i17) ? null : Long.valueOf(cursorC.getLong(i17));
                    iD26 = i17;
                    int i18 = iD27;
                    String string12 = cursorC.isNull(i18) ? null : cursorC.getString(i18);
                    iD27 = i18;
                    int i19 = iD28;
                    boolean z7 = cursorC.getInt(i19) != 0;
                    iD28 = i19;
                    int i20 = iD29;
                    String string13 = cursorC.isNull(i20) ? null : cursorC.getString(i20);
                    iD29 = i20;
                    int i21 = iD30;
                    boolean z8 = cursorC.getInt(i21) != 0;
                    iD30 = i21;
                    int i22 = iD31;
                    iD31 = i22;
                    arrayList.add(new UserEntity(lValueOf, j, lValueOf2, string, string2, string3, string4, string5, i2, string6, string7, string8, z, z2, z3, string9, i8, z4, z5, z6, string10, string11, lValueOf3, lValueOf4, lValueOf5, lValueOf6, string12, z7, string13, z8, cursorC.getInt(i22) != 0));
                    iD = i4;
                    i = i3;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                m0Var = this;
                cursorC.close();
                m0Var.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ir.v$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0743n extends s5.B {
        public C0743n(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user SET screen_token = ? WHERE id = ?";
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class n0 implements Callable<List<UserEntity>> {
        public final /* synthetic */ s5.v C;

        public n0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<UserEntity> call() throws Exception {
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "account_id");
                int iD4 = w5.a.d(cursorC, "nickname");
                int iD5 = w5.a.d(cursorC, "profile_image_url");
                int iD6 = w5.a.d(cursorC, "full_profile_image_url");
                int iD7 = w5.a.d(cursorC, "original_profile_image_url");
                int iD8 = w5.a.d(cursorC, "status_message");
                int iD9 = w5.a.d(cursorC, "relation");
                int iD10 = w5.a.d(cursorC, "phone_number");
                int iD11 = w5.a.d(cursorC, "raw_phone_number");
                int iD12 = w5.a.d(cursorC, "phonetic_name");
                int iD13 = w5.a.d(cursorC, "brand_new");
                int iD14 = w5.a.d(cursorC, "favorite");
                int iD15 = w5.a.d(cursorC, "blocked");
                int iD16 = w5.a.d(cursorC, "friend_nickname");
                int iD17 = w5.a.d(cursorC, "user_type");
                int iD18 = w5.a.d(cursorC, "hidden");
                int iD19 = w5.a.d(cursorC, "purged");
                int iD20 = w5.a.d(cursorC, "suspended");
                int iD21 = w5.a.d(cursorC, "involved_chat_ids");
                int iD22 = w5.a.d(cursorC, "contact_name");
                int iD23 = w5.a.d(cursorC, "created_at");
                int iD24 = w5.a.d(cursorC, "new_badge_updated_at");
                int iD25 = w5.a.d(cursorC, "new_badge_seen_at");
                int iD26 = w5.a.d(cursorC, "screen_token");
                int iD27 = w5.a.d(cursorC, "access_permit");
                int iD28 = w5.a.d(cursorC, "suspected_impostor");
                int iD29 = w5.a.d(cursorC, "country_iso");
                int iD30 = w5.a.d(cursorC, "memorial");
                int iD31 = w5.a.d(cursorC, "verified_creator");
                int i = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Long lValueOf2 = cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3));
                    String string = cursorC.getString(iD4);
                    String string2 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    String string3 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                    String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    String string5 = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    int i2 = cursorC.getInt(iD9);
                    String string6 = cursorC.getString(iD10);
                    String string7 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                    String string8 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                    boolean z = cursorC.getInt(iD13) != 0;
                    int i3 = i;
                    boolean z2 = cursorC.getInt(i3) != 0;
                    int i4 = iD;
                    int i5 = iD15;
                    boolean z3 = cursorC.getInt(i5) != 0;
                    iD15 = i5;
                    int i6 = iD16;
                    String string9 = cursorC.isNull(i6) ? null : cursorC.getString(i6);
                    iD16 = i6;
                    int i7 = iD17;
                    int i8 = cursorC.getInt(i7);
                    iD17 = i7;
                    int i9 = iD18;
                    boolean z4 = cursorC.getInt(i9) != 0;
                    iD18 = i9;
                    int i10 = iD19;
                    boolean z5 = cursorC.getInt(i10) != 0;
                    iD19 = i10;
                    int i11 = iD20;
                    boolean z6 = cursorC.getInt(i11) != 0;
                    iD20 = i11;
                    int i12 = iD21;
                    String string10 = cursorC.isNull(i12) ? null : cursorC.getString(i12);
                    iD21 = i12;
                    int i13 = iD22;
                    String string11 = cursorC.isNull(i13) ? null : cursorC.getString(i13);
                    iD22 = i13;
                    int i14 = iD23;
                    Long lValueOf3 = cursorC.isNull(i14) ? null : Long.valueOf(cursorC.getLong(i14));
                    iD23 = i14;
                    int i15 = iD24;
                    Long lValueOf4 = cursorC.isNull(i15) ? null : Long.valueOf(cursorC.getLong(i15));
                    iD24 = i15;
                    int i16 = iD25;
                    Long lValueOf5 = cursorC.isNull(i16) ? null : Long.valueOf(cursorC.getLong(i16));
                    iD25 = i16;
                    int i17 = iD26;
                    Long lValueOf6 = cursorC.isNull(i17) ? null : Long.valueOf(cursorC.getLong(i17));
                    iD26 = i17;
                    int i18 = iD27;
                    String string12 = cursorC.isNull(i18) ? null : cursorC.getString(i18);
                    iD27 = i18;
                    int i19 = iD28;
                    boolean z7 = cursorC.getInt(i19) != 0;
                    iD28 = i19;
                    int i20 = iD29;
                    String string13 = cursorC.isNull(i20) ? null : cursorC.getString(i20);
                    iD29 = i20;
                    int i21 = iD30;
                    boolean z8 = cursorC.getInt(i21) != 0;
                    iD30 = i21;
                    int i22 = iD31;
                    iD31 = i22;
                    arrayList.add(new UserEntity(lValueOf, j, lValueOf2, string, string2, string3, string4, string5, i2, string6, string7, string8, z, z2, z3, string9, i8, z4, z5, z6, string10, string11, lValueOf3, lValueOf4, lValueOf5, lValueOf6, string12, z7, string13, z8, cursorC.getInt(i22) != 0));
                    iD = i4;
                    i = i3;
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

    /* JADX INFO: renamed from: Ir.v$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0744o extends s5.B {
        public C0744o(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user SET suspected_impostor = ? WHERE id = ?";
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class o0 implements Callable<List<InvolvedChatIdsWithId>> {
        public final /* synthetic */ s5.v C;

        public o0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<InvolvedChatIdsWithId> call() throws Exception {
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
            try {
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new InvolvedChatIdsWithId(cursorC.getLong(0), cursorC.isNull(1) ? null : cursorC.getString(1)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: Ir.v$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0745p extends s5.B {
        public C0745p(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n            UPDATE user\n            SET\n                account_id = ?,\n                user_type = ?,\n                relation = ?,\n                suspended = ?,\n                nickname = ?,\n                access_permit = ?,\n                suspected_impostor = ?,\n                involved_chat_ids = ?\n            WHERE id = ?\n        ";
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class p0 implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public p0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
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

    /* JADX INFO: renamed from: Ir.v$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0746q extends s5.i<UserEntity> {
        public C0746q(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE OR ABORT `user` SET `_id` = ?,`id` = ?,`account_id` = ?,`nickname` = ?,`profile_image_url` = ?,`full_profile_image_url` = ?,`original_profile_image_url` = ?,`status_message` = ?,`relation` = ?,`phone_number` = ?,`raw_phone_number` = ?,`phonetic_name` = ?,`brand_new` = ?,`favorite` = ?,`blocked` = ?,`friend_nickname` = ?,`user_type` = ?,`hidden` = ?,`purged` = ?,`suspended` = ?,`involved_chat_ids` = ?,`contact_name` = ?,`created_at` = ?,`new_badge_updated_at` = ?,`new_badge_seen_at` = ?,`screen_token` = ?,`access_permit` = ?,`suspected_impostor` = ?,`country_iso` = ?,`memorial` = ?,`verified_creator` = ? WHERE `_id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, UserEntity userEntity) {
            if (userEntity.getPrimaryKey() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, userEntity.getPrimaryKey().longValue());
            }
            lVar.i1(2, userEntity.getId());
            if (userEntity.getAccountId() == null) {
                lVar.N1(3);
            } else {
                lVar.i1(3, userEntity.getAccountId().longValue());
            }
            lVar.S0(4, userEntity.getNickname());
            if (userEntity.getProfileImageUrl() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, userEntity.getProfileImageUrl());
            }
            if (userEntity.getFullProfileImageUrl() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, userEntity.getFullProfileImageUrl());
            }
            if (userEntity.getOriginalProfileImageUrl() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, userEntity.getOriginalProfileImageUrl());
            }
            if (userEntity.getStatusMessage() == null) {
                lVar.N1(8);
            } else {
                lVar.S0(8, userEntity.getStatusMessage());
            }
            lVar.i1(9, userEntity.getRelation());
            lVar.S0(10, userEntity.getPhoneNumber());
            if (userEntity.getRawPhoneNumber() == null) {
                lVar.N1(11);
            } else {
                lVar.S0(11, userEntity.getRawPhoneNumber());
            }
            if (userEntity.getPhoneticName() == null) {
                lVar.N1(12);
            } else {
                lVar.S0(12, userEntity.getPhoneticName());
            }
            lVar.i1(13, userEntity.getBrandNew() ? 1L : 0L);
            lVar.i1(14, userEntity.getFavorite() ? 1L : 0L);
            lVar.i1(15, userEntity.getBlocked() ? 1L : 0L);
            if (userEntity.getFriendNickname() == null) {
                lVar.N1(16);
            } else {
                lVar.S0(16, userEntity.getFriendNickname());
            }
            lVar.i1(17, userEntity.getUserType());
            lVar.i1(18, userEntity.getHidden() ? 1L : 0L);
            lVar.i1(19, userEntity.getPurged() ? 1L : 0L);
            lVar.i1(20, userEntity.getSuspended() ? 1L : 0L);
            if (userEntity.getInvolvedChatIds() == null) {
                lVar.N1(21);
            } else {
                lVar.S0(21, userEntity.getInvolvedChatIds());
            }
            if (userEntity.getContactName() == null) {
                lVar.N1(22);
            } else {
                lVar.S0(22, userEntity.getContactName());
            }
            if (userEntity.getCreatedAt() == null) {
                lVar.N1(23);
            } else {
                lVar.i1(23, userEntity.getCreatedAt().longValue());
            }
            if (userEntity.getNewBadgeUpdatedAt() == null) {
                lVar.N1(24);
            } else {
                lVar.i1(24, userEntity.getNewBadgeUpdatedAt().longValue());
            }
            if (userEntity.getNewBadgeSeenAt() == null) {
                lVar.N1(25);
            } else {
                lVar.i1(25, userEntity.getNewBadgeSeenAt().longValue());
            }
            if (userEntity.getScreenToken() == null) {
                lVar.N1(26);
            } else {
                lVar.i1(26, userEntity.getScreenToken().longValue());
            }
            if (userEntity.getAccessPermit() == null) {
                lVar.N1(27);
            } else {
                lVar.S0(27, userEntity.getAccessPermit());
            }
            lVar.i1(28, userEntity.getSuspectedImposter() ? 1L : 0L);
            if (userEntity.getCountryIso() == null) {
                lVar.N1(29);
            } else {
                lVar.S0(29, userEntity.getCountryIso());
            }
            lVar.i1(30, userEntity.getMemorial() ? 1L : 0L);
            lVar.i1(31, userEntity.getVerifiedCreator() ? 1L : 0L);
            if (userEntity.getPrimaryKey() == null) {
                lVar.N1(32);
            } else {
                lVar.i1(32, userEntity.getPrimaryKey().longValue());
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class q0 implements Callable<List<RelationWithId>> {
        public final /* synthetic */ s5.v C;

        public q0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<RelationWithId> call() throws Exception {
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
            try {
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new RelationWithId(cursorC.getLong(0), cursorC.getInt(1)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: Ir.v$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0747r extends s5.B {
        public C0747r(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n            UPDATE user\n            SET\n                account_id = ?,\n                user_type = ?,\n                relation = ?,\n                suspended = ?,\n                memorial = ?,\n                nickname = ?,\n                status_message = ?,\n                screen_token = ?,\n                profile_image_url = ?,\n                full_profile_image_url = ?,\n                original_profile_image_url = ?,\n                phone_number = ?,\n                verified_creator = ?,\n                friend_nickname = ?,\n                favorite = ?,\n                hidden = ?,\n                suspected_impostor = ?,\n                purged = ?\n            WHERE id = ?\n        ";
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class r0 extends s5.B {
        public r0(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user SET contact_name = ?, phonetic_name = ? WHERE id = ?";
        }
    }

    /* JADX INFO: renamed from: Ir.v$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0748s extends s5.B {
        public C0748s(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n            UPDATE user\n            SET\n                nickname = ?,\n                status_message = ?,\n                profile_image_url = ?,\n                full_profile_image_url = ?,\n                original_profile_image_url = ?,\n                memorial = ?,\n                verified_creator = ?,\n                screen_token = ?,\n                suspended = ?,\n                suspected_impostor = ?\n            WHERE id = ?\n        ";
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class s0 implements Callable<UserEntity> {
        public final /* synthetic */ s5.v C;

        public s0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserEntity call() throws Exception {
            UserEntity userEntity;
            s0 s0Var = this;
            Cursor cursorC = w5.b.c(v.this.a, s0Var.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "account_id");
                int iD4 = w5.a.d(cursorC, "nickname");
                int iD5 = w5.a.d(cursorC, "profile_image_url");
                int iD6 = w5.a.d(cursorC, "full_profile_image_url");
                int iD7 = w5.a.d(cursorC, "original_profile_image_url");
                int iD8 = w5.a.d(cursorC, "status_message");
                int iD9 = w5.a.d(cursorC, "relation");
                int iD10 = w5.a.d(cursorC, "phone_number");
                int iD11 = w5.a.d(cursorC, "raw_phone_number");
                int iD12 = w5.a.d(cursorC, "phonetic_name");
                int iD13 = w5.a.d(cursorC, "brand_new");
                int iD14 = w5.a.d(cursorC, "favorite");
                try {
                    int iD15 = w5.a.d(cursorC, "blocked");
                    int iD16 = w5.a.d(cursorC, "friend_nickname");
                    int iD17 = w5.a.d(cursorC, "user_type");
                    int iD18 = w5.a.d(cursorC, "hidden");
                    int iD19 = w5.a.d(cursorC, "purged");
                    int iD20 = w5.a.d(cursorC, "suspended");
                    int iD21 = w5.a.d(cursorC, "involved_chat_ids");
                    int iD22 = w5.a.d(cursorC, "contact_name");
                    int iD23 = w5.a.d(cursorC, "created_at");
                    int iD24 = w5.a.d(cursorC, "new_badge_updated_at");
                    int iD25 = w5.a.d(cursorC, "new_badge_seen_at");
                    int iD26 = w5.a.d(cursorC, "screen_token");
                    int iD27 = w5.a.d(cursorC, "access_permit");
                    int iD28 = w5.a.d(cursorC, "suspected_impostor");
                    int iD29 = w5.a.d(cursorC, "country_iso");
                    int iD30 = w5.a.d(cursorC, "memorial");
                    int iD31 = w5.a.d(cursorC, "verified_creator");
                    if (cursorC.moveToFirst()) {
                        userEntity = new UserEntity(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3)), cursorC.getString(iD4), cursorC.isNull(iD5) ? null : cursorC.getString(iD5), cursorC.isNull(iD6) ? null : cursorC.getString(iD6), cursorC.isNull(iD7) ? null : cursorC.getString(iD7), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.getInt(iD9), cursorC.getString(iD10), cursorC.isNull(iD11) ? null : cursorC.getString(iD11), cursorC.isNull(iD12) ? null : cursorC.getString(iD12), cursorC.getInt(iD13) != 0, cursorC.getInt(iD14) != 0, cursorC.getInt(iD15) != 0, cursorC.isNull(iD16) ? null : cursorC.getString(iD16), cursorC.getInt(iD17), cursorC.getInt(iD18) != 0, cursorC.getInt(iD19) != 0, cursorC.getInt(iD20) != 0, cursorC.isNull(iD21) ? null : cursorC.getString(iD21), cursorC.isNull(iD22) ? null : cursorC.getString(iD22), cursorC.isNull(iD23) ? null : Long.valueOf(cursorC.getLong(iD23)), cursorC.isNull(iD24) ? null : Long.valueOf(cursorC.getLong(iD24)), cursorC.isNull(iD25) ? null : Long.valueOf(cursorC.getLong(iD25)), cursorC.isNull(iD26) ? null : Long.valueOf(cursorC.getLong(iD26)), cursorC.isNull(iD27) ? null : cursorC.getString(iD27), cursorC.getInt(iD28) != 0, cursorC.isNull(iD29) ? null : cursorC.getString(iD29), cursorC.getInt(iD30) != 0, cursorC.getInt(iD31) != 0);
                    } else {
                        userEntity = null;
                    }
                    cursorC.close();
                    this.C.k();
                    return userEntity;
                } catch (Throwable th) {
                    th = th;
                    s0Var = this;
                    cursorC.close();
                    s0Var.C.k();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: Ir.v$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0749t extends s5.B {
        public C0749t(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n            UPDATE user\n            SET\n                new_badge_seen_at = ?,\n                brand_new = ?\n            WHERE id = ?\n        ";
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class t0 implements Callable<UserEntity> {
        public final /* synthetic */ s5.v C;

        public t0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserEntity call() throws Exception {
            UserEntity userEntity;
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "account_id");
                int iD4 = w5.a.d(cursorC, "nickname");
                int iD5 = w5.a.d(cursorC, "profile_image_url");
                int iD6 = w5.a.d(cursorC, "full_profile_image_url");
                int iD7 = w5.a.d(cursorC, "original_profile_image_url");
                int iD8 = w5.a.d(cursorC, "status_message");
                int iD9 = w5.a.d(cursorC, "relation");
                int iD10 = w5.a.d(cursorC, "phone_number");
                int iD11 = w5.a.d(cursorC, "raw_phone_number");
                int iD12 = w5.a.d(cursorC, "phonetic_name");
                int iD13 = w5.a.d(cursorC, "brand_new");
                int iD14 = w5.a.d(cursorC, "favorite");
                int iD15 = w5.a.d(cursorC, "blocked");
                int iD16 = w5.a.d(cursorC, "friend_nickname");
                int iD17 = w5.a.d(cursorC, "user_type");
                int iD18 = w5.a.d(cursorC, "hidden");
                int iD19 = w5.a.d(cursorC, "purged");
                int iD20 = w5.a.d(cursorC, "suspended");
                int iD21 = w5.a.d(cursorC, "involved_chat_ids");
                int iD22 = w5.a.d(cursorC, "contact_name");
                int iD23 = w5.a.d(cursorC, "created_at");
                int iD24 = w5.a.d(cursorC, "new_badge_updated_at");
                int iD25 = w5.a.d(cursorC, "new_badge_seen_at");
                int iD26 = w5.a.d(cursorC, "screen_token");
                int iD27 = w5.a.d(cursorC, "access_permit");
                int iD28 = w5.a.d(cursorC, "suspected_impostor");
                int iD29 = w5.a.d(cursorC, "country_iso");
                int iD30 = w5.a.d(cursorC, "memorial");
                int iD31 = w5.a.d(cursorC, "verified_creator");
                if (cursorC.moveToFirst()) {
                    userEntity = new UserEntity(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3)), cursorC.getString(iD4), cursorC.isNull(iD5) ? null : cursorC.getString(iD5), cursorC.isNull(iD6) ? null : cursorC.getString(iD6), cursorC.isNull(iD7) ? null : cursorC.getString(iD7), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.getInt(iD9), cursorC.getString(iD10), cursorC.isNull(iD11) ? null : cursorC.getString(iD11), cursorC.isNull(iD12) ? null : cursorC.getString(iD12), cursorC.getInt(iD13) != 0, cursorC.getInt(iD14) != 0, cursorC.getInt(iD15) != 0, cursorC.isNull(iD16) ? null : cursorC.getString(iD16), cursorC.getInt(iD17), cursorC.getInt(iD18) != 0, cursorC.getInt(iD19) != 0, cursorC.getInt(iD20) != 0, cursorC.isNull(iD21) ? null : cursorC.getString(iD21), cursorC.isNull(iD22) ? null : cursorC.getString(iD22), cursorC.isNull(iD23) ? null : Long.valueOf(cursorC.getLong(iD23)), cursorC.isNull(iD24) ? null : Long.valueOf(cursorC.getLong(iD24)), cursorC.isNull(iD25) ? null : Long.valueOf(cursorC.getLong(iD25)), cursorC.isNull(iD26) ? null : Long.valueOf(cursorC.getLong(iD26)), cursorC.isNull(iD27) ? null : cursorC.getString(iD27), cursorC.getInt(iD28) != 0, cursorC.isNull(iD29) ? null : cursorC.getString(iD29), cursorC.getInt(iD30) != 0, cursorC.getInt(iD31) != 0);
                } else {
                    userEntity = null;
                }
                return userEntity;
            } finally {
                cursorC.close();
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    /* JADX INFO: renamed from: Ir.v$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0750u extends s5.B {
        public C0750u(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user SET nickname = ? WHERE id = ?";
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class u0 implements Callable<Map<Long, Long>> {
        public final /* synthetic */ s5.v C;

        public u0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<Long, Long> call() throws Exception {
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "account_id");
                int iD2 = w5.a.d(cursorC, "id");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (cursorC.moveToNext()) {
                    Long lValueOf = Long.valueOf(cursorC.getLong(iD));
                    if (cursorC.isNull(iD2)) {
                        linkedHashMap.put(lValueOf, null);
                    } else {
                        Long lValueOf2 = Long.valueOf(cursorC.getLong(iD2));
                        if (!linkedHashMap.containsKey(lValueOf)) {
                            linkedHashMap.put(lValueOf, lValueOf2);
                        }
                    }
                }
                cursorC.close();
                this.C.k();
                return linkedHashMap;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ir.v$v, reason: collision with other inner class name */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0056v extends s5.B {
        public C0056v(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user SET country_iso = ?, memorial = ? WHERE id = ?";
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class v0 implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public v0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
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

    /* JADX INFO: renamed from: Ir.v$w, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0751w extends s5.B {
        public C0751w(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n            UPDATE user\n            SET\n                new_badge_updated_at = ?\n            WHERE id = ?\n        ";
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class w0 implements Callable<List<UserEntity>> {
        public final /* synthetic */ s5.v C;

        public w0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<UserEntity> call() throws Exception {
            w0 w0Var;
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
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "account_id");
                iD4 = w5.a.d(cursorC, "nickname");
                iD5 = w5.a.d(cursorC, "profile_image_url");
                iD6 = w5.a.d(cursorC, "full_profile_image_url");
                iD7 = w5.a.d(cursorC, "original_profile_image_url");
                iD8 = w5.a.d(cursorC, "status_message");
                iD9 = w5.a.d(cursorC, "relation");
                iD10 = w5.a.d(cursorC, "phone_number");
                iD11 = w5.a.d(cursorC, "raw_phone_number");
                iD12 = w5.a.d(cursorC, "phonetic_name");
                iD13 = w5.a.d(cursorC, "brand_new");
                iD14 = w5.a.d(cursorC, "favorite");
            } catch (Throwable th) {
                th = th;
                w0Var = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "blocked");
                int iD16 = w5.a.d(cursorC, "friend_nickname");
                int iD17 = w5.a.d(cursorC, "user_type");
                int iD18 = w5.a.d(cursorC, "hidden");
                int iD19 = w5.a.d(cursorC, "purged");
                int iD20 = w5.a.d(cursorC, "suspended");
                int iD21 = w5.a.d(cursorC, "involved_chat_ids");
                int iD22 = w5.a.d(cursorC, "contact_name");
                int iD23 = w5.a.d(cursorC, "created_at");
                int iD24 = w5.a.d(cursorC, "new_badge_updated_at");
                int iD25 = w5.a.d(cursorC, "new_badge_seen_at");
                int iD26 = w5.a.d(cursorC, "screen_token");
                int iD27 = w5.a.d(cursorC, "access_permit");
                int iD28 = w5.a.d(cursorC, "suspected_impostor");
                int iD29 = w5.a.d(cursorC, "country_iso");
                int iD30 = w5.a.d(cursorC, "memorial");
                int iD31 = w5.a.d(cursorC, "verified_creator");
                int i = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Long lValueOf2 = cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3));
                    String string = cursorC.getString(iD4);
                    String string2 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    String string3 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                    String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    String string5 = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    int i2 = cursorC.getInt(iD9);
                    String string6 = cursorC.getString(iD10);
                    String string7 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                    String string8 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                    boolean z = cursorC.getInt(iD13) != 0;
                    int i3 = i;
                    boolean z2 = cursorC.getInt(i3) != 0;
                    int i4 = iD;
                    int i5 = iD15;
                    boolean z3 = cursorC.getInt(i5) != 0;
                    iD15 = i5;
                    int i6 = iD16;
                    String string9 = cursorC.isNull(i6) ? null : cursorC.getString(i6);
                    iD16 = i6;
                    int i7 = iD17;
                    int i8 = cursorC.getInt(i7);
                    iD17 = i7;
                    int i9 = iD18;
                    boolean z4 = cursorC.getInt(i9) != 0;
                    iD18 = i9;
                    int i10 = iD19;
                    boolean z5 = cursorC.getInt(i10) != 0;
                    iD19 = i10;
                    int i11 = iD20;
                    boolean z6 = cursorC.getInt(i11) != 0;
                    iD20 = i11;
                    int i12 = iD21;
                    String string10 = cursorC.isNull(i12) ? null : cursorC.getString(i12);
                    iD21 = i12;
                    int i13 = iD22;
                    String string11 = cursorC.isNull(i13) ? null : cursorC.getString(i13);
                    iD22 = i13;
                    int i14 = iD23;
                    Long lValueOf3 = cursorC.isNull(i14) ? null : Long.valueOf(cursorC.getLong(i14));
                    iD23 = i14;
                    int i15 = iD24;
                    Long lValueOf4 = cursorC.isNull(i15) ? null : Long.valueOf(cursorC.getLong(i15));
                    iD24 = i15;
                    int i16 = iD25;
                    Long lValueOf5 = cursorC.isNull(i16) ? null : Long.valueOf(cursorC.getLong(i16));
                    iD25 = i16;
                    int i17 = iD26;
                    Long lValueOf6 = cursorC.isNull(i17) ? null : Long.valueOf(cursorC.getLong(i17));
                    iD26 = i17;
                    int i18 = iD27;
                    String string12 = cursorC.isNull(i18) ? null : cursorC.getString(i18);
                    iD27 = i18;
                    int i19 = iD28;
                    boolean z7 = cursorC.getInt(i19) != 0;
                    iD28 = i19;
                    int i20 = iD29;
                    String string13 = cursorC.isNull(i20) ? null : cursorC.getString(i20);
                    iD29 = i20;
                    int i21 = iD30;
                    boolean z8 = cursorC.getInt(i21) != 0;
                    iD30 = i21;
                    int i22 = iD31;
                    iD31 = i22;
                    arrayList.add(new UserEntity(lValueOf, j, lValueOf2, string, string2, string3, string4, string5, i2, string6, string7, string8, z, z2, z3, string9, i8, z4, z5, z6, string10, string11, lValueOf3, lValueOf4, lValueOf5, lValueOf6, string12, z7, string13, z8, cursorC.getInt(i22) != 0));
                    iD = i4;
                    i = i3;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                w0Var = this;
                cursorC.close();
                w0Var.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ir.v$x, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0752x extends s5.B {
        public C0752x(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n            UPDATE user\n            SET\n                memorial = ?,\n                nickname = ?,\n                friend_nickname = ?,\n                profile_image_url = ?,\n                full_profile_image_url = ?,\n                original_profile_image_url = ?,\n                access_permit = ?\n            WHERE id = ?\n        ";
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class x0 implements Callable<List<UserEntity>> {
        public final /* synthetic */ s5.v C;

        public x0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<UserEntity> call() throws Exception {
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "account_id");
                int iD4 = w5.a.d(cursorC, "nickname");
                int iD5 = w5.a.d(cursorC, "profile_image_url");
                int iD6 = w5.a.d(cursorC, "full_profile_image_url");
                int iD7 = w5.a.d(cursorC, "original_profile_image_url");
                int iD8 = w5.a.d(cursorC, "status_message");
                int iD9 = w5.a.d(cursorC, "relation");
                int iD10 = w5.a.d(cursorC, "phone_number");
                int iD11 = w5.a.d(cursorC, "raw_phone_number");
                int iD12 = w5.a.d(cursorC, "phonetic_name");
                int iD13 = w5.a.d(cursorC, "brand_new");
                int iD14 = w5.a.d(cursorC, "favorite");
                int iD15 = w5.a.d(cursorC, "blocked");
                int iD16 = w5.a.d(cursorC, "friend_nickname");
                int iD17 = w5.a.d(cursorC, "user_type");
                int iD18 = w5.a.d(cursorC, "hidden");
                int iD19 = w5.a.d(cursorC, "purged");
                int iD20 = w5.a.d(cursorC, "suspended");
                int iD21 = w5.a.d(cursorC, "involved_chat_ids");
                int iD22 = w5.a.d(cursorC, "contact_name");
                int iD23 = w5.a.d(cursorC, "created_at");
                int iD24 = w5.a.d(cursorC, "new_badge_updated_at");
                int iD25 = w5.a.d(cursorC, "new_badge_seen_at");
                int iD26 = w5.a.d(cursorC, "screen_token");
                int iD27 = w5.a.d(cursorC, "access_permit");
                int iD28 = w5.a.d(cursorC, "suspected_impostor");
                int iD29 = w5.a.d(cursorC, "country_iso");
                int iD30 = w5.a.d(cursorC, "memorial");
                int iD31 = w5.a.d(cursorC, "verified_creator");
                int i = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Long lValueOf2 = cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3));
                    String string = cursorC.getString(iD4);
                    String string2 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                    String string3 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                    String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    String string5 = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    int i2 = cursorC.getInt(iD9);
                    String string6 = cursorC.getString(iD10);
                    String string7 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                    String string8 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                    boolean z = cursorC.getInt(iD13) != 0;
                    int i3 = i;
                    boolean z2 = cursorC.getInt(i3) != 0;
                    int i4 = iD;
                    int i5 = iD15;
                    boolean z3 = cursorC.getInt(i5) != 0;
                    iD15 = i5;
                    int i6 = iD16;
                    String string9 = cursorC.isNull(i6) ? null : cursorC.getString(i6);
                    iD16 = i6;
                    int i7 = iD17;
                    int i8 = cursorC.getInt(i7);
                    iD17 = i7;
                    int i9 = iD18;
                    boolean z4 = cursorC.getInt(i9) != 0;
                    iD18 = i9;
                    int i10 = iD19;
                    boolean z5 = cursorC.getInt(i10) != 0;
                    iD19 = i10;
                    int i11 = iD20;
                    boolean z6 = cursorC.getInt(i11) != 0;
                    iD20 = i11;
                    int i12 = iD21;
                    String string10 = cursorC.isNull(i12) ? null : cursorC.getString(i12);
                    iD21 = i12;
                    int i13 = iD22;
                    String string11 = cursorC.isNull(i13) ? null : cursorC.getString(i13);
                    iD22 = i13;
                    int i14 = iD23;
                    Long lValueOf3 = cursorC.isNull(i14) ? null : Long.valueOf(cursorC.getLong(i14));
                    iD23 = i14;
                    int i15 = iD24;
                    Long lValueOf4 = cursorC.isNull(i15) ? null : Long.valueOf(cursorC.getLong(i15));
                    iD24 = i15;
                    int i16 = iD25;
                    Long lValueOf5 = cursorC.isNull(i16) ? null : Long.valueOf(cursorC.getLong(i16));
                    iD25 = i16;
                    int i17 = iD26;
                    Long lValueOf6 = cursorC.isNull(i17) ? null : Long.valueOf(cursorC.getLong(i17));
                    iD26 = i17;
                    int i18 = iD27;
                    String string12 = cursorC.isNull(i18) ? null : cursorC.getString(i18);
                    iD27 = i18;
                    int i19 = iD28;
                    boolean z7 = cursorC.getInt(i19) != 0;
                    iD28 = i19;
                    int i20 = iD29;
                    String string13 = cursorC.isNull(i20) ? null : cursorC.getString(i20);
                    iD29 = i20;
                    int i21 = iD30;
                    boolean z8 = cursorC.getInt(i21) != 0;
                    iD30 = i21;
                    int i22 = iD31;
                    iD31 = i22;
                    arrayList.add(new UserEntity(lValueOf, j, lValueOf2, string, string2, string3, string4, string5, i2, string6, string7, string8, z, z2, z3, string9, i8, z4, z5, z6, string10, string11, lValueOf3, lValueOf4, lValueOf5, lValueOf6, string12, z7, string13, z8, cursorC.getInt(i22) != 0));
                    iD = i4;
                    i = i3;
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

    /* JADX INFO: renamed from: Ir.v$y, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0753y extends s5.j<UserEntity> {
        public C0753y(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT INTO `user` (`_id`,`id`,`account_id`,`nickname`,`profile_image_url`,`full_profile_image_url`,`original_profile_image_url`,`status_message`,`relation`,`phone_number`,`raw_phone_number`,`phonetic_name`,`brand_new`,`favorite`,`blocked`,`friend_nickname`,`user_type`,`hidden`,`purged`,`suspended`,`involved_chat_ids`,`contact_name`,`created_at`,`new_badge_updated_at`,`new_badge_seen_at`,`screen_token`,`access_permit`,`suspected_impostor`,`country_iso`,`memorial`,`verified_creator`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, UserEntity userEntity) {
            if (userEntity.getPrimaryKey() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, userEntity.getPrimaryKey().longValue());
            }
            lVar.i1(2, userEntity.getId());
            if (userEntity.getAccountId() == null) {
                lVar.N1(3);
            } else {
                lVar.i1(3, userEntity.getAccountId().longValue());
            }
            lVar.S0(4, userEntity.getNickname());
            if (userEntity.getProfileImageUrl() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, userEntity.getProfileImageUrl());
            }
            if (userEntity.getFullProfileImageUrl() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, userEntity.getFullProfileImageUrl());
            }
            if (userEntity.getOriginalProfileImageUrl() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, userEntity.getOriginalProfileImageUrl());
            }
            if (userEntity.getStatusMessage() == null) {
                lVar.N1(8);
            } else {
                lVar.S0(8, userEntity.getStatusMessage());
            }
            lVar.i1(9, userEntity.getRelation());
            lVar.S0(10, userEntity.getPhoneNumber());
            if (userEntity.getRawPhoneNumber() == null) {
                lVar.N1(11);
            } else {
                lVar.S0(11, userEntity.getRawPhoneNumber());
            }
            if (userEntity.getPhoneticName() == null) {
                lVar.N1(12);
            } else {
                lVar.S0(12, userEntity.getPhoneticName());
            }
            lVar.i1(13, userEntity.getBrandNew() ? 1L : 0L);
            lVar.i1(14, userEntity.getFavorite() ? 1L : 0L);
            lVar.i1(15, userEntity.getBlocked() ? 1L : 0L);
            if (userEntity.getFriendNickname() == null) {
                lVar.N1(16);
            } else {
                lVar.S0(16, userEntity.getFriendNickname());
            }
            lVar.i1(17, userEntity.getUserType());
            lVar.i1(18, userEntity.getHidden() ? 1L : 0L);
            lVar.i1(19, userEntity.getPurged() ? 1L : 0L);
            lVar.i1(20, userEntity.getSuspended() ? 1L : 0L);
            if (userEntity.getInvolvedChatIds() == null) {
                lVar.N1(21);
            } else {
                lVar.S0(21, userEntity.getInvolvedChatIds());
            }
            if (userEntity.getContactName() == null) {
                lVar.N1(22);
            } else {
                lVar.S0(22, userEntity.getContactName());
            }
            if (userEntity.getCreatedAt() == null) {
                lVar.N1(23);
            } else {
                lVar.i1(23, userEntity.getCreatedAt().longValue());
            }
            if (userEntity.getNewBadgeUpdatedAt() == null) {
                lVar.N1(24);
            } else {
                lVar.i1(24, userEntity.getNewBadgeUpdatedAt().longValue());
            }
            if (userEntity.getNewBadgeSeenAt() == null) {
                lVar.N1(25);
            } else {
                lVar.i1(25, userEntity.getNewBadgeSeenAt().longValue());
            }
            if (userEntity.getScreenToken() == null) {
                lVar.N1(26);
            } else {
                lVar.i1(26, userEntity.getScreenToken().longValue());
            }
            if (userEntity.getAccessPermit() == null) {
                lVar.N1(27);
            } else {
                lVar.S0(27, userEntity.getAccessPermit());
            }
            lVar.i1(28, userEntity.getSuspectedImposter() ? 1L : 0L);
            if (userEntity.getCountryIso() == null) {
                lVar.N1(29);
            } else {
                lVar.S0(29, userEntity.getCountryIso());
            }
            lVar.i1(30, userEntity.getMemorial() ? 1L : 0L);
            lVar.i1(31, userEntity.getVerifiedCreator() ? 1L : 0L);
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class y0 implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public y0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(v.this.a, this.C, false, (CancellationSignal) null);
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

    /* JADX INFO: renamed from: Ir.v$z, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class C0754z extends s5.i<UserEntity> {
        public C0754z(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE `user` SET `_id` = ?,`id` = ?,`account_id` = ?,`nickname` = ?,`profile_image_url` = ?,`full_profile_image_url` = ?,`original_profile_image_url` = ?,`status_message` = ?,`relation` = ?,`phone_number` = ?,`raw_phone_number` = ?,`phonetic_name` = ?,`brand_new` = ?,`favorite` = ?,`blocked` = ?,`friend_nickname` = ?,`user_type` = ?,`hidden` = ?,`purged` = ?,`suspended` = ?,`involved_chat_ids` = ?,`contact_name` = ?,`created_at` = ?,`new_badge_updated_at` = ?,`new_badge_seen_at` = ?,`screen_token` = ?,`access_permit` = ?,`suspected_impostor` = ?,`country_iso` = ?,`memorial` = ?,`verified_creator` = ? WHERE `_id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, UserEntity userEntity) {
            if (userEntity.getPrimaryKey() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, userEntity.getPrimaryKey().longValue());
            }
            lVar.i1(2, userEntity.getId());
            if (userEntity.getAccountId() == null) {
                lVar.N1(3);
            } else {
                lVar.i1(3, userEntity.getAccountId().longValue());
            }
            lVar.S0(4, userEntity.getNickname());
            if (userEntity.getProfileImageUrl() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, userEntity.getProfileImageUrl());
            }
            if (userEntity.getFullProfileImageUrl() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, userEntity.getFullProfileImageUrl());
            }
            if (userEntity.getOriginalProfileImageUrl() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, userEntity.getOriginalProfileImageUrl());
            }
            if (userEntity.getStatusMessage() == null) {
                lVar.N1(8);
            } else {
                lVar.S0(8, userEntity.getStatusMessage());
            }
            lVar.i1(9, userEntity.getRelation());
            lVar.S0(10, userEntity.getPhoneNumber());
            if (userEntity.getRawPhoneNumber() == null) {
                lVar.N1(11);
            } else {
                lVar.S0(11, userEntity.getRawPhoneNumber());
            }
            if (userEntity.getPhoneticName() == null) {
                lVar.N1(12);
            } else {
                lVar.S0(12, userEntity.getPhoneticName());
            }
            lVar.i1(13, userEntity.getBrandNew() ? 1L : 0L);
            lVar.i1(14, userEntity.getFavorite() ? 1L : 0L);
            lVar.i1(15, userEntity.getBlocked() ? 1L : 0L);
            if (userEntity.getFriendNickname() == null) {
                lVar.N1(16);
            } else {
                lVar.S0(16, userEntity.getFriendNickname());
            }
            lVar.i1(17, userEntity.getUserType());
            lVar.i1(18, userEntity.getHidden() ? 1L : 0L);
            lVar.i1(19, userEntity.getPurged() ? 1L : 0L);
            lVar.i1(20, userEntity.getSuspended() ? 1L : 0L);
            if (userEntity.getInvolvedChatIds() == null) {
                lVar.N1(21);
            } else {
                lVar.S0(21, userEntity.getInvolvedChatIds());
            }
            if (userEntity.getContactName() == null) {
                lVar.N1(22);
            } else {
                lVar.S0(22, userEntity.getContactName());
            }
            if (userEntity.getCreatedAt() == null) {
                lVar.N1(23);
            } else {
                lVar.i1(23, userEntity.getCreatedAt().longValue());
            }
            if (userEntity.getNewBadgeUpdatedAt() == null) {
                lVar.N1(24);
            } else {
                lVar.i1(24, userEntity.getNewBadgeUpdatedAt().longValue());
            }
            if (userEntity.getNewBadgeSeenAt() == null) {
                lVar.N1(25);
            } else {
                lVar.i1(25, userEntity.getNewBadgeSeenAt().longValue());
            }
            if (userEntity.getScreenToken() == null) {
                lVar.N1(26);
            } else {
                lVar.i1(26, userEntity.getScreenToken().longValue());
            }
            if (userEntity.getAccessPermit() == null) {
                lVar.N1(27);
            } else {
                lVar.S0(27, userEntity.getAccessPermit());
            }
            lVar.i1(28, userEntity.getSuspectedImposter() ? 1L : 0L);
            if (userEntity.getCountryIso() == null) {
                lVar.N1(29);
            } else {
                lVar.S0(29, userEntity.getCountryIso());
            }
            lVar.i1(30, userEntity.getMemorial() ? 1L : 0L);
            lVar.i1(31, userEntity.getVerifiedCreator() ? 1L : 0L);
            if (userEntity.getPrimaryKey() == null) {
                lVar.N1(32);
            } else {
                lVar.i1(32, userEntity.getPrimaryKey().longValue());
            }
        }
    }

    /* JADX INFO: compiled from: UserDao_Impl.java */
    public class z0 extends s5.B {
        public z0(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE user SET country_iso = ? WHERE id = ?";
        }
    }

    public v(s5.s sVar) {
        this.a = sVar;
        this.b = new C0746q(sVar);
        this.c = new B(sVar);
        this.d = new L(sVar);
        this.e = new V(sVar);
        this.f = new C0729d0(sVar);
        this.g = new j0(sVar);
        this.h = new r0(sVar);
        this.i = new z0(sVar);
        this.j = new H0(sVar);
        this.k = new C0734g(sVar);
        this.l = new C0736h(sVar);
        this.m = new C0738i(sVar);
        this.n = new C0739j(sVar);
        this.o = new C0740k(sVar);
        this.p = new C0741l(sVar);
        this.q = new C0742m(sVar);
        this.r = new C0743n(sVar);
        this.s = new C0744o(sVar);
        this.t = new C0745p(sVar);
        this.u = new C0747r(sVar);
        this.v = new C0748s(sVar);
        this.w = new C0749t(sVar);
        this.x = new C0750u(sVar);
        this.y = new C0056v(sVar);
        this.z = new C0751w(sVar);
        this.A = new C0752x(sVar);
        this.B = new s5.k<>(new C0753y(sVar), new C0754z(sVar));
    }

    public static List<Class<?>> m1() {
        return Collections.EMPTY_LIST;
    }

    @Override // Ir.j
    public Object A(List<Long> list, boolean z, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new CallableC0724b(list, z), continuation);
    }

    @Override // Ir.j
    public Long A0(long j) {
        s5.v vVarE = s5.v.e("SELECT id FROM user WHERE account_id = ? order by id DESC limit 1", 1);
        vVarE.i1(1, j);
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

    @Override // Ir.j
    public Object B(long j, Continuation<? super Boolean> continuation) {
        s5.v vVarE = s5.v.e("SELECT memorial FROM user WHERE id = ?", 1);
        vVarE.i1(1, j);
        return androidx.room.a.b(this.a, false, w5.b.a(), new B0(vVarE), continuation);
    }

    @Override // Ir.j
    public Object B0(Continuation<? super List<UserEntity>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM user", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new CallableC0737h0(vVarE), continuation);
    }

    @Override // Ir.j
    public Object C(long j, String str, String str2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new G(str, str2, j), continuation);
    }

    @Override // Ir.j
    public List<UserEntity> C0() throws Throwable {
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
        s5.v vVarE = s5.v.e("SELECT * FROM user WHERE relation not in (1,2,3)", 0);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "id");
            iD3 = w5.a.d(cursorC, "account_id");
            iD4 = w5.a.d(cursorC, "nickname");
            iD5 = w5.a.d(cursorC, "profile_image_url");
            iD6 = w5.a.d(cursorC, "full_profile_image_url");
            iD7 = w5.a.d(cursorC, "original_profile_image_url");
            iD8 = w5.a.d(cursorC, "status_message");
            iD9 = w5.a.d(cursorC, "relation");
            iD10 = w5.a.d(cursorC, "phone_number");
            iD11 = w5.a.d(cursorC, "raw_phone_number");
            iD12 = w5.a.d(cursorC, "phonetic_name");
            iD13 = w5.a.d(cursorC, "brand_new");
            iD14 = w5.a.d(cursorC, "favorite");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "blocked");
            int iD16 = w5.a.d(cursorC, "friend_nickname");
            int iD17 = w5.a.d(cursorC, "user_type");
            int iD18 = w5.a.d(cursorC, "hidden");
            int iD19 = w5.a.d(cursorC, "purged");
            int iD20 = w5.a.d(cursorC, "suspended");
            int iD21 = w5.a.d(cursorC, "involved_chat_ids");
            int iD22 = w5.a.d(cursorC, "contact_name");
            int iD23 = w5.a.d(cursorC, "created_at");
            int iD24 = w5.a.d(cursorC, "new_badge_updated_at");
            int iD25 = w5.a.d(cursorC, "new_badge_seen_at");
            int iD26 = w5.a.d(cursorC, "screen_token");
            int iD27 = w5.a.d(cursorC, "access_permit");
            int iD28 = w5.a.d(cursorC, "suspected_impostor");
            int iD29 = w5.a.d(cursorC, "country_iso");
            int iD30 = w5.a.d(cursorC, "memorial");
            int iD31 = w5.a.d(cursorC, "verified_creator");
            int i = iD14;
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                long j = cursorC.getLong(iD2);
                Long lValueOf2 = cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3));
                String string = cursorC.getString(iD4);
                String string2 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                String string3 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                String string5 = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                int i2 = cursorC.getInt(iD9);
                String string6 = cursorC.getString(iD10);
                String string7 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                String string8 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                boolean z = cursorC.getInt(iD13) != 0;
                int i3 = i;
                boolean z2 = cursorC.getInt(i3) != 0;
                int i4 = iD;
                int i5 = iD15;
                boolean z3 = cursorC.getInt(i5) != 0;
                iD15 = i5;
                int i6 = iD16;
                String string9 = cursorC.isNull(i6) ? null : cursorC.getString(i6);
                iD16 = i6;
                int i7 = iD17;
                int i8 = cursorC.getInt(i7);
                iD17 = i7;
                int i9 = iD18;
                boolean z4 = cursorC.getInt(i9) != 0;
                iD18 = i9;
                int i10 = iD19;
                boolean z5 = cursorC.getInt(i10) != 0;
                iD19 = i10;
                int i11 = iD20;
                boolean z6 = cursorC.getInt(i11) != 0;
                iD20 = i11;
                int i12 = iD21;
                String string10 = cursorC.isNull(i12) ? null : cursorC.getString(i12);
                iD21 = i12;
                int i13 = iD22;
                String string11 = cursorC.isNull(i13) ? null : cursorC.getString(i13);
                iD22 = i13;
                int i14 = iD23;
                Long lValueOf3 = cursorC.isNull(i14) ? null : Long.valueOf(cursorC.getLong(i14));
                iD23 = i14;
                int i15 = iD24;
                Long lValueOf4 = cursorC.isNull(i15) ? null : Long.valueOf(cursorC.getLong(i15));
                iD24 = i15;
                int i16 = iD25;
                Long lValueOf5 = cursorC.isNull(i16) ? null : Long.valueOf(cursorC.getLong(i16));
                iD25 = i16;
                int i17 = iD26;
                Long lValueOf6 = cursorC.isNull(i17) ? null : Long.valueOf(cursorC.getLong(i17));
                iD26 = i17;
                int i18 = iD27;
                String string12 = cursorC.isNull(i18) ? null : cursorC.getString(i18);
                iD27 = i18;
                int i19 = iD28;
                boolean z7 = cursorC.getInt(i19) != 0;
                iD28 = i19;
                int i20 = iD29;
                String string13 = cursorC.isNull(i20) ? null : cursorC.getString(i20);
                iD29 = i20;
                int i21 = iD30;
                boolean z8 = cursorC.getInt(i21) != 0;
                iD30 = i21;
                int i22 = iD31;
                iD31 = i22;
                arrayList.add(new UserEntity(lValueOf, j, lValueOf2, string, string2, string3, string4, string5, i2, string6, string7, string8, z, z2, z3, string9, i8, z4, z5, z6, string10, string11, lValueOf3, lValueOf4, lValueOf5, lValueOf6, string12, z7, string13, z8, cursorC.getInt(i22) != 0));
                iD = i4;
                i = i3;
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

    @Override // Ir.j
    public Object D(List<Long> list, Continuation<? super List<UserEntity>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT * FROM user WHERE id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        s5.v vVarE = s5.v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        return androidx.room.a.b(this.a, false, w5.b.a(), new w0(vVarE), continuation);
    }

    @Override // Ir.j
    public Object D0(List<Long> list, Continuation<? super List<RelationWithId>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT id, relation FROM user WHERE id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        s5.v vVarE = s5.v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        return androidx.room.a.b(this.a, false, w5.b.a(), new q0(vVarE), continuation);
    }

    @Override // Ir.j
    public Object E(long j, Continuation<? super Boolean> continuation) {
        s5.v vVarE = s5.v.e("SELECT hidden FROM user WHERE id = ?", 1);
        vVarE.i1(1, j);
        return androidx.room.a.b(this.a, false, w5.b.a(), new A0(vVarE), continuation);
    }

    @Override // Ir.j
    public Object E0(Continuation<? super List<UserEntity>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM user WHERE relation not in (1,2,3)", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new CallableC0733f0(vVarE), continuation);
    }

    @Override // Ir.j
    public Object F(List<Long> list, long j, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new CallableC0728d(list, j), continuation);
    }

    @Override // Ir.j
    public Object G(final List<UserAddOrUpdateModel.User> list, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: Ir.m
            public final Object invoke(Object obj) {
                return this.C.p1(list, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // Ir.j
    public Object H(long j, boolean z, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new H(z, j), continuation);
    }

    @Override // Ir.j
    public Object I(long j, String str, Continuation<? super Integer> continuation) {
        return androidx.room.a.c(this.a, true, new F(str, j), continuation);
    }

    @Override // Ir.j
    public Object J(Continuation<? super List<UserEntity>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM user WHERE relation in (1,2,3)", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new CallableC0723a0(vVarE), continuation);
    }

    @Override // Ir.j
    public Object K(UserEntity[] userEntityArr, Continuation<? super Integer> continuation) {
        return androidx.room.a.c(this.a, true, new A(userEntityArr), continuation);
    }

    @Override // Ir.j
    public UserEntity L(long j) throws Throwable {
        s5.v vVar;
        UserEntity userEntity;
        s5.v vVarE = s5.v.e("SELECT * FROM user WHERE id = ? AND relation in (1,2,3)", 1);
        vVarE.i1(1, j);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "_id");
            int iD2 = w5.a.d(cursorC, "id");
            int iD3 = w5.a.d(cursorC, "account_id");
            int iD4 = w5.a.d(cursorC, "nickname");
            int iD5 = w5.a.d(cursorC, "profile_image_url");
            int iD6 = w5.a.d(cursorC, "full_profile_image_url");
            int iD7 = w5.a.d(cursorC, "original_profile_image_url");
            int iD8 = w5.a.d(cursorC, "status_message");
            int iD9 = w5.a.d(cursorC, "relation");
            int iD10 = w5.a.d(cursorC, "phone_number");
            int iD11 = w5.a.d(cursorC, "raw_phone_number");
            int iD12 = w5.a.d(cursorC, "phonetic_name");
            int iD13 = w5.a.d(cursorC, "brand_new");
            int iD14 = w5.a.d(cursorC, "favorite");
            vVar = vVarE;
            try {
                int iD15 = w5.a.d(cursorC, "blocked");
                int iD16 = w5.a.d(cursorC, "friend_nickname");
                int iD17 = w5.a.d(cursorC, "user_type");
                int iD18 = w5.a.d(cursorC, "hidden");
                int iD19 = w5.a.d(cursorC, "purged");
                int iD20 = w5.a.d(cursorC, "suspended");
                int iD21 = w5.a.d(cursorC, "involved_chat_ids");
                int iD22 = w5.a.d(cursorC, "contact_name");
                int iD23 = w5.a.d(cursorC, "created_at");
                int iD24 = w5.a.d(cursorC, "new_badge_updated_at");
                int iD25 = w5.a.d(cursorC, "new_badge_seen_at");
                int iD26 = w5.a.d(cursorC, "screen_token");
                int iD27 = w5.a.d(cursorC, "access_permit");
                int iD28 = w5.a.d(cursorC, "suspected_impostor");
                int iD29 = w5.a.d(cursorC, "country_iso");
                int iD30 = w5.a.d(cursorC, "memorial");
                int iD31 = w5.a.d(cursorC, "verified_creator");
                if (cursorC.moveToFirst()) {
                    userEntity = new UserEntity(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3)), cursorC.getString(iD4), cursorC.isNull(iD5) ? null : cursorC.getString(iD5), cursorC.isNull(iD6) ? null : cursorC.getString(iD6), cursorC.isNull(iD7) ? null : cursorC.getString(iD7), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.getInt(iD9), cursorC.getString(iD10), cursorC.isNull(iD11) ? null : cursorC.getString(iD11), cursorC.isNull(iD12) ? null : cursorC.getString(iD12), cursorC.getInt(iD13) != 0, cursorC.getInt(iD14) != 0, cursorC.getInt(iD15) != 0, cursorC.isNull(iD16) ? null : cursorC.getString(iD16), cursorC.getInt(iD17), cursorC.getInt(iD18) != 0, cursorC.getInt(iD19) != 0, cursorC.getInt(iD20) != 0, cursorC.isNull(iD21) ? null : cursorC.getString(iD21), cursorC.isNull(iD22) ? null : cursorC.getString(iD22), cursorC.isNull(iD23) ? null : Long.valueOf(cursorC.getLong(iD23)), cursorC.isNull(iD24) ? null : Long.valueOf(cursorC.getLong(iD24)), cursorC.isNull(iD25) ? null : Long.valueOf(cursorC.getLong(iD25)), cursorC.isNull(iD26) ? null : Long.valueOf(cursorC.getLong(iD26)), cursorC.isNull(iD27) ? null : cursorC.getString(iD27), cursorC.getInt(iD28) != 0, cursorC.isNull(iD29) ? null : cursorC.getString(iD29), cursorC.getInt(iD30) != 0, cursorC.getInt(iD31) != 0);
                } else {
                    userEntity = null;
                }
                cursorC.close();
                vVar.k();
                return userEntity;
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

    @Override // Ir.j
    public Object M(List<Long> list, Continuation<? super List<Long>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("            SELECT id FROM user ");
        sbB.append("\n");
        sbB.append("            WHERE id in (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("            AND (involved_chat_ids IS NULL OR involved_chat_ids = '' OR involved_chat_ids = '[]')");
        sbB.append("\n");
        sbB.append("        ");
        s5.v vVarE = s5.v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        return androidx.room.a.b(this.a, false, w5.b.a(), new v0(vVarE), continuation);
    }

    @Override // Ir.j
    public Object N(final List<UserAddOrUpdateModelFromChatData> list, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: Ir.s
            public final Object invoke(Object obj) {
                return this.C.n1(list, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // Ir.j
    public Object O(long j, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, long j2, boolean z3, boolean z4, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new Q(str, str2, str3, str4, str5, z, z2, j2, z3, z4, j), continuation);
    }

    @Override // Ir.j
    public Object P(List<Long> list, Continuation<? super List<InvolvedChatIdsWithId>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT id, involved_chat_ids FROM user WHERE id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        s5.v vVarE = s5.v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        return androidx.room.a.b(this.a, false, w5.b.a(), new o0(vVarE), continuation);
    }

    @Override // Ir.j
    public Object Q(long j, long j2, int i, int i2, boolean z, String str, String str2, boolean z2, String str3, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new O(j2, i, i2, z, str, str2, z2, str3, j), continuation);
    }

    @Override // Ir.j
    public Object R(List<Long> list, int i, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new CallableC0730e(list, i), continuation);
    }

    @Override // Ir.j
    public String S(long j) {
        s5.v vVarE = s5.v.e("SELECT access_permit FROM user WHERE id = ?", 1);
        vVarE.i1(1, j);
        this.a.f();
        String string = null;
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                string = cursorC.getString(0);
            }
            return string;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // Ir.j
    public Object T(UserEntity[] userEntityArr, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new Y(userEntityArr), continuation);
    }

    @Override // Ir.j
    public Object U(long j, long j2, boolean z, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new R(j2, z, j), continuation);
    }

    @Override // Ir.j
    public Object V(long j, String str, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new S(str, j), continuation);
    }

    @Override // Ir.j
    public int W(UserEntity... userEntityArr) {
        this.a.f();
        this.a.g();
        try {
            int iL = this.b.l(userEntityArr);
            this.a.K();
            return iL;
        } finally {
            this.a.m();
        }
    }

    @Override // Ir.j
    public void X(long j, String str) {
        this.a.f();
        z5.l lVarB = this.l.b();
        if (str == null) {
            lVarB.N1(1);
        } else {
            lVarB.S0(1, str);
        }
        lVarB.i1(2, j);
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

    @Override // Ir.j
    public Object Y(final PartialUpdateNewBadgeUpdateAtModel[] partialUpdateNewBadgeUpdateAtModelArr, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: Ir.k
            public final Object invoke(Object obj) {
                return this.C.s1(partialUpdateNewBadgeUpdateAtModelArr, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // Ir.j
    public Object Z(final List<UserAddOrUpdateModelFromChatData> list, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: Ir.l
            public final Object invoke(Object obj) {
                return this.C.v1(list, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // Ir.j
    public uy0.g<UserEntity> a(long j) {
        s5.v vVarE = s5.v.e("SELECT * FROM user WHERE id = ?", 1);
        vVarE.i1(1, j);
        return androidx.room.a.a(this.a, false, new String[]{"user"}, new t0(vVarE));
    }

    @Override // Ir.j
    public List<UserEntity> a0(List<Long> list) throws Throwable {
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
        sbB.append("SELECT * FROM user WHERE id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        s5.v vVarE = s5.v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "id");
            iD3 = w5.a.d(cursorC, "account_id");
            iD4 = w5.a.d(cursorC, "nickname");
            iD5 = w5.a.d(cursorC, "profile_image_url");
            iD6 = w5.a.d(cursorC, "full_profile_image_url");
            iD7 = w5.a.d(cursorC, "original_profile_image_url");
            iD8 = w5.a.d(cursorC, "status_message");
            iD9 = w5.a.d(cursorC, "relation");
            iD10 = w5.a.d(cursorC, "phone_number");
            iD11 = w5.a.d(cursorC, "raw_phone_number");
            iD12 = w5.a.d(cursorC, "phonetic_name");
            iD13 = w5.a.d(cursorC, "brand_new");
            iD14 = w5.a.d(cursorC, "favorite");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "blocked");
            int iD16 = w5.a.d(cursorC, "friend_nickname");
            int iD17 = w5.a.d(cursorC, "user_type");
            int iD18 = w5.a.d(cursorC, "hidden");
            int iD19 = w5.a.d(cursorC, "purged");
            int iD20 = w5.a.d(cursorC, "suspended");
            int iD21 = w5.a.d(cursorC, "involved_chat_ids");
            int iD22 = w5.a.d(cursorC, "contact_name");
            int iD23 = w5.a.d(cursorC, "created_at");
            int iD24 = w5.a.d(cursorC, "new_badge_updated_at");
            int iD25 = w5.a.d(cursorC, "new_badge_seen_at");
            int iD26 = w5.a.d(cursorC, "screen_token");
            int iD27 = w5.a.d(cursorC, "access_permit");
            int iD28 = w5.a.d(cursorC, "suspected_impostor");
            int iD29 = w5.a.d(cursorC, "country_iso");
            int iD30 = w5.a.d(cursorC, "memorial");
            int iD31 = w5.a.d(cursorC, "verified_creator");
            int i2 = iD14;
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                long j = cursorC.getLong(iD2);
                Long lValueOf2 = cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3));
                String string = cursorC.getString(iD4);
                String string2 = cursorC.isNull(iD5) ? null : cursorC.getString(iD5);
                String string3 = cursorC.isNull(iD6) ? null : cursorC.getString(iD6);
                String string4 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                String string5 = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                int i3 = cursorC.getInt(iD9);
                String string6 = cursorC.getString(iD10);
                String string7 = cursorC.isNull(iD11) ? null : cursorC.getString(iD11);
                String string8 = cursorC.isNull(iD12) ? null : cursorC.getString(iD12);
                boolean z = cursorC.getInt(iD13) != 0;
                int i4 = i2;
                boolean z2 = cursorC.getInt(i4) != 0;
                int i5 = iD;
                int i6 = iD15;
                boolean z3 = cursorC.getInt(i6) != 0;
                iD15 = i6;
                int i7 = iD16;
                String string9 = cursorC.isNull(i7) ? null : cursorC.getString(i7);
                iD16 = i7;
                int i8 = iD17;
                int i9 = cursorC.getInt(i8);
                iD17 = i8;
                int i10 = iD18;
                boolean z4 = cursorC.getInt(i10) != 0;
                iD18 = i10;
                int i11 = iD19;
                boolean z5 = cursorC.getInt(i11) != 0;
                iD19 = i11;
                int i12 = iD20;
                boolean z6 = cursorC.getInt(i12) != 0;
                iD20 = i12;
                int i13 = iD21;
                String string10 = cursorC.isNull(i13) ? null : cursorC.getString(i13);
                iD21 = i13;
                int i14 = iD22;
                String string11 = cursorC.isNull(i14) ? null : cursorC.getString(i14);
                iD22 = i14;
                int i15 = iD23;
                Long lValueOf3 = cursorC.isNull(i15) ? null : Long.valueOf(cursorC.getLong(i15));
                iD23 = i15;
                int i16 = iD24;
                Long lValueOf4 = cursorC.isNull(i16) ? null : Long.valueOf(cursorC.getLong(i16));
                iD24 = i16;
                int i17 = iD25;
                Long lValueOf5 = cursorC.isNull(i17) ? null : Long.valueOf(cursorC.getLong(i17));
                iD25 = i17;
                int i18 = iD26;
                Long lValueOf6 = cursorC.isNull(i18) ? null : Long.valueOf(cursorC.getLong(i18));
                iD26 = i18;
                int i19 = iD27;
                String string12 = cursorC.isNull(i19) ? null : cursorC.getString(i19);
                iD27 = i19;
                int i20 = iD28;
                boolean z7 = cursorC.getInt(i20) != 0;
                iD28 = i20;
                int i21 = iD29;
                String string13 = cursorC.isNull(i21) ? null : cursorC.getString(i21);
                iD29 = i21;
                int i22 = iD30;
                boolean z8 = cursorC.getInt(i22) != 0;
                iD30 = i22;
                int i23 = iD31;
                iD31 = i23;
                arrayList.add(new UserEntity(lValueOf, j, lValueOf2, string, string2, string3, string4, string5, i3, string6, string7, string8, z, z2, z3, string9, i9, z4, z5, z6, string10, string11, lValueOf3, lValueOf4, lValueOf5, lValueOf6, string12, z7, string13, z8, cursorC.getInt(i23) != 0));
                iD = i5;
                i2 = i4;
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

    @Override // Ir.j
    public uy0.g<List<Long>> b() {
        return androidx.room.a.a(this.a, false, new String[]{"user"}, new k0(s5.v.e("SELECT id FROM user WHERE memorial = 1", 0)));
    }

    @Override // Ir.j
    public void b0(UserEntity... userEntityArr) {
        this.a.f();
        this.a.g();
        try {
            this.B.d(userEntityArr);
            this.a.K();
        } finally {
            this.a.m();
        }
    }

    @Override // Ir.j
    public uy0.g<List<UserEntity>> c() {
        return androidx.room.a.a(this.a, false, new String[]{"user"}, new CallableC0725b0(s5.v.e("SELECT * FROM user WHERE relation in (1,2,3)", 0)));
    }

    @Override // Ir.j
    public Object c0(int i, Continuation<? super List<Long>> continuation) {
        s5.v vVarE = s5.v.e("SELECT id FROM user WHERE relation = ?", 1);
        vVarE.i1(1, i);
        return androidx.room.a.b(this.a, false, w5.b.a(), new CallableC0731e0(vVarE), continuation);
    }

    @Override // Ir.j
    public uy0.g<List<Long>> d() {
        return androidx.room.a.a(this.a, false, new String[]{"user"}, new i0(s5.v.e("SELECT id FROM user", 0)));
    }

    @Override // Ir.j
    public Object d0(long j, String str, boolean z, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new U(str, z, j), continuation);
    }

    @Override // Ir.j
    public uy0.g<List<UserEntity>> e(List<Long> list) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT * FROM user WHERE id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        s5.v vVarE = s5.v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        return androidx.room.a.a(this.a, false, new String[]{"user"}, new x0(vVarE));
    }

    @Override // Ir.j
    public Object e0(List<Long> list, Continuation<? super List<Long>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT id FROM user WHERE id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        s5.v vVarE = s5.v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        return androidx.room.a.b(this.a, false, w5.b.a(), new y0(vVarE), continuation);
    }

    @Override // Ir.j
    public Object f(long j, Continuation<? super UserEntity> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM user WHERE id = ? AND relation in (1,2,3)", 1);
        vVarE.i1(1, j);
        return androidx.room.a.b(this.a, false, w5.b.a(), new l0(vVarE), continuation);
    }

    @Override // Ir.j
    public Object f0(long j, String str, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new T(str, j), continuation);
    }

    @Override // Ir.j
    public uy0.g<List<UserEntity>> g(List<Long> list) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT * FROM user WHERE id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(") AND relation in (1,2,3)");
        s5.v vVarE = s5.v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        return androidx.room.a.a(this.a, false, new String[]{"user"}, new n0(vVarE));
    }

    @Override // Ir.j
    public Object g0(final List<Long> list, Continuation<? super List<Long>> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: Ir.q
            public final Object invoke(Object obj) {
                return this.C.r1(list, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // Ir.j
    public uy0.g<List<UserEntity>> h() {
        return androidx.room.a.a(this.a, false, new String[]{"user"}, new CallableC0727c0(s5.v.e("SELECT * FROM user WHERE hidden = 1 AND relation in (1,2,3)", 0)));
    }

    @Override // Ir.j
    public void h0(long j, String str) {
        this.a.f();
        z5.l lVarB = this.i.b();
        if (str == null) {
            lVarB.N1(1);
        } else {
            lVarB.S0(1, str);
        }
        lVarB.i1(2, j);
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

    @Override // Ir.j
    public Object i(long j, long j2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new M(j2, j), continuation);
    }

    @Override // Ir.j
    public Object i0(long j, String str, String str2, String str3, String str4, String str5, String str6, boolean z, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new X(z, str, str2, str3, str4, str5, str6, j), continuation);
    }

    @Override // Ir.j
    public Object j(List<Long> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new C0(list), continuation);
    }

    @Override // Ir.j
    public Object j0(long j, long j2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new W(j2, j), continuation);
    }

    @Override // Ir.j
    public Object k(long j, String str, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new I(str, j), continuation);
    }

    @Override // Ir.j
    public Object k0(final PartialUpdateUserModel[] partialUpdateUserModelArr, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: Ir.o
            public final Object invoke(Object obj) {
                return this.C.t1(partialUpdateUserModelArr, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // Ir.j
    public Object l(List<Long> list, long j, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new CallableC0722a(list, j), continuation);
    }

    @Override // Ir.j
    public void l0(long j, String str) {
        this.a.f();
        z5.l lVarB = this.n.b();
        if (str == null) {
            lVarB.N1(1);
        } else {
            lVarB.S0(1, str);
        }
        lVarB.i1(2, j);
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

    @Override // Ir.j
    public Object m(List<Long> list, boolean z, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new G0(list, z), continuation);
    }

    @Override // Ir.j
    public void m0(long j, String str) {
        this.a.f();
        z5.l lVarB = this.p.b();
        if (str == null) {
            lVarB.N1(1);
        } else {
            lVarB.S0(1, str);
        }
        lVarB.i1(2, j);
        try {
            this.a.g();
            try {
                lVarB.X();
                this.a.K();
            } finally {
                this.a.m();
            }
        } finally {
            this.p.h(lVarB);
        }
    }

    @Override // Ir.j
    public Object n(List<Long> list, Continuation<? super List<UserEntity>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT * FROM user WHERE id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(") AND relation in (1,2,3)");
        s5.v vVarE = s5.v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        return androidx.room.a.b(this.a, false, w5.b.a(), new m0(vVarE), continuation);
    }

    @Override // Ir.j
    public Object n0(List<Long> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new D0(list), continuation);
    }

    public final /* synthetic */ Object n1(List list, Continuation continuation) {
        return j.a.a(this, list, continuation);
    }

    @Override // Ir.j
    public Object o(final List<UserAddOrUpdateModelFromMember> list, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: Ir.p
            public final Object invoke(Object obj) {
                return this.C.q1(list, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // Ir.j
    public Object o0(Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new C(), continuation);
    }

    public final /* synthetic */ Object o1(List list, Continuation continuation) {
        return j.a.b(this, list, continuation);
    }

    @Override // Ir.j
    public Object p(long j, String str, String str2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new K(str, str2, j), continuation);
    }

    @Override // Ir.j
    public Long p0(long j) {
        s5.v vVarE = s5.v.e("SELECT id FROM user WHERE account_id = ?", 1);
        vVarE.i1(1, j);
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

    public final /* synthetic */ Object p1(List list, Continuation continuation) {
        return j.a.c(this, list, continuation);
    }

    @Override // Ir.j
    public Object q(Continuation<? super List<Long>> continuation) {
        s5.v vVarE = s5.v.e("SELECT id FROM user WHERE suspended = 1", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new CallableC0735g0(vVarE), continuation);
    }

    @Override // Ir.j
    public Object q0(Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new D(), continuation);
    }

    public final /* synthetic */ Object q1(List list, Continuation continuation) {
        return j.a.d(this, list, continuation);
    }

    @Override // Ir.j
    public Object r(Continuation<? super List<Long>> continuation) {
        s5.v vVarE = s5.v.e("\n            SELECT id FROM user \n            WHERE relation NOT IN (1, 2, 3) \n            AND (involved_chat_ids IS NULL OR involved_chat_ids = '' OR involved_chat_ids = '[]')\n        ", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new p0(vVarE), continuation);
    }

    @Override // Ir.j
    public Object r0(List<Long> list, Continuation<? super Map<Long, Long>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT id, account_id FROM user WHERE account_id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        s5.v vVarE = s5.v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        return androidx.room.a.b(this.a, false, w5.b.a(), new u0(vVarE), continuation);
    }

    public final /* synthetic */ Object r1(List list, Continuation continuation) {
        return j.a.e(this, list, continuation);
    }

    @Override // Ir.j
    public Object s0(long j, boolean z, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new N(z, j), continuation);
    }

    public final /* synthetic */ Object s1(PartialUpdateNewBadgeUpdateAtModel[] partialUpdateNewBadgeUpdateAtModelArr, Continuation continuation) {
        return j.a.f(this, partialUpdateNewBadgeUpdateAtModelArr, continuation);
    }

    @Override // Ir.j
    public Object t(List<Long> list, long j, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new CallableC0726c(list, j), continuation);
    }

    @Override // Ir.j
    public Object t0(final List<UserAddOrUpdateModel.User> list, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: Ir.n
            public final Object invoke(Object obj) {
                return this.C.u1(list, (Continuation) obj);
            }
        }, continuation);
    }

    public final /* synthetic */ Object t1(PartialUpdateUserModel[] partialUpdateUserModelArr, Continuation continuation) {
        return j.a.g(this, partialUpdateUserModelArr, continuation);
    }

    @Override // Ir.j
    public Object u(List<Long> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new F0(list), continuation);
    }

    @Override // Ir.j
    public Object u0(long j, long j2, int i, int i2, boolean z, boolean z2, String str, String str2, long j3, String str3, String str4, String str5, String str6, boolean z3, String str7, boolean z4, boolean z5, boolean z6, boolean z7, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new P(j2, i, i2, z, z2, str, str2, j3, str3, str4, str5, str6, z3, str7, z4, z5, z6, z7, j), continuation);
    }

    public final /* synthetic */ Object u1(List list, Continuation continuation) {
        return j.a.h(this, list, continuation);
    }

    @Override // Ir.j
    public Object v(List<Long> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new E0(list), continuation);
    }

    @Override // Ir.j
    public UserEntity v0(long j) throws Throwable {
        s5.v vVar;
        UserEntity userEntity;
        s5.v vVarE = s5.v.e("SELECT * FROM user WHERE id = ?", 1);
        vVarE.i1(1, j);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "_id");
            int iD2 = w5.a.d(cursorC, "id");
            int iD3 = w5.a.d(cursorC, "account_id");
            int iD4 = w5.a.d(cursorC, "nickname");
            int iD5 = w5.a.d(cursorC, "profile_image_url");
            int iD6 = w5.a.d(cursorC, "full_profile_image_url");
            int iD7 = w5.a.d(cursorC, "original_profile_image_url");
            int iD8 = w5.a.d(cursorC, "status_message");
            int iD9 = w5.a.d(cursorC, "relation");
            int iD10 = w5.a.d(cursorC, "phone_number");
            int iD11 = w5.a.d(cursorC, "raw_phone_number");
            int iD12 = w5.a.d(cursorC, "phonetic_name");
            int iD13 = w5.a.d(cursorC, "brand_new");
            int iD14 = w5.a.d(cursorC, "favorite");
            vVar = vVarE;
            try {
                int iD15 = w5.a.d(cursorC, "blocked");
                int iD16 = w5.a.d(cursorC, "friend_nickname");
                int iD17 = w5.a.d(cursorC, "user_type");
                int iD18 = w5.a.d(cursorC, "hidden");
                int iD19 = w5.a.d(cursorC, "purged");
                int iD20 = w5.a.d(cursorC, "suspended");
                int iD21 = w5.a.d(cursorC, "involved_chat_ids");
                int iD22 = w5.a.d(cursorC, "contact_name");
                int iD23 = w5.a.d(cursorC, "created_at");
                int iD24 = w5.a.d(cursorC, "new_badge_updated_at");
                int iD25 = w5.a.d(cursorC, "new_badge_seen_at");
                int iD26 = w5.a.d(cursorC, "screen_token");
                int iD27 = w5.a.d(cursorC, "access_permit");
                int iD28 = w5.a.d(cursorC, "suspected_impostor");
                int iD29 = w5.a.d(cursorC, "country_iso");
                int iD30 = w5.a.d(cursorC, "memorial");
                int iD31 = w5.a.d(cursorC, "verified_creator");
                if (cursorC.moveToFirst()) {
                    userEntity = new UserEntity(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3)), cursorC.getString(iD4), cursorC.isNull(iD5) ? null : cursorC.getString(iD5), cursorC.isNull(iD6) ? null : cursorC.getString(iD6), cursorC.isNull(iD7) ? null : cursorC.getString(iD7), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.getInt(iD9), cursorC.getString(iD10), cursorC.isNull(iD11) ? null : cursorC.getString(iD11), cursorC.isNull(iD12) ? null : cursorC.getString(iD12), cursorC.getInt(iD13) != 0, cursorC.getInt(iD14) != 0, cursorC.getInt(iD15) != 0, cursorC.isNull(iD16) ? null : cursorC.getString(iD16), cursorC.getInt(iD17), cursorC.getInt(iD18) != 0, cursorC.getInt(iD19) != 0, cursorC.getInt(iD20) != 0, cursorC.isNull(iD21) ? null : cursorC.getString(iD21), cursorC.isNull(iD22) ? null : cursorC.getString(iD22), cursorC.isNull(iD23) ? null : Long.valueOf(cursorC.getLong(iD23)), cursorC.isNull(iD24) ? null : Long.valueOf(cursorC.getLong(iD24)), cursorC.isNull(iD25) ? null : Long.valueOf(cursorC.getLong(iD25)), cursorC.isNull(iD26) ? null : Long.valueOf(cursorC.getLong(iD26)), cursorC.isNull(iD27) ? null : cursorC.getString(iD27), cursorC.getInt(iD28) != 0, cursorC.isNull(iD29) ? null : cursorC.getString(iD29), cursorC.getInt(iD30) != 0, cursorC.getInt(iD31) != 0);
                } else {
                    userEntity = null;
                }
                cursorC.close();
                vVar.k();
                return userEntity;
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

    public final /* synthetic */ Object v1(List list, Continuation continuation) {
        return j.a.i(this, list, continuation);
    }

    @Override // Ir.j
    public Object w(List<Long> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new CallableC0732f(list), continuation);
    }

    @Override // Ir.j
    public Object w0(final List<UserAddOrUpdateModelFromChatInfo> list, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: Ir.r
            public final Object invoke(Object obj) {
                return this.C.o1(list, (Continuation) obj);
            }
        }, continuation);
    }

    public final /* synthetic */ Object w1(List list, Continuation continuation) {
        return j.a.j(this, list, continuation);
    }

    @Override // Ir.j
    public Object x(Continuation<? super List<Long>> continuation) {
        s5.v vVarE = s5.v.e("SELECT id FROM user WHERE relation in (1,2,3)", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new Z(vVarE), continuation);
    }

    @Override // Ir.j
    public Object x0(final List<UserAddOrUpdateModelFromChatInfo> list, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: Ir.u
            public final Object invoke(Object obj) {
                return this.C.w1(list, (Continuation) obj);
            }
        }, continuation);
    }

    public final /* synthetic */ Object x1(List list, Continuation continuation) {
        return j.a.k(this, list, continuation);
    }

    @Override // Ir.j
    public Object y(long j, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new E(j), continuation);
    }

    @Override // Ir.j
    public Object y0(long j, String str, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new J(str, j), continuation);
    }

    @Override // Ir.j
    public Object z(long j, Continuation<? super UserEntity> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM user WHERE id = ?", 1);
        vVarE.i1(1, j);
        return androidx.room.a.b(this.a, false, w5.b.a(), new s0(vVarE), continuation);
    }

    @Override // Ir.j
    public Object z0(final List<UserAddOrUpdateModelFromMember> list, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: Ir.t
            public final Object invoke(Object obj) {
                return this.C.x1(list, (Continuation) obj);
            }
        }, continuation);
    }
}
