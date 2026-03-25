package as;

import Tt.DrawerSQLiteErrorLoggingInfo;
import android.database.Cursor;
import android.database.SQLException;
import android.os.CancellationSignal;
import androidx.room.EmptyResultSetException;
import cs.C1916c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import ry0.C2804o0;

/* JADX INFO: renamed from: as.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogDao_Impl.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1648m extends AbstractC1644k {
    public final s5.s c;
    public final s5.j<C1916c> d;
    public final s5.j<C1916c> e;
    public final s5.B f;
    public final s5.B g;
    public final s5.B h;
    public final s5.B i;
    public final s5.B j;
    public final s5.B k;
    public final s5.B l;

    /* JADX INFO: renamed from: as.m$A */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class A implements Callable<Long> {
        public final /* synthetic */ s5.v C;

        public A(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            Long lValueOf = null;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                    lValueOf = Long.valueOf(cursorC.getLong(0));
                }
                return lValueOf;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$A0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class A0 implements Callable<C1916c> {
        public final /* synthetic */ s5.v C;

        public A0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1916c call() throws Exception {
            C1916c c1916c;
            A0 a0 = this;
            Cursor cursorC = w5.b.c(C1648m.this.c, a0.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "chat_id");
                int iD5 = w5.a.d(cursorC, "thread_id");
                int iD6 = w5.a.d(cursorC, "scope");
                int iD7 = w5.a.d(cursorC, "user_id");
                int iD8 = w5.a.d(cursorC, "message");
                int iD9 = w5.a.d(cursorC, "attachment");
                int iD10 = w5.a.d(cursorC, "created_at");
                int iD11 = w5.a.d(cursorC, "deleted_at");
                int iD12 = w5.a.d(cursorC, "client_message_id");
                int iD13 = w5.a.d(cursorC, "prev_id");
                int iD14 = w5.a.d(cursorC, "referer");
                try {
                    int iD15 = w5.a.d(cursorC, "supplement");
                    int iD16 = w5.a.d(cursorC, "v");
                    if (cursorC.moveToFirst()) {
                        c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
                    } else {
                        c1916c = null;
                    }
                    cursorC.close();
                    this.C.k();
                    return c1916c;
                } catch (Throwable th) {
                    th = th;
                    a0 = this;
                    cursorC.close();
                    a0.C.k();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$B */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class B implements Callable<Long> {
        public final /* synthetic */ s5.v C;

        public B(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            Long lValueOf = null;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                    lValueOf = Long.valueOf(cursorC.getLong(0));
                }
                return lValueOf;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$B0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class B0 implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public B0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            B0 b0;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                b0 = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                b0 = this;
                cursorC.close();
                b0.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$C */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class C implements Callable<Long> {
        public final /* synthetic */ s5.v C;

        public C(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            Long lValueOf = null;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                    lValueOf = Long.valueOf(cursorC.getLong(0));
                }
                return lValueOf;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$C0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class C0 implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public C0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            C0 c0;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                c0 = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                c0 = this;
                cursorC.close();
                c0.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$D */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class D implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public D(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new C1916c(null, cursorC.getLong(1), null, cursorC.getLong(0), null, null, null, null, null, null, null, null, cursorC.isNull(2) ? null : Long.valueOf(cursorC.getLong(2)), null, null, cursorC.isNull(3) ? null : cursorC.getString(3)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$D0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class D0 implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public D0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            D0 d0;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                d0 = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                d0 = this;
                cursorC.close();
                d0.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$E */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class E implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public E(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new C1916c(null, cursorC.getLong(1), null, cursorC.getLong(0), null, null, null, null, null, null, null, null, cursorC.isNull(2) ? null : Long.valueOf(cursorC.getLong(2)), null, null, cursorC.isNull(3) ? null : cursorC.getString(3)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$E0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class E0 implements Callable<Long> {
        public final /* synthetic */ s5.v C;

        public E0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                long jValueOf = cursorC.moveToFirst() ? Long.valueOf(cursorC.getLong(0)) : 0L;
                cursorC.close();
                this.C.k();
                return jValueOf;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$F */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class F implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public F(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new C1916c(null, cursorC.getLong(1), null, cursorC.getLong(0), null, null, null, null, null, null, null, null, cursorC.isNull(2) ? null : Long.valueOf(cursorC.getLong(2)), null, null, cursorC.isNull(3) ? null : cursorC.getString(3)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$F0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class F0 implements Callable<List<ThreadCount>> {
        public final /* synthetic */ s5.v C;

        public F0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<ThreadCount> call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new ThreadCount(cursorC.getLong(0), cursorC.getLong(1)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$G */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class G extends s5.B {
        public G(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n            UPDATE chat_logs\n            SET type = ?,\n                user_id = ?,\n                message = ?,\n                attachment = ?,\n                created_at = ?,\n                deleted_at = ?,\n                client_message_id = ?,\n                prev_id = ?,\n                referer = ?,\n                supplement = ?,\n                v = ?\n            WHERE chat_id = ?\n              AND id = ?\n        ";
        }
    }

    /* JADX INFO: renamed from: as.m$G0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class G0 extends s5.B {
        public G0(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM chat_logs WHERE chat_id = ? AND id > 0 AND deleted_at = 0";
        }
    }

    /* JADX INFO: renamed from: as.m$H */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class H implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public H(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "chat_id");
                int iD5 = w5.a.d(cursorC, "thread_id");
                int iD6 = w5.a.d(cursorC, "scope");
                int iD7 = w5.a.d(cursorC, "user_id");
                int iD8 = w5.a.d(cursorC, "message");
                int iD9 = w5.a.d(cursorC, "attachment");
                int iD10 = w5.a.d(cursorC, "created_at");
                int iD11 = w5.a.d(cursorC, "deleted_at");
                int iD12 = w5.a.d(cursorC, "client_message_id");
                int iD13 = w5.a.d(cursorC, "prev_id");
                int iD14 = w5.a.d(cursorC, "referer");
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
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

    /* JADX INFO: renamed from: as.m$H0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class H0 implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public H0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            H0 h0;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                h0 = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                h0 = this;
                cursorC.close();
                h0.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$I */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class I implements Callable<Integer> {
        public final /* synthetic */ s5.v C;

        public I(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                int iValueOf = cursorC.moveToFirst() ? Integer.valueOf(cursorC.getInt(0)) : 0;
                cursorC.close();
                this.C.k();
                return iValueOf;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$I0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class I0 implements Callable<Long> {
        public final /* synthetic */ s5.v C;

        public I0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            Long lValueOf = null;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                    lValueOf = Long.valueOf(cursorC.getLong(0));
                }
                return lValueOf;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$J */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class J implements Callable<Boolean> {
        public final /* synthetic */ s5.v C;

        public J(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            Boolean boolValueOf = null;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                if (cursorC.moveToFirst()) {
                    Integer numValueOf = cursorC.isNull(0) ? null : Integer.valueOf(cursorC.getInt(0));
                    if (numValueOf != null) {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                }
                if (boolValueOf != null) {
                    return boolValueOf;
                }
                throw new EmptyResultSetException("Query returned empty result set: " + this.C.a());
            } finally {
                cursorC.close();
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    /* JADX INFO: renamed from: as.m$J0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class J0 extends s5.B {
        public J0(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n            DELETE FROM chat_logs\n            WHERE id = (\n              SELECT id\n              FROM chat_logs\n              WHERE chat_id    = ?\n                AND id         > 0\n                AND deleted_at = 0\n              ORDER BY id DESC\n              LIMIT 1\n            )\n        ";
        }
    }

    /* JADX INFO: renamed from: as.m$K */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class K implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public K(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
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

    /* JADX INFO: renamed from: as.m$L */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class L implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public L(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            L l;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                l = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                l = this;
                cursorC.close();
                l.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$M */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class M implements Callable<Integer> {
        public final /* synthetic */ s5.v C;

        public M(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                int iValueOf = cursorC.moveToFirst() ? Integer.valueOf(cursorC.getInt(0)) : 0;
                cursorC.close();
                this.C.k();
                return iValueOf;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$N */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class N implements Callable<Integer> {
        public final /* synthetic */ s5.v C;

        public N(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                int iValueOf = cursorC.moveToFirst() ? Integer.valueOf(cursorC.getInt(0)) : 0;
                cursorC.close();
                this.C.k();
                return iValueOf;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$O */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class O implements Callable<Integer> {
        public final /* synthetic */ s5.v C;

        public O(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                int iValueOf = cursorC.moveToFirst() ? Integer.valueOf(cursorC.getInt(0)) : 0;
                cursorC.close();
                this.C.k();
                return iValueOf;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$P */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class P implements Callable<Integer> {
        public final /* synthetic */ s5.v C;

        public P(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                int iValueOf = cursorC.moveToFirst() ? Integer.valueOf(cursorC.getInt(0)) : 0;
                cursorC.close();
                this.C.k();
                return iValueOf;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$Q */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class Q implements Callable<Long> {
        public final /* synthetic */ s5.v C;

        public Q(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            Long lValueOf = null;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                    lValueOf = Long.valueOf(cursorC.getLong(0));
                }
                return lValueOf;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$R */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class R extends s5.B {
        public R(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "UPDATE chat_logs SET v = ? WHERE chat_id = ? AND id = ?";
        }
    }

    /* JADX INFO: renamed from: as.m$S */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class S implements Callable<DrawerSQLiteErrorLoggingInfo> {
        public final /* synthetic */ s5.v C;

        public S(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DrawerSQLiteErrorLoggingInfo call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                return cursorC.moveToFirst() ? new DrawerSQLiteErrorLoggingInfo(cursorC.getLong(0), cursorC.getLong(1)) : null;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$T */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class T implements Callable<C1916c> {
        public final /* synthetic */ s5.v C;

        public T(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1916c call() throws Exception {
            C1916c c1916c;
            T t = this;
            Cursor cursorC = w5.b.c(C1648m.this.c, t.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "chat_id");
                int iD5 = w5.a.d(cursorC, "thread_id");
                int iD6 = w5.a.d(cursorC, "scope");
                int iD7 = w5.a.d(cursorC, "user_id");
                int iD8 = w5.a.d(cursorC, "message");
                int iD9 = w5.a.d(cursorC, "attachment");
                int iD10 = w5.a.d(cursorC, "created_at");
                int iD11 = w5.a.d(cursorC, "deleted_at");
                int iD12 = w5.a.d(cursorC, "client_message_id");
                int iD13 = w5.a.d(cursorC, "prev_id");
                int iD14 = w5.a.d(cursorC, "referer");
                try {
                    int iD15 = w5.a.d(cursorC, "supplement");
                    int iD16 = w5.a.d(cursorC, "v");
                    if (cursorC.moveToFirst()) {
                        c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
                    } else {
                        c1916c = null;
                    }
                    cursorC.close();
                    this.C.k();
                    return c1916c;
                } catch (Throwable th) {
                    th = th;
                    t = this;
                    cursorC.close();
                    t.C.k();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$U */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class U implements Callable<C1916c> {
        public final /* synthetic */ s5.v C;

        public U(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1916c call() throws Exception {
            C1916c c1916c;
            U u = this;
            Cursor cursorC = w5.b.c(C1648m.this.c, u.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "chat_id");
                int iD5 = w5.a.d(cursorC, "thread_id");
                int iD6 = w5.a.d(cursorC, "scope");
                int iD7 = w5.a.d(cursorC, "user_id");
                int iD8 = w5.a.d(cursorC, "message");
                int iD9 = w5.a.d(cursorC, "attachment");
                int iD10 = w5.a.d(cursorC, "created_at");
                int iD11 = w5.a.d(cursorC, "deleted_at");
                int iD12 = w5.a.d(cursorC, "client_message_id");
                int iD13 = w5.a.d(cursorC, "prev_id");
                int iD14 = w5.a.d(cursorC, "referer");
                try {
                    int iD15 = w5.a.d(cursorC, "supplement");
                    int iD16 = w5.a.d(cursorC, "v");
                    if (cursorC.moveToFirst()) {
                        c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
                    } else {
                        c1916c = null;
                    }
                    cursorC.close();
                    this.C.k();
                    return c1916c;
                } catch (Throwable th) {
                    th = th;
                    u = this;
                    cursorC.close();
                    u.C.k();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$V */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class V implements Callable<Long> {
        public final /* synthetic */ s5.v C;

        public V(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                long jValueOf = cursorC.moveToFirst() ? Long.valueOf(cursorC.getLong(0)) : 0L;
                cursorC.close();
                this.C.k();
                return jValueOf;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$W */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class W implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public W(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            W w;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                w = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                w = this;
                cursorC.close();
                w.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$X */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class X implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public X(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            X x;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                x = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                x = this;
                cursorC.close();
                x.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$Y */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class Y implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public Y(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            Y y;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                y = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                y = this;
                cursorC.close();
                y.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$Z */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class Z implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public Z(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            Z z;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                z = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                z = this;
                cursorC.close();
                z.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1649a implements Callable<Unit> {
        public final /* synthetic */ List C;
        public final /* synthetic */ long D;

        public CallableC1649a(List list, long j) {
            this.C = list;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("DELETE FROM chat_logs WHERE chat_id = ");
            sbB.append("?");
            sbB.append(" AND id IN (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = C1648m.this.c.j(sbB.toString());
            lVarJ.i1(1, this.D);
            Iterator it = this.C.iterator();
            int i = 2;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            C1648m.this.c.g();
            try {
                lVarJ.X();
                C1648m.this.c.K();
                return Unit.a;
            } finally {
                C1648m.this.c.m();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$a0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1650a0 implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public CallableC1650a0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            CallableC1650a0 callableC1650a0;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                callableC1650a0 = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                callableC1650a0 = this;
                cursorC.close();
                callableC1650a0.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1651b implements Callable<Unit> {
        public final /* synthetic */ List C;
        public final /* synthetic */ long D;

        public CallableC1651b(List list, long j) {
            this.C = list;
            this.D = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit call() throws Exception {
            StringBuilder sbB = w5.e.b();
            sbB.append("UPDATE chat_logs SET attachment = '{}' WHERE chat_id = ");
            sbB.append("?");
            sbB.append(" AND id IN (");
            w5.e.a(sbB, this.C.size());
            sbB.append(")");
            z5.l lVarJ = C1648m.this.c.j(sbB.toString());
            lVarJ.i1(1, this.D);
            Iterator it = this.C.iterator();
            int i = 2;
            while (it.hasNext()) {
                lVarJ.i1(i, ((Long) it.next()).longValue());
                i++;
            }
            C1648m.this.c.g();
            try {
                lVarJ.X();
                C1648m.this.c.K();
                return Unit.a;
            } finally {
                C1648m.this.c.m();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$b0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1652b0 implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public CallableC1652b0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            CallableC1652b0 callableC1652b0;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                callableC1652b0 = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                callableC1652b0 = this;
                cursorC.close();
                callableC1652b0.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1653c implements Callable<List<DateRange>> {
        public final /* synthetic */ z5.j C;

        public CallableC1653c(z5.j jVar) {
            this.C = jVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<DateRange> call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                int iC = w5.a.c(cursorC, "range");
                int iC2 = w5.a.c(cursorC, "min_id");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new DateRange(iC == -1 ? 0 : cursorC.getInt(iC), iC2 == -1 ? 0L : cursorC.getLong(iC2)));
                }
                return arrayList;
            } finally {
                cursorC.close();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$c0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class C1654c0 extends s5.B {
        public C1654c0(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "\n        UPDATE chat_logs\n        SET attachment = ?,\n            message = ?,\n            supplement = ?,\n            v = ?\n        WHERE chat_id = ?\n          AND id = ?\n        ";
        }
    }

    /* JADX INFO: renamed from: as.m$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1655d implements Callable<long[]> {
        public final /* synthetic */ List C;

        public CallableC1655d(List list) {
            this.C = list;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public long[] call() throws Exception {
            C1648m.this.c.g();
            try {
                long[] jArrN = C1648m.this.d.n(this.C);
                C1648m.this.c.K();
                return jArrN;
            } finally {
                C1648m.this.c.m();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$d0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1656d0 implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public CallableC1656d0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            CallableC1656d0 callableC1656d0;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                callableC1656d0 = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                callableC1656d0 = this;
                cursorC.close();
                callableC1656d0.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1657e implements Callable<Integer> {
        public final /* synthetic */ String C;
        public final /* synthetic */ long D;
        public final /* synthetic */ long E;

        public CallableC1657e(String str, long j, long j2) {
            this.C = str;
            this.D = j;
            this.E = j2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            z5.l lVarB = C1648m.this.g.b();
            lVarB.S0(1, this.C);
            lVarB.i1(2, this.D);
            lVarB.i1(3, this.E);
            try {
                C1648m.this.c.g();
                try {
                    Integer numValueOf = Integer.valueOf(lVarB.X());
                    C1648m.this.c.K();
                    return numValueOf;
                } finally {
                    C1648m.this.c.m();
                }
            } finally {
                C1648m.this.g.h(lVarB);
            }
        }
    }

    /* JADX INFO: renamed from: as.m$e0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1658e0 implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public CallableC1658e0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            CallableC1658e0 callableC1658e0;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                callableC1658e0 = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                callableC1658e0 = this;
                cursorC.close();
                callableC1658e0.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1659f implements Callable<Integer> {
        public final /* synthetic */ s5.v C;

        public CallableC1659f(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            Integer numValueOf = null;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                    numValueOf = Integer.valueOf(cursorC.getInt(0));
                }
                if (numValueOf != null) {
                    return numValueOf;
                }
                throw new EmptyResultSetException("Query returned empty result set: " + this.C.a());
            } finally {
                cursorC.close();
            }
        }

        public void finalize() {
            this.C.k();
        }
    }

    /* JADX INFO: renamed from: as.m$f0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1660f0 implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public CallableC1660f0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            CallableC1660f0 callableC1660f0;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                callableC1660f0 = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                callableC1660f0 = this;
                cursorC.close();
                callableC1660f0.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1661g implements Callable<Integer> {
        public final /* synthetic */ s5.v C;

        public CallableC1661g(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                int iValueOf = cursorC.moveToFirst() ? Integer.valueOf(cursorC.getInt(0)) : 0;
                cursorC.close();
                this.C.k();
                return iValueOf;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$g0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1662g0 implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public CallableC1662g0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            CallableC1662g0 callableC1662g0;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                callableC1662g0 = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                callableC1662g0 = this;
                cursorC.close();
                callableC1662g0.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1663h implements Callable<Long> {
        public final /* synthetic */ s5.v C;

        public CallableC1663h(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            Long lValueOf = null;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                    lValueOf = Long.valueOf(cursorC.getLong(0));
                }
                return lValueOf;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$h0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1664h0 implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public CallableC1664h0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            CallableC1664h0 callableC1664h0;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                callableC1664h0 = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                callableC1664h0 = this;
                cursorC.close();
                callableC1664h0.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1665i implements Callable<Long> {
        public final /* synthetic */ s5.v C;

        public CallableC1665i(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            Long lValueOf = null;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                    lValueOf = Long.valueOf(cursorC.getLong(0));
                }
                return lValueOf;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$i0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1666i0 implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public CallableC1666i0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            CallableC1666i0 callableC1666i0;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                callableC1666i0 = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                callableC1666i0 = this;
                cursorC.close();
                callableC1666i0.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1667j implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public CallableC1667j(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            CallableC1667j callableC1667j;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                callableC1667j = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                callableC1667j = this;
                cursorC.close();
                callableC1667j.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$j0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1668j0 implements Callable<C1916c> {
        public final /* synthetic */ s5.v C;

        public CallableC1668j0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1916c call() throws Exception {
            C1916c c1916c;
            CallableC1668j0 callableC1668j0 = this;
            Cursor cursorC = w5.b.c(C1648m.this.c, callableC1668j0.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "chat_id");
                int iD5 = w5.a.d(cursorC, "thread_id");
                int iD6 = w5.a.d(cursorC, "scope");
                int iD7 = w5.a.d(cursorC, "user_id");
                int iD8 = w5.a.d(cursorC, "message");
                int iD9 = w5.a.d(cursorC, "attachment");
                int iD10 = w5.a.d(cursorC, "created_at");
                int iD11 = w5.a.d(cursorC, "deleted_at");
                int iD12 = w5.a.d(cursorC, "client_message_id");
                int iD13 = w5.a.d(cursorC, "prev_id");
                int iD14 = w5.a.d(cursorC, "referer");
                try {
                    int iD15 = w5.a.d(cursorC, "supplement");
                    int iD16 = w5.a.d(cursorC, "v");
                    if (cursorC.moveToFirst()) {
                        c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
                    } else {
                        c1916c = null;
                    }
                    cursorC.close();
                    this.C.k();
                    return c1916c;
                } catch (Throwable th) {
                    th = th;
                    callableC1668j0 = this;
                    cursorC.close();
                    callableC1668j0.C.k();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1669k implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public CallableC1669k(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            CallableC1669k callableC1669k;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                callableC1669k = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                callableC1669k = this;
                cursorC.close();
                callableC1669k.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$k0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class k0 implements Callable<C1916c> {
        public final /* synthetic */ s5.v C;

        public k0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1916c call() throws Exception {
            C1916c c1916c;
            k0 k0Var = this;
            Cursor cursorC = w5.b.c(C1648m.this.c, k0Var.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "chat_id");
                int iD5 = w5.a.d(cursorC, "thread_id");
                int iD6 = w5.a.d(cursorC, "scope");
                int iD7 = w5.a.d(cursorC, "user_id");
                int iD8 = w5.a.d(cursorC, "message");
                int iD9 = w5.a.d(cursorC, "attachment");
                int iD10 = w5.a.d(cursorC, "created_at");
                int iD11 = w5.a.d(cursorC, "deleted_at");
                int iD12 = w5.a.d(cursorC, "client_message_id");
                int iD13 = w5.a.d(cursorC, "prev_id");
                int iD14 = w5.a.d(cursorC, "referer");
                try {
                    int iD15 = w5.a.d(cursorC, "supplement");
                    int iD16 = w5.a.d(cursorC, "v");
                    if (cursorC.moveToFirst()) {
                        c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
                    } else {
                        c1916c = null;
                    }
                    cursorC.close();
                    this.C.k();
                    return c1916c;
                } catch (Throwable th) {
                    th = th;
                    k0Var = this;
                    cursorC.close();
                    k0Var.C.k();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class C1670l extends s5.j<C1916c> {
        public C1670l(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR IGNORE INTO `chat_logs` (`_id`,`id`,`type`,`chat_id`,`thread_id`,`scope`,`user_id`,`message`,`attachment`,`created_at`,`deleted_at`,`client_message_id`,`prev_id`,`referer`,`supplement`,`v`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, C1916c c1916c) {
            if (c1916c.getId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, c1916c.getId().longValue());
            }
            lVar.i1(2, c1916c.getChatLogId());
            if (c1916c.getType() == null) {
                lVar.N1(3);
            } else {
                lVar.i1(3, c1916c.getType().intValue());
            }
            lVar.i1(4, c1916c.getChatId());
            if (c1916c.getThreadId() == null) {
                lVar.N1(5);
            } else {
                lVar.i1(5, c1916c.getThreadId().longValue());
            }
            if (c1916c.getScope() == null) {
                lVar.N1(6);
            } else {
                lVar.i1(6, c1916c.getScope().intValue());
            }
            if (c1916c.getUserId() == null) {
                lVar.N1(7);
            } else {
                lVar.i1(7, c1916c.getUserId().longValue());
            }
            if (c1916c.getMessage() == null) {
                lVar.N1(8);
            } else {
                lVar.S0(8, c1916c.getMessage());
            }
            if (c1916c.getAttachment() == null) {
                lVar.N1(9);
            } else {
                lVar.S0(9, c1916c.getAttachment());
            }
            if (c1916c.getCreatedAt() == null) {
                lVar.N1(10);
            } else {
                lVar.i1(10, c1916c.getCreatedAt().longValue());
            }
            if (c1916c.getDeletedAt() == null) {
                lVar.N1(11);
            } else {
                lVar.i1(11, c1916c.getDeletedAt().longValue());
            }
            if (c1916c.getClientMessageId() == null) {
                lVar.N1(12);
            } else {
                lVar.i1(12, c1916c.getClientMessageId().longValue());
            }
            if (c1916c.getPrevId() == null) {
                lVar.N1(13);
            } else {
                lVar.i1(13, c1916c.getPrevId().longValue());
            }
            if (c1916c.getReferer() == null) {
                lVar.N1(14);
            } else {
                lVar.i1(14, c1916c.getReferer().intValue());
            }
            if (c1916c.getSupplement() == null) {
                lVar.N1(15);
            } else {
                lVar.S0(15, c1916c.getSupplement());
            }
            if (c1916c.getV() == null) {
                lVar.N1(16);
            } else {
                lVar.S0(16, c1916c.getV());
            }
        }
    }

    /* JADX INFO: renamed from: as.m$l0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class l0 implements Callable<C1916c> {
        public final /* synthetic */ s5.v C;

        public l0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1916c call() throws Exception {
            C1916c c1916c;
            l0 l0Var = this;
            Cursor cursorC = w5.b.c(C1648m.this.c, l0Var.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "chat_id");
                int iD5 = w5.a.d(cursorC, "thread_id");
                int iD6 = w5.a.d(cursorC, "scope");
                int iD7 = w5.a.d(cursorC, "user_id");
                int iD8 = w5.a.d(cursorC, "message");
                int iD9 = w5.a.d(cursorC, "attachment");
                int iD10 = w5.a.d(cursorC, "created_at");
                int iD11 = w5.a.d(cursorC, "deleted_at");
                int iD12 = w5.a.d(cursorC, "client_message_id");
                int iD13 = w5.a.d(cursorC, "prev_id");
                int iD14 = w5.a.d(cursorC, "referer");
                try {
                    int iD15 = w5.a.d(cursorC, "supplement");
                    int iD16 = w5.a.d(cursorC, "v");
                    if (cursorC.moveToFirst()) {
                        c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
                    } else {
                        c1916c = null;
                    }
                    cursorC.close();
                    this.C.k();
                    return c1916c;
                } catch (Throwable th) {
                    th = th;
                    l0Var = this;
                    cursorC.close();
                    l0Var.C.k();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$m, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC0211m implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public CallableC0211m(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            CallableC0211m callableC0211m;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                callableC0211m = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                callableC0211m = this;
                cursorC.close();
                callableC0211m.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$m0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class m0 implements Callable<ChatLogEntityWithDeleted> {
        public final /* synthetic */ s5.v C;

        public m0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChatLogEntityWithDeleted call() throws Exception {
            ChatLogEntityWithDeleted chatLogEntityWithDeleted = null;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "id");
                int iD2 = w5.a.d(cursorC, "type");
                int iD3 = w5.a.d(cursorC, "chat_id");
                int iD4 = w5.a.d(cursorC, "user_id");
                int iD5 = w5.a.d(cursorC, "deleted_at");
                int iD6 = w5.a.d(cursorC, "prev_id");
                int iD7 = w5.a.d(cursorC, "v");
                if (cursorC.moveToFirst()) {
                    chatLogEntityWithDeleted = new ChatLogEntityWithDeleted(cursorC.getLong(iD), cursorC.isNull(iD2) ? null : Integer.valueOf(cursorC.getInt(iD2)), cursorC.getLong(iD3), cursorC.isNull(iD4) ? null : Long.valueOf(cursorC.getLong(iD4)), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6)), cursorC.isNull(iD7) ? null : cursorC.getString(iD7));
                }
                return chatLogEntityWithDeleted;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1671n implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public CallableC1671n(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            CallableC1671n callableC1671n;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                callableC1671n = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                callableC1671n = this;
                cursorC.close();
                callableC1671n.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$n0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class n0 extends s5.B {
        public n0(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM chat_logs";
        }
    }

    /* JADX INFO: renamed from: as.m$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1672o implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public CallableC1672o(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            CallableC1672o callableC1672o;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                callableC1672o = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                callableC1672o = this;
                cursorC.close();
                callableC1672o.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$o0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class o0 implements Callable<C1916c> {
        public final /* synthetic */ s5.v C;

        public o0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1916c call() throws Exception {
            C1916c c1916c;
            o0 o0Var = this;
            Cursor cursorC = w5.b.c(C1648m.this.c, o0Var.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "chat_id");
                int iD5 = w5.a.d(cursorC, "thread_id");
                int iD6 = w5.a.d(cursorC, "scope");
                int iD7 = w5.a.d(cursorC, "user_id");
                int iD8 = w5.a.d(cursorC, "message");
                int iD9 = w5.a.d(cursorC, "attachment");
                int iD10 = w5.a.d(cursorC, "created_at");
                int iD11 = w5.a.d(cursorC, "deleted_at");
                int iD12 = w5.a.d(cursorC, "client_message_id");
                int iD13 = w5.a.d(cursorC, "prev_id");
                int iD14 = w5.a.d(cursorC, "referer");
                try {
                    int iD15 = w5.a.d(cursorC, "supplement");
                    int iD16 = w5.a.d(cursorC, "v");
                    if (cursorC.moveToFirst()) {
                        c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
                    } else {
                        c1916c = null;
                    }
                    cursorC.close();
                    this.C.k();
                    return c1916c;
                } catch (Throwable th) {
                    th = th;
                    o0Var = this;
                    cursorC.close();
                    o0Var.C.k();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1673p implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public CallableC1673p(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            CallableC1673p callableC1673p;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                callableC1673p = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                callableC1673p = this;
                cursorC.close();
                callableC1673p.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$p0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class p0 implements Callable<C1916c> {
        public final /* synthetic */ s5.v C;

        public p0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1916c call() throws Exception {
            C1916c c1916c;
            p0 p0Var = this;
            Cursor cursorC = w5.b.c(C1648m.this.c, p0Var.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "chat_id");
                int iD5 = w5.a.d(cursorC, "thread_id");
                int iD6 = w5.a.d(cursorC, "scope");
                int iD7 = w5.a.d(cursorC, "user_id");
                int iD8 = w5.a.d(cursorC, "message");
                int iD9 = w5.a.d(cursorC, "attachment");
                int iD10 = w5.a.d(cursorC, "created_at");
                int iD11 = w5.a.d(cursorC, "deleted_at");
                int iD12 = w5.a.d(cursorC, "client_message_id");
                int iD13 = w5.a.d(cursorC, "prev_id");
                int iD14 = w5.a.d(cursorC, "referer");
                try {
                    int iD15 = w5.a.d(cursorC, "supplement");
                    int iD16 = w5.a.d(cursorC, "v");
                    if (cursorC.moveToFirst()) {
                        c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
                    } else {
                        c1916c = null;
                    }
                    cursorC.close();
                    this.C.k();
                    return c1916c;
                } catch (Throwable th) {
                    th = th;
                    p0Var = this;
                    cursorC.close();
                    p0Var.C.k();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1674q implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public CallableC1674q(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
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

    /* JADX INFO: renamed from: as.m$q0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class q0 implements Callable<C1916c> {
        public final /* synthetic */ s5.v C;

        public q0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1916c call() throws Exception {
            C1916c c1916c;
            q0 q0Var = this;
            Cursor cursorC = w5.b.c(C1648m.this.c, q0Var.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "chat_id");
                int iD5 = w5.a.d(cursorC, "thread_id");
                int iD6 = w5.a.d(cursorC, "scope");
                int iD7 = w5.a.d(cursorC, "user_id");
                int iD8 = w5.a.d(cursorC, "message");
                int iD9 = w5.a.d(cursorC, "attachment");
                int iD10 = w5.a.d(cursorC, "created_at");
                int iD11 = w5.a.d(cursorC, "deleted_at");
                int iD12 = w5.a.d(cursorC, "client_message_id");
                int iD13 = w5.a.d(cursorC, "prev_id");
                int iD14 = w5.a.d(cursorC, "referer");
                try {
                    int iD15 = w5.a.d(cursorC, "supplement");
                    int iD16 = w5.a.d(cursorC, "v");
                    if (cursorC.moveToFirst()) {
                        c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
                    } else {
                        c1916c = null;
                    }
                    cursorC.close();
                    this.C.k();
                    return c1916c;
                } catch (Throwable th) {
                    th = th;
                    q0Var = this;
                    cursorC.close();
                    q0Var.C.k();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1675r implements Callable<Long> {
        public final /* synthetic */ s5.v C;

        public CallableC1675r(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                Long lValueOf = Long.valueOf(cursorC.moveToFirst() ? cursorC.getLong(0) : 0L);
                cursorC.close();
                this.C.k();
                return lValueOf;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$r0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class r0 implements Callable<C1916c> {
        public final /* synthetic */ s5.v C;

        public r0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1916c call() throws Exception {
            C1916c c1916c;
            r0 r0Var = this;
            Cursor cursorC = w5.b.c(C1648m.this.c, r0Var.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "chat_id");
                int iD5 = w5.a.d(cursorC, "thread_id");
                int iD6 = w5.a.d(cursorC, "scope");
                int iD7 = w5.a.d(cursorC, "user_id");
                int iD8 = w5.a.d(cursorC, "message");
                int iD9 = w5.a.d(cursorC, "attachment");
                int iD10 = w5.a.d(cursorC, "created_at");
                int iD11 = w5.a.d(cursorC, "deleted_at");
                int iD12 = w5.a.d(cursorC, "client_message_id");
                int iD13 = w5.a.d(cursorC, "prev_id");
                int iD14 = w5.a.d(cursorC, "referer");
                try {
                    int iD15 = w5.a.d(cursorC, "supplement");
                    int iD16 = w5.a.d(cursorC, "v");
                    if (cursorC.moveToFirst()) {
                        c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
                    } else {
                        c1916c = null;
                    }
                    cursorC.close();
                    this.C.k();
                    return c1916c;
                } catch (Throwable th) {
                    th = th;
                    r0Var = this;
                    cursorC.close();
                    r0Var.C.k();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1676s implements Callable<Long> {
        public final /* synthetic */ s5.v C;

        public CallableC1676s(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                Long lValueOf = Long.valueOf(cursorC.moveToFirst() ? cursorC.getLong(0) : 0L);
                cursorC.close();
                this.C.k();
                return lValueOf;
            } catch (Throwable th) {
                cursorC.close();
                this.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$s0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class s0 implements Callable<C1916c> {
        public final /* synthetic */ s5.v C;

        public s0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1916c call() throws Exception {
            C1916c c1916c;
            s0 s0Var = this;
            Cursor cursorC = w5.b.c(C1648m.this.c, s0Var.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "chat_id");
                int iD5 = w5.a.d(cursorC, "thread_id");
                int iD6 = w5.a.d(cursorC, "scope");
                int iD7 = w5.a.d(cursorC, "user_id");
                int iD8 = w5.a.d(cursorC, "message");
                int iD9 = w5.a.d(cursorC, "attachment");
                int iD10 = w5.a.d(cursorC, "created_at");
                int iD11 = w5.a.d(cursorC, "deleted_at");
                int iD12 = w5.a.d(cursorC, "client_message_id");
                int iD13 = w5.a.d(cursorC, "prev_id");
                int iD14 = w5.a.d(cursorC, "referer");
                try {
                    int iD15 = w5.a.d(cursorC, "supplement");
                    int iD16 = w5.a.d(cursorC, "v");
                    if (cursorC.moveToFirst()) {
                        c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
                    } else {
                        c1916c = null;
                    }
                    cursorC.close();
                    this.C.k();
                    return c1916c;
                } catch (Throwable th) {
                    th = th;
                    s0Var = this;
                    cursorC.close();
                    s0Var.C.k();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1677t implements Callable<C1916c> {
        public final /* synthetic */ s5.v C;

        public CallableC1677t(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1916c call() throws Exception {
            C1916c c1916c;
            CallableC1677t callableC1677t = this;
            Cursor cursorC = w5.b.c(C1648m.this.c, callableC1677t.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "chat_id");
                int iD5 = w5.a.d(cursorC, "thread_id");
                int iD6 = w5.a.d(cursorC, "scope");
                int iD7 = w5.a.d(cursorC, "user_id");
                int iD8 = w5.a.d(cursorC, "message");
                int iD9 = w5.a.d(cursorC, "attachment");
                int iD10 = w5.a.d(cursorC, "created_at");
                int iD11 = w5.a.d(cursorC, "deleted_at");
                int iD12 = w5.a.d(cursorC, "client_message_id");
                int iD13 = w5.a.d(cursorC, "prev_id");
                int iD14 = w5.a.d(cursorC, "referer");
                try {
                    int iD15 = w5.a.d(cursorC, "supplement");
                    int iD16 = w5.a.d(cursorC, "v");
                    if (cursorC.moveToFirst()) {
                        c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
                    } else {
                        c1916c = null;
                    }
                    cursorC.close();
                    this.C.k();
                    return c1916c;
                } catch (Throwable th) {
                    th = th;
                    callableC1677t = this;
                    cursorC.close();
                    callableC1677t.C.k();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$t0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class t0 implements Callable<C1916c> {
        public final /* synthetic */ s5.v C;

        public t0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1916c call() throws Exception {
            C1916c c1916c;
            t0 t0Var = this;
            Cursor cursorC = w5.b.c(C1648m.this.c, t0Var.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "chat_id");
                int iD5 = w5.a.d(cursorC, "thread_id");
                int iD6 = w5.a.d(cursorC, "scope");
                int iD7 = w5.a.d(cursorC, "user_id");
                int iD8 = w5.a.d(cursorC, "message");
                int iD9 = w5.a.d(cursorC, "attachment");
                int iD10 = w5.a.d(cursorC, "created_at");
                int iD11 = w5.a.d(cursorC, "deleted_at");
                int iD12 = w5.a.d(cursorC, "client_message_id");
                int iD13 = w5.a.d(cursorC, "prev_id");
                int iD14 = w5.a.d(cursorC, "referer");
                try {
                    int iD15 = w5.a.d(cursorC, "supplement");
                    int iD16 = w5.a.d(cursorC, "v");
                    if (cursorC.moveToFirst()) {
                        c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
                    } else {
                        c1916c = null;
                    }
                    cursorC.close();
                    this.C.k();
                    return c1916c;
                } catch (Throwable th) {
                    th = th;
                    t0Var = this;
                    cursorC.close();
                    t0Var.C.k();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1678u implements Callable<Long> {
        public final /* synthetic */ s5.v C;

        public CallableC1678u(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            Long lValueOf = null;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                    lValueOf = Long.valueOf(cursorC.getLong(0));
                }
                return lValueOf;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$u0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class u0 implements Callable<MaxChatLogIdAndCount> {
        public final /* synthetic */ s5.v C;

        public u0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MaxChatLogIdAndCount call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                return cursorC.moveToFirst() ? new MaxChatLogIdAndCount(cursorC.getLong(0), cursorC.getInt(1)) : null;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$v, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1679v implements Callable<Long> {
        public final /* synthetic */ s5.v C;

        public CallableC1679v(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long call() throws Exception {
            Long lValueOf = null;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                    lValueOf = Long.valueOf(cursorC.getLong(0));
                }
                return lValueOf;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$v0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class v0 implements Callable<List<ChatLogEntityWithDeleted>> {
        public final /* synthetic */ s5.v C;

        public v0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<ChatLogEntityWithDeleted> call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "id");
                int iD2 = w5.a.d(cursorC, "type");
                int iD3 = w5.a.d(cursorC, "chat_id");
                int iD4 = w5.a.d(cursorC, "user_id");
                int iD5 = w5.a.d(cursorC, "deleted_at");
                int iD6 = w5.a.d(cursorC, "prev_id");
                int iD7 = w5.a.d(cursorC, "v");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    arrayList.add(new ChatLogEntityWithDeleted(cursorC.getLong(iD), cursorC.isNull(iD2) ? null : Integer.valueOf(cursorC.getInt(iD2)), cursorC.getLong(iD3), cursorC.isNull(iD4) ? null : Long.valueOf(cursorC.getLong(iD4)), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Long.valueOf(cursorC.getLong(iD6)), cursorC.isNull(iD7) ? null : cursorC.getString(iD7)));
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.C.k();
            }
        }
    }

    /* JADX INFO: renamed from: as.m$w, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class C1680w extends s5.j<C1916c> {
        public C1680w(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "INSERT OR ABORT INTO `chat_logs` (`_id`,`id`,`type`,`chat_id`,`thread_id`,`scope`,`user_id`,`message`,`attachment`,`created_at`,`deleted_at`,`client_message_id`,`prev_id`,`referer`,`supplement`,`v`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void i(z5.l lVar, C1916c c1916c) {
            if (c1916c.getId() == null) {
                lVar.N1(1);
            } else {
                lVar.i1(1, c1916c.getId().longValue());
            }
            lVar.i1(2, c1916c.getChatLogId());
            if (c1916c.getType() == null) {
                lVar.N1(3);
            } else {
                lVar.i1(3, c1916c.getType().intValue());
            }
            lVar.i1(4, c1916c.getChatId());
            if (c1916c.getThreadId() == null) {
                lVar.N1(5);
            } else {
                lVar.i1(5, c1916c.getThreadId().longValue());
            }
            if (c1916c.getScope() == null) {
                lVar.N1(6);
            } else {
                lVar.i1(6, c1916c.getScope().intValue());
            }
            if (c1916c.getUserId() == null) {
                lVar.N1(7);
            } else {
                lVar.i1(7, c1916c.getUserId().longValue());
            }
            if (c1916c.getMessage() == null) {
                lVar.N1(8);
            } else {
                lVar.S0(8, c1916c.getMessage());
            }
            if (c1916c.getAttachment() == null) {
                lVar.N1(9);
            } else {
                lVar.S0(9, c1916c.getAttachment());
            }
            if (c1916c.getCreatedAt() == null) {
                lVar.N1(10);
            } else {
                lVar.i1(10, c1916c.getCreatedAt().longValue());
            }
            if (c1916c.getDeletedAt() == null) {
                lVar.N1(11);
            } else {
                lVar.i1(11, c1916c.getDeletedAt().longValue());
            }
            if (c1916c.getClientMessageId() == null) {
                lVar.N1(12);
            } else {
                lVar.i1(12, c1916c.getClientMessageId().longValue());
            }
            if (c1916c.getPrevId() == null) {
                lVar.N1(13);
            } else {
                lVar.i1(13, c1916c.getPrevId().longValue());
            }
            if (c1916c.getReferer() == null) {
                lVar.N1(14);
            } else {
                lVar.i1(14, c1916c.getReferer().intValue());
            }
            if (c1916c.getSupplement() == null) {
                lVar.N1(15);
            } else {
                lVar.S0(15, c1916c.getSupplement());
            }
            if (c1916c.getV() == null) {
                lVar.N1(16);
            } else {
                lVar.S0(16, c1916c.getV());
            }
        }
    }

    /* JADX INFO: renamed from: as.m$w0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class w0 implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public w0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            w0 w0Var;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                w0Var = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                w0Var = this;
                cursorC.close();
                w0Var.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$x, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1681x implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public CallableC1681x(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            CallableC1681x callableC1681x;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                callableC1681x = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                callableC1681x = this;
                cursorC.close();
                callableC1681x.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$x0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class x0 extends s5.B {
        public x0(s5.s sVar) {
            super(sVar);
        }

        public String e() {
            return "DELETE FROM chat_logs WHERE chat_id = ?";
        }
    }

    /* JADX INFO: renamed from: as.m$y, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1682y implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public CallableC1682y(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            CallableC1682y callableC1682y;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                callableC1682y = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                callableC1682y = this;
                cursorC.close();
                callableC1682y.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$y0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class y0 implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public y0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            y0 y0Var;
            int iD;
            int iD2;
            int iD3;
            int iD4;
            int iD5;
            int iD6;
            int iD7;
            int iD8;
            int iD9;
            int iD10;
            int iD11;
            int iD12;
            int iD13;
            int iD14;
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                iD = w5.a.d(cursorC, "_id");
                iD2 = w5.a.d(cursorC, "id");
                iD3 = w5.a.d(cursorC, "type");
                iD4 = w5.a.d(cursorC, "chat_id");
                iD5 = w5.a.d(cursorC, "thread_id");
                iD6 = w5.a.d(cursorC, "scope");
                iD7 = w5.a.d(cursorC, "user_id");
                iD8 = w5.a.d(cursorC, "message");
                iD9 = w5.a.d(cursorC, "attachment");
                iD10 = w5.a.d(cursorC, "created_at");
                iD11 = w5.a.d(cursorC, "deleted_at");
                iD12 = w5.a.d(cursorC, "client_message_id");
                iD13 = w5.a.d(cursorC, "prev_id");
                iD14 = w5.a.d(cursorC, "referer");
            } catch (Throwable th) {
                th = th;
                y0Var = this;
            }
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
                }
                cursorC.close();
                this.C.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                y0Var = this;
                cursorC.close();
                y0Var.C.k();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: as.m$z, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class CallableC1683z implements Callable<List<C1916c>> {
        public final /* synthetic */ s5.v C;

        public CallableC1683z(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<C1916c> call() throws Exception {
            int i;
            int i2;
            Integer numValueOf;
            int i3;
            int i4;
            String str;
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
            try {
                int iD = w5.a.d(cursorC, "_id");
                int iD2 = w5.a.d(cursorC, "id");
                int iD3 = w5.a.d(cursorC, "type");
                int iD4 = w5.a.d(cursorC, "chat_id");
                int iD5 = w5.a.d(cursorC, "thread_id");
                int iD6 = w5.a.d(cursorC, "scope");
                int iD7 = w5.a.d(cursorC, "user_id");
                int iD8 = w5.a.d(cursorC, "message");
                int iD9 = w5.a.d(cursorC, "attachment");
                int iD10 = w5.a.d(cursorC, "created_at");
                int iD11 = w5.a.d(cursorC, "deleted_at");
                int iD12 = w5.a.d(cursorC, "client_message_id");
                int iD13 = w5.a.d(cursorC, "prev_id");
                int iD14 = w5.a.d(cursorC, "referer");
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD15;
                        i = iD;
                        i2 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD15;
                        i = iD;
                        i2 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    if (cursorC.isNull(i2)) {
                        int i9 = iD16;
                        i3 = i2;
                        i4 = i9;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i10 = iD16;
                        i3 = i2;
                        i4 = i10;
                        str = string3;
                    }
                    int i11 = i4;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4)));
                    iD = i;
                    iD15 = i3;
                    iD16 = i11;
                    i5 = i6;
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

    /* JADX INFO: renamed from: as.m$z0 */
    /* JADX INFO: compiled from: ChatLogDao_Impl.java */
    public class z0 implements Callable<List<Long>> {
        public final /* synthetic */ s5.v C;

        public z0(s5.v vVar) {
            this.C = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<Long> call() throws Exception {
            Cursor cursorC = w5.b.c(C1648m.this.c, this.C, false, (CancellationSignal) null);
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

    public C1648m(s5.s sVar) {
        this.c = sVar;
        this.d = new C1670l(sVar);
        this.e = new C1680w(sVar);
        this.f = new G(sVar);
        this.g = new R(sVar);
        this.h = new C1654c0(sVar);
        this.i = new n0(sVar);
        this.j = new x0(sVar);
        this.k = new G0(sVar);
        this.l = new J0(sVar);
    }

    public static List<Class<?>> g2() {
        return Collections.EMPTY_LIST;
    }

    @Override // as.AbstractC1644k
    public List<C1916c> A(long j, long j2, int i) throws Throwable {
        s5.v vVar;
        int i2;
        int i3;
        Integer numValueOf;
        int i4;
        int i5;
        String str;
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs\n            INDEXED BY chat_logs_index1\n            WHERE chat_id = ?\n              AND id > ?\n              AND ((scope & 1) OR scope IS NULL)\n              AND deleted_at = 0\n            ORDER BY id ASC\n            LIMIT ?\n        ", 3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, i);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "_id");
            int iD2 = w5.a.d(cursorC, "id");
            int iD3 = w5.a.d(cursorC, "type");
            int iD4 = w5.a.d(cursorC, "chat_id");
            int iD5 = w5.a.d(cursorC, "thread_id");
            int iD6 = w5.a.d(cursorC, "scope");
            int iD7 = w5.a.d(cursorC, "user_id");
            int iD8 = w5.a.d(cursorC, "message");
            int iD9 = w5.a.d(cursorC, "attachment");
            int iD10 = w5.a.d(cursorC, "created_at");
            int iD11 = w5.a.d(cursorC, "deleted_at");
            int iD12 = w5.a.d(cursorC, "client_message_id");
            int iD13 = w5.a.d(cursorC, "prev_id");
            int iD14 = w5.a.d(cursorC, "referer");
            vVar = vVarE;
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i6 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j3 = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j4 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i7 = i6;
                    if (cursorC.isNull(i7)) {
                        int i8 = iD;
                        i2 = iD15;
                        i3 = i8;
                        numValueOf = null;
                    } else {
                        int i9 = iD;
                        i2 = iD15;
                        i3 = i9;
                        numValueOf = Integer.valueOf(cursorC.getInt(i7));
                    }
                    if (cursorC.isNull(i2)) {
                        int i10 = i2;
                        i4 = iD16;
                        i5 = i10;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i11 = i2;
                        i4 = iD16;
                        i5 = i11;
                        str = string3;
                    }
                    C1916c c1916c = new C1916c(lValueOf, j3, numValueOf2, j4, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4));
                    int i12 = i4;
                    arrayList.add(c1916c);
                    iD = i3;
                    iD15 = i5;
                    i6 = i7;
                    iD16 = i12;
                }
                cursorC.close();
                vVar.k();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorC.close();
                vVar.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            vVar = vVarE;
        }
    }

    @Override // as.AbstractC1644k
    public C1916c A0(long j, long j2) throws Throwable {
        s5.v vVar;
        int iD;
        int iD2;
        int iD3;
        int iD4;
        int iD5;
        int iD6;
        int iD7;
        int iD8;
        int iD9;
        int iD10;
        int iD11;
        int iD12;
        int iD13;
        int iD14;
        C1916c c1916c;
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs\n            INDEXED BY chat_logs_index6\n            WHERE chat_id = ?\n              AND thread_id = ?\n              AND id >  0\n              AND deleted_at = 0\n             ORDER BY id ASC\n             LIMIT 1\n        ", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "id");
            iD3 = w5.a.d(cursorC, "type");
            iD4 = w5.a.d(cursorC, "chat_id");
            iD5 = w5.a.d(cursorC, "thread_id");
            iD6 = w5.a.d(cursorC, "scope");
            iD7 = w5.a.d(cursorC, "user_id");
            iD8 = w5.a.d(cursorC, "message");
            iD9 = w5.a.d(cursorC, "attachment");
            iD10 = w5.a.d(cursorC, "created_at");
            iD11 = w5.a.d(cursorC, "deleted_at");
            iD12 = w5.a.d(cursorC, "client_message_id");
            iD13 = w5.a.d(cursorC, "prev_id");
            iD14 = w5.a.d(cursorC, "referer");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "supplement");
            int iD16 = w5.a.d(cursorC, "v");
            if (cursorC.moveToFirst()) {
                c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
            } else {
                c1916c = null;
            }
            cursorC.close();
            vVar.k();
            return c1916c;
        } catch (Throwable th2) {
            th = th2;
            cursorC.close();
            vVar.k();
            throw th;
        }
    }

    @Override // as.AbstractC1644k
    public Object B(int i, int i2, long j, long j2, long j3, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("SELECT chat_Id, id, prev_Id, v FROM chat_logs WHERE chat_id = ? AND id >= ? AND id <= ? ORDER BY id ASC LIMIT ?, ?", 5);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        vVarE.i1(4, i);
        vVarE.i1(5, i2);
        return androidx.room.a.b(this.c, false, w5.b.a(), new F(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Long B0(long j, long j2) {
        s5.v vVarE = s5.v.e("\n            SELECT id FROM chat_logs\n            INDEXED BY chat_logs_index1\n            WHERE chat_id = ?\n              AND id > ?\n              AND ((scope & 1) OR scope IS NULL)\n              AND deleted_at = 0\n            ORDER BY id ASC\n            LIMIT 1\n        ", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        this.c.f();
        Long lValueOf = null;
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                lValueOf = Long.valueOf(cursorC.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.AbstractC1644k
    public Kw0.v<List<C1916c>> C(int i, long j, int i2) {
        s5.v vVarE = s5.v.e("SELECT * FROM chat_logs WHERE deleted_at = 0 AND type = ? AND id > ? ORDER BY id LIMIT ?", 3);
        vVarE.i1(1, i);
        vVarE.i1(2, j);
        vVarE.i1(3, i2);
        return s5.y.a(new CallableC1683z(vVarE));
    }

    @Override // as.AbstractC1644k
    public Long C0(long j, long j2, long j3) {
        s5.v vVarE = s5.v.e("\n            SELECT id FROM chat_logs\n            INDEXED BY chat_logs_index6\n            WHERE chat_id = ?\n              AND thread_id = ?\n              AND id > ?\n              AND deleted_at = 0\n            ORDER BY id ASC\n            LIMIT 1\n        ", 3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        this.c.f();
        Long lValueOf = null;
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                lValueOf = Long.valueOf(cursorC.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.AbstractC1644k
    public long C1(C1916c c1916c) throws SQLException {
        this.c.f();
        this.c.g();
        try {
            long jM = this.e.m(c1916c);
            this.c.K();
            return jM;
        } finally {
            this.c.m();
        }
    }

    @Override // as.AbstractC1644k
    public Object D(int i, long j, List<Integer> list, long j2, long j3, List<Long> list2, Continuation<? super List<C1916c>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("        SELECT * FROM chat_logs ");
        sbB.append("\n");
        sbB.append("        WHERE deleted_at = 0 AND chat_id < ");
        sbB.append("?");
        sbB.append(" AND type IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(") AND chat_id NOT IN (");
        int size2 = list2.size();
        w5.e.a(sbB, size2);
        sbB.append(") AND created_at >= ");
        sbB.append("?");
        sbB.append(" AND id > ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("        ORDER BY id ASC LIMIT ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("        ");
        int i2 = size + 4 + size2;
        s5.v vVarE = s5.v.e(sbB.toString(), i2);
        vVarE.i1(1, j);
        Iterator<Integer> it = list.iterator();
        int i3 = 2;
        while (it.hasNext()) {
            vVarE.i1(i3, it.next().intValue());
            i3++;
        }
        int i4 = size + 2;
        Iterator<Long> it2 = list2.iterator();
        int i5 = i4;
        while (it2.hasNext()) {
            vVarE.i1(i5, it2.next().longValue());
            i5++;
        }
        vVarE.i1(i4 + size2, j2);
        vVarE.i1(size + 3 + size2, j3);
        vVarE.i1(i2, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1682y(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object D0(long j, Continuation<? super C1916c> continuation) {
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs\n            INDEXED BY chat_logs_index1\n            WHERE chat_id = ?\n              AND id > 0\n              AND ((scope & 1) OR scope IS NULL)\n              AND deleted_at = 0\n             ORDER BY id ASC\n             LIMIT 1\n        ", 1);
        vVarE.i1(1, j);
        return androidx.room.a.b(this.c, false, w5.b.a(), new p0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public long D1(com.kakao.talk.db.model.chatlog.c cVar, Function1<? super Long, Unit> function1) {
        this.c.g();
        try {
            long jD1 = super.D1(cVar, function1);
            this.c.K();
            return jD1;
        } finally {
            this.c.m();
        }
    }

    @Override // as.AbstractC1644k
    public Object E(int i, long j, int i2, long j2, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM chat_logs WHERE deleted_at = 0 AND chat_id = ? AND type =? AND id > ? ORDER BY id ASC LIMIT ?", 4);
        vVarE.i1(1, j);
        vVarE.i1(2, i2);
        vVarE.i1(3, j2);
        vVarE.i1(4, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1681x(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public C1916c E0(long j) throws Throwable {
        s5.v vVar;
        C1916c c1916c;
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs\n            INDEXED BY chat_logs_index1\n            WHERE chat_id = ?\n              AND id >  0\n              AND ((scope & 1) OR scope IS NULL)\n              AND deleted_at = 0\n             ORDER BY id ASC\n             LIMIT 1\n        ", 1);
        vVarE.i1(1, j);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "_id");
            int iD2 = w5.a.d(cursorC, "id");
            int iD3 = w5.a.d(cursorC, "type");
            int iD4 = w5.a.d(cursorC, "chat_id");
            int iD5 = w5.a.d(cursorC, "thread_id");
            int iD6 = w5.a.d(cursorC, "scope");
            int iD7 = w5.a.d(cursorC, "user_id");
            int iD8 = w5.a.d(cursorC, "message");
            int iD9 = w5.a.d(cursorC, "attachment");
            int iD10 = w5.a.d(cursorC, "created_at");
            int iD11 = w5.a.d(cursorC, "deleted_at");
            int iD12 = w5.a.d(cursorC, "client_message_id");
            int iD13 = w5.a.d(cursorC, "prev_id");
            int iD14 = w5.a.d(cursorC, "referer");
            vVar = vVarE;
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                if (cursorC.moveToFirst()) {
                    c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
                } else {
                    c1916c = null;
                }
                cursorC.close();
                vVar.k();
                return c1916c;
            } catch (Throwable th) {
                th = th;
                cursorC.close();
                vVar.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            vVar = vVarE;
        }
    }

    @Override // as.AbstractC1644k
    public long E1(C1916c c1916c, Function1<? super Long, Unit> function1) {
        this.c.g();
        try {
            long jE1 = super.E1(c1916c, function1);
            this.c.K();
            return jE1;
        } finally {
            this.c.m();
        }
    }

    @Override // as.AbstractC1644k
    public Kw0.v<List<C1916c>> F(List<Integer> list, long j, int i) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT * FROM chat_logs WHERE deleted_at = 0 AND type IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(") AND id > ");
        sbB.append("?");
        sbB.append(" ORDER BY id LIMIT ");
        sbB.append("?");
        int i2 = size + 2;
        s5.v vVarE = s5.v.e(sbB.toString(), i2);
        Iterator<Integer> it = list.iterator();
        int i3 = 1;
        while (it.hasNext()) {
            vVarE.i1(i3, it.next().intValue());
            i3++;
        }
        vVarE.i1(size + 1, j);
        vVarE.i1(i2, i);
        return s5.y.a(new H(vVarE));
    }

    @Override // as.AbstractC1644k
    public Object F0(long j, long j2, Continuation<? super C1916c> continuation) {
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs\n            WHERE chat_id = ?\n              AND id = ?\n              AND ((scope & 1) OR scope IS NULL)\n              AND deleted_at = 0\n            LIMIT 1\n        ", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        return androidx.room.a.b(this.c, false, w5.b.a(), new k0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public List<C1916c> G(List<Integer> list, long j) throws Throwable {
        s5.v vVar;
        int iD;
        int iD2;
        int iD3;
        int iD4;
        int iD5;
        int iD6;
        int iD7;
        int iD8;
        int iD9;
        int iD10;
        int iD11;
        int iD12;
        int iD13;
        int iD14;
        int i;
        int i2;
        Integer numValueOf;
        int i3;
        int i4;
        String str;
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("        SELECT * FROM chat_logs");
        sbB.append("\n");
        sbB.append("        WHERE type IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("            AND chat_id < ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("            AND deleted_at = 0");
        sbB.append("\n");
        sbB.append("        ORDER BY id");
        sbB.append("\n");
        sbB.append("        ");
        int i5 = size + 1;
        s5.v vVarE = s5.v.e(sbB.toString(), i5);
        Iterator<Integer> it = list.iterator();
        int i6 = 1;
        while (it.hasNext()) {
            vVarE.i1(i6, it.next().intValue());
            i6++;
        }
        vVarE.i1(i5, j);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "id");
            iD3 = w5.a.d(cursorC, "type");
            iD4 = w5.a.d(cursorC, "chat_id");
            iD5 = w5.a.d(cursorC, "thread_id");
            iD6 = w5.a.d(cursorC, "scope");
            iD7 = w5.a.d(cursorC, "user_id");
            iD8 = w5.a.d(cursorC, "message");
            iD9 = w5.a.d(cursorC, "attachment");
            iD10 = w5.a.d(cursorC, "created_at");
            iD11 = w5.a.d(cursorC, "deleted_at");
            iD12 = w5.a.d(cursorC, "client_message_id");
            iD13 = w5.a.d(cursorC, "prev_id");
            iD14 = w5.a.d(cursorC, "referer");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "supplement");
            int iD16 = w5.a.d(cursorC, "v");
            int i7 = iD14;
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                long j2 = cursorC.getLong(iD2);
                Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                long j3 = cursorC.getLong(iD4);
                Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                int i8 = i7;
                if (cursorC.isNull(i8)) {
                    int i9 = iD;
                    i = iD15;
                    i2 = i9;
                    numValueOf = null;
                } else {
                    int i10 = iD;
                    i = iD15;
                    i2 = i10;
                    numValueOf = Integer.valueOf(cursorC.getInt(i8));
                }
                if (cursorC.isNull(i)) {
                    int i11 = i;
                    i3 = iD16;
                    i4 = i11;
                    str = null;
                } else {
                    String string3 = cursorC.getString(i);
                    int i12 = i;
                    i3 = iD16;
                    i4 = i12;
                    str = string3;
                }
                C1916c c1916c = new C1916c(lValueOf, j2, numValueOf2, j3, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i3) ? null : cursorC.getString(i3));
                int i13 = i3;
                arrayList.add(c1916c);
                iD = i2;
                iD15 = i4;
                i7 = i8;
                iD16 = i13;
            }
            cursorC.close();
            vVar.k();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorC.close();
            vVar.k();
            throw th;
        }
    }

    @Override // as.AbstractC1644k
    public Object G0(long j, long j2, long j3, Continuation<? super C1916c> continuation) {
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs\n            WHERE chat_id = ?\n              AND thread_id = ?\n              AND id = ?\n              AND deleted_at = 0\n            LIMIT 1\n        ", 3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        return androidx.room.a.b(this.c, false, w5.b.a(), new l0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public List<C1916c> H(List<Integer> list, long j, List<Long> list2) throws Throwable {
        s5.v vVar;
        int iD;
        int iD2;
        int iD3;
        int iD4;
        int iD5;
        int iD6;
        int iD7;
        int iD8;
        int iD9;
        int iD10;
        int iD11;
        int iD12;
        int iD13;
        int iD14;
        int i;
        int i2;
        Integer numValueOf;
        int i3;
        int i4;
        String str;
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("        SELECT * FROM chat_logs");
        sbB.append("\n");
        sbB.append("        WHERE type IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("            AND chat_id < ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("            AND chat_id NOT IN (");
        int size2 = list2.size();
        w5.e.a(sbB, size2);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("            AND deleted_at = 0");
        sbB.append("\n");
        sbB.append("        ORDER BY id");
        sbB.append("\n");
        sbB.append("        ");
        int i5 = size + 1;
        s5.v vVarE = s5.v.e(sbB.toString(), size2 + i5);
        Iterator<Integer> it = list.iterator();
        int i6 = 1;
        while (it.hasNext()) {
            vVarE.i1(i6, it.next().intValue());
            i6++;
        }
        vVarE.i1(i5, j);
        int i7 = size + 2;
        Iterator<Long> it2 = list2.iterator();
        while (it2.hasNext()) {
            vVarE.i1(i7, it2.next().longValue());
            i7++;
        }
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "id");
            iD3 = w5.a.d(cursorC, "type");
            iD4 = w5.a.d(cursorC, "chat_id");
            iD5 = w5.a.d(cursorC, "thread_id");
            iD6 = w5.a.d(cursorC, "scope");
            iD7 = w5.a.d(cursorC, "user_id");
            iD8 = w5.a.d(cursorC, "message");
            iD9 = w5.a.d(cursorC, "attachment");
            iD10 = w5.a.d(cursorC, "created_at");
            iD11 = w5.a.d(cursorC, "deleted_at");
            iD12 = w5.a.d(cursorC, "client_message_id");
            iD13 = w5.a.d(cursorC, "prev_id");
            iD14 = w5.a.d(cursorC, "referer");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "supplement");
            int iD16 = w5.a.d(cursorC, "v");
            int i8 = iD14;
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                long j2 = cursorC.getLong(iD2);
                Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                long j3 = cursorC.getLong(iD4);
                Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                int i9 = i8;
                if (cursorC.isNull(i9)) {
                    int i10 = iD;
                    i = iD15;
                    i2 = i10;
                    numValueOf = null;
                } else {
                    int i11 = iD;
                    i = iD15;
                    i2 = i11;
                    numValueOf = Integer.valueOf(cursorC.getInt(i9));
                }
                if (cursorC.isNull(i)) {
                    int i12 = i;
                    i3 = iD16;
                    i4 = i12;
                    str = null;
                } else {
                    String string3 = cursorC.getString(i);
                    int i13 = i;
                    i3 = iD16;
                    i4 = i13;
                    str = string3;
                }
                C1916c c1916c = new C1916c(lValueOf, j2, numValueOf2, j3, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i3) ? null : cursorC.getString(i3));
                int i14 = i3;
                arrayList.add(c1916c);
                iD = i2;
                iD15 = i4;
                i8 = i9;
                iD16 = i14;
            }
            cursorC.close();
            vVar.k();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorC.close();
            vVar.k();
            throw th;
        }
    }

    @Override // as.AbstractC1644k
    public Object H0(long j, long j2, Continuation<? super ChatLogEntityWithDeleted> continuation) {
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs\n            INDEXED BY chat_logs_index1\n            WHERE chat_id = ?\n              AND id = ?\n            LIMIT 1\n        ", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        return androidx.room.a.b(this.c, false, w5.b.a(), new m0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Kw0.v<Boolean> H1(long j) {
        s5.v vVarE = s5.v.e("SELECT EXISTS ( SELECT * from chat_logs WHERE deleted_at = 0 AND id = ? )", 1);
        vVarE.i1(1, j);
        return s5.y.a(new J(vVarE));
    }

    @Override // as.AbstractC1644k
    public Object I(long j, long j2, Continuation<? super C1916c> continuation) {
        s5.v vVarE = s5.v.e("SELECT * from chat_logs WHERE chat_id = ? AND id = ?", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        return androidx.room.a.b(this.c, false, w5.b.a(), new T(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object I0(long j, Continuation<? super C1916c> continuation) {
        s5.v vVarE = s5.v.e("\n        SELECT * FROM chat_logs \n        WHERE deleted_at = 0\n            AND chat_id = ? \n            AND type != 0 \n            AND ((scope & 1) OR scope IS NULL)\n        ORDER BY id DESC LIMIT 1\n    ", 1);
        vVarE.i1(1, j);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1677t(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public int I1(long j, List<Long> list, long j2) {
        this.c.f();
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("            UPDATE chat_logs");
        sbB.append("\n");
        sbB.append("            SET user_id = 0,");
        sbB.append("\n");
        sbB.append("                message = zeroblob(length(hex(message))/2),");
        sbB.append("\n");
        sbB.append("                attachment = zeroblob(length(hex(attachment))/2),");
        sbB.append("\n");
        sbB.append("                deleted_at = ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("            WHERE chat_id = ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("              AND id IN (");
        w5.e.a(sbB, list.size());
        sbB.append(")");
        sbB.append("\n");
        sbB.append("        ");
        z5.l lVarJ = this.c.j(sbB.toString());
        lVarJ.i1(1, j2);
        lVarJ.i1(2, j);
        Iterator<Long> it = list.iterator();
        int i = 3;
        while (it.hasNext()) {
            lVarJ.i1(i, it.next().longValue());
            i++;
        }
        this.c.g();
        try {
            int iX = lVarJ.X();
            this.c.K();
            return iX;
        } finally {
            this.c.m();
        }
    }

    @Override // as.AbstractC1644k
    public Cursor J(List<Long> list, int i, int i2) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT * FROM chat_logs WHERE chat_id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(") AND deleted_at = 0 limit ");
        sbB.append("?");
        sbB.append(" offset ");
        sbB.append("?");
        int i3 = size + 2;
        s5.v vVarE = s5.v.e(sbB.toString(), i3);
        Iterator<Long> it = list.iterator();
        int i4 = 1;
        while (it.hasNext()) {
            vVarE.i1(i4, it.next().longValue());
            i4++;
        }
        vVarE.i1(size + 1, i);
        vVarE.i1(i3, i2);
        return this.c.F(vVarE);
    }

    @Override // as.AbstractC1644k
    public Object J0(long j, long j2, int i, Continuation<? super C1916c> continuation) {
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs \n            WHERE chat_id = ?\n              AND thread_id = ?\n              AND id > 0\n              AND deleted_at = 0\n              AND type != ?\n            ORDER BY id DESC\n            LIMIT 1\n        ", 3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new t0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public int J1(long j, List<? extends com.kakao.talk.db.model.chatlog.c> list, long j2, Function1<? super Integer, Unit> function1) {
        this.c.g();
        try {
            int iJ1 = super.J1(j, list, j2, function1);
            this.c.K();
            return iJ1;
        } finally {
            this.c.m();
        }
    }

    @Override // as.AbstractC1644k
    public List<C1916c> K(int i, int i2) throws Throwable {
        s5.v vVar;
        int i3;
        int i4;
        Integer numValueOf;
        s5.v vVarE = s5.v.e("SELECT * FROM chat_logs WHERE deleted_at = 0 limit ? offset ?", 2);
        vVarE.i1(1, i);
        vVarE.i1(2, i2);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "_id");
            int iD2 = w5.a.d(cursorC, "id");
            int iD3 = w5.a.d(cursorC, "type");
            int iD4 = w5.a.d(cursorC, "chat_id");
            int iD5 = w5.a.d(cursorC, "thread_id");
            int iD6 = w5.a.d(cursorC, "scope");
            int iD7 = w5.a.d(cursorC, "user_id");
            int iD8 = w5.a.d(cursorC, "message");
            int iD9 = w5.a.d(cursorC, "attachment");
            int iD10 = w5.a.d(cursorC, "created_at");
            int iD11 = w5.a.d(cursorC, "deleted_at");
            int iD12 = w5.a.d(cursorC, "client_message_id");
            int iD13 = w5.a.d(cursorC, "prev_id");
            int iD14 = w5.a.d(cursorC, "referer");
            vVar = vVarE;
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i5 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i6 = i5;
                    if (cursorC.isNull(i6)) {
                        int i7 = iD;
                        i3 = iD15;
                        i4 = i7;
                        numValueOf = null;
                    } else {
                        int i8 = iD;
                        i3 = iD15;
                        i4 = i8;
                        numValueOf = Integer.valueOf(cursorC.getInt(i6));
                    }
                    String string3 = cursorC.isNull(i3) ? null : cursorC.getString(i3);
                    int i9 = i3;
                    int i10 = iD16;
                    iD16 = i10;
                    arrayList.add(new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, string3, cursorC.isNull(i10) ? null : cursorC.getString(i10)));
                    iD = i4;
                    iD15 = i9;
                    i5 = i6;
                }
                cursorC.close();
                vVar.k();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorC.close();
                vVar.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            vVar = vVarE;
        }
    }

    @Override // as.AbstractC1644k
    public Object K0(long j, List<Long> list, Continuation<? super Long> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT id FROM chat_logs WHERE (deleted_at = 0 OR type = 0) AND chat_id NOT IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(") AND chat_id < ");
        sbB.append("?");
        sbB.append(" ORDER BY id DESC LIMIT 1");
        int i = size + 1;
        s5.v vVarE = s5.v.e(sbB.toString(), i);
        Iterator<Long> it = list.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            vVarE.i1(i2, it.next().longValue());
            i2++;
        }
        vVarE.i1(i, j);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1675r(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public int K1(com.kakao.talk.db.model.chatlog.c cVar, long j, Function1<? super Integer, Unit> function1) {
        this.c.g();
        try {
            int iK1 = super.K1(cVar, j, function1);
            this.c.K();
            return iK1;
        } finally {
            this.c.m();
        }
    }

    @Override // as.AbstractC1644k
    public List<C1916c> L(int i, int i2, int i3) throws Throwable {
        s5.v vVar;
        int i4;
        int i5;
        Integer numValueOf;
        int i6;
        int i7;
        String str;
        s5.v vVarE = s5.v.e("\n        SELECT * FROM chat_logs\n        WHERE chat_id IN (SELECT id FROM chat_rooms)\n          AND type = ?\n          AND deleted_at = 0\n        LIMIT ? OFFSET ?\n    ", 3);
        vVarE.i1(1, i);
        vVarE.i1(2, i2);
        vVarE.i1(3, i3);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "_id");
            int iD2 = w5.a.d(cursorC, "id");
            int iD3 = w5.a.d(cursorC, "type");
            int iD4 = w5.a.d(cursorC, "chat_id");
            int iD5 = w5.a.d(cursorC, "thread_id");
            int iD6 = w5.a.d(cursorC, "scope");
            int iD7 = w5.a.d(cursorC, "user_id");
            int iD8 = w5.a.d(cursorC, "message");
            int iD9 = w5.a.d(cursorC, "attachment");
            int iD10 = w5.a.d(cursorC, "created_at");
            int iD11 = w5.a.d(cursorC, "deleted_at");
            int iD12 = w5.a.d(cursorC, "client_message_id");
            int iD13 = w5.a.d(cursorC, "prev_id");
            int iD14 = w5.a.d(cursorC, "referer");
            vVar = vVarE;
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i8 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j2 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i9 = i8;
                    if (cursorC.isNull(i9)) {
                        int i10 = iD;
                        i4 = iD15;
                        i5 = i10;
                        numValueOf = null;
                    } else {
                        int i11 = iD;
                        i4 = iD15;
                        i5 = i11;
                        numValueOf = Integer.valueOf(cursorC.getInt(i9));
                    }
                    if (cursorC.isNull(i4)) {
                        int i12 = i4;
                        i6 = iD16;
                        i7 = i12;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i4);
                        int i13 = i4;
                        i6 = iD16;
                        i7 = i13;
                        str = string3;
                    }
                    C1916c c1916c = new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i6) ? null : cursorC.getString(i6));
                    int i14 = i6;
                    arrayList.add(c1916c);
                    iD = i5;
                    iD15 = i7;
                    i8 = i9;
                    iD16 = i14;
                }
                cursorC.close();
                vVar.k();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorC.close();
                vVar.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            vVar = vVarE;
        }
    }

    @Override // as.AbstractC1644k
    public Object L0(long j, Continuation<? super Long> continuation) {
        s5.v vVarE = s5.v.e("SELECT id FROM chat_logs WHERE (deleted_at = 0 OR type = 0) AND chat_id = ? ORDER BY id DESC LIMIT 1", 1);
        vVarE.i1(1, j);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1679v(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public int L1(List<? extends com.kakao.talk.db.model.chatlog.c> list, Function3<? super Long, ? super Long, ? super com.kakao.talk.db.model.chatlog.c, C2804o0> function3) {
        this.c.g();
        try {
            int iL1 = super.L1(list, function3);
            this.c.K();
            return iL1;
        } finally {
            this.c.m();
        }
    }

    @Override // as.AbstractC1644k
    public int M(List<Long> list, long j, long j2) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT COUNT() FROM chat_logs where chat_id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(") AND id >= ");
        sbB.append("?");
        sbB.append(" AND id <= ");
        sbB.append("?");
        int i = size + 2;
        s5.v vVarE = s5.v.e(sbB.toString(), i);
        Iterator<Long> it = list.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            vVarE.i1(i2, it.next().longValue());
            i2++;
        }
        vVarE.i1(size + 1, j);
        vVarE.i1(i, j2);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            return cursorC.moveToFirst() ? cursorC.getInt(0) : 0;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.AbstractC1644k
    public Object M0(long j, long j2, Continuation<? super C1916c> continuation) {
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs \n            WHERE chat_id = ?\n              AND thread_id = ?\n              AND id > 0\n              AND deleted_at = 0\n            ORDER BY id DESC\n            LIMIT 1\n        ", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        return androidx.room.a.b(this.c, false, w5.b.a(), new r0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public int M1(long j, long j2, Integer num, Long l, String str, String str2, Long l2, Long l3, Long l4, Long l5, Integer num2, String str3, String str4) {
        this.c.f();
        z5.l lVarB = this.f.b();
        if (num == null) {
            lVarB.N1(1);
        } else {
            lVarB.i1(1, num.intValue());
        }
        if (l == null) {
            lVarB.N1(2);
        } else {
            lVarB.i1(2, l.longValue());
        }
        if (str == null) {
            lVarB.N1(3);
        } else {
            lVarB.S0(3, str);
        }
        if (str2 == null) {
            lVarB.N1(4);
        } else {
            lVarB.S0(4, str2);
        }
        if (l2 == null) {
            lVarB.N1(5);
        } else {
            lVarB.i1(5, l2.longValue());
        }
        if (l3 == null) {
            lVarB.N1(6);
        } else {
            lVarB.i1(6, l3.longValue());
        }
        if (l4 == null) {
            lVarB.N1(7);
        } else {
            lVarB.i1(7, l4.longValue());
        }
        if (l5 == null) {
            lVarB.N1(8);
        } else {
            lVarB.i1(8, l5.longValue());
        }
        if (num2 == null) {
            lVarB.N1(9);
        } else {
            lVarB.i1(9, num2.intValue());
        }
        if (str3 == null) {
            lVarB.N1(10);
        } else {
            lVarB.S0(10, str3);
        }
        if (str4 == null) {
            lVarB.N1(11);
        } else {
            lVarB.S0(11, str4);
        }
        lVarB.i1(12, j);
        lVarB.i1(13, j2);
        try {
            this.c.g();
            try {
                int iX = lVarB.X();
                this.c.K();
                this.c.m();
                this.f.h(lVarB);
                return iX;
            } catch (Throwable th) {
                this.c.m();
                throw th;
            }
        } catch (Throwable th2) {
            this.f.h(lVarB);
            throw th2;
        }
    }

    @Override // as.AbstractC1644k
    public int N(List<Long> list) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT COUNT(*) FROM chat_logs WHERE chat_id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(") AND deleted_at = 0");
        s5.v vVarE = s5.v.e(sbB.toString(), size);
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            return cursorC.moveToFirst() ? cursorC.getInt(0) : 0;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.AbstractC1644k
    public C1916c N0(long j, long j2) throws Throwable {
        s5.v vVar;
        int iD;
        int iD2;
        int iD3;
        int iD4;
        int iD5;
        int iD6;
        int iD7;
        int iD8;
        int iD9;
        int iD10;
        int iD11;
        int iD12;
        int iD13;
        int iD14;
        C1916c c1916c;
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs \n            WHERE chat_id = ?\n              AND thread_id = ?\n              AND id > 0\n              AND deleted_at = 0\n            ORDER BY id DESC\n            LIMIT 1\n        ", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "id");
            iD3 = w5.a.d(cursorC, "type");
            iD4 = w5.a.d(cursorC, "chat_id");
            iD5 = w5.a.d(cursorC, "thread_id");
            iD6 = w5.a.d(cursorC, "scope");
            iD7 = w5.a.d(cursorC, "user_id");
            iD8 = w5.a.d(cursorC, "message");
            iD9 = w5.a.d(cursorC, "attachment");
            iD10 = w5.a.d(cursorC, "created_at");
            iD11 = w5.a.d(cursorC, "deleted_at");
            iD12 = w5.a.d(cursorC, "client_message_id");
            iD13 = w5.a.d(cursorC, "prev_id");
            iD14 = w5.a.d(cursorC, "referer");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "supplement");
            int iD16 = w5.a.d(cursorC, "v");
            if (cursorC.moveToFirst()) {
                c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
            } else {
                c1916c = null;
            }
            cursorC.close();
            vVar.k();
            return c1916c;
        } catch (Throwable th2) {
            th = th2;
            cursorC.close();
            vVar.k();
            throw th;
        }
    }

    @Override // as.AbstractC1644k
    public int N1(long j, long j2, String str, String str2, String str3, String str4) {
        this.c.f();
        z5.l lVarB = this.h.b();
        if (str3 == null) {
            lVarB.N1(1);
        } else {
            lVarB.S0(1, str3);
        }
        if (str == null) {
            lVarB.N1(2);
        } else {
            lVarB.S0(2, str);
        }
        if (str2 == null) {
            lVarB.N1(3);
        } else {
            lVarB.S0(3, str2);
        }
        if (str4 == null) {
            lVarB.N1(4);
        } else {
            lVarB.S0(4, str4);
        }
        lVarB.i1(5, j);
        lVarB.i1(6, j2);
        try {
            this.c.g();
            try {
                int iX = lVarB.X();
                this.c.K();
                return iX;
            } finally {
                this.c.m();
            }
        } finally {
            this.h.h(lVarB);
        }
    }

    @Override // as.AbstractC1644k
    public Object O(long j, long j2, long j3, Continuation<? super Integer> continuation) {
        s5.v vVarE = s5.v.e("SELECT COUNT() FROM chat_logs WHERE (deleted_at = 0 OR type = 0) AND chat_id = ? AND id > ? AND id <= ?", 3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        return androidx.room.a.b(this.c, false, w5.b.a(), new M(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object O0(long j, int i, Continuation<? super C1916c> continuation) {
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs \n            WHERE chat_id = ?\n              AND id > 0\n              AND ((scope & 1) OR scope IS NULL)\n              AND deleted_at = 0\n              AND type != ?\n            ORDER BY id DESC\n            LIMIT 1\n        ", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new s0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object O1(long j, long j2, String str, Continuation<? super Integer> continuation) {
        return androidx.room.a.c(this.c, true, new CallableC1657e(str, j, j2), continuation);
    }

    @Override // as.AbstractC1644k
    public Object P(long j, Continuation<? super Integer> continuation) {
        s5.v vVarE = s5.v.e("SELECT COUNT() FROM chat_logs where chat_id = ?", 1);
        vVarE.i1(1, j);
        return androidx.room.a.b(this.c, false, w5.b.a(), new N(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public C1916c P0(long j, int i) throws Throwable {
        s5.v vVar;
        int iD;
        int iD2;
        int iD3;
        int iD4;
        int iD5;
        int iD6;
        int iD7;
        int iD8;
        int iD9;
        int iD10;
        int iD11;
        int iD12;
        int iD13;
        int iD14;
        C1916c c1916c;
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs \n            WHERE chat_id = ?\n              AND id > 0\n              AND ((scope & 1) OR scope IS NULL)\n              AND deleted_at = 0\n              AND type != ?\n            ORDER BY id DESC\n            LIMIT 1\n        ", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, i);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "id");
            iD3 = w5.a.d(cursorC, "type");
            iD4 = w5.a.d(cursorC, "chat_id");
            iD5 = w5.a.d(cursorC, "thread_id");
            iD6 = w5.a.d(cursorC, "scope");
            iD7 = w5.a.d(cursorC, "user_id");
            iD8 = w5.a.d(cursorC, "message");
            iD9 = w5.a.d(cursorC, "attachment");
            iD10 = w5.a.d(cursorC, "created_at");
            iD11 = w5.a.d(cursorC, "deleted_at");
            iD12 = w5.a.d(cursorC, "client_message_id");
            iD13 = w5.a.d(cursorC, "prev_id");
            iD14 = w5.a.d(cursorC, "referer");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "supplement");
            int iD16 = w5.a.d(cursorC, "v");
            if (cursorC.moveToFirst()) {
                c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
            } else {
                c1916c = null;
            }
            cursorC.close();
            vVar.k();
            return c1916c;
        } catch (Throwable th2) {
            th = th2;
            cursorC.close();
            vVar.k();
            throw th;
        }
    }

    @Override // as.AbstractC1644k
    public int P1(long j, long j2, String str) {
        this.c.f();
        z5.l lVarB = this.g.b();
        lVarB.S0(1, str);
        lVarB.i1(2, j);
        lVarB.i1(3, j2);
        try {
            this.c.g();
            try {
                int iX = lVarB.X();
                this.c.K();
                return iX;
            } finally {
                this.c.m();
            }
        } finally {
            this.g.h(lVarB);
        }
    }

    @Override // as.AbstractC1644k
    public Object Q(List<Long> list, long j, long j2, Continuation<? super Integer> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT COUNT() FROM chat_logs where chat_id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(") AND id >= ");
        sbB.append("?");
        sbB.append(" AND id <= ");
        sbB.append("?");
        int i = size + 2;
        s5.v vVarE = s5.v.e(sbB.toString(), i);
        Iterator<Long> it = list.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            vVarE.i1(i2, it.next().longValue());
            i2++;
        }
        vVarE.i1(size + 1, j);
        vVarE.i1(i, j2);
        return androidx.room.a.b(this.c, false, w5.b.a(), new O(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public C1916c Q0(long j, long j2, int i) throws Throwable {
        s5.v vVar;
        int iD;
        int iD2;
        int iD3;
        int iD4;
        int iD5;
        int iD6;
        int iD7;
        int iD8;
        int iD9;
        int iD10;
        int iD11;
        int iD12;
        int iD13;
        int iD14;
        C1916c c1916c;
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs \n            WHERE chat_id = ?\n              AND thread_id = ?\n              AND id > 0\n              AND deleted_at = 0\n              AND type != ?\n            ORDER BY id DESC\n            LIMIT 1\n        ", 3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, i);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "id");
            iD3 = w5.a.d(cursorC, "type");
            iD4 = w5.a.d(cursorC, "chat_id");
            iD5 = w5.a.d(cursorC, "thread_id");
            iD6 = w5.a.d(cursorC, "scope");
            iD7 = w5.a.d(cursorC, "user_id");
            iD8 = w5.a.d(cursorC, "message");
            iD9 = w5.a.d(cursorC, "attachment");
            iD10 = w5.a.d(cursorC, "created_at");
            iD11 = w5.a.d(cursorC, "deleted_at");
            iD12 = w5.a.d(cursorC, "client_message_id");
            iD13 = w5.a.d(cursorC, "prev_id");
            iD14 = w5.a.d(cursorC, "referer");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "supplement");
            int iD16 = w5.a.d(cursorC, "v");
            if (cursorC.moveToFirst()) {
                c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
            } else {
                c1916c = null;
            }
            cursorC.close();
            vVar.k();
            return c1916c;
        } catch (Throwable th2) {
            th = th2;
            cursorC.close();
            vVar.k();
            throw th;
        }
    }

    @Override // as.AbstractC1644k
    public int Q1(com.kakao.talk.db.model.chatlog.c cVar, Function1<? super Integer, Unit> function1) {
        this.c.g();
        try {
            int iQ1 = super.Q1(cVar, function1);
            this.c.K();
            return iQ1;
        } finally {
            this.c.m();
        }
    }

    @Override // as.AbstractC1644k
    public Object R(long j, Continuation<? super Integer> continuation) {
        s5.v vVarE = s5.v.e("SELECT COUNT() FROM chat_logs WHERE (deleted_at = 0 OR type = 0) AND chat_id < ?", 1);
        vVarE.i1(1, j);
        return androidx.room.a.b(this.c, false, w5.b.a(), new P(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object R0(long j, Continuation<? super Long> continuation) {
        s5.v vVarE = s5.v.e("SELECT id FROM chat_logs WHERE deleted_at = 0 AND chat_id = ? AND type != 0 ORDER BY id DESC LIMIT 1", 1);
        vVarE.i1(1, j);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1676s(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object S(int i, long j, long j2, long j3, Continuation<? super List<Long>> continuation) {
        s5.v vVarE = s5.v.e("SELECT id FROM chat_logs WHERE (deleted_at = 0 OR type = 0) AND chat_id < ? AND id > ? AND id <= ? ORDER BY id ASC LIMIT ?", 4);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        vVarE.i1(4, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1674q(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object S0(long j, Continuation<? super C1916c> continuation) {
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs \n            WHERE chat_id = ?\n              AND id > 0\n              AND ((scope & 1) OR scope IS NULL)\n              AND deleted_at = 0\n            ORDER BY id DESC\n            LIMIT 1\n        ", 1);
        vVarE.i1(1, j);
        return androidx.room.a.b(this.c, false, w5.b.a(), new q0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public C1916c T(long j, long j2, long j3) throws Throwable {
        s5.v vVar;
        int iD;
        int iD2;
        int iD3;
        int iD4;
        int iD5;
        int iD6;
        int iD7;
        int iD8;
        int iD9;
        int iD10;
        int iD11;
        int iD12;
        int iD13;
        int iD14;
        C1916c c1916c;
        s5.v vVarE = s5.v.e("\n        SELECT * FROM chat_logs\n        WHERE chat_id = ?\n            AND id = ?\n            AND chat_id < ?\n            AND deleted_at = 0\n        LIMIT 1\n        ", 3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "id");
            iD3 = w5.a.d(cursorC, "type");
            iD4 = w5.a.d(cursorC, "chat_id");
            iD5 = w5.a.d(cursorC, "thread_id");
            iD6 = w5.a.d(cursorC, "scope");
            iD7 = w5.a.d(cursorC, "user_id");
            iD8 = w5.a.d(cursorC, "message");
            iD9 = w5.a.d(cursorC, "attachment");
            iD10 = w5.a.d(cursorC, "created_at");
            iD11 = w5.a.d(cursorC, "deleted_at");
            iD12 = w5.a.d(cursorC, "client_message_id");
            iD13 = w5.a.d(cursorC, "prev_id");
            iD14 = w5.a.d(cursorC, "referer");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "supplement");
            int iD16 = w5.a.d(cursorC, "v");
            if (cursorC.moveToFirst()) {
                c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
            } else {
                c1916c = null;
            }
            cursorC.close();
            vVar.k();
            return c1916c;
        } catch (Throwable th2) {
            th = th2;
            cursorC.close();
            vVar.k();
            throw th;
        }
    }

    @Override // as.AbstractC1644k
    public C1916c T0(long j) throws Throwable {
        s5.v vVar;
        C1916c c1916c;
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs \n            WHERE chat_id = ?\n              AND id > 0\n              AND ((scope & 1) OR scope IS NULL)\n              AND deleted_at = 0\n            ORDER BY id DESC\n            LIMIT 1\n        ", 1);
        vVarE.i1(1, j);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "_id");
            int iD2 = w5.a.d(cursorC, "id");
            int iD3 = w5.a.d(cursorC, "type");
            int iD4 = w5.a.d(cursorC, "chat_id");
            int iD5 = w5.a.d(cursorC, "thread_id");
            int iD6 = w5.a.d(cursorC, "scope");
            int iD7 = w5.a.d(cursorC, "user_id");
            int iD8 = w5.a.d(cursorC, "message");
            int iD9 = w5.a.d(cursorC, "attachment");
            int iD10 = w5.a.d(cursorC, "created_at");
            int iD11 = w5.a.d(cursorC, "deleted_at");
            int iD12 = w5.a.d(cursorC, "client_message_id");
            int iD13 = w5.a.d(cursorC, "prev_id");
            int iD14 = w5.a.d(cursorC, "referer");
            vVar = vVarE;
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                if (cursorC.moveToFirst()) {
                    c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
                } else {
                    c1916c = null;
                }
                cursorC.close();
                vVar.k();
                return c1916c;
            } catch (Throwable th) {
                th = th;
                cursorC.close();
                vVar.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            vVar = vVarE;
        }
    }

    @Override // as.AbstractC1644k
    public List<C1916c> U0(long j, List<Long> list) throws Throwable {
        s5.v vVar;
        int iD;
        int iD2;
        int iD3;
        int iD4;
        int iD5;
        int iD6;
        int iD7;
        int iD8;
        int iD9;
        int iD10;
        int iD11;
        int iD12;
        int iD13;
        int iD14;
        int i;
        int i2;
        Integer numValueOf;
        int i3;
        int i4;
        String str;
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("            SELECT * FROM chat_logs");
        sbB.append("\n");
        sbB.append("            INDEXED BY chat_logs_index1");
        sbB.append("\n");
        sbB.append("            WHERE chat_id = ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("              AND id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("              AND deleted_at = 0");
        sbB.append("\n");
        sbB.append("        ");
        s5.v vVarE = s5.v.e(sbB.toString(), size + 1);
        vVarE.i1(1, j);
        Iterator<Long> it = list.iterator();
        int i5 = 2;
        while (it.hasNext()) {
            vVarE.i1(i5, it.next().longValue());
            i5++;
        }
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "id");
            iD3 = w5.a.d(cursorC, "type");
            iD4 = w5.a.d(cursorC, "chat_id");
            iD5 = w5.a.d(cursorC, "thread_id");
            iD6 = w5.a.d(cursorC, "scope");
            iD7 = w5.a.d(cursorC, "user_id");
            iD8 = w5.a.d(cursorC, "message");
            iD9 = w5.a.d(cursorC, "attachment");
            iD10 = w5.a.d(cursorC, "created_at");
            iD11 = w5.a.d(cursorC, "deleted_at");
            iD12 = w5.a.d(cursorC, "client_message_id");
            iD13 = w5.a.d(cursorC, "prev_id");
            iD14 = w5.a.d(cursorC, "referer");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "supplement");
            int iD16 = w5.a.d(cursorC, "v");
            int i6 = iD14;
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                long j2 = cursorC.getLong(iD2);
                Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                long j3 = cursorC.getLong(iD4);
                Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                int i7 = i6;
                if (cursorC.isNull(i7)) {
                    int i8 = iD;
                    i = iD15;
                    i2 = i8;
                    numValueOf = null;
                } else {
                    int i9 = iD;
                    i = iD15;
                    i2 = i9;
                    numValueOf = Integer.valueOf(cursorC.getInt(i7));
                }
                if (cursorC.isNull(i)) {
                    int i10 = i;
                    i3 = iD16;
                    i4 = i10;
                    str = null;
                } else {
                    String string3 = cursorC.getString(i);
                    int i11 = i;
                    i3 = iD16;
                    i4 = i11;
                    str = string3;
                }
                C1916c c1916c = new C1916c(lValueOf, j2, numValueOf2, j3, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i3) ? null : cursorC.getString(i3));
                int i12 = i3;
                arrayList.add(c1916c);
                iD = i2;
                iD15 = i4;
                i6 = i7;
                iD16 = i12;
            }
            cursorC.close();
            vVar.k();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorC.close();
            vVar.k();
            throw th;
        }
    }

    @Override // as.AbstractC1644k
    public Object V(long j, long j2, Continuation<? super Long> continuation) {
        s5.v vVarE = s5.v.e("\n        SELECT user_id FROM chat_logs\n            WHERE chat_id = ?\n              AND id = ?\n              AND deleted_at = 0\n    ", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        return androidx.room.a.b(this.c, false, w5.b.a(), new I0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object V0(long j, Continuation<? super DrawerSQLiteErrorLoggingInfo> continuation) {
        s5.v vVarE = s5.v.e("SELECT chat_id AS chatId, created_at AS createdAt FROM chat_logs WHERE id = ?", 1);
        vVarE.i1(1, j);
        return androidx.room.a.b(this.c, false, w5.b.a(), new S(vVarE), continuation);
    }

    public final C1916c V1(Cursor cursor) {
        Integer numValueOf;
        int i;
        int iC = w5.a.c(cursor, "_id");
        int iC2 = w5.a.c(cursor, "id");
        int iC3 = w5.a.c(cursor, "type");
        int iC4 = w5.a.c(cursor, "chat_id");
        int iC5 = w5.a.c(cursor, "thread_id");
        int iC6 = w5.a.c(cursor, "scope");
        int iC7 = w5.a.c(cursor, "user_id");
        int iC8 = w5.a.c(cursor, "message");
        int iC9 = w5.a.c(cursor, "attachment");
        int iC10 = w5.a.c(cursor, "created_at");
        int iC11 = w5.a.c(cursor, "deleted_at");
        int iC12 = w5.a.c(cursor, "client_message_id");
        int iC13 = w5.a.c(cursor, "prev_id");
        int iC14 = w5.a.c(cursor, "referer");
        int iC15 = w5.a.c(cursor, "supplement");
        int iC16 = w5.a.c(cursor, "v");
        String string = null;
        Long lValueOf = (iC == -1 || cursor.isNull(iC)) ? null : Long.valueOf(cursor.getLong(iC));
        long j = iC2 == -1 ? 0L : cursor.getLong(iC2);
        Integer numValueOf2 = (iC3 == -1 || cursor.isNull(iC3)) ? null : Integer.valueOf(cursor.getInt(iC3));
        long j2 = iC4 != -1 ? cursor.getLong(iC4) : 0L;
        Long lValueOf2 = (iC5 == -1 || cursor.isNull(iC5)) ? null : Long.valueOf(cursor.getLong(iC5));
        Integer numValueOf3 = (iC6 == -1 || cursor.isNull(iC6)) ? null : Integer.valueOf(cursor.getInt(iC6));
        Long lValueOf3 = (iC7 == -1 || cursor.isNull(iC7)) ? null : Long.valueOf(cursor.getLong(iC7));
        String string2 = (iC8 == -1 || cursor.isNull(iC8)) ? null : cursor.getString(iC8);
        String string3 = (iC9 == -1 || cursor.isNull(iC9)) ? null : cursor.getString(iC9);
        Long lValueOf4 = (iC10 == -1 || cursor.isNull(iC10)) ? null : Long.valueOf(cursor.getLong(iC10));
        Long lValueOf5 = (iC11 == -1 || cursor.isNull(iC11)) ? null : Long.valueOf(cursor.getLong(iC11));
        Long lValueOf6 = (iC12 == -1 || cursor.isNull(iC12)) ? null : Long.valueOf(cursor.getLong(iC12));
        Long lValueOf7 = (iC13 == -1 || cursor.isNull(iC13)) ? null : Long.valueOf(cursor.getLong(iC13));
        if (iC14 == -1 || cursor.isNull(iC14)) {
            i = iC15;
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(cursor.getInt(iC14));
            i = iC15;
        }
        String string4 = (i == -1 || cursor.isNull(i)) ? null : cursor.getString(i);
        if (iC16 != -1 && !cursor.isNull(iC16)) {
            string = cursor.getString(iC16);
        }
        return new C1916c(lValueOf, j, numValueOf2, j2, lValueOf2, numValueOf3, lValueOf3, string2, string3, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, string4, string);
    }

    @Override // as.AbstractC1644k
    public Object W(int i, long j, long j2, long j3, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("\n        SELECT * FROM chat_logs \n        WHERE (deleted_at = 0 OR type = 0) \n        AND chat_id < ? \n        AND id > ? AND id <= ? \n        ORDER BY id ASC \n        LIMIT ?\n        ", 4);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        vVarE.i1(4, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1667j(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object W0(Continuation<? super Long> continuation) {
        s5.v vVarE = s5.v.e("\n        SELECT MAX(\n            COALESCE(LENGTH(message), 0) + \n            COALESCE(LENGTH(attachment), 0) + \n            COALESCE(LENGTH(v), 0)\n        ) as max_size\n        FROM chat_logs \n        WHERE deleted_at = 0\n    ", 0);
        return androidx.room.a.b(this.c, false, w5.b.a(), new V(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object X(int i, long j, List<Integer> list, long j2, List<Long> list2, Continuation<? super List<C1916c>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("        SELECT * FROM chat_logs ");
        sbB.append("\n");
        sbB.append("        WHERE deleted_at = 0 ");
        sbB.append("\n");
        sbB.append("        AND chat_id < ");
        sbB.append("?");
        sbB.append(" ");
        sbB.append("\n");
        sbB.append("        AND type IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(") ");
        sbB.append("\n");
        sbB.append("        AND id < ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("        AND chat_id NOT IN (");
        int size2 = list2.size();
        w5.e.a(sbB, size2);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("        ORDER BY id DESC ");
        sbB.append("\n");
        sbB.append("        LIMIT ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("    ");
        int i2 = size + 3;
        int i3 = size2 + i2;
        s5.v vVarE = s5.v.e(sbB.toString(), i3);
        vVarE.i1(1, j);
        Iterator<Integer> it = list.iterator();
        int i4 = 2;
        while (it.hasNext()) {
            vVarE.i1(i4, it.next().intValue());
            i4++;
        }
        vVarE.i1(size + 2, j2);
        Iterator<Long> it2 = list2.iterator();
        while (it2.hasNext()) {
            vVarE.i1(i2, it2.next().longValue());
            i2++;
        }
        vVarE.i1(i3, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1669k(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object X0(long j, long j2, Continuation<? super C1916c> continuation) {
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs\n            INDEXED BY chat_logs_index1\n            WHERE chat_id = ?\n              AND id > ?\n              AND deleted_at = 0\n            ORDER BY id ASC\n            LIMIT 1\n        ", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1668j0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object Y(int i, long j, List<Integer> list, List<Long> list2, Continuation<? super List<C1916c>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("        SELECT * FROM chat_logs ");
        sbB.append("\n");
        sbB.append("        WHERE deleted_at = 0 ");
        sbB.append("\n");
        sbB.append("        AND chat_id < ");
        sbB.append("?");
        sbB.append(" ");
        sbB.append("\n");
        sbB.append("        AND type IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("        AND chat_id NOT IN (");
        int size2 = list2.size();
        w5.e.a(sbB, size2);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("        ORDER BY id DESC");
        sbB.append("\n");
        sbB.append("        LIMIT ");
        sbB.append("?");
        sbB.append("\n");
        int i2 = 2;
        int i3 = size + 2;
        int i4 = size2 + i3;
        s5.v vVarE = s5.v.e(sbB.toString(), i4);
        vVarE.i1(1, j);
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            vVarE.i1(i2, it.next().intValue());
            i2++;
        }
        Iterator<Long> it2 = list2.iterator();
        while (it2.hasNext()) {
            vVarE.i1(i3, it2.next().longValue());
            i3++;
        }
        vVarE.i1(i4, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC0211m(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object Y0(long j, long j2, long j3, int i, Continuation<? super MaxChatLogIdAndCount> continuation) {
        s5.v vVarE = s5.v.e("\n            SELECT COALESCE(MAX(id), 0) AS mx, COUNT(id) AS cnt\n            FROM (\n              SELECT id FROM chat_logs\n              INDEXED BY chat_logs_index1\n              WHERE chat_id = ?\n                AND id > ?\n                AND id <= ?\n              ORDER BY id\n              LIMIT ?\n            )\n        ", 4);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        vVarE.i1(4, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new u0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object Z(List<Long> list, List<Long> list2, Continuation<? super List<C1916c>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("            SELECT * FROM chat_logs");
        sbB.append("\n");
        sbB.append("            INDEXED BY chat_logs_index1");
        sbB.append("\n");
        sbB.append("            WHERE chat_id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("              AND id IN (");
        int size2 = list2.size();
        w5.e.a(sbB, size2);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("              AND deleted_at = 0");
        sbB.append("\n");
        sbB.append("            ORDER BY id DESC");
        sbB.append("\n");
        sbB.append("        ");
        s5.v vVarE = s5.v.e(sbB.toString(), size2 + size);
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        int i2 = size + 1;
        Iterator<Long> it2 = list2.iterator();
        while (it2.hasNext()) {
            vVarE.i1(i2, it2.next().longValue());
            i2++;
        }
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1671n(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object Z0(long j, long j2, Continuation<? super C1916c> continuation) {
        s5.v vVarE = s5.v.e("SELECT * from chat_logs WHERE (deleted_at = 0 OR type = 0) AND chat_id = ? AND id = ?", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        return androidx.room.a.b(this.c, false, w5.b.a(), new U(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object a0(long j, long j2, int i, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM chat_logs WHERE deleted_at = 0 AND type > 0 AND chat_id = ? AND id > ? ORDER BY id ASC LIMIT ?", 3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new L(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Long a1(long j, int i) {
        s5.v vVarE = s5.v.e("\n            SELECT id FROM chat_logs\n            INDEXED BY chat_logs_index1\n            WHERE chat_id = ?\n              AND type > 0\n              AND ((scope & 1) OR scope IS NULL)\n              AND deleted_at = 0\n            ORDER BY id DESC\n            LIMIT 1\n            OFFSET ?\n        ", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, i);
        this.c.f();
        Long lValueOf = null;
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                lValueOf = Long.valueOf(cursorC.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.AbstractC1644k
    public Object b0(List<Long> list, Continuation<? super List<C1916c>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT * from chat_logs WHERE deleted_at = 0 AND id IN (");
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
        return androidx.room.a.b(this.c, false, w5.b.a(), new C0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public List<C1916c> b1(long j, long j2, int i) throws Throwable {
        s5.v vVar;
        int i2;
        int i3;
        Integer numValueOf;
        int i4;
        int i5;
        String str;
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs\n            WHERE chat_id = ?\n              AND thread_id = ?\n              AND deleted_at = 0\n            ORDER BY id ASC\n            LIMIT ?            \n        ", 3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, i);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "_id");
            int iD2 = w5.a.d(cursorC, "id");
            int iD3 = w5.a.d(cursorC, "type");
            int iD4 = w5.a.d(cursorC, "chat_id");
            int iD5 = w5.a.d(cursorC, "thread_id");
            int iD6 = w5.a.d(cursorC, "scope");
            int iD7 = w5.a.d(cursorC, "user_id");
            int iD8 = w5.a.d(cursorC, "message");
            int iD9 = w5.a.d(cursorC, "attachment");
            int iD10 = w5.a.d(cursorC, "created_at");
            int iD11 = w5.a.d(cursorC, "deleted_at");
            int iD12 = w5.a.d(cursorC, "client_message_id");
            int iD13 = w5.a.d(cursorC, "prev_id");
            int iD14 = w5.a.d(cursorC, "referer");
            vVar = vVarE;
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i6 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j3 = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j4 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i7 = i6;
                    if (cursorC.isNull(i7)) {
                        int i8 = iD;
                        i2 = iD15;
                        i3 = i8;
                        numValueOf = null;
                    } else {
                        int i9 = iD;
                        i2 = iD15;
                        i3 = i9;
                        numValueOf = Integer.valueOf(cursorC.getInt(i7));
                    }
                    if (cursorC.isNull(i2)) {
                        int i10 = i2;
                        i4 = iD16;
                        i5 = i10;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i2);
                        int i11 = i2;
                        i4 = iD16;
                        i5 = i11;
                        str = string3;
                    }
                    C1916c c1916c = new C1916c(lValueOf, j3, numValueOf2, j4, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i4) ? null : cursorC.getString(i4));
                    int i12 = i4;
                    arrayList.add(c1916c);
                    iD = i3;
                    iD15 = i5;
                    i6 = i7;
                    iD16 = i12;
                }
                cursorC.close();
                vVar.k();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorC.close();
                vVar.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            vVar = vVarE;
        }
    }

    @Override // as.AbstractC1644k
    public Object c0(long j, long j2, long j3, List<Integer> list, int i, Continuation<? super List<C1916c>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("        SELECT * FROM chat_logs ");
        sbB.append("\n");
        sbB.append("        WHERE chat_id = ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("        AND id > ");
        sbB.append("?");
        sbB.append(" AND id <= ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("        AND type NOT IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("        AND deleted_at = 0");
        sbB.append("\n");
        sbB.append("        ORDER BY created_at ASC ");
        sbB.append("\n");
        sbB.append("        LIMIT ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("        ");
        int i2 = 4;
        int i3 = size + 4;
        s5.v vVarE = s5.v.e(sbB.toString(), i3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            vVarE.i1(i2, it.next().intValue());
            i2++;
        }
        vVarE.i1(i3, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new w0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object c1(long j, long j2, int i, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("\n        SELECT * FROM (\n            SELECT * FROM chat_logs \n            WHERE chat_id = ? \n              AND id >= ?\n              AND ((scope & 1) OR scope IS NULL)\n              AND deleted_at = 0\n            ORDER BY id ASC \n            LIMIT ?\n        )\n        UNION ALL\n        SELECT * FROM (\n            SELECT * FROM chat_logs \n            WHERE chat_id = ? \n              AND id < ? \n              AND ((scope & 1) OR scope IS NULL)               \n              AND deleted_at = 0\n            ORDER BY id DESC \n            LIMIT ?\n        )\n        ORDER BY id DESC\n    ", 6);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        long j3 = i;
        vVarE.i1(3, j3);
        vVarE.i1(4, j);
        vVarE.i1(5, j2);
        vVarE.i1(6, j3);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1658e0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object d0(int i, long j, long j2, long j3, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM chat_logs\n            WHERE (deleted_at = 0 OR type = 0)\n            AND chat_id = ?\n            AND id > ?\n            AND id <= ?\n            ORDER BY id\n            ASC LIMIT ? ", 4);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        vVarE.i1(4, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1672o(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public List<C1916c> d1(long j, long j2, int i, int i2) throws Throwable {
        s5.v vVar;
        int iD;
        int iD2;
        int iD3;
        int iD4;
        int iD5;
        int iD6;
        int iD7;
        int iD8;
        int iD9;
        int iD10;
        int iD11;
        int iD12;
        int iD13;
        int iD14;
        int i3;
        int i4;
        Integer numValueOf;
        int i5;
        int i6;
        String str;
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs\n            INDEXED BY chat_logs_index1\n            WHERE chat_id = ?\n              AND id < ?\n              AND deleted_at = 0\n              AND type = ?\n            ORDER BY created_at DESC\n            LIMIT ?\n        ", 4);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, i);
        vVarE.i1(4, i2);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "id");
            iD3 = w5.a.d(cursorC, "type");
            iD4 = w5.a.d(cursorC, "chat_id");
            iD5 = w5.a.d(cursorC, "thread_id");
            iD6 = w5.a.d(cursorC, "scope");
            iD7 = w5.a.d(cursorC, "user_id");
            iD8 = w5.a.d(cursorC, "message");
            iD9 = w5.a.d(cursorC, "attachment");
            iD10 = w5.a.d(cursorC, "created_at");
            iD11 = w5.a.d(cursorC, "deleted_at");
            iD12 = w5.a.d(cursorC, "client_message_id");
            iD13 = w5.a.d(cursorC, "prev_id");
            iD14 = w5.a.d(cursorC, "referer");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "supplement");
            int iD16 = w5.a.d(cursorC, "v");
            int i7 = iD14;
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                long j3 = cursorC.getLong(iD2);
                Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                long j4 = cursorC.getLong(iD4);
                Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                int i8 = i7;
                if (cursorC.isNull(i8)) {
                    int i9 = iD;
                    i3 = iD15;
                    i4 = i9;
                    numValueOf = null;
                } else {
                    int i10 = iD;
                    i3 = iD15;
                    i4 = i10;
                    numValueOf = Integer.valueOf(cursorC.getInt(i8));
                }
                if (cursorC.isNull(i3)) {
                    int i11 = i3;
                    i5 = iD16;
                    i6 = i11;
                    str = null;
                } else {
                    String string3 = cursorC.getString(i3);
                    int i12 = i3;
                    i5 = iD16;
                    i6 = i12;
                    str = string3;
                }
                C1916c c1916c = new C1916c(lValueOf, j3, numValueOf2, j4, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i5) ? null : cursorC.getString(i5));
                int i13 = i5;
                arrayList.add(c1916c);
                iD = i4;
                iD15 = i6;
                i7 = i8;
                iD16 = i13;
            }
            cursorC.close();
            vVar.k();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorC.close();
            vVar.k();
            throw th;
        }
    }

    @Override // as.AbstractC1644k
    public Object e0(int i, long j, long j2, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * FROM chat_logs WHERE (deleted_at = 0 OR type = 0) AND chat_id = ? AND id < ? ORDER BY id DESC LIMIT ?", 3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1673p(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public List<C1916c> e1(long j, long j2, int i, int i2, int i3) throws Throwable {
        s5.v vVar;
        int i4;
        int i5;
        Integer numValueOf;
        int i6;
        int i7;
        String str;
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs\n            INDEXED BY chat_logs_index1\n            WHERE chat_id = ?\n              AND id <= ?\n              AND deleted_at = 0\n              AND type = ?\n              AND created_at > ?\n            ORDER BY id DESC\n            LIMIT ?\n        ", 5);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, i);
        vVarE.i1(4, i2);
        vVarE.i1(5, i3);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            int iD = w5.a.d(cursorC, "_id");
            int iD2 = w5.a.d(cursorC, "id");
            int iD3 = w5.a.d(cursorC, "type");
            int iD4 = w5.a.d(cursorC, "chat_id");
            int iD5 = w5.a.d(cursorC, "thread_id");
            int iD6 = w5.a.d(cursorC, "scope");
            int iD7 = w5.a.d(cursorC, "user_id");
            int iD8 = w5.a.d(cursorC, "message");
            int iD9 = w5.a.d(cursorC, "attachment");
            int iD10 = w5.a.d(cursorC, "created_at");
            int iD11 = w5.a.d(cursorC, "deleted_at");
            int iD12 = w5.a.d(cursorC, "client_message_id");
            int iD13 = w5.a.d(cursorC, "prev_id");
            int iD14 = w5.a.d(cursorC, "referer");
            vVar = vVarE;
            try {
                int iD15 = w5.a.d(cursorC, "supplement");
                int iD16 = w5.a.d(cursorC, "v");
                int i8 = iD14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    Long lValueOf = cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD));
                    long j3 = cursorC.getLong(iD2);
                    Integer numValueOf2 = cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3));
                    long j4 = cursorC.getLong(iD4);
                    Long lValueOf2 = cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5));
                    Integer numValueOf3 = cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6));
                    Long lValueOf3 = cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7));
                    String string = cursorC.isNull(iD8) ? null : cursorC.getString(iD8);
                    String string2 = cursorC.isNull(iD9) ? null : cursorC.getString(iD9);
                    Long lValueOf4 = cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10));
                    Long lValueOf5 = cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11));
                    Long lValueOf6 = cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12));
                    Long lValueOf7 = cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13));
                    int i9 = i8;
                    if (cursorC.isNull(i9)) {
                        int i10 = iD;
                        i4 = iD15;
                        i5 = i10;
                        numValueOf = null;
                    } else {
                        int i11 = iD;
                        i4 = iD15;
                        i5 = i11;
                        numValueOf = Integer.valueOf(cursorC.getInt(i9));
                    }
                    if (cursorC.isNull(i4)) {
                        int i12 = i4;
                        i6 = iD16;
                        i7 = i12;
                        str = null;
                    } else {
                        String string3 = cursorC.getString(i4);
                        int i13 = i4;
                        i6 = iD16;
                        i7 = i13;
                        str = string3;
                    }
                    C1916c c1916c = new C1916c(lValueOf, j3, numValueOf2, j4, lValueOf2, numValueOf3, lValueOf3, string, string2, lValueOf4, lValueOf5, lValueOf6, lValueOf7, numValueOf, str, cursorC.isNull(i6) ? null : cursorC.getString(i6));
                    int i14 = i6;
                    arrayList.add(c1916c);
                    iD = i5;
                    iD15 = i7;
                    i8 = i9;
                    iD16 = i14;
                }
                cursorC.close();
                vVar.k();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorC.close();
                vVar.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            vVar = vVarE;
        }
    }

    @Override // as.AbstractC1644k
    public void f() {
        this.c.f();
        z5.l lVarB = this.i.b();
        try {
            this.c.g();
            try {
                lVarB.X();
                this.c.K();
            } finally {
                this.c.m();
            }
        } finally {
            this.i.h(lVarB);
        }
    }

    @Override // as.AbstractC1644k
    public Object f0(long j, long j2, long j3, List<Integer> list, int i, Continuation<? super List<C1916c>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("        SELECT * FROM chat_logs ");
        sbB.append("\n");
        sbB.append("        WHERE chat_id = ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("        AND id > ");
        sbB.append("?");
        sbB.append(" AND id <= ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("        AND type NOT IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("        AND deleted_at = 0");
        sbB.append("\n");
        sbB.append("        ORDER BY created_at DESC ");
        sbB.append("\n");
        sbB.append("        LIMIT ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("        ");
        int i2 = 4;
        int i3 = size + 4;
        s5.v vVarE = s5.v.e(sbB.toString(), i3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            vVarE.i1(i2, it.next().intValue());
            i2++;
        }
        vVarE.i1(i3, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new y0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object f1(long j, long j2, Continuation<? super Long> continuation) {
        s5.v vVarE = s5.v.e("SELECT id FROM chat_logs WHERE chat_id = ? AND id < ? ORDER BY id DESC LIMIT 1", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        return androidx.room.a.b(this.c, false, w5.b.a(), new A(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public void g(Function0<Unit> function0) {
        this.c.g();
        try {
            super.g(function0);
            this.c.K();
        } finally {
            this.c.m();
        }
    }

    @Override // as.AbstractC1644k
    public Object g0(long j, long j2, long j3, int i, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("\n        SELECT * FROM (\n            SELECT * \n              FROM chat_logs \n             WHERE chat_id = ?\n               AND thread_id = ?\n               AND id >= ? \n               AND deleted_at = 0\n             ORDER BY id ASC \n             LIMIT ?\n        )\n        UNION ALL\n        SELECT * FROM (\n            SELECT * \n              FROM chat_logs \n             WHERE chat_id = ?\n               AND thread_id = ?\n               AND id < ? \n               AND deleted_at = 0\n             ORDER BY id DESC \n             LIMIT ?\n        )\n        ORDER BY id DESC\n    ", 8);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        long j4 = i;
        vVarE.i1(4, j4);
        vVarE.i1(5, j);
        vVarE.i1(6, j2);
        vVarE.i1(7, j3);
        vVarE.i1(8, j4);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1660f0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object g1(long j, long j2, int i, Continuation<? super List<ChatLogEntityWithDeleted>> continuation) {
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs\n            INDEXED BY chat_logs_index1\n            WHERE chat_id = ?\n              AND id < ?\n            ORDER BY created_at DESC\n            LIMIT ?\n        ", 3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new v0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object h0(List<Long> list, List<Integer> list2, Continuation<? super List<Long>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("            SELECT chat_id FROM chat_logs");
        sbB.append("\n");
        sbB.append("            WHERE chat_id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("              AND type IN (");
        int size2 = list2.size();
        w5.e.a(sbB, size2);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("              AND deleted_at = 0");
        sbB.append("\n");
        sbB.append("            GROUP BY chat_id");
        sbB.append("\n");
        sbB.append("            ORDER BY MAX(id) DESC");
        sbB.append("\n");
        sbB.append("        ");
        s5.v vVarE = s5.v.e(sbB.toString(), size2 + size);
        Iterator<Long> it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        int i2 = size + 1;
        Iterator<Integer> it2 = list2.iterator();
        while (it2.hasNext()) {
            vVarE.i1(i2, it2.next().intValue());
            i2++;
        }
        return androidx.room.a.b(this.c, false, w5.b.a(), new z0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object h1(long j, long j2, long j3, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs\n            INDEXED BY chat_logs_index1\n            WHERE chat_id = ?\n              AND id <= ?\n              AND id >= ?\n              AND prev_id\n                NOT IN\n                  (SELECT id FROM chat_logs INDEXED BY chat_logs_index1 WHERE chat_id = ? AND id <= ?)\n        ", 5);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        vVarE.i1(4, j);
        vVarE.i1(5, j2);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1664h0(vVarE), continuation);
    }

    public final /* synthetic */ Object h2(List list, Function2 function2, Continuation continuation) {
        return super.z1(list, function2, continuation);
    }

    @Override // as.AbstractC1644k
    public Kw0.v<Integer> i0() {
        return s5.y.a(new CallableC1659f(s5.v.e("SELECT count() FROM chat_logs", 0)));
    }

    @Override // as.AbstractC1644k
    public int i1(long j, long j2, long j3, long j4) {
        s5.v vVarE = s5.v.e("\n            SELECT COUNT(id) FROM chat_logs\n            INDEXED BY chat_logs_index1\n            WHERE chat_id = ?\n              AND id > ?\n              AND id <= ?\n              AND ((scope & 1) OR scope IS NULL)\n              AND user_id <> ?\n              AND type > 0\n              AND deleted_at = 0\n        ", 4);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        vVarE.i1(4, j4);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            return cursorC.moveToFirst() ? cursorC.getInt(0) : 0;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.AbstractC1644k
    public Object j(long j, List<Long> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.c, true, new CallableC1651b(list, j), continuation);
    }

    @Override // as.AbstractC1644k
    public int j0(long j, long j2, long j3, long j4) {
        s5.v vVarE = s5.v.e("\n            SELECT COUNT(id) FROM chat_logs\n            INDEXED BY chat_logs_index1\n            WHERE chat_id = ?\n              AND id > ?\n              AND id < ?\n              AND ((scope & 1) OR scope IS NULL)\n              AND deleted_at = 0\n              AND user_id <> ?\n              AND type > 0\n        ", 4);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        vVarE.i1(4, j4);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            return cursorC.moveToFirst() ? cursorC.getInt(0) : 0;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.AbstractC1644k
    public Object j1(long j, int i, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs\n            WHERE chat_id = ?\n              AND ((scope & 1) OR scope IS NULL)              \n              AND deleted_at = 0\n            ORDER BY id DESC \n            LIMIT ?\n        ", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1662g0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public void k(long j) {
        this.c.f();
        z5.l lVarB = this.j.b();
        lVarB.i1(1, j);
        try {
            this.c.g();
            try {
                lVarB.X();
                this.c.K();
            } finally {
                this.c.m();
            }
        } finally {
            this.j.h(lVarB);
        }
    }

    @Override // as.AbstractC1644k
    public Object k0(int i, Continuation<? super Integer> continuation) {
        s5.v vVarE = s5.v.e("SELECT count(*) FROM chat_logs WHERE deleted_at = 0 AND type = ?", 1);
        vVarE.i1(1, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new I(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object k1(long j, List<Integer> list, int i, Continuation<? super List<C1916c>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("            SELECT * FROM chat_logs");
        sbB.append("\n");
        sbB.append("            WHERE chat_id = ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("              AND type IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("              AND deleted_at = 0");
        sbB.append("\n");
        sbB.append("            ORDER BY id DESC");
        sbB.append("\n");
        sbB.append("            LIMIT ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("        ");
        int i2 = 2;
        int i3 = size + 2;
        s5.v vVarE = s5.v.e(sbB.toString(), i3);
        vVarE.i1(1, j);
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            vVarE.i1(i2, it.next().intValue());
            i2++;
        }
        vVarE.i1(i3, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1666i0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public void l(long j, Function0<Unit> function0) {
        this.c.g();
        try {
            super.l(j, function0);
            this.c.K();
        } finally {
            this.c.m();
        }
    }

    @Override // as.AbstractC1644k
    public int l0(long j, long j2) {
        s5.v vVarE = s5.v.e("\n            SELECT COUNT(id) FROM chat_logs\n            INDEXED BY chat_logs_index1\n             WHERE chat_id = ?\n               AND id > 0\n               AND client_message_id = ?\n               AND deleted_at = 0\n        ", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            return cursorC.moveToFirst() ? cursorC.getInt(0) : 0;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.AbstractC1644k
    public List<C1916c> l1(z5.j jVar) {
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, jVar, false, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                arrayList.add(V1(cursorC));
            }
            return arrayList;
        } finally {
            cursorC.close();
        }
    }

    @Override // as.AbstractC1644k
    public int m0(z5.j jVar) {
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, jVar, false, (CancellationSignal) null);
        try {
            return cursorC.moveToFirst() ? cursorC.getInt(0) : 0;
        } finally {
            cursorC.close();
        }
    }

    @Override // as.AbstractC1644k
    public Object m1(long j, long j2, Continuation<? super Long> continuation) {
        s5.v vVarE = s5.v.e("SELECT id FROM chat_logs WHERE chat_id = ? AND id > ? AND type != 0 ORDER BY id ASC LIMIT 1", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        return androidx.room.a.b(this.c, false, w5.b.a(), new B(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public int n0(long j) {
        s5.v vVarE = s5.v.e("\n            SELECT COUNT(id) FROM chat_logs\n            INDEXED BY chat_logs_index1\n            WHERE chat_id = ?\n              AND id > 0\n              AND ((scope & 1) OR scope IS NULL)\n              AND deleted_at = 0\n        ", 1);
        vVarE.i1(1, j);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            return cursorC.moveToFirst() ? cursorC.getInt(0) : 0;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.AbstractC1644k
    public Object n1(long j, long j2, Continuation<? super Long> continuation) {
        s5.v vVarE = s5.v.e("SELECT prev_id FROM chat_logs WHERE chat_id = ? AND id > ? ORDER BY id ASC LIMIT 1", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        return androidx.room.a.b(this.c, false, w5.b.a(), new C(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object o(long j, List<Long> list, Continuation<? super Unit> continuation) {
        return androidx.room.a.c(this.c, true, new CallableC1649a(list, j), continuation);
    }

    @Override // as.AbstractC1644k
    public Object o0(long j, long j2, Continuation<? super Long> continuation) {
        s5.v vVarE = s5.v.e("\n            SELECT COUNT(*) FROM chat_logs\n            WHERE chat_id = ?\n              AND thread_id = ?\n              AND deleted_at = 0\n        ", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        return androidx.room.a.b(this.c, false, w5.b.a(), new E0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object o1(long j, Continuation<? super Long> continuation) {
        s5.v vVarE = s5.v.e("SELECT LENGTH(message)+ LENGTH(attachment)+ LENGTH(v) FROM chat_logs WHERE id = ?", 1);
        vVarE.i1(1, j);
        return androidx.room.a.b(this.c, false, w5.b.a(), new Q(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public C1916c p(long j, long j2) throws Throwable {
        s5.v vVar;
        int iD;
        int iD2;
        int iD3;
        int iD4;
        int iD5;
        int iD6;
        int iD7;
        int iD8;
        int iD9;
        int iD10;
        int iD11;
        int iD12;
        int iD13;
        int iD14;
        C1916c c1916c;
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs\n            WHERE chat_id = ?\n              AND id = ?\n              AND deleted_at = 0\n            LIMIT 1\n        ", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "id");
            iD3 = w5.a.d(cursorC, "type");
            iD4 = w5.a.d(cursorC, "chat_id");
            iD5 = w5.a.d(cursorC, "thread_id");
            iD6 = w5.a.d(cursorC, "scope");
            iD7 = w5.a.d(cursorC, "user_id");
            iD8 = w5.a.d(cursorC, "message");
            iD9 = w5.a.d(cursorC, "attachment");
            iD10 = w5.a.d(cursorC, "created_at");
            iD11 = w5.a.d(cursorC, "deleted_at");
            iD12 = w5.a.d(cursorC, "client_message_id");
            iD13 = w5.a.d(cursorC, "prev_id");
            iD14 = w5.a.d(cursorC, "referer");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "supplement");
            int iD16 = w5.a.d(cursorC, "v");
            if (cursorC.moveToFirst()) {
                c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
            } else {
                c1916c = null;
            }
            cursorC.close();
            vVar.k();
            return c1916c;
        } catch (Throwable th2) {
            th = th2;
            cursorC.close();
            vVar.k();
            throw th;
        }
    }

    @Override // as.AbstractC1644k
    public long p0(long j, long j2) {
        s5.v vVarE = s5.v.e("\n            SELECT COUNT(*) FROM chat_logs\n            WHERE chat_id = ?\n              AND thread_id = ?\n              AND deleted_at = 0\n        ", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            return cursorC.moveToFirst() ? cursorC.getLong(0) : 0L;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.AbstractC1644k
    public Object p1(long j, int i, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("SELECT * from chat_logs WHERE chat_id = ? AND type = 0 LIMIT 900 OFFSET ?", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new D0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object q(Continuation<? super Integer> continuation) {
        s5.v vVarE = s5.v.e("SELECT count() FROM chat_logs", 0);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1661g(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object q0(long j, List<Long> list, Continuation<? super List<ThreadCount>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("            SELECT thread_id, COUNT(*) as count FROM chat_logs");
        sbB.append("\n");
        sbB.append("            WHERE chat_id = ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("              AND thread_id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("              AND deleted_at = 0");
        sbB.append("\n");
        sbB.append("            GROUP BY thread_id");
        sbB.append("\n");
        sbB.append("        ");
        s5.v vVarE = s5.v.e(sbB.toString(), size + 1);
        vVarE.i1(1, j);
        Iterator<Long> it = list.iterator();
        int i = 2;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        return androidx.room.a.b(this.c, false, w5.b.a(), new F0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object q1(long j, int i, List<Integer> list, int i2, Continuation<? super List<C1916c>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("            SELECT * FROM chat_logs");
        sbB.append("\n");
        sbB.append("            WHERE chat_id = ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("              AND created_at > ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("              AND deleted_at = 0");
        sbB.append("\n");
        sbB.append("              AND type IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("            ORDER BY created_at DESC");
        sbB.append("\n");
        sbB.append("            LIMIT ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("        ");
        int i3 = 3;
        int i4 = size + 3;
        s5.v vVarE = s5.v.e(sbB.toString(), i4);
        vVarE.i1(1, j);
        vVarE.i1(2, i);
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            vVarE.i1(i3, it.next().intValue());
            i3++;
        }
        vVarE.i1(i4, i2);
        return androidx.room.a.b(this.c, false, w5.b.a(), new H0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public int r(int i) {
        s5.v vVarE = s5.v.e("SELECT COUNT(*) FROM chat_logs WHERE chat_id IN ( SELECT id FROM chat_rooms ) AND type = ? AND deleted_at = 0", 1);
        vVarE.i1(1, i);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            return cursorC.moveToFirst() ? cursorC.getInt(0) : 0;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.AbstractC1644k
    public Object r0(z5.j jVar, Continuation<? super List<DateRange>> continuation) {
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1653c(jVar), continuation);
    }

    @Override // as.AbstractC1644k
    public int r1(long j, long j2, long j3) {
        s5.v vVarE = s5.v.e("\n            SELECT COUNT(id) FROM chat_logs\n            INDEXED BY chat_logs_index1\n            WHERE chat_id = ?\n              AND id > ?\n              AND ((scope & 1) OR scope IS NULL)\n              AND user_id <> ?\n              AND type > 0\n              AND deleted_at = 0\n        ", 3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            return cursorC.moveToFirst() ? cursorC.getInt(0) : 0;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.AbstractC1644k
    public Object s(long j, long j2, int i, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("\n        SELECT * FROM chat_logs \n        WHERE chat_id = ?\n          AND id > ?\n          AND ((scope & 1) OR scope IS NULL)\n          AND deleted_at = 0\n        ORDER BY id ASC \n        LIMIT ?\n    ", 3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1650a0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object s0(long j, List<Long> list, Continuation<? super List<Long>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT id FROM chat_logs WHERE deleted_at > 0 AND chat_id = ");
        sbB.append("?");
        sbB.append(" AND id IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        s5.v vVarE = s5.v.e(sbB.toString(), size + 1);
        vVarE.i1(1, j);
        Iterator<Long> it = list.iterator();
        int i = 2;
        while (it.hasNext()) {
            vVarE.i1(i, it.next().longValue());
            i++;
        }
        return androidx.room.a.b(this.c, false, w5.b.a(), new K(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public String s1(long j, long j2) {
        s5.v vVarE = s5.v.e("\n            SELECT v FROM chat_logs\n            WHERE chat_id = ?\n              AND id = ?\n              AND deleted_at = 0\n        ", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        this.c.f();
        String string = null;
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            if (cursorC.moveToFirst() && !cursorC.isNull(0)) {
                string = cursorC.getString(0);
            }
            return string;
        } finally {
            cursorC.close();
            vVarE.k();
        }
    }

    @Override // as.AbstractC1644k
    public Object t(long j, long j2, long j3, int i, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("\n        SELECT * \n          FROM chat_logs \n         WHERE chat_id = ?\n           AND thread_id = ?\n           AND id > ? \n           AND deleted_at = 0\n         ORDER BY id ASC \n         LIMIT ?\n    ", 4);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        vVarE.i1(4, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1656d0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object t0(long j, List<Integer> list, long j2, long j3, List<Long> list2, Continuation<? super List<C1916c>> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("    SELECT * FROM chat_logs ");
        sbB.append("\n");
        sbB.append("    WHERE deleted_at = 0 ");
        sbB.append("\n");
        sbB.append("    AND chat_id < ");
        sbB.append("?");
        sbB.append(" ");
        sbB.append("\n");
        sbB.append("    AND type IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("    AND created_at BETWEEN ");
        sbB.append("?");
        sbB.append(" AND ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("    AND chat_id NOT IN (");
        int size2 = list2.size();
        w5.e.a(sbB, size2);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("    ");
        int i = size + 3;
        s5.v vVarE = s5.v.e(sbB.toString(), size2 + i);
        vVarE.i1(1, j);
        Iterator<Integer> it = list.iterator();
        int i2 = 2;
        while (it.hasNext()) {
            vVarE.i1(i2, it.next().intValue());
            i2++;
        }
        vVarE.i1(size + 2, j2);
        vVarE.i1(i, j3);
        int i3 = size + 4;
        Iterator<Long> it2 = list2.iterator();
        while (it2.hasNext()) {
            vVarE.i1(i3, it2.next().longValue());
            i3++;
        }
        return androidx.room.a.b(this.c, false, w5.b.a(), new B0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object t1(long j, long j2, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("SELECT chat_Id, id, prev_Id, v FROM chat_logs WHERE chat_id = ? AND id <= ? ORDER BY id DESC LIMIT 2", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        return androidx.room.a.b(this.c, false, w5.b.a(), new D(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object u(long j, long j2, int i, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("\n        SELECT * FROM (\n            SELECT * FROM chat_logs \n            WHERE chat_id = ? \n              AND id >= ? \n              AND ((scope & 1) OR scope IS NULL)               \n              AND deleted_at = 0\n            ORDER BY id DESC\n        )\n        UNION ALL\n        SELECT * FROM (\n            SELECT * FROM chat_logs \n            WHERE chat_id = ? \n              AND id < ?\n              AND ((scope & 1) OR scope IS NULL)\n              AND deleted_at = 0\n            ORDER BY id DESC \n            LIMIT ?\n        )\n    ", 5);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j);
        vVarE.i1(4, j2);
        vVarE.i1(5, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new W(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public List<C1916c> u0(z5.j jVar) {
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, jVar, false, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                arrayList.add(V1(cursorC));
            }
            return arrayList;
        } finally {
            cursorC.close();
        }
    }

    @Override // as.AbstractC1644k
    public Object u1(long j, long j2, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("SELECT chat_Id, id, prev_Id, v FROM chat_logs WHERE chat_id = ? AND id >= ? ORDER BY id ASC LIMIT 2", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        return androidx.room.a.b(this.c, false, w5.b.a(), new E(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object v(long j, long j2, long j3, int i, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("\n        SELECT * FROM (\n            SELECT *\n              FROM chat_logs\n             WHERE chat_id = ?\n               AND thread_id = ?\n               AND id >= ?\n               AND deleted_at = 0\n             ORDER BY id DESC\n        )\n        UNION ALL\n        SELECT * FROM (\n            SELECT *\n              FROM chat_logs\n             WHERE chat_id = ?\n               AND thread_id = ?\n               AND id < ?\n               AND deleted_at = 0\n             ORDER BY id DESC\n             LIMIT ?\n        )\n    ", 7);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        vVarE.i1(4, j);
        vVarE.i1(5, j2);
        vVarE.i1(6, j3);
        vVarE.i1(7, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new Y(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object v0(long j, Continuation<? super C1916c> continuation) {
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs\n            INDEXED BY chat_logs_index1\n            WHERE chat_id = ?\n              AND id > 0\n              AND deleted_at = 0\n             ORDER BY id ASC\n             LIMIT 1\n        ", 1);
        vVarE.i1(1, j);
        return androidx.room.a.b(this.c, false, w5.b.a(), new o0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public long v1(C1916c c1916c) {
        this.c.f();
        this.c.g();
        try {
            long jM = this.d.m(c1916c);
            this.c.K();
            return jM;
        } finally {
            this.c.m();
        }
    }

    @Override // as.AbstractC1644k
    public C1916c w(long j, long j2) throws Throwable {
        s5.v vVar;
        int iD;
        int iD2;
        int iD3;
        int iD4;
        int iD5;
        int iD6;
        int iD7;
        int iD8;
        int iD9;
        int iD10;
        int iD11;
        int iD12;
        int iD13;
        int iD14;
        C1916c c1916c;
        s5.v vVarE = s5.v.e("SELECT * FROM chat_logs WHERE chat_id = ? AND id = ?", 2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        this.c.f();
        Cursor cursorC = w5.b.c(this.c, vVarE, false, (CancellationSignal) null);
        try {
            iD = w5.a.d(cursorC, "_id");
            iD2 = w5.a.d(cursorC, "id");
            iD3 = w5.a.d(cursorC, "type");
            iD4 = w5.a.d(cursorC, "chat_id");
            iD5 = w5.a.d(cursorC, "thread_id");
            iD6 = w5.a.d(cursorC, "scope");
            iD7 = w5.a.d(cursorC, "user_id");
            iD8 = w5.a.d(cursorC, "message");
            iD9 = w5.a.d(cursorC, "attachment");
            iD10 = w5.a.d(cursorC, "created_at");
            iD11 = w5.a.d(cursorC, "deleted_at");
            iD12 = w5.a.d(cursorC, "client_message_id");
            iD13 = w5.a.d(cursorC, "prev_id");
            iD14 = w5.a.d(cursorC, "referer");
            vVar = vVarE;
        } catch (Throwable th) {
            th = th;
            vVar = vVarE;
        }
        try {
            int iD15 = w5.a.d(cursorC, "supplement");
            int iD16 = w5.a.d(cursorC, "v");
            if (cursorC.moveToFirst()) {
                c1916c = new C1916c(cursorC.isNull(iD) ? null : Long.valueOf(cursorC.getLong(iD)), cursorC.getLong(iD2), cursorC.isNull(iD3) ? null : Integer.valueOf(cursorC.getInt(iD3)), cursorC.getLong(iD4), cursorC.isNull(iD5) ? null : Long.valueOf(cursorC.getLong(iD5)), cursorC.isNull(iD6) ? null : Integer.valueOf(cursorC.getInt(iD6)), cursorC.isNull(iD7) ? null : Long.valueOf(cursorC.getLong(iD7)), cursorC.isNull(iD8) ? null : cursorC.getString(iD8), cursorC.isNull(iD9) ? null : cursorC.getString(iD9), cursorC.isNull(iD10) ? null : Long.valueOf(cursorC.getLong(iD10)), cursorC.isNull(iD11) ? null : Long.valueOf(cursorC.getLong(iD11)), cursorC.isNull(iD12) ? null : Long.valueOf(cursorC.getLong(iD12)), cursorC.isNull(iD13) ? null : Long.valueOf(cursorC.getLong(iD13)), cursorC.isNull(iD14) ? null : Integer.valueOf(cursorC.getInt(iD14)), cursorC.isNull(iD15) ? null : cursorC.getString(iD15), cursorC.isNull(iD16) ? null : cursorC.getString(iD16));
            } else {
                c1916c = null;
            }
            cursorC.close();
            vVar.k();
            return c1916c;
        } catch (Throwable th2) {
            th = th2;
            cursorC.close();
            vVar.k();
            throw th;
        }
    }

    @Override // as.AbstractC1644k
    public Object w0(long j, long j2, long j3, List<Integer> list, long j4, Continuation<? super C1916c> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("\n");
        sbB.append("            SELECT * FROM chat_logs");
        sbB.append("\n");
        sbB.append("            INDEXED BY chat_logs_index1");
        sbB.append("\n");
        sbB.append("            WHERE chat_id = ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("              AND id > ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("              AND id <= ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("              AND type NOT IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(")");
        sbB.append("\n");
        sbB.append("              AND user_id <> ");
        sbB.append("?");
        sbB.append("\n");
        sbB.append("            ORDER BY id ASC");
        sbB.append("\n");
        sbB.append("            LIMIT 1");
        sbB.append("\n");
        sbB.append("        ");
        int i = 4;
        int i2 = size + 4;
        s5.v vVarE = s5.v.e(sbB.toString(), i2);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            vVarE.i1(i, it.next().intValue());
            i++;
        }
        vVarE.i1(i2, j4);
        return androidx.room.a.b(this.c, false, w5.b.a(), new A0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object w1(List<C1916c> list, Continuation<? super long[]> continuation) {
        return androidx.room.a.c(this.c, true, new CallableC1655d(list), continuation);
    }

    @Override // as.AbstractC1644k
    public Object x(long j, long j2, int i, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("\n        SELECT * FROM chat_logs \n        WHERE chat_id = ?\n          AND id < ?\n          AND ((scope & 1) OR scope IS NULL)\n          AND deleted_at = 0\n        ORDER BY id DESC \n        LIMIT ?\n    ", 3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new Z(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object x0(long j, long j2, long j3, Continuation<? super Long> continuation) {
        s5.v vVarE = s5.v.e("SELECT id FROM chat_logs WHERE (deleted_at = 0 OR type = 0) AND chat_id < ? AND id > ? AND id <= ? ORDER BY id ASC LIMIT 1", 3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1663h(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public long[] x1(List<C1916c> list) {
        this.c.f();
        this.c.g();
        try {
            long[] jArrN = this.d.n(list);
            this.c.K();
            return jArrN;
        } finally {
            this.c.m();
        }
    }

    @Override // as.AbstractC1644k
    public Object y(long j, long j2, long j3, int i, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("\n        SELECT * \n          FROM chat_logs \n         WHERE chat_id = ?\n           AND thread_id = ?\n           AND id < ? \n           AND deleted_at = 0\n         ORDER BY id DESC \n         LIMIT ?\n    ", 4);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, j3);
        vVarE.i1(4, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1652b0(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object y0(long j, List<Long> list, Continuation<? super Long> continuation) {
        StringBuilder sbB = w5.e.b();
        sbB.append("SELECT id FROM chat_logs WHERE (deleted_at = 0 OR type = 0) AND chat_id NOT IN (");
        int size = list.size();
        w5.e.a(sbB, size);
        sbB.append(") AND chat_id < ");
        sbB.append("?");
        sbB.append(" ORDER BY id ASC LIMIT 1");
        int i = size + 1;
        s5.v vVarE = s5.v.e(sbB.toString(), i);
        Iterator<Long> it = list.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            vVarE.i1(i2, it.next().longValue());
            i2++;
        }
        vVarE.i1(i, j);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1665i(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public long[] y1(List<? extends com.kakao.talk.db.model.chatlog.c> list, Function1<? super long[], Unit> function1) {
        this.c.g();
        try {
            long[] jArrY1 = super.y1(list, function1);
            this.c.K();
            return jArrY1;
        } finally {
            this.c.m();
        }
    }

    @Override // as.AbstractC1644k
    public Object z(long j, long j2, int i, Continuation<? super List<C1916c>> continuation) {
        s5.v vVarE = s5.v.e("\n            SELECT * FROM chat_logs\n            WHERE chat_id = ?\n              AND id <= ?\n              AND ((scope & 1) OR scope IS NULL)\n              AND deleted_at = 0\n            ORDER BY id DESC\n            LIMIT ?\n    ", 3);
        vVarE.i1(1, j);
        vVarE.i1(2, j2);
        vVarE.i1(3, i);
        return androidx.room.a.b(this.c, false, w5.b.a(), new X(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object z0(long j, Continuation<? super Long> continuation) {
        s5.v vVarE = s5.v.e("SELECT id FROM chat_logs WHERE (deleted_at = 0 OR type = 0) AND chat_id = ? ORDER BY id ASC LIMIT 1", 1);
        vVarE.i1(1, j);
        return androidx.room.a.b(this.c, false, w5.b.a(), new CallableC1678u(vVarE), continuation);
    }

    @Override // as.AbstractC1644k
    public Object z1(final List<C1916c> list, final Function2<? super long[], ? super Continuation<? super Unit>, ?> function2, Continuation<? super long[]> continuation) {
        return androidx.room.f.d(this.c, new Function1() { // from class: as.l
            public final Object invoke(Object obj) {
                return this.C.h2(list, function2, (Continuation) obj);
            }
        }, continuation);
    }
}
