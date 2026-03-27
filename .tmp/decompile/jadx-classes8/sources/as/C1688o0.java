package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: as.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendAddInfoDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1688o0 extends AbstractC1686n0 {
    public final s5.s a;
    public final s5.j<cs.B> b;
    public final s5.B c;
    public final s5.B d;

    /* JADX INFO: renamed from: as.o0$a */
    /* JADX INFO: compiled from: PlusFriendAddInfoDao_Impl.java */
    public class a extends s5.j<cs.B> {
        public a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `plusfriend_add_info` (`uuid`,`profile_id`,`click_id`,`ad_service_id`,`time_stamp`,`v`,`track_id`) VALUES (?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.B b) {
            lVar.S0(1, b.getUuid());
            if (b.getProfileId() == null) {
                lVar.N1(2);
            } else {
                lVar.S0(2, b.getProfileId());
            }
            if (b.getClickId() == null) {
                lVar.N1(3);
            } else {
                lVar.S0(3, b.getClickId());
            }
            if (b.getAdServiceId() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, b.getAdServiceId());
            }
            lVar.i1(5, b.getTimestamp());
            if (b.getV() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, b.getV());
            }
            if (b.getTrackId() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, b.getTrackId());
            }
        }
    }

    /* JADX INFO: renamed from: as.o0$b */
    /* JADX INFO: compiled from: PlusFriendAddInfoDao_Impl.java */
    public class b extends s5.B {
        public b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM plusfriend_add_info WHERE uuid = ?";
        }
    }

    /* JADX INFO: renamed from: as.o0$c */
    /* JADX INFO: compiled from: PlusFriendAddInfoDao_Impl.java */
    public class c extends s5.B {
        public c(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM plusfriend_add_info WHERE time_stamp < ?";
        }
    }

    public C1688o0(s5.s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
        this.c = new b(sVar);
        this.d = new c(sVar);
    }

    public static List<Class<?>> g() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.AbstractC1686n0
    public void a(long j) {
        this.a.f();
        z5.l lVarB = this.d.b();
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
            this.d.h(lVarB);
        }
    }

    @Override // as.AbstractC1686n0
    public void b(String str) {
        this.a.f();
        z5.l lVarB = this.c.b();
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
            this.c.h(lVarB);
        }
    }

    @Override // as.AbstractC1686n0
    public cs.B c(String str) {
        s5.v vVarE = s5.v.e("SELECT * FROM plusfriend_add_info WHERE uuid = ?", 1);
        vVarE.S0(1, str);
        this.a.f();
        cs.B b2 = null;
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "uuid");
            int iD2 = w5.a.d(cursorC, "profile_id");
            int iD3 = w5.a.d(cursorC, "click_id");
            int iD4 = w5.a.d(cursorC, "ad_service_id");
            int iD5 = w5.a.d(cursorC, "time_stamp");
            int iD6 = w5.a.d(cursorC, "v");
            int iD7 = w5.a.d(cursorC, "track_id");
            if (cursorC.moveToFirst()) {
                b2 = new cs.B(cursorC.getString(iD), cursorC.isNull(iD2) ? null : cursorC.getString(iD2), cursorC.isNull(iD3) ? null : cursorC.getString(iD3), cursorC.isNull(iD4) ? null : cursorC.getString(iD4), cursorC.getLong(iD5), cursorC.isNull(iD6) ? null : cursorC.getString(iD6), cursorC.isNull(iD7) ? null : cursorC.getString(iD7));
            }
            return b2;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.AbstractC1686n0
    public cs.B d(String str) {
        this.a.g();
        try {
            cs.B bD = super.d(str);
            this.a.K();
            return bD;
        } finally {
            this.a.m();
        }
    }

    @Override // as.AbstractC1686n0
    public void e(cs.B b2) {
        this.a.f();
        this.a.g();
        try {
            this.b.k(b2);
            this.a.K();
        } finally {
            this.a.m();
        }
    }
}
