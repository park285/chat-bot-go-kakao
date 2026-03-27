package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: as.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PublicKeyInfoDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1692q0 implements InterfaceC1690p0 {
    public final s5.s a;
    public final s5.j<cs.C> b;

    /* JADX INFO: renamed from: as.q0$a */
    /* JADX INFO: compiled from: PublicKeyInfoDao_Impl.java */
    public class a extends s5.j<cs.C> {
        public a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR ABORT INTO `public_key_info` (`_id`,`user_id`,`pub_key_token`,`encrypt_key`,`sign_key`,`chain_sign`,`create_at`,`pk_set_token`) VALUES (?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.C c) {
            if (c.getId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, c.getId().longValue());
            }
            lVar.i1(2, c.getUserId());
            lVar.i1(3, c.getPubKeyToken());
            if (c.getEncryptKey() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, c.getEncryptKey());
            }
            if (c.getSignKey() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, c.getSignKey());
            }
            if (c.getChainSign() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, c.getChainSign());
            }
            if (c.getCreateAt() == null) {
                lVar.N1(7);
            } else {
                lVar.i1(7, c.getCreateAt().longValue());
            }
            lVar.i1(8, c.getPkSetToken());
        }
    }

    public C1692q0(s5.s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
    }

    public static List<Class<?>> a() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.InterfaceC1690p0
    public List<cs.C> d(long j) {
        s5.v vVarE = s5.v.e("SELECT * FROM public_key_info WHERE user_id = ?", 1);
        vVarE.i1(1, j);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "_id");
            int iD2 = w5.a.d(cursorC, "user_id");
            int iD3 = w5.a.d(cursorC, "pub_key_token");
            int iD4 = w5.a.d(cursorC, "encrypt_key");
            int iD5 = w5.a.d(cursorC, "sign_key");
            int iD6 = w5.a.d(cursorC, "chain_sign");
            int iD7 = w5.a.d(cursorC, "create_at");
            int iD8 = w5.a.d(cursorC, "pk_set_token");
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                arrayList.add(new cs.C(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.getLong(iD3), cursorC.isNull(iD4) ? null : cursorC.getString(iD4), cursorC.isNull(iD5) ? null : cursorC.getString(iD5), cursorC.isNull(iD6) ? null : cursorC.getString(iD6), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.getLong(iD8)));
            }
            return arrayList;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.InterfaceC1690p0
    public cs.C e(long j, long j2) {
        s5.v vVarE = s5.v.e("SELECT * FROM public_key_info WHERE user_id = ? AND pub_key_token = ?", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        this.a.f();
        cs.C c = null;
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "_id");
            int iD2 = w5.a.d(cursorC, "user_id");
            int iD3 = w5.a.d(cursorC, "pub_key_token");
            int iD4 = w5.a.d(cursorC, "encrypt_key");
            int iD5 = w5.a.d(cursorC, "sign_key");
            int iD6 = w5.a.d(cursorC, "chain_sign");
            int iD7 = w5.a.d(cursorC, "create_at");
            int iD8 = w5.a.d(cursorC, "pk_set_token");
            if (cursorC.moveToFirst()) {
                c = new cs.C(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.getLong(iD3), cursorC.isNull(iD4) ? null : cursorC.getString(iD4), cursorC.isNull(iD5) ? null : cursorC.getString(iD5), cursorC.isNull(iD6) ? null : cursorC.getString(iD6), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.getLong(iD8));
            }
            return c;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.InterfaceC1690p0
    public long f(cs.C c) {
        this.a.f();
        this.a.g();
        try {
            long jM = this.b.m(c);
            this.a.K();
            return jM;
        } finally {
            this.a.m();
        }
    }
}
