package Ir;

import Kr.UserContactEntity;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import s5.B;

/* JADX INFO: compiled from: UserContactDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class i implements Ir.h {
    public final s5.s a;
    public final B b;
    public final s5.k<UserContactEntity> c;

    /* JADX INFO: compiled from: UserContactDao_Impl.java */
    public class a extends B {
        public a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM user_contact";
        }
    }

    /* JADX INFO: compiled from: UserContactDao_Impl.java */
    public class b extends s5.j<UserContactEntity> {
        public b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT INTO `user_contact` (`phone_number`,`raw_phone_number`,`name`,`phonetic_name`) VALUES (?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, UserContactEntity userContactEntity) {
            lVar.S0(1, userContactEntity.getPhoneNumber());
            lVar.S0(2, userContactEntity.getRawPhoneNumber());
            if (userContactEntity.getName() == null) {
                lVar.N1(3);
            } else {
                lVar.S0(3, userContactEntity.getName());
            }
            if (userContactEntity.getPhoneticName() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, userContactEntity.getPhoneticName());
            }
        }
    }

    /* JADX INFO: compiled from: UserContactDao_Impl.java */
    public class c extends s5.i<UserContactEntity> {
        public c(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE `user_contact` SET `phone_number` = ?,`raw_phone_number` = ?,`name` = ?,`phonetic_name` = ? WHERE `phone_number` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, UserContactEntity userContactEntity) {
            lVar.S0(1, userContactEntity.getPhoneNumber());
            lVar.S0(2, userContactEntity.getRawPhoneNumber());
            if (userContactEntity.getName() == null) {
                lVar.N1(3);
            } else {
                lVar.S0(3, userContactEntity.getName());
            }
            if (userContactEntity.getPhoneticName() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, userContactEntity.getPhoneticName());
            }
            lVar.S0(5, userContactEntity.getPhoneNumber());
        }
    }

    /* JADX INFO: compiled from: UserContactDao_Impl.java */
    public class d implements Callable<Unit> {
        public d() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = i.this.b.b();
            try {
                i.this.a.g();
                try {
                    lVarB.X();
                    i.this.a.K();
                    return Unit.a;
                } finally {
                    i.this.a.m();
                }
            } finally {
                i.this.b.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: UserContactDao_Impl.java */
    public class e implements Callable<Unit> {
        public final /* synthetic */ UserContactEntity[] C;

        public e(UserContactEntity[] userContactEntityArr) {
            this.C = userContactEntityArr;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            i.this.a.g();
            try {
                i.this.c.d(this.C);
                i.this.a.K();
                return Unit.a;
            } finally {
                i.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: UserContactDao_Impl.java */
    public class f implements Callable<List<UserContactEntity>> {
        public final /* synthetic */ s5.v C;

        public f(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<UserContactEntity> call() throws Exception {
            Cursor cursorC = w5.b.c(i.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "phone_number");
                int iD2 = w5.a.d(cursorC, "raw_phone_number");
                int iD3 = w5.a.d(cursorC, "name");
                int iD4 = w5.a.d(cursorC, "phonetic_name");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new UserContactEntity(cursorC.getString(iD), cursorC.getString(iD2), cursorC.isNull(iD3) ? null : cursorC.getString(iD3), cursorC.isNull(iD4) ? null : cursorC.getString(iD4)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: compiled from: UserContactDao_Impl.java */
    public class g implements Callable<String> {
        public final /* synthetic */ s5.v C;

        public g(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String call() throws Exception {
            String string = null;
            Cursor cursorC = w5.b.c(i.this.a, this.C, false, (CancellationSignal) null);
            try {
                if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                    string = cursorC.getString(0);
                }
                return string;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: compiled from: UserContactDao_Impl.java */
    public class h implements Callable<Unit> {
        public final /* synthetic */ List C;

        public h(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("DELETE FROM user_contact WHERE phone_number in (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = i.this.a.j(sbB.toString());
            Iterator it = this.C.iterator();
            int i = 1;
            while (it.hasNext()) {
                lVarJ.S0(i, (String) it.next());
                i++;
            }
            i.this.a.g();
            try {
                lVarJ.X();
                i.this.a.K();
                return Unit.a;
            } finally {
                i.this.a.m();
            }
        }
    }

    public i(s5.s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
        this.c = new s5.k<>(new b(sVar), new c(sVar));
    }

    public static List<Class<?>> i() {
        return Collections.EMPTY_LIST;
    }

    @Override // Ir.h
    public Object a(UserContactEntity[] userContactEntityArr, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new e(userContactEntityArr), continuation);
    }

    @Override // Ir.h
    public Object b(List<String> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new h(list), continuation);
    }

    @Override // Ir.h
    public Object c(Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new d(), continuation);
    }

    @Override // Ir.h
    public Object d(String str, Continuation<? super String> continuation) {
        s5.v vVarE = s5.v.e("SELECT raw_phone_number FROM user_contact WHERE phone_number = ?", 1);
        vVarE.S0(1, str);
        return androidx.room.a.b(this.a, false, w5.b.a(), new g(vVarE), continuation);
    }

    @Override // Ir.h
    public Object e(Continuation<? super List<UserContactEntity>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM user_contact", 0);
        return androidx.room.a.b(this.a, false, w5.b.a(), new f(vVarE), continuation);
    }
}
