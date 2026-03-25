package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import cs.C1921h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: as.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatSendingLogDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1695t implements InterfaceC1694s {
    public final s5.s a;
    public final s5.j<C1921h> b;
    public final s5.i<C1921h> c;
    public final s5.B d;
    public final s5.B e;

    /* JADX INFO: renamed from: as.t$a */
    /* JADX INFO: compiled from: ChatSendingLogDao_Impl.java */
    public class a extends s5.j<C1921h> {
        public a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR ABORT INTO `chat_sending_logs` (`_id`,`type`,`chat_id`,`thread_id`,`scope`,`message`,`attachment`,`created_at`,`client_message_id`,`supplement`,`v`,`is_silence`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, C1921h c1921h) {
            if (c1921h.getId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, c1921h.getId().longValue());
            }
            if (c1921h.getType() == null) {
                lVar.N1(2);
            } else {
                lVar.i1(2, c1921h.getType().intValue());
            }
            lVar.i1(3, c1921h.getChatId());
            if (c1921h.getThreadId() == null) {
                lVar.N1(4);
            } else {
                lVar.i1(4, c1921h.getThreadId().longValue());
            }
            if (c1921h.getScope() == null) {
                lVar.N1(5);
            } else {
                lVar.i1(5, c1921h.getScope().intValue());
            }
            if (c1921h.getMessage() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, c1921h.getMessage());
            }
            if (c1921h.getAttachment() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, c1921h.getAttachment());
            }
            if (c1921h.getCreatedAt() == null) {
                lVar.N1(8);
            } else {
                lVar.i1(8, c1921h.getCreatedAt().longValue());
            }
            if (c1921h.getClientMessageId() == null) {
                lVar.N1(9);
            } else {
                lVar.i1(9, c1921h.getClientMessageId().longValue());
            }
            if (c1921h.getSupplement() == null) {
                lVar.N1(10);
            } else {
                lVar.S0(10, c1921h.getSupplement());
            }
            if (c1921h.getV() == null) {
                lVar.N1(11);
            } else {
                lVar.S0(11, c1921h.getV());
            }
            lVar.i1(12, c1921h.getIsSilence() ? 1L : 0L);
        }
    }

    /* JADX INFO: renamed from: as.t$b */
    /* JADX INFO: compiled from: ChatSendingLogDao_Impl.java */
    public class b extends s5.i<C1921h> {
        public b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE OR ABORT `chat_sending_logs` SET `_id` = ?,`type` = ?,`chat_id` = ?,`thread_id` = ?,`scope` = ?,`message` = ?,`attachment` = ?,`created_at` = ?,`client_message_id` = ?,`supplement` = ?,`v` = ?,`is_silence` = ? WHERE `_id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, C1921h c1921h) {
            if (c1921h.getId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, c1921h.getId().longValue());
            }
            if (c1921h.getType() == null) {
                lVar.N1(2);
            } else {
                lVar.i1(2, c1921h.getType().intValue());
            }
            lVar.i1(3, c1921h.getChatId());
            if (c1921h.getThreadId() == null) {
                lVar.N1(4);
            } else {
                lVar.i1(4, c1921h.getThreadId().longValue());
            }
            if (c1921h.getScope() == null) {
                lVar.N1(5);
            } else {
                lVar.i1(5, c1921h.getScope().intValue());
            }
            if (c1921h.getMessage() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, c1921h.getMessage());
            }
            if (c1921h.getAttachment() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, c1921h.getAttachment());
            }
            if (c1921h.getCreatedAt() == null) {
                lVar.N1(8);
            } else {
                lVar.i1(8, c1921h.getCreatedAt().longValue());
            }
            if (c1921h.getClientMessageId() == null) {
                lVar.N1(9);
            } else {
                lVar.i1(9, c1921h.getClientMessageId().longValue());
            }
            if (c1921h.getSupplement() == null) {
                lVar.N1(10);
            } else {
                lVar.S0(10, c1921h.getSupplement());
            }
            if (c1921h.getV() == null) {
                lVar.N1(11);
            } else {
                lVar.S0(11, c1921h.getV());
            }
            lVar.i1(12, c1921h.getIsSilence() ? 1L : 0L);
            if (c1921h.getId() == null) {
                lVar.N1(13);
            } else {
                lVar.i1(13, c1921h.getId().longValue());
            }
        }
    }

    /* JADX INFO: renamed from: as.t$c */
    /* JADX INFO: compiled from: ChatSendingLogDao_Impl.java */
    public class c extends s5.B {
        public c(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM chat_sending_logs WHERE chat_id = ?";
        }
    }

    /* JADX INFO: renamed from: as.t$d */
    /* JADX INFO: compiled from: ChatSendingLogDao_Impl.java */
    public class d extends s5.B {
        public d(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "delete FROM chat_sending_logs";
        }
    }

    /* JADX INFO: renamed from: as.t$e */
    /* JADX INFO: compiled from: ChatSendingLogDao_Impl.java */
    public class e implements Callable<Integer> {
        public final /* synthetic */ C1921h C;

        public e(C1921h c1921h) {
            this.C = c1921h;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            C1695t.this.a.g();
            try {
                int iJ = C1695t.this.c.j(this.C);
                C1695t.this.a.K();
                return Integer.valueOf(iJ);
            } finally {
                C1695t.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: as.t$f */
    /* JADX INFO: compiled from: ChatSendingLogDao_Impl.java */
    public class f implements Callable<Unit> {
        public f() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = C1695t.this.e.b();
            try {
                C1695t.this.a.g();
                try {
                    lVarB.X();
                    C1695t.this.a.K();
                    return Unit.a;
                } finally {
                    C1695t.this.a.m();
                }
            } finally {
                C1695t.this.e.h(lVarB);
            }
        }
    }

    /* JADX INFO: renamed from: as.t$g */
    /* JADX INFO: compiled from: ChatSendingLogDao_Impl.java */
    public class g implements Callable<Integer> {
        public final /* synthetic */ List C;

        public g(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("DELETE FROM chat_sending_logs WHERE _id IN (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = C1695t.this.a.j(sbB.toString());
            Iterator it = this.C.iterator();
            int i = 1;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            C1695t.this.a.g();
            try {
                Integer numValueOf = Integer.valueOf(lVarJ.X());
                C1695t.this.a.K();
                return numValueOf;
            } finally {
                C1695t.this.a.m();
            }
        }
    }

    public C1695t(s5.s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
        this.c = new b(sVar);
        this.d = new c(sVar);
        this.e = new d(sVar);
    }

    public static List<Class<?>> i() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.InterfaceC1694s
    public int a(long j) {
        this.a.f();
        z5.l lVarB = this.d.b();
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
            this.d.h(lVarB);
        }
    }

    @Override // as.InterfaceC1694s
    public Object b(Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new f(), continuation);
    }

    @Override // as.InterfaceC1694s
    public Object c(List<Long> list, Continuation<? super Integer> continuation) {
        return androidx.room.a.c(this.a, true, new g(list), continuation);
    }

    @Override // as.InterfaceC1694s
    public long d(C1921h c1921h) {
        this.a.f();
        this.a.g();
        try {
            long jM = this.b.m(c1921h);
            this.a.K();
            return jM;
        } finally {
            this.a.m();
        }
    }

    @Override // as.InterfaceC1694s
    public Object e(C1921h c1921h, Continuation<? super Integer> continuation) {
        return androidx.room.a.c(this.a, true, new e(c1921h), continuation);
    }

    @Override // as.InterfaceC1694s
    public List<C1921h> getAll() {
        s5.v vVarE = s5.v.e("SELECT * FROM chat_sending_logs ORDER BY _id ASC", 0);
        this.a.f();
        Cursor cursorC = w5.b.c(this.a, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "_id");
            int iD2 = w5.a.d(cursorC, "type");
            int iD3 = w5.a.d(cursorC, "chat_id");
            int iD4 = w5.a.d(cursorC, "thread_id");
            int iD5 = w5.a.d(cursorC, "scope");
            int iD6 = w5.a.d(cursorC, "message");
            int iD7 = w5.a.d(cursorC, "attachment");
            int iD8 = w5.a.d(cursorC, "created_at");
            int iD9 = w5.a.d(cursorC, "client_message_id");
            int iD10 = w5.a.d(cursorC, "supplement");
            int iD11 = w5.a.d(cursorC, "v");
            int iD12 = w5.a.d(cursorC, "is_silence");
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                arrayList.add(new C1921h(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.isNull(iD2) ? null : Integer.valueOf(cursorC.getInt(iD2)), cursorC.getLong(iD3), cursorC.isNull(iD4) ? null : Long.valueOf(cursorC.getLong(iD4)), cursorC.isNull(iD5) ? null : Integer.valueOf(cursorC.getInt(iD5)), cursorC.isNull(iD6) ? null : cursorC.getString(iD6), cursorC.isNull(iD7) ? null : cursorC.getString(iD7), cursorC.isNull(iD8) ? null : Long.valueOf(cursorC.getLong(iD8)), cursorC.isNull(iD9) ? null : Long.valueOf(cursorC.getLong(iD9)), cursorC.isNull(iD10) ? null : cursorC.getString(iD10), cursorC.isNull(iD11) ? null : cursorC.getString(iD11), cursorC.getInt(iD12) != 0));
            }
            return arrayList;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }
}
