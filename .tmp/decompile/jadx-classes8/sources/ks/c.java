package ks;

import android.database.Cursor;
import android.os.CancellationSignal;
import cs.H;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import s5.j;
import s5.s;
import s5.v;
import w5.e;
import z5.l;

/* JADX INFO: compiled from: TchChatLogMetaDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class c implements ks.b {
    public final s a;
    public final j<H> b;

    /* JADX INFO: compiled from: TchChatLogMetaDao_Impl.java */
    public class a extends j<H> {
        public a(s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `tch_chat_log_meta` (`chat_log_id`,`type`,`service_id`,`message_id`,`need_refresh`,`value`) VALUES (?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(l lVar, H h) {
            lVar.i1(1, h.getChatLogId());
            lVar.S0(2, h.getType());
            lVar.S0(3, h.getServiceId());
            lVar.i1(4, h.getMessageId());
            lVar.i1(5, h.getNeedRefresh() ? 1L : 0L);
            lVar.S0(6, h.getValue());
        }
    }

    /* JADX INFO: compiled from: TchChatLogMetaDao_Impl.java */
    public class b implements Callable<Unit> {
        public final /* synthetic */ H C;

        public b(H h) {
            this.C = h;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            c.this.a.g();
            try {
                c.this.b.k(this.C);
                c.this.a.K();
                return Unit.a;
            } finally {
                c.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: ks.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TchChatLogMetaDao_Impl.java */
    public class CallableC0434c implements Callable<H> {
        public final /* synthetic */ v C;

        public CallableC0434c(v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public H call() throws Exception {
            H h = null;
            Cursor cursorC = w5.b.c(c.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "chat_log_id");
                int iD2 = w5.a.d(cursorC, "type");
                int iD3 = w5.a.d(cursorC, "service_id");
                int iD4 = w5.a.d(cursorC, "message_id");
                int iD5 = w5.a.d(cursorC, "need_refresh");
                int iD6 = w5.a.d(cursorC, "value");
                if (cursorC.moveToFirst()) {
                    h = new H(cursorC.getLong(iD), cursorC.getString(iD2), cursorC.getString(iD3), cursorC.getLong(iD4), cursorC.getInt(iD5) != 0, cursorC.getString(iD6));
                }
                return h;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    public c(s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
    }

    public static List<Class<?>> f() {
        return Collections.EMPTY_LIST;
    }

    @Override // ks.b
    public Object a(H h, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new b(h), continuation);
    }

    @Override // ks.b
    public Object b(long j, String str, Continuation<? super H> continuation) {
        v vVarE = v.e("SELECT * FROM tch_chat_log_meta WHERE chat_log_id = ? AND type = ?", 2);
        vVarE.i1(1, j);
        vVarE.S0(2, str);
        return androidx.room.a.b(this.a, false, w5.b.a(), new CallableC0434c(vVarE), continuation);
    }

    @Override // ks.b
    public void c(List<Long> list) {
        this.a.f();
        StringBuilder sbB = e.b();
        sbB.append("DELETE FROM tch_chat_log_meta WHERE chat_log_id IN (");
        e.a(sbB, list.size());
        sbB.append(")");
        l lVarJ = this.a.j(sbB.toString());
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
}
