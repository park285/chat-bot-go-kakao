package Ir;

import Kr.BlockedUserEntity;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.coroutines.Continuation;
import s5.B;

/* JADX INFO: compiled from: BlockedUserDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class b extends Ir.a {
    public final s5.s a;
    public final s5.j<BlockedUserEntity> b;
    public final B c;
    public final B d;

    /* JADX INFO: compiled from: BlockedUserDao_Impl.java */
    public class a extends s5.j<BlockedUserEntity> {
        public a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `blocked_users` (`user_id`,`nickname`,`profile_image_url`,`block_type`,`user_type`,`suspected_impostor`) VALUES (?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, BlockedUserEntity blockedUserEntity) {
            lVar.i1(1, blockedUserEntity.getUserId());
            if (blockedUserEntity.getNickname() == null) {
                lVar.N1(2);
            } else {
                lVar.S0(2, blockedUserEntity.getNickname());
            }
            if (blockedUserEntity.getProfileImageUrl() == null) {
                lVar.N1(3);
            } else {
                lVar.S0(3, blockedUserEntity.getProfileImageUrl());
            }
            lVar.i1(4, blockedUserEntity.getBlockType());
            lVar.i1(5, blockedUserEntity.getUserType());
            if ((blockedUserEntity.getIsSuspectedImpostor() == null ? null : Integer.valueOf(blockedUserEntity.getIsSuspectedImpostor().booleanValue() ? 1 : 0)) == null) {
                lVar.N1(6);
            } else {
                lVar.i1(6, r2.intValue());
            }
        }
    }

    /* JADX INFO: renamed from: Ir.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BlockedUserDao_Impl.java */
    public class C0051b extends B {
        public C0051b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM blocked_users WHERE user_type = ?";
        }
    }

    /* JADX INFO: compiled from: BlockedUserDao_Impl.java */
    public class c extends B {
        public c(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM blocked_users WHERE user_type = 0 OR user_type IS NULL";
        }
    }

    /* JADX INFO: compiled from: BlockedUserDao_Impl.java */
    public class d implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public d(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(b.this.a, this.C, false, (CancellationSignal) null);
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

    /* JADX INFO: compiled from: BlockedUserDao_Impl.java */
    public class e implements Callable<List<BlockedUserEntity>> {
        public final /* synthetic */ s5.v C;

        public e(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<BlockedUserEntity> call() throws Exception {
            Boolean boolValueOf;
            Cursor cursorC = w5.b.c(b.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "user_id");
                int iD2 = w5.a.d(cursorC, "nickname");
                int iD3 = w5.a.d(cursorC, "profile_image_url");
                int iD4 = w5.a.d(cursorC, "block_type");
                int iD5 = w5.a.d(cursorC, "user_type");
                int iD6 = w5.a.d(cursorC, "suspected_impostor");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    long j = cursorC.getLong(iD);
                    String string = cursorC.isNull(iD2) ? null : cursorC.getString(iD2);
                    String string2 = cursorC.isNull(iD3) ? null : cursorC.getString(iD3);
                    int i = cursorC.getInt(iD4);
                    int i2 = cursorC.getInt(iD5);
                    Integer numValueOf = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    if (numValueOf == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    arrayList.add(new BlockedUserEntity(j, string, string2, i, i2, boolValueOf));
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

    /* JADX INFO: compiled from: BlockedUserDao_Impl.java */
    public class f implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public f(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(b.this.a, this.C, false, (CancellationSignal) null);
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

    /* JADX INFO: compiled from: BlockedUserDao_Impl.java */
    public class g implements Callable<BlockedUserEntity> {
        public final /* synthetic */ s5.v C;

        public g(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BlockedUserEntity call() throws Exception {
            BlockedUserEntity blockedUserEntity = null;
            Boolean boolValueOf = null;
            Cursor cursorC = w5.b.c(b.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "user_id");
                int iD2 = w5.a.d(cursorC, "nickname");
                int iD3 = w5.a.d(cursorC, "profile_image_url");
                int iD4 = w5.a.d(cursorC, "block_type");
                int iD5 = w5.a.d(cursorC, "user_type");
                int iD6 = w5.a.d(cursorC, "suspected_impostor");
                if (cursorC.moveToFirst()) {
                    long j = cursorC.getLong(iD);
                    String string = cursorC.isNull(iD2) ? null : cursorC.getString(iD2);
                    String string2 = cursorC.isNull(iD3) ? null : cursorC.getString(iD3);
                    int i = cursorC.getInt(iD4);
                    int i2 = cursorC.getInt(iD5);
                    Integer numValueOf = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    if (numValueOf != null) {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    blockedUserEntity = new BlockedUserEntity(j, string, string2, i, i2, boolValueOf);
                }
                return blockedUserEntity;
            } finally {
                cursorC.close();
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    /* JADX INFO: compiled from: BlockedUserDao_Impl.java */
    public class h implements Callable<BlockedUserEntity> {
        public final /* synthetic */ s5.v C;

        public h(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BlockedUserEntity call() throws Exception {
            BlockedUserEntity blockedUserEntity = null;
            Boolean boolValueOf = null;
            Cursor cursorC = w5.b.c(b.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "user_id");
                int iD2 = w5.a.d(cursorC, "nickname");
                int iD3 = w5.a.d(cursorC, "profile_image_url");
                int iD4 = w5.a.d(cursorC, "block_type");
                int iD5 = w5.a.d(cursorC, "user_type");
                int iD6 = w5.a.d(cursorC, "suspected_impostor");
                if (cursorC.moveToFirst()) {
                    long j = cursorC.getLong(iD);
                    String string = cursorC.isNull(iD2) ? null : cursorC.getString(iD2);
                    String string2 = cursorC.isNull(iD3) ? null : cursorC.getString(iD3);
                    int i = cursorC.getInt(iD4);
                    int i2 = cursorC.getInt(iD5);
                    Integer numValueOf = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    if (numValueOf != null) {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    blockedUserEntity = new BlockedUserEntity(j, string, string2, i, i2, boolValueOf);
                }
                return blockedUserEntity;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    public b(s5.s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
        this.c = new C0051b(sVar);
        this.d = new c(sVar);
    }

    public static List<Class<?>> m() {
        return Collections.EMPTY_LIST;
    }

    @Override // Ir.a
    public void a(List<Long> list) {
        this.a.f();
        StringBuilder sbB = w5.e.b();
        sbB.append("DELETE FROM blocked_users WHERE user_id IN (");
        w5.e.a(sbB, list.size());
        sbB.append(")");
        z5.l lVarJ = this.a.j(sbB.toString());
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            lVarJ.i1(i, it.next().longValue());
            i++;
        }
        this.a.g();
        try {
            lVarJ.X();
            this.a.K();
        } finally {
            this.a.m();
        }
    }

    @Override // Ir.a
    public void b(int i) {
        this.a.f();
        z5.l lVarB = this.c.b();
        lVarB.i1(1, i);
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

    @Override // Ir.a
    public void c() {
        this.a.f();
        z5.l lVarB = this.d.b();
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

    @Override // Ir.a
    public uy0.g<List<Long>> d() {
        return androidx.room.a.a(this.a, false, new String[]{"blocked_users"}, new d(s5.v.e("SELECT user_id FROM blocked_users", 0)));
    }

    @Override // Ir.a
    public uy0.g<List<BlockedUserEntity>> e() {
        return androidx.room.a.a(this.a, false, new String[]{"blocked_users"}, new e(s5.v.e("SELECT * FROM blocked_users", 0)));
    }

    @Override // Ir.a
    public Object f(Continuation<? super List<Long>> continuation) {
        s5.v vVarE = s5.v.e("SELECT user_id FROM blocked_users", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new f(vVarE), continuation);
    }

    @Override // Ir.a
    public uy0.g<BlockedUserEntity> g(long j) {
        s5.v vVarE = s5.v.e("SELECT * FROM blocked_users WHERE user_id = ?", 1);
        vVarE.i1(1, j);
        return androidx.room.a.a(this.a, false, new String[]{"blocked_users"}, new g(vVarE));
    }

    @Override // Ir.a
    public Object h(long j, Continuation<? super BlockedUserEntity> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM blocked_users WHERE user_id = ?", 1);
        vVarE.i1(1, j);
        return androidx.room.a.b(this.a, false, w5.b.a(), new h(vVarE), continuation);
    }

    @Override // Ir.a
    public void i(BlockedUserEntity blockedUserEntity) {
        this.a.f();
        this.a.g();
        try {
            this.b.k(blockedUserEntity);
            this.a.K();
        } finally {
            this.a.m();
        }
    }

    @Override // Ir.a
    public boolean j(boolean z, boolean z2, List<BlockedUserEntity> list, List<Long> list2, List<Long> list3) {
        this.a.g();
        try {
            boolean zJ = super.j(z, z2, list, list2, list3);
            this.a.K();
            return zJ;
        } finally {
            this.a.m();
        }
    }
}
