package as;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: RecentSentFileDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class s0 implements InterfaceC1693r0 {
    public final s5.s a;
    public final s5.j<cs.D> b;
    public final s5.B c;
    public final s5.B d;
    public final s5.B e;
    public final s5.B f;
    public final s5.B g;
    public final s5.B h;

    /* JADX INFO: compiled from: RecentSentFileDao_Impl.java */
    public class a implements Callable<Unit> {
        public final /* synthetic */ long C;

        public a(long j) {
            this.C = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = s0.this.d.b();
            lVarB.i1(1, this.C);
            try {
                s0.this.a.g();
                try {
                    lVarB.X();
                    s0.this.a.K();
                    return Unit.a;
                } finally {
                    s0.this.a.m();
                }
            } finally {
                s0.this.d.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: RecentSentFileDao_Impl.java */
    public class b implements Callable<Unit> {
        public final /* synthetic */ long C;

        public b(long j) {
            this.C = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = s0.this.e.b();
            lVarB.i1(1, this.C);
            try {
                s0.this.a.g();
                try {
                    lVarB.X();
                    s0.this.a.K();
                    return Unit.a;
                } finally {
                    s0.this.a.m();
                }
            } finally {
                s0.this.e.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: RecentSentFileDao_Impl.java */
    public class c implements Callable<Unit> {
        public c() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = s0.this.f.b();
            try {
                s0.this.a.g();
                try {
                    lVarB.X();
                    s0.this.a.K();
                    return Unit.a;
                } finally {
                    s0.this.a.m();
                }
            } finally {
                s0.this.f.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: RecentSentFileDao_Impl.java */
    public class d implements Callable<Unit> {
        public final /* synthetic */ int C;

        public d(int i) {
            this.C = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = s0.this.g.b();
            lVarB.i1(1, this.C);
            try {
                s0.this.a.g();
                try {
                    lVarB.X();
                    s0.this.a.K();
                    return Unit.a;
                } finally {
                    s0.this.a.m();
                }
            } finally {
                s0.this.g.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: RecentSentFileDao_Impl.java */
    public class e implements Callable<Unit> {
        public final /* synthetic */ int C;

        public e(int i) {
            this.C = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = s0.this.h.b();
            lVarB.i1(1, this.C);
            try {
                s0.this.a.g();
                try {
                    lVarB.X();
                    s0.this.a.K();
                    return Unit.a;
                } finally {
                    s0.this.a.m();
                }
            } finally {
                s0.this.h.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: RecentSentFileDao_Impl.java */
    public class f implements Callable<List<cs.D>> {
        public final /* synthetic */ s5.v C;

        public f(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<cs.D> call() throws Exception {
            int i;
            int i2;
            String string;
            Cursor cursorC = w5.b.c(s0.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "messageId");
                int iD2 = w5.a.d(cursorC, "chat_log__id");
                int iD3 = w5.a.d(cursorC, "chat_log_id");
                int iD4 = w5.a.d(cursorC, "chat_log_type");
                int iD5 = w5.a.d(cursorC, "chat_log_chat_id");
                int iD6 = w5.a.d(cursorC, "chat_log_user_id");
                int iD7 = w5.a.d(cursorC, "chat_log_message");
                int iD8 = w5.a.d(cursorC, "chat_log_attachment");
                int iD9 = w5.a.d(cursorC, "chat_log_created_at");
                int iD10 = w5.a.d(cursorC, "chat_log_deleted_at");
                int iD11 = w5.a.d(cursorC, "chat_log_client_message_id");
                int iD12 = w5.a.d(cursorC, "chat_log_prev_id");
                int iD13 = w5.a.d(cursorC, "chat_log_referer");
                int iD14 = w5.a.d(cursorC, "chat_log_supplement");
                int iD15 = w5.a.d(cursorC, "chat_log_v");
                int i3 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    long j = cursorC.getLong(iD);
                    Long lValueOf = cursorC.isNull(iD2) ? null : Long.valueOf(cursorC.getLong(iD2));
                    long j2 = cursorC.getLong(iD3);
                    Integer numValueOf = cursorC.isNull(iD4) ? null : Integer.valueOf(cursorC.getInt(iD4));
                    long j3 = cursorC.getLong(iD5);
                    Long lValueOf2 = cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6));
                    String string2 = cursorC.isNull(iD7) ? null : cursorC.getString(iD7);
                    String string3 = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    Long lValueOf3 = cursorC.isNull(iD9) ? null : Long.valueOf(cursorC.getLong(iD9));
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Integer numValueOf2 = cursorC.isNull(iD13) ? null : Integer.valueOf(cursorC.getInt(iD13));
                    int i4 = i3;
                    if (cursorC.isNull(i4)) {
                        int i5 = iD15;
                        i = iD;
                        i2 = i5;
                        string = null;
                    } else {
                        int i6 = iD15;
                        i = iD;
                        i2 = i6;
                        string = cursorC.getString(i4);
                    }
                    int i7 = i2;
                    arrayList.add(new cs.D(j, lValueOf, j2, numValueOf, j3, lValueOf2, string2, string3, lValueOf3, lValueOf4, lValueOf5, lValueOf6, numValueOf2, string, cursorC.isNull(i2) ? null : cursorC.getString(i2)));
                    iD = i;
                    iD15 = i7;
                    i3 = i4;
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

    /* JADX INFO: compiled from: RecentSentFileDao_Impl.java */
    public class g extends s5.j<cs.D> {
        public g(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `recent_sent_file` (`messageId`,`chat_log__id`,`chat_log_id`,`chat_log_type`,`chat_log_chat_id`,`chat_log_user_id`,`chat_log_message`,`chat_log_attachment`,`chat_log_created_at`,`chat_log_deleted_at`,`chat_log_client_message_id`,`chat_log_prev_id`,`chat_log_referer`,`chat_log_supplement`,`chat_log_v`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, cs.D d) {
            lVar.i1(1, d.getMessageId());
            if (d.getId() == null) {
                lVar.N1(2);
            } else {
                lVar.i1(2, d.getId().longValue());
            }
            lVar.i1(3, d.getChatLogId());
            if (d.getType() == null) {
                lVar.N1(4);
            } else {
                lVar.i1(4, d.getType().intValue());
            }
            lVar.i1(5, d.getChatId());
            if (d.getUserId() == null) {
                lVar.N1(6);
            } else {
                lVar.i1(6, d.getUserId().longValue());
            }
            if (d.getMessage() == null) {
                lVar.N1(7);
            } else {
                lVar.S0(7, d.getMessage());
            }
            if (d.getAttachment() == null) {
                lVar.N1(8);
            } else {
                lVar.S0(8, d.getAttachment());
            }
            if (d.getCreatedAt() == null) {
                lVar.N1(9);
            } else {
                lVar.i1(9, d.getCreatedAt().longValue());
            }
            if (d.getDeletedAt() == null) {
                lVar.N1(10);
            } else {
                lVar.i1(10, d.getDeletedAt().longValue());
            }
            if (d.getClientMessageId() == null) {
                lVar.N1(11);
            } else {
                lVar.i1(11, d.getClientMessageId().longValue());
            }
            if (d.getPrevId() == null) {
                lVar.N1(12);
            } else {
                lVar.i1(12, d.getPrevId().longValue());
            }
            if (d.getReferer() == null) {
                lVar.N1(13);
            } else {
                lVar.i1(13, d.getReferer().intValue());
            }
            if (d.getSupplement() == null) {
                lVar.N1(14);
            } else {
                lVar.S0(14, d.getSupplement());
            }
            if (d.getV() == null) {
                lVar.N1(15);
            } else {
                lVar.S0(15, d.getV());
            }
        }
    }

    /* JADX INFO: compiled from: RecentSentFileDao_Impl.java */
    public class h extends s5.B {
        public h(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM recent_sent_file WHERE messageId = ?";
        }
    }

    /* JADX INFO: compiled from: RecentSentFileDao_Impl.java */
    public class i extends s5.B {
        public i(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM recent_sent_file WHERE chat_log_id = ?";
        }
    }

    /* JADX INFO: compiled from: RecentSentFileDao_Impl.java */
    public class j extends s5.B {
        public j(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM recent_sent_file WHERE chat_log_chat_id = ?";
        }
    }

    /* JADX INFO: compiled from: RecentSentFileDao_Impl.java */
    public class k extends s5.B {
        public k(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM recent_sent_file";
        }
    }

    /* JADX INFO: compiled from: RecentSentFileDao_Impl.java */
    public class l extends s5.B {
        public l(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM recent_sent_file WHERE chat_log_created_at < strftime('%s', 'now', '-' || ? || ' days')";
        }
    }

    /* JADX INFO: compiled from: RecentSentFileDao_Impl.java */
    public class m extends s5.B {
        public m(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n        DELETE FROM recent_sent_file\n        WHERE messageId NOT IN (\n            SELECT messageId FROM (\n                SELECT messageId\n                FROM recent_sent_file\n                ORDER BY chat_log_created_at DESC, messageId DESC\n                LIMIT ?\n            ) AS subquery\n        );\n    ";
        }
    }

    /* JADX INFO: compiled from: RecentSentFileDao_Impl.java */
    public class n implements Callable<Unit> {
        public final /* synthetic */ cs.D C;

        public n(cs.D d) {
            this.C = d;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            s0.this.a.g();
            try {
                s0.this.b.k(this.C);
                s0.this.a.K();
                return Unit.a;
            } finally {
                s0.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: RecentSentFileDao_Impl.java */
    public class o implements Callable<Unit> {
        public final /* synthetic */ long C;

        public o(long j) {
            this.C = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = s0.this.c.b();
            lVarB.i1(1, this.C);
            try {
                s0.this.a.g();
                try {
                    lVarB.X();
                    s0.this.a.K();
                    return Unit.a;
                } finally {
                    s0.this.a.m();
                }
            } finally {
                s0.this.c.h(lVarB);
            }
        }
    }

    public s0(s5.s sVar) {
        this.a = sVar;
        this.b = new g(sVar);
        this.c = new h(sVar);
        this.d = new i(sVar);
        this.e = new j(sVar);
        this.f = new k(sVar);
        this.g = new l(sVar);
        this.h = new m(sVar);
    }

    public static List<Class<?>> q() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.InterfaceC1693r0
    public Object a(Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new c(), continuation);
    }

    @Override // as.InterfaceC1693r0
    public Object b(int i2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new d(i2), continuation);
    }

    @Override // as.InterfaceC1693r0
    public Object c(long j2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new o(j2), continuation);
    }

    @Override // as.InterfaceC1693r0
    public Object d(int i2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new e(i2), continuation);
    }

    @Override // as.InterfaceC1693r0
    public Object e(long j2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new a(j2), continuation);
    }

    @Override // as.InterfaceC1693r0
    public uy0.g<List<cs.D>> f() {
        return androidx.room.a.a(this.a, false, new String[]{"recent_sent_file"}, new f(s5.v.e("SELECT * FROM recent_sent_file order by chat_log_created_at DESC, messageId DESC", 0)));
    }

    @Override // as.InterfaceC1693r0
    public Object g(cs.D d2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new n(d2), continuation);
    }

    @Override // as.InterfaceC1693r0
    public Object h(long j2, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new b(j2), continuation);
    }
}
