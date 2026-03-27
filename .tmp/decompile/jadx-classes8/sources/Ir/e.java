package Ir;

import Ir.c;
import Kr.FeedHiddenUserEntity;
import Qr.FeedHiddenUserUpdateModel;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import s5.B;

/* JADX INFO: compiled from: FeedHiddenUserDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class e implements Ir.c {
    public final s5.s a;
    public final B b;
    public final s5.k<FeedHiddenUserEntity> c;

    /* JADX INFO: compiled from: FeedHiddenUserDao_Impl.java */
    public class a implements Callable<Boolean> {
        public final /* synthetic */ s5.v C;

        public a(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            Boolean boolValueOf;
            Cursor cursorC = w5.b.c(e.this.a, this.C, false, (CancellationSignal) null);
            try {
                if (cursorC.moveToFirst()) {
                    boolValueOf = Boolean.valueOf(cursorC.getInt(0) != 0);
                } else {
                    boolValueOf = Boolean.FALSE;
                }
                cursorC.close();
                return boolValueOf;
            } catch (Throwable th) {
                cursorC.close();
                throw th;
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    /* JADX INFO: compiled from: FeedHiddenUserDao_Impl.java */
    public class b implements Callable<Unit> {
        public final /* synthetic */ List C;

        public b(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("DELETE FROM feed_hidden_users WHERE user_id IN (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = e.this.a.j(sbB.toString());
            Iterator it = this.C.iterator();
            int i = 1;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            e.this.a.g();
            try {
                lVarJ.X();
                e.this.a.K();
                return Unit.a;
            } finally {
                e.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: FeedHiddenUserDao_Impl.java */
    public class c extends B {
        public c(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM feed_hidden_users";
        }
    }

    /* JADX INFO: compiled from: FeedHiddenUserDao_Impl.java */
    public class d extends s5.j<FeedHiddenUserEntity> {
        public d(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT INTO `feed_hidden_users` (`user_id`) VALUES (?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, FeedHiddenUserEntity feedHiddenUserEntity) {
            lVar.i1(1, feedHiddenUserEntity.getUserId());
        }
    }

    /* JADX INFO: renamed from: Ir.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FeedHiddenUserDao_Impl.java */
    public class C0053e extends s5.i<FeedHiddenUserEntity> {
        public C0053e(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE `feed_hidden_users` SET `user_id` = ? WHERE `user_id` = ?";
        }

        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, FeedHiddenUserEntity feedHiddenUserEntity) {
            lVar.i1(1, feedHiddenUserEntity.getUserId());
            lVar.i1(2, feedHiddenUserEntity.getUserId());
        }
    }

    /* JADX INFO: compiled from: FeedHiddenUserDao_Impl.java */
    public class f implements Callable<Unit> {
        public final /* synthetic */ FeedHiddenUserEntity[] C;

        public f(FeedHiddenUserEntity[] feedHiddenUserEntityArr) {
            this.C = feedHiddenUserEntityArr;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            e.this.a.g();
            try {
                e.this.c.d(this.C);
                e.this.a.K();
                return Unit.a;
            } finally {
                e.this.a.m();
            }
        }
    }

    /* JADX INFO: compiled from: FeedHiddenUserDao_Impl.java */
    public class g implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public g(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(e.this.a, this.C, false, (CancellationSignal) null);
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

    public e(s5.s sVar) {
        this.a = sVar;
        this.b = new c(sVar);
        this.c = new s5.k<>(new d(sVar), new C0053e(sVar));
    }

    public static List<Class<?>> d() {
        return Collections.EMPTY_LIST;
    }

    public final /* synthetic */ Object e(List list, Continuation continuation) {
        return c.a.a(this, list, continuation);
    }

    @Override // Ir.c
    public Object j(List<Long> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new b(list), continuation);
    }

    @Override // Ir.c
    public uy0.g<Boolean> k(long j) {
        s5.v vVarE = s5.v.e("SELECT EXISTS(SELECT 1 FROM feed_hidden_users WHERE user_id = ?)", 1);
        vVarE.i1(1, j);
        return androidx.room.a.a(this.a, false, new String[]{"feed_hidden_users"}, new a(vVarE));
    }

    @Override // Ir.c
    public Object l(final List<FeedHiddenUserUpdateModel> list, Continuation<? super Unit> continuation) {
        return androidx.room.f.d(this.a, new Function1() { // from class: Ir.d
            public final Object invoke(Object obj) {
                return this.C.e(list, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // Ir.c
    public uy0.g<List<Long>> m() {
        return androidx.room.a.a(this.a, false, new String[]{"feed_hidden_users"}, new g(s5.v.e("SELECT user_id FROM feed_hidden_users", 0)));
    }

    @Override // Ir.c
    public Object n(FeedHiddenUserEntity[] feedHiddenUserEntityArr, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.a, true, new f(feedHiddenUserEntityArr), continuation);
    }
}
