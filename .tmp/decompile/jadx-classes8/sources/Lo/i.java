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

/* JADX INFO: compiled from: AiChatBotDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class i implements h {
    public final s5.s a;
    public final s5.k<o> b;

    /* JADX INFO: compiled from: AiChatBotDao_Impl.java */
    public class a extends s5.j<o> {
        public a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT INTO `ai_chat_bot` (`channelId`,`ttl`,`lastUpdatedAt`) VALUES (?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, o oVar) {
            lVar.i1(1, oVar.getChannelId());
            lVar.i1(2, oVar.getTtl());
            lVar.i1(3, oVar.getLastUpdatedAt());
        }
    }

    /* JADX INFO: compiled from: AiChatBotDao_Impl.java */
    public class b extends s5.i<o> {
        public b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE `ai_chat_bot` SET `channelId` = ?,`ttl` = ?,`lastUpdatedAt` = ? WHERE `channelId` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, o oVar) {
            lVar.i1(1, oVar.getChannelId());
            lVar.i1(2, oVar.getTtl());
            lVar.i1(3, oVar.getLastUpdatedAt());
            lVar.i1(4, oVar.getChannelId());
        }
    }

    /* JADX INFO: compiled from: AiChatBotDao_Impl.java */
    public class c implements Callable<Unit> {
        public final /* synthetic */ List C;

        public c(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            i.this.a.g();
            try {
                i.this.b.b(this.C);
                i.this.a.K();
                return Unit.a;
            } finally {
                i.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: AiChatBotDao_Impl.java */
    public class d implements Callable<List<o>> {
        public final /* synthetic */ s5.v C;

        public d(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<o> call() throws Exception {
            Cursor cursorC = w5.b.c(i.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "channelId");
                int iD2 = w5.a.d(cursorC, "ttl");
                int iD3 = w5.a.d(cursorC, "lastUpdatedAt");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new o(cursorC.getLong(iD), cursorC.getInt(iD2), cursorC.getLong(iD3)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    public i(s5.s sVar) {
        this.a = sVar;
        this.b = new s5.k<>(new a(sVar), new b(sVar));
    }

    public static List<Class<?>> e() {
        return Collections.EMPTY_LIST;
    }

    @Override // Lo.h
    public Object a(List<o> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new c(list), continuation);
    }

    @Override // Lo.h
    public Object b(List<Long> list, Continuation<? super List<o>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT * FROM ai_chat_bot WHERE channelId IN (");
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
        return androidx.room.a.b(this.a, false, w5.b.a(), new d(vVarE), continuation);
    }
}
