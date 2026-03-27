package Lo;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: AiChatBotCommandDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class b implements InterfaceC0802a {
    public final s5.s a;
    public final s5.j<Lo.c> b;
    public final Lo.g c = new Lo.g();
    public final s5.i<Lo.c> d;
    public final s5.k<Lo.c> e;

    /* JADX INFO: compiled from: AiChatBotCommandDao_Impl.java */
    public class a implements Callable<Unit> {
        public final /* synthetic */ List C;

        public a(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("DELETE FROM ai_chat_bot_command WHERE id IN (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = b.this.a.j(sbB.toString());
            Iterator it = this.C.iterator();
            int i = 1;
            while (it.hasNext()) {
                lVarJ.S0(i, (String) it.next());
                i++;
            }
            b.this.a.g();
            try {
                lVarJ.X();
                b.this.a.K();
                return Unit.a;
            } finally {
                b.this.a.m();
            }
        }
    }

    /* JADX INFO: renamed from: Lo.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AiChatBotCommandDao_Impl.java */
    public class C0075b extends s5.j<Lo.c> {
        public C0075b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `ai_chat_bot_command` (`id`,`text`,`type`,`channelId`,`order`,`lastUsedAt`,`description`) VALUES (?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, Lo.c cVar) {
            lVar.S0(1, cVar.getId());
            lVar.S0(2, cVar.getText());
            lVar.S0(3, b.this.c.a(cVar.getType()));
            lVar.i1(4, cVar.getChannelId());
            lVar.i1(5, cVar.getOrder());
            lVar.i1(6, cVar.getLastUsedAt());
            lVar.S0(7, cVar.getDescription());
        }
    }

    /* JADX INFO: compiled from: AiChatBotCommandDao_Impl.java */
    public class c extends s5.i<Lo.c> {
        public c(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE OR ABORT `ai_chat_bot_command` SET `id` = ?,`text` = ?,`type` = ?,`channelId` = ?,`order` = ?,`lastUsedAt` = ?,`description` = ? WHERE `id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, Lo.c cVar) {
            lVar.S0(1, cVar.getId());
            lVar.S0(2, cVar.getText());
            lVar.S0(3, b.this.c.a(cVar.getType()));
            lVar.i1(4, cVar.getChannelId());
            lVar.i1(5, cVar.getOrder());
            lVar.i1(6, cVar.getLastUsedAt());
            lVar.S0(7, cVar.getDescription());
            lVar.S0(8, cVar.getId());
        }
    }

    /* JADX INFO: compiled from: AiChatBotCommandDao_Impl.java */
    public class d extends s5.j<Lo.c> {
        public d(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT INTO `ai_chat_bot_command` (`id`,`text`,`type`,`channelId`,`order`,`lastUsedAt`,`description`) VALUES (?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, Lo.c cVar) {
            lVar.S0(1, cVar.getId());
            lVar.S0(2, cVar.getText());
            lVar.S0(3, b.this.c.a(cVar.getType()));
            lVar.i1(4, cVar.getChannelId());
            lVar.i1(5, cVar.getOrder());
            lVar.i1(6, cVar.getLastUsedAt());
            lVar.S0(7, cVar.getDescription());
        }
    }

    /* JADX INFO: compiled from: AiChatBotCommandDao_Impl.java */
    public class e extends s5.i<Lo.c> {
        public e(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE `ai_chat_bot_command` SET `id` = ?,`text` = ?,`type` = ?,`channelId` = ?,`order` = ?,`lastUsedAt` = ?,`description` = ? WHERE `id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, Lo.c cVar) {
            lVar.S0(1, cVar.getId());
            lVar.S0(2, cVar.getText());
            lVar.S0(3, b.this.c.a(cVar.getType()));
            lVar.i1(4, cVar.getChannelId());
            lVar.i1(5, cVar.getOrder());
            lVar.i1(6, cVar.getLastUsedAt());
            lVar.S0(7, cVar.getDescription());
            lVar.S0(8, cVar.getId());
        }
    }

    /* JADX INFO: compiled from: AiChatBotCommandDao_Impl.java */
    public class f implements Callable<Unit> {
        public final /* synthetic */ Lo.c C;

        public f(Lo.c cVar) {
            this.C = cVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            b.this.a.g();
            try {
                b.this.d.j(this.C);
                b.this.a.K();
                return Unit.a;
            } finally {
                b.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: AiChatBotCommandDao_Impl.java */
    public class g implements Callable<Unit> {
        public final /* synthetic */ List C;

        public g(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            b.this.a.g();
            try {
                b.this.e.b(this.C);
                b.this.a.K();
                return Unit.a;
            } finally {
                b.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: AiChatBotCommandDao_Impl.java */
    public class h implements Callable<List<Lo.c>> {
        public final /* synthetic */ s5.v C;

        public h(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Lo.c> call() throws Exception {
            Cursor cursorC = w5.b.c(b.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "id");
                int iD2 = w5.a.d(cursorC, "text");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "channelId");
                int iD5 = w5.a.d(cursorC, "order");
                int iD6 = w5.a.d(cursorC, "lastUsedAt");
                int iD7 = w5.a.d(cursorC, "description");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new Lo.c(cursorC.getString(iD), cursorC.getString(iD2), b.this.c.b(cursorC.getString(iD3)), cursorC.getLong(iD4), cursorC.getInt(iD5), cursorC.getLong(iD6), cursorC.getString(iD7)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: compiled from: AiChatBotCommandDao_Impl.java */
    public class i implements Callable<Lo.c> {
        public final /* synthetic */ s5.v C;

        public i(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Lo.c call() throws Exception {
            Lo.c cVar = null;
            Cursor cursorC = w5.b.c(b.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "id");
                int iD2 = w5.a.d(cursorC, "text");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "channelId");
                int iD5 = w5.a.d(cursorC, "order");
                int iD6 = w5.a.d(cursorC, "lastUsedAt");
                int iD7 = w5.a.d(cursorC, "description");
                if (cursorC.moveToFirst()) {
                    cVar = new Lo.c(cursorC.getString(iD), cursorC.getString(iD2), b.this.c.b(cursorC.getString(iD3)), cursorC.getLong(iD4), cursorC.getInt(iD5), cursorC.getLong(iD6), cursorC.getString(iD7));
                }
                return cVar;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    public b(s5.s sVar) {
        this.a = sVar;
        this.b = new C0075b(sVar);
        this.d = new c(sVar);
        this.e = new s5.k<>(new d(sVar), new e(sVar));
    }

    public static List<Class<?>> j() {
        return Collections.EMPTY_LIST;
    }

    @Override // Lo.InterfaceC0802a
    public Object a(Lo.c cVar, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new f(cVar), continuation);
    }

    @Override // Lo.InterfaceC0802a
    public Object b(List<Lo.c> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new g(list), continuation);
    }

    @Override // Lo.InterfaceC0802a
    public Object c(List<Long> list, Continuation<? super List<Lo.c>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT * FROM ai_chat_bot_command WHERE channelId IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        s5.v vVarE = s5.v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            vVarE.i1(i2, it.next().longValue());
            i2++;
        }
        return androidx.room.a.b(this.a, false, w5.b.a(), new h(vVarE), continuation);
    }

    @Override // Lo.InterfaceC0802a
    public Object d(String str, Continuation<? super Lo.c> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM ai_chat_bot_command WHERE id = ?", 1);
        vVarE.S0(1, str);
        return androidx.room.a.b(this.a, false, w5.b.a(), new i(vVarE), continuation);
    }

    @Override // Lo.InterfaceC0802a
    public Object e(List<String> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new a(list), continuation);
    }
}
