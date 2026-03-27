package Lo;

import Lo.x;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import s5.B;

/* JADX INFO: compiled from: ChatBotRankingDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class z implements x {
    public final s5.s a;
    public final s5.j<A> b;
    public final B c;

    /* JADX INFO: compiled from: ChatBotRankingDao_Impl.java */
    public class a extends s5.j<A> {
        public a(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR ABORT INTO `chat_bot_ranking` (`_id`,`botId`,`profileId`,`profileName`,`thumbnailUrl`,`description`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, A a) {
            lVar.i1(1, a.getId());
            if (a.getBotId() == null) {
                lVar.N1(2);
            } else {
                lVar.S0(2, a.getBotId());
            }
            if (a.getProfileId() == null) {
                lVar.N1(3);
            } else {
                lVar.i1(3, a.getProfileId().longValue());
            }
            if (a.getProfileName() == null) {
                lVar.N1(4);
            } else {
                lVar.S0(4, a.getProfileName());
            }
            if (a.getThumbnailUrl() == null) {
                lVar.N1(5);
            } else {
                lVar.S0(5, a.getThumbnailUrl());
            }
            if (a.getDescription() == null) {
                lVar.N1(6);
            } else {
                lVar.S0(6, a.getDescription());
            }
        }
    }

    /* JADX INFO: compiled from: ChatBotRankingDao_Impl.java */
    public class b extends B {
        public b(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM chat_bot_ranking";
        }
    }

    /* JADX INFO: compiled from: ChatBotRankingDao_Impl.java */
    public class c implements Callable<Unit> {
        public final /* synthetic */ List C;

        public c(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z.this.a.g();
            try {
                z.this.b.j(this.C);
                z.this.a.K();
                return Unit.a;
            } finally {
                z.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: ChatBotRankingDao_Impl.java */
    public class d implements Callable<Unit> {
        public d() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            z5.l lVarB = z.this.c.b();
            try {
                z.this.a.g();
                try {
                    lVarB.X();
                    z.this.a.K();
                    return Unit.a;
                } finally {
                    z.this.a.m();
                }
            } finally {
                z.this.c.h(lVarB);
            }
        }
    }

    /* JADX INFO: compiled from: ChatBotRankingDao_Impl.java */
    public class e implements Callable<List<A>> {
        public final /* synthetic */ s5.v C;

        public e(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<A> call() throws Exception {
            Cursor cursorC = w5.b.c(z.this.a, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "botId");
                int iD3 = w5.a.d(cursorC, "profileId");
                int iD4 = w5.a.d(cursorC, "profileName");
                int iD5 = w5.a.d(cursorC, "thumbnailUrl");
                int iD6 = w5.a.d(cursorC, "description");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new A(cursorC.getLong(iD), cursorC.isNull(iD2) ? null : cursorC.getString(iD2), cursorC.isNull(iD3) ? null : Long.valueOf(cursorC.getLong(iD3)), cursorC.isNull(iD4) ? null : cursorC.getString(iD4), cursorC.isNull(iD5) ? null : cursorC.getString(iD5), cursorC.isNull(iD6) ? null : cursorC.getString(iD6)));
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

    public z(s5.s sVar) {
        this.a = sVar;
        this.b = new a(sVar);
        this.c = new b(sVar);
    }

    public static List<Class<?>> i() {
        return Collections.EMPTY_LIST;
    }

    @Override // Lo.x
    public uy0.g<List<A>> a() {
        return androidx.room.a.a(this.a, false, new String[]{"chat_bot_ranking"}, new e(s5.v.e("SELECT * FROM chat_bot_ranking ORDER BY _id", 0)));
    }

    @Override // Lo.x
    public Object b(Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new d(), continuation);
    }

    @Override // Lo.x
    public Object c(final List<A> list, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: Lo.y
            public final Object invoke(Object obj) {
                return this.C.j(list, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // Lo.x
    public Object d(List<A> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new c(list), continuation);
    }

    public final /* synthetic */ Object j(List list, Continuation continuation) {
        return x.a.a(this, list, continuation);
    }
}
